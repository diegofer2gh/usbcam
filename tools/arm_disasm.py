#!/usr/bin/env python3
"""Disassembles a function of an ELF32 ARM library by virtual address.

The vendor .so files are Thumb-2. `objdump` on this machine cannot handle ARM, so
this uses capstone and translates vaddr -> file offset through the section headers
(the two are equal for .text in libidvr.so, but not in libsecurity.so).

    python3 tools/arm_disasm.py <lib.so> <vaddr> [byte-count]
"""
import subprocess
import sys

import capstone


def sections(path):
    out = subprocess.run(["readelf", "-SW", path], capture_output=True, text=True,
                         check=True).stdout
    result = []
    for line in out.splitlines():
        parts = line.replace("[", " ").replace("]", " ").split()
        if len(parts) < 7 or not parts[0].isdigit():
            continue
        name = parts[1]
        addr, off, size = int(parts[3], 16), int(parts[4], 16), int(parts[5], 16)
        result.append((name, addr, off, size))
    return result


def main():
    path = sys.argv[1]
    vaddr = int(sys.argv[2], 0)
    size = int(sys.argv[3], 0) if len(sys.argv) > 3 else 0x120

    secs = sections(path)
    offset = None
    for name, addr, off, sz in secs:
        if addr and addr <= vaddr < addr + sz:
            offset = off + (vaddr - addr)
            break
    if offset is None:
        sys.exit(f"vaddr {vaddr:#x} is not inside a mapped section")

    data = open(path, "rb").read()
    code = data[offset:offset + size]

    md = capstone.Cs(capstone.CS_ARCH_ARM, capstone.CS_MODE_THUMB)
    md.detail = True
    for ins in md.disasm(code, vaddr):
        print(f"{ins.address:08x}  {ins.bytes.hex():<10} {ins.mnemonic:<10} {ins.op_str}")


if __name__ == "__main__":
    main()
