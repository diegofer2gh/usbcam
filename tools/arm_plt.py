#!/usr/bin/env python3
"""Maps .plt stubs of an ARM ELF to their imported symbol names.

The vendor libraries are Thumb/ARM interworking stubs built by gold: PLT0 is 20
bytes, every following stub is 12 bytes, and the order matches `.rel.plt`.

    python3 tools/arm_plt.py <lib.so> 0xe29c [more addrs...]
"""
import subprocess
import sys


def readelf(path, *args):
    return subprocess.run(["readelf", *args, path], capture_output=True, text=True,
                          check=True).stdout


def plt_symbols(path):
    text = readelf(path, "-rW")
    entries = []
    in_plt = False
    for line in text.splitlines():
        if line.startswith("Relocation section '.rel.plt'"):
            in_plt = True
            continue
        if line.startswith("Relocation section"):
            in_plt = False
            continue
        if not in_plt or "R_ARM_JUMP_SLOT" not in line:
            continue
        entries.append(line.split()[-1])
    return entries


def sections(path):
    result = []
    for line in readelf(path, "-SW").splitlines():
        parts = line.replace("[", " ").replace("]", " ").split()
        if len(parts) < 7 or not parts[0].isdigit():
            continue
        result.append((parts[1], int(parts[3], 16), int(parts[5], 16)))
    return result


def main():
    path = sys.argv[1]
    symbols = plt_symbols(path)
    plt = next(s for s in sections(path) if s[0] == ".plt")
    plt_addr, plt_size = plt[1], plt[2]
    for arg in sys.argv[2:]:
        addr = int(arg, 0)
        index = (addr - plt_addr - 20) // 12
        if (addr - plt_addr - 20) % 12 or not 0 <= index < len(symbols):
            print(f"{addr:#x}  -> not a PLT stub")
            continue
        print(f"{addr:#x}  -> {symbols[index]}")


if __name__ == "__main__":
    main()
