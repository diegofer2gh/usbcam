#!/usr/bin/env python3
"""Third pass: removes the `e = eN;` / `th = thN;` re-assignments jadx emits when it
splits a catch block, rewriting the following use of the alias to the real variable."""
import os
import re
import sys

ROOT = sys.argv[1] if len(sys.argv) > 1 else 'app/src/main/java'

SELF_ASSIGN = re.compile(r'^(\s*)(e|th) = \2;\s*\n', re.M)
ALIAS = re.compile(r'^(\s*)(e|th) = (\w+);\s*\n', re.M)


def read(p):
    with open(p, encoding='utf-8') as f:
        return f.read()


def write(p, s):
    with open(p, 'w', encoding='utf-8') as f:
        f.write(s)


def fix(text):
    text = SELF_ASSIGN.sub('', text)

    def repl(m):
        indent, alias, real = m.group(1), m.group(2), m.group(3)
        return ''  # the alias line is dropped; the alias is renamed below
    while True:
        m = ALIAS.search(text)
        if not m:
            break
        indent, alias, real = m.group(1), m.group(2), m.group(3)
        if real == alias:
            text = text[:m.start()] + text[m.end():]
            continue
        # Rename the remaining uses of the alias up to the end of the enclosing catch
        # block. A simple textual rename is safe because jadx only uses these names as
        # the caught exception.
        tail = text[m.end():]
        end = tail.find('\n' + indent + '}')
        if end == -1:
            end = len(tail)
        block = re.sub(r'(?<![\w.])' + alias + r'\b', real, tail[:end])
        text = text[:m.start()] + block + tail[end:]
    return text


count = 0
for dirpath, _, filenames in os.walk(ROOT):
    for name in filenames:
        if not name.endswith('.java'):
            continue
        path = os.path.join(dirpath, name)
        s = read(path)
        new = fix(s)
        if new != s:
            write(path, new)
            count += 1
print('fix_catch_aliases.py: patched %d files' % count)
