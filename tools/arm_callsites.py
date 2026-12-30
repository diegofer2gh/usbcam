#!/usr/bin/env python3
"""Lists every call in an ARM ELF that lands on a PLT stub, resolved to a symbol.

A plain capstone linear sweep stops at the first non-code word, which is why the
vendor libraries need `skipdata`: the literal pools are interleaved with the code.
Without it, every call after the first pool is invisible.

    python3 tools/arm_callsites.py <lib.so> [symbol-substring ...]
"""
import subprocess
import sys

import capstone


def readelf(path, *args):
    return subprocess.run(["readelf", *args, path], capture_output=True, text=True,
                          check=True).stdout


def plt_symbols(path):
    entries, in_plt = [], False
    for line in readelf(path, "-rW").splitlines():
        if line.startswith("Relocation section '.rel.plt'"):
            in_plt = True
            continue
        if line.startswith("Relocation section"):
            in_plt = False
            continue
        if in_plt and "R_ARM_JUMP_SLOT" in line:
            entries.append(line.split()[-1])
    return entries


def sections(path):
    result = []
    for line in readelf(path, "-SW").splitlines():
        parts = line.replace("[", " ").replace("]", " ").split()
        if len(parts) < 7 or not parts[0].isdigit():
            continue
        result.append((parts[1], int(parts[3], 16), int(parts[4], 16), int(parts[5], 16)))
    return result


def main():
    path = sys.argv[1]
    filters = sys.argv[2:]

    symbols = plt_symbols(path)
    secs = sections(path)
    plt = next(s for s in secs if s[0] == ".plt")
    stub_to_name = {plt[1] + 20 + 12 * i: n for i, n in enumerate(symbols)}

    name, addr, off, size = next(s for s in secs if s[0] == ".text")
    code = open(path, "rb").read()[off:off + size]

    md = capstone.Cs(capstone.CS_ARCH_ARM, capstone.CS_MODE_THUMB)
    md.skipdata = True

    found = {}
    for ins in md.disasm(code, addr):
        if ins.mnemonic not in ("bl", "blx") or not ins.op_str.startswith("#"):
            continue
        try:
            target = int(ins.op_str[1:], 16)
        except ValueError:
            continue
        symbol = stub_to_name.get(target)
        if symbol is None:
            continue
        if filters and not any(f in symbol for f in filters):
            continue
        found.setdefault(symbol, []).append(ins.address)

    for symbol in sorted(found):
        print(f"{symbol}")
        for call in found[symbol]:
            print(f"    {call:#08x}")


if __name__ == "__main__":
    main()
