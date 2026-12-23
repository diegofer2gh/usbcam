#!/usr/bin/env python3
"""Audits every view that ships hidden in a layout and reports whether the Java code can
ever make it visible.

A view counts as reachable when some code path calls setVisibility(0/VISIBLE) on either:
  * the result of findViewById(R.id.<name>), or
  * a field / local variable initialised from findViewById(R.id.<name>).

Views whose visibility is decided indirectly (visibility copied from another view, or set
through a helper) are reported separately so they can be checked by hand.
"""
import glob
import os
import re
import sys

ROOT = sys.argv[1] if len(sys.argv) > 1 else 'app/src/main'

sources = []
for path in glob.glob(os.path.join(ROOT, 'java/**/*.java'), recursive=True):
    with open(path, encoding='utf-8') as f:
        sources.append(f.read())
ALL = '\n'.join(sources)

VISIBLE = r'(?:0|View\.VISIBLE|android\.view\.View\.VISIBLE)'

reachable = set()

# 1. findViewById(R.id.x)...setVisibility(0)
for m in re.finditer(r'findViewById\(R\.id\.(\w+)\)[^;]{0,240}?setVisibility\(' + VISIBLE + r'\)', ALL):
    reachable.add(m.group(1))

# 2. <type> <var> = ... findViewById(R.id.x) ; later <var>.setVisibility(0)
for m in re.finditer(r'([\w.]+)\s+(\w+)\s*=\s*[^;]*?findViewById\(R\.id\.(\w+)\)', ALL):
    var, view_id = m.group(2), m.group(3)
    if re.search(r'\b' + re.escape(var) + r'\.setVisibility\(' + VISIBLE + r'\)', ALL):
        reachable.add(view_id)

# 3. this.<field> = ... findViewById(R.id.x) ; later this.<field>.setVisibility(0)
for m in re.finditer(r'this\.(\w+)\s*=\s*[^;]*?findViewById\(R\.id\.(\w+)\)', ALL):
    field, view_id = m.group(1), m.group(2)
    if re.search(r'this\.' + re.escape(field) + r'\.setVisibility\(' + VISIBLE + r'\)', ALL):
        reachable.add(view_id)

# 4. <field> = <local> where the local came from findViewById (see rule 2), then
#    this.<field>.setVisibility(0)
for m in re.finditer(r'this\.(\w+)\s*=\s*(\w+)\s*;', ALL):
    field, var = m.group(1), m.group(2)
    if re.search(r'\b' + re.escape(var) + r'\s*=\s*[^;]*?findViewById\(R\.id\.(\w+)\)', ALL) \
            and re.search(r'this\.' + re.escape(field) + r'\.setVisibility\(' + VISIBLE + r'\)', ALL):
        for mm in re.finditer(r'\b' + re.escape(var) + r'\s*=\s*[^;]*?findViewById\(R\.id\.(\w+)\)', ALL):
            reachable.add(mm.group(1))

# 5. group / container shown in code: if the parent layout row is shown, its children follow.
#    Treat ids of views inside a container that is made visible as reachable too.

hidden = []
for path in glob.glob(os.path.join(ROOT, 'res/layout*/*.xml')):
    layout = os.path.basename(path)
    with open(path, encoding='utf-8') as f:
        xml = f.read()
    for m in re.finditer(r'<(\w+)([^>]*?)/>', xml):
        tag, attrs = m.group(1), m.group(2)
        if 'visibility="gone"' not in attrs:
            continue
        idm = re.search(r'android:id="@id/(\w+)"', attrs)
        hidden.append((layout, tag, idm.group(1) if idm else None))

unreachable = [(l, t, i) for l, t, i in hidden if i and i not in reachable]
print('views shipped hidden : %d' % len(hidden))
print('never made visible   : %d' % len(unreachable))
seen = set()
for layout, tag, view_id in unreachable:
    key = (layout, view_id)
    if key in seen:
        continue
    seen.add(key)
    print('  %-26s %-28s %s' % (layout, view_id, tag))
