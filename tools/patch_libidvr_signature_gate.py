#!/usr/bin/env python3
"""Neutralises the vendor signature gate in libidvr.so.

Why this exists
---------------
`libidvr.so` is the closed-source native core of the uCarDvr app. Its
`MyDvr::connect()` refuses to open the camera unless the APK is signed with the
vendor's certificate:

    MyDvr::connect()            @ 0x19030 (Thumb)
      ...
      0x190F4  blx  getSignatureKey()      ; value derived from the APK signature
      0x190F8  ldr  r6, =0x1CE2DD5E        ; the vendor's expected value
      0x190FA  cmp  r0, r6
      0x190FC  ite  eq
      0x190FE  moveq r6, sb                ; signature matches -> real device index
      0x19100  movne.w r6, #-1             ; otherwise -> -1
      ...
      0x19152  adds r3, r6, #1
      0x19154  bne  0x191EC                ; r6 == -1 falls through to the error path
      0x191DE  ... "bad %s" ... -> return 0

The APK in this repository is signed with the fork's own key, so `r6` becomes
-1, `connect()` returns 0 and the app never receives a frame: black preview,
no status, and every action (including Settings) stays disabled because
`MainActivity.m481a(null)` disables them.

The vendor is gone and this fork exists precisely to keep the hardware usable,
so the gate is removed: `r6` is always set to the device index that was parsed
and validated just above (`cmp.w sb, #6` / `bls` at 0x190D6 guarantees sb <= 6).

What the patch does
-------------------
Replaces the 8 bytes of the conditional assignment

    0x190FC  0C BF        ite   eq
    0x190FE  4E 46        moveq r6, sb
    0x19100  4F F0 FF 36  movne.w r6, #-1

with an unconditional `mov r6, sb` followed by Thumb NOPs (bytes shown as
stored in the file; the `nop` halfword is 0xBF00, i.e. `00 BF` little-endian):

    0x190FC  4E 46        mov   r6, sb
    0x190FE  00 BF        nop
    0x19100  00 BF 00 BF  nop; nop

Nothing else in the library changes. The patch is idempotent and refuses to
touch a file whose bytes are not one of the two known states, so it can be run
on every build without risking a double patch.

Usage
-----
    python3 tools/patch_libidvr_signature_gate.py            # apply / verify
    python3 tools/patch_libidvr_signature_gate.py --check    # exit 1 if unpatched
"""

import argparse
import hashlib
import pathlib
import sys

DEFAULT_LIB = pathlib.Path(__file__).resolve().parent.parent / (
    "app/src/main/jniLibs/armeabi-v7a/libidvr.so"
)

PATCH_OFFSET = 0x190FC

# `ite eq; moveq r6, sb; movne.w r6, #-1`
ORIGINAL = bytes.fromhex("0cbf4e464ff0ff36")
# `mov r6, sb` then three Thumb NOPs. The `nop` halfword is 0xBF00, which is
# stored little-endian as the bytes `00 BF` (writing `BF 00` would decode as
# `lsls r7, r7, #2` and corrupt r7).
PATCHED = bytes.fromhex("4e46" + "00bf" * 3)

# Sanity anchor right before the gate: `cmp r0, r6` (Thumb `b042`). A different
# library build is rejected instead of being silently corrupted.
ANCHOR_BEFORE_OFFSET = 0x190FA
ANCHOR_BEFORE = bytes.fromhex("b042")


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true",
                        help="only verify the patch is applied; exit 1 when it is not")
    parser.add_argument("--lib", type=pathlib.Path, default=DEFAULT_LIB,
                        help="path to libidvr.so (default: the checked-in copy)")
    args = parser.parse_args()

    path: pathlib.Path = args.lib
    if not path.is_file():
        print(f"error: {path} not found", file=sys.stderr)
        return 2

    data = bytearray(path.read_bytes())
    if len(data) <= PATCH_OFFSET + len(PATCHED):
        print(f"error: {path} is too small to contain the gate", file=sys.stderr)
        return 2

    current = bytes(data[PATCH_OFFSET:PATCH_OFFSET + len(PATCHED)])
    if bytes(data[ANCHOR_BEFORE_OFFSET:ANCHOR_BEFORE_OFFSET + len(ANCHOR_BEFORE)]) != ANCHOR_BEFORE:
        print("error: the bytes before the gate do not look like "
              "`cmp r0, r6`; refusing to patch a different libidvr build",
              file=sys.stderr)
        return 2

    if current == PATCHED:
        print(f"already patched: {path}")
        return 0 if args.check else 0

    if current != ORIGINAL:
        print(f"error: unexpected bytes at {hex(PATCH_OFFSET)}: "
              f"{current.hex()}", file=sys.stderr)
        return 2

    if args.check:
        print(f"not patched: {path}")
        return 1

    data[PATCH_OFFSET:PATCH_OFFSET + len(PATCHED)] = PATCHED
    path.write_bytes(data)
    digest = hashlib.sha256(data).hexdigest()
    print(f"patched: {path}")
    print(f"sha256:  {digest}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
