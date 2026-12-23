#!/usr/bin/env python3
"""Rewrites the synthetic outer-instance references jadx leaves in anonymous
classes (`this.f191a.m490s()` inside `new Runnable() { ... }`) as
`OuterClass.this.m490s()`.

Anonymous class bodies are not named by `class`, so they are detected from
`new Something(...) {`.
"""
import os
import re
import sys

ROOT = sys.argv[1] if len(sys.argv) > 1 else 'app/src/main/java'

CLASS_RE = re.compile(r'\bclass\s+(\w+)')
NEW_RE = re.compile(r'\bnew\s+[\w\.]+(?:\s*<[^>]*>)?\s*\(')
FIELD_RE = re.compile(r'(?<![\w.])this\.(f\d+[a-zA-Z]?)\b\.?')
COMMENT_RE = re.compile(r'/\*.*?\*/|//[^\n]*', re.S)
DECL_RE = re.compile(
    r'^\s*(?:(?:public|private|protected|static|final|volatile|transient)\s+)'
    r'[\w<>\[\]\.,\s]+?\s(\w+)\s*(?:=[^;]*)?;\s*$', re.M)


def read(p):
    with open(p, encoding='utf-8') as f:
        return f.read()


def write(p, s):
    with open(p, 'w', encoding='utf-8') as f:
        f.write(s)


def match_brace(s, i):
    depth = 0
    for j in range(i, len(s)):
        if s[j] == '{':
            depth += 1
        elif s[j] == '}':
            depth -= 1
            if depth == 0:
                return j
    return len(s) - 1


def match_paren(s, i):
    depth = 0
    for j in range(i, len(s)):
        if s[j] == '(':
            depth += 1
        elif s[j] == ')':
            depth -= 1
            if depth == 0:
                return j
    return len(s) - 1


def class_spans(s):
    """[(name or None, body_start, body_end)] ordered by body_start."""
    spans = []
    for m in CLASS_RE.finditer(s):
        brace = s.find('{', m.end())
        if brace == -1:
            continue
        spans.append((m.group(1), brace, match_brace(s, brace)))
    for m in NEW_RE.finditer(s):
        close = match_paren(s, m.end() - 1)
        k = close + 1
        while k < len(s) and s[k] in ' \t\r\n':
            k += 1
        if k < len(s) and s[k] == '{':
            spans.append((None, k, match_brace(s, k)))
    spans.sort(key=lambda t: t[1])
    return spans


def declared_fields(text):
    return {m.group(1) for m in DECL_RE.finditer(COMMENT_RE.sub(' ', text))}


def process(path):
    s = read(path)
    if not FIELD_RE.search(s):
        return False
    spans = class_spans(s)
    if not spans:
        return False
    cache = {}

    def fields_of(idx):
        if idx not in cache:
            _, a, b = spans[idx]
            cache[idx] = declared_fields(s[a:b])
        return cache[idx]

    def enclosing(pos):
        return [i for i, (_, a, b) in enumerate(spans) if a < pos < b]

    changed = False
    out = []
    last = 0
    for m in FIELD_RE.finditer(s):
        field = m.group(1)
        chain = enclosing(m.start())
        if not chain:
            continue
        owner = None
        for idx in reversed(chain):
            if field in fields_of(idx):
                owner = idx
                break
        if owner is not None:
            innermost = chain[-1]
            if owner == innermost:
                continue
            target = spans[owner][0]
            if target is None:
                continue
            out.append(s[last:m.start()])
            out.append(target + '.this.')
            last = m.end()
            changed = True
            continue
        # Synthetic outer-instance reference of an anonymous class: the field
        # belongs to the nearest enclosing named class.
        innermost = chain[-1]
        if spans[innermost][0] is not None:
            continue
        named = [i for i in chain if spans[i][0] is not None]
        if not named:
            continue
        out.append(s[last:m.start()])
        out.append(spans[named[-1]][0] + '.this.')
        last = m.end()
        changed = True
    if changed:
        out.append(s[last:])
        write(path, ''.join(out))
    return changed


count = 0
for dirpath, _, filenames in os.walk(ROOT):
    for name in filenames:
        if name.endswith('.java') and process(os.path.join(dirpath, name)):
            count += 1
print('qualify_outer_fields.py: patched %d files' % count)
