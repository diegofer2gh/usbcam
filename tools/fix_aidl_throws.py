#!/usr/bin/env python3
"""Fourth pass: restores the checked `RemoteException` contract of the AIDL stubs
and wraps the call sites jadx left without a try/catch."""
import os
import re
import sys

ROOT = sys.argv[1] if len(sys.argv) > 1 else 'app/src/main/java'
BIND = os.path.join(ROOT, 'com/ankai/binddvr')
THROWS = ' throws android.os.RemoteException'


def read(p):
    with open(p, encoding='utf-8') as f:
        return f.read()


def write(p, s):
    with open(p, 'w', encoding='utf-8') as f:
        f.write(s)


for name in ['IAdasService', 'IAdasServiceCallback', 'IDvrService',
             'IDvrServiceCallback', 'IShareSrcCallback', 'IShareYUVCallback']:
    path = os.path.join(BIND, name + '.java')
    s = read(path).replace(THROWS, '')
    methods = set(re.findall(
        r'^    (?!public)[\w\.\[\]<>]+ ([a-zA-Z_]\w*)\([^)]*\);\s*$', s, re.M))
    # interface declarations
    s = re.sub(r'^(    (?!public)[\w\.\[\]<>]+ [a-zA-Z_]\w*\([^)]*\));\s*$',
               lambda m: m.group(1) + THROWS + ';', s, flags=re.M)
    # implementations (Default, the proxy inside Stub, and Stub itself)
    def repl(m):
        indent, ret, method, args = m.groups()
        if method not in methods:
            return m.group(0)
        return '%spublic %s %s(%s)%s {' % (indent, ret, method, args, THROWS)
    s = re.sub(r'^( +)public ([\w\.\[\]<>]+) ([a-zA-Z_]\w*)\(([^)]*)\) \{', repl, s, flags=re.M)
    # onTransact has to be able to rethrow what the proxied call raises
    s = s.replace('public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {',
                  'public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2)' + THROWS + ' {')
    write(path, s)

# --- DvrService: the few callbacks jadx left without try/catch -----------------
path = os.path.join(ROOT, 'com/ankai/dvr/service/DvrService.java')
s = read(path)

s = s.replace('''                if (this.f640e) {
                    iShareSrcCallback.onShareSrcClosed();
                }''', '''                if (this.f640e) {
                    try {
                        iShareSrcCallback.onShareSrcClosed();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }''')
s = s.replace('''                if (this.f648m) {
                    iShareYUVCallback.onShareYUVClosed();
                }''', '''                if (this.f648m) {
                    try {
                        iShareYUVCallback.onShareYUVClosed();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }''')
s = s.replace('''                iShareSrcCallback.onShareSrcOpened(parcelFileDescriptorM554C, this.f641f, this.f642g, this.f643h, this.f644i, this.f645j);''',
'''                try {
                    iShareSrcCallback.onShareSrcOpened(parcelFileDescriptorM554C, this.f641f, this.f642g, this.f643h, this.f644i, this.f645j);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }''')
s = s.replace('''                iShareYUVCallback.onShareYUVOpened(parcelFileDescriptorM555D, this.f649n, this.f650o, this.f651p, this.f652q, this.f653r);''',
'''                try {
                    iShareYUVCallback.onShareYUVOpened(parcelFileDescriptorM555D, this.f649n, this.f650o, this.f651p, this.f652q, this.f653r);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }''')
s = s.replace('''                iDvrServiceCallback.mo93c(i);''',
'''                try {
                    iDvrServiceCallback.mo93c(i);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }''')

# dead duplicated catch blocks around the broadcast loops
s = s.replace('''                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        } catch (RemoteException e2) {
                            i6 = i8;
                            i7 = iBeginBroadcast;
                        }''', '''                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        } catch (RuntimeException e2) {
                            i6 = i8;
                            i7 = iBeginBroadcast;
                        }''')
write(path, s)
print('fix_aidl_throws.py: done')
