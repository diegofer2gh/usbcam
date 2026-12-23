#!/usr/bin/env python3
"""Repairs the mechanical defects of the jadx decompilation so the sources compile.

Run from the repository root:  python3 /tmp/opencode/fix_decompiled.py
"""
import os
import re
import sys

ROOT = sys.argv[1] if len(sys.argv) > 1 else 'app/src/main/java'


def read(path):
    with open(path, encoding='utf-8') as f:
        return f.read()


def write(path, text):
    with open(path, 'w', encoding='utf-8') as f:
        f.write(text)


def replace_method(path, signature, new_body):
    """Replaces a whole method (signature .. closing brace at 4-space indent)."""
    s = read(path)
    start = s.index(signature)
    end = s.index('\n    }\n', start) + len('\n    }\n')
    write(path, s[:start] + new_body + s[end:])


def replace_block(path, start_marker, end_marker, new_text):
    s = read(path)
    start = s.index(start_marker)
    end = s.index(end_marker, start)
    write(path, s[:start] + new_text + s[end:])


# ---------------------------------------------------------------------------
# 0. Global normalisations
# ---------------------------------------------------------------------------
# `throws Throwable` on overrides / Runnable.run / AsyncTask.doInBackground is
# not allowed by the Java signatures they implement.
# MultiDex constants were inlined by jadx with their declaring class names; the
# numeric values are what the switch needs.
GLOBAL_SUBS = [
    (' throws Throwable {', ' {'),
    ('MultiDex.VM_WITH_MULTIDEX_VERSION_MAJOR /* 2 */', '2'),
    ('MultiDexExtractor.MAX_EXTRACT_ATTEMPTS /* 3 */', '3'),
    ('MultiDex.MIN_SDK_VERSION /* 4 */', '4'),
]

for dirpath, _, filenames in os.walk(ROOT):
    for name in filenames:
        if not name.endswith('.java'):
            continue
        path = os.path.join(dirpath, name)
        s = read(path)
        new = s
        for old, repl in GLOBAL_SUBS:
            new = new.replace(old, repl)
        if new != s:
            write(path, new)

# ---------------------------------------------------------------------------
# 1. p000a.p004b.p006b.p007c.C0010d - file helpers decompiled as invalid Java
# ---------------------------------------------------------------------------
P = os.path.join(ROOT, 'p000a/p004b/p006b/p007c/C0010d.java')

replace_block(P,
    '    /* JADX INFO: renamed from: d */\n    public static void m115d(String str) {',
    '    /* JADX INFO: renamed from: c */\n    public static boolean m114c(String str) {',
'''    /* JADX INFO: renamed from: d */
    public static void m115d(String str) {
        try {
            Log.d("app", "load: " + str);
            System.loadLibrary(str);
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
            Application application = C0161c.m310a();
            if (application == null) {
                return;
            }
            String packageCodePath = application.getPackageCodePath();
            String[] abis = Build.VERSION.SDK_INT >= 21
                    ? Build.SUPPORTED_ABIS
                    : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            File dir = application.getDir("libs", 0);
            for (String abi : abis) {
                File file = new File(dir, m103a(str));
                if (file.exists()) {
                    file.delete();
                }
                if (!extractLibrary(packageCodePath, m104a(str, abi), file)) {
                    continue;
                }
                String absolutePath = file.getAbsolutePath();
                try {
                    Log.d("app", "load " + abi + ": " + absolutePath);
                    System.load(absolutePath);
                    return;
                } catch (UnsatisfiedLinkError e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /** Copies one entry of the APK to [target]; false when it is missing or empty. */
    private static boolean extractLibrary(String packageCodePath, String entryName, File target) {
        ZipFile zipFile = null;
        InputStream inputStream = null;
        FileOutputStream outputStream = null;
        try {
            zipFile = new ZipFile(packageCodePath);
            ZipEntry entry = zipFile.getEntry(entryName);
            if (entry == null || entry.isDirectory() || entry.getSize() <= 0) {
                return false;
            }
            inputStream = zipFile.getInputStream(entry);
            outputStream = new FileOutputStream(target);
            byte[] buffer = new byte[1024];
            int count;
            while ((count = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, count);
            }
            outputStream.flush();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException unused) {
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused) {
                }
            }
        }
    }

''')

replace_block(P,
    '    /* JADX INFO: renamed from: b */\n    public static byte[] m111b(File file) {',
    '    /* JADX INFO: renamed from: a */\n    public static void m106a(File file, byte[] bArr) {',
'''    /* JADX INFO: renamed from: b */
    public static byte[] m111b(File file) {
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[(int) file.length()];
            int offset = 0;
            while (offset < bArr.length) {
                int count = fileInputStream.read(bArr, offset, bArr.length - offset);
                if (count == -1) {
                    break;
                }
                offset += count;
            }
            return bArr;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

''')

replace_block(P,
    '    /* JADX INFO: renamed from: a */\n    public static void m106a(File file, byte[] bArr) {',
    '    /* JADX INFO: renamed from: a */\n    public static int m97a(Context context, String str) {',
'''    /* JADX INFO: renamed from: a */
    public static void m106a(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

''')

replace_block(P,
    '    /* JADX WARN: Code duplicated, block: B:36:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */',
    '    /* JADX WARN: Code duplicated, block: B:31:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */',
'''    /* JADX INFO: renamed from: a */
    public static String m102a(File file) {
        FileInputStream fileInputStream = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8192];
            int count;
            while ((count = fileInputStream.read(bArr)) != -1) {
                messageDigest.update(bArr, 0, count);
            }
            return m105a(messageDigest.digest());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

''')

replace_block(P,
    '    /* JADX WARN: Code duplicated, block: B:31:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */',
    '    /* JADX INFO: renamed from: a */\n    public static String m101a(Context context, String str, String str2) {',
'''    /* JADX INFO: renamed from: d */
    public static byte[] m116d(Context context, String str) {
        InputStream inputStream = null;
        try {
            inputStream = context.getResources().getAssets().open(str);
            byte[] bArr = new byte[inputStream.available()];
            int offset = 0;
            while (offset < bArr.length) {
                int count = inputStream.read(bArr, offset, bArr.length - offset);
                if (count == -1) {
                    break;
                }
                offset += count;
            }
            return bArr;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

''')
s = read(P).replace('public static String m101a(Context context, String str, String str2) {',
                    'public static String m101a(Context context, String str, String str2) {')
write(P, s)

# m113c already exists in the jadx output (valid Java); drop the broken duplicate if present
s = read(P)
if s.count('public static boolean m113c(Context context, String str)') > 1:
    first = s.index('public static boolean m113c(Context context, String str)')
    second = s.index('public static boolean m113c(Context context, String str)', first + 1)
    end = s.index('\n    }\n', second) + len('\n    }\n')
    # remove the duplicated (second) definition plus its JADX comment header
    header = s.rindex('    /* JADX', first, second)
    write(P, s[:header] + s[end:])

# Helpers jadx dropped or mangled in C0010d (library loading / asset helpers).
HELPERS = """    /* JADX INFO: renamed from: c */
    public static boolean m113c(Context context, String str) {
        ZipFile zipFile = null;
        try {
            zipFile = new ZipFile(context.getPackageCodePath());
            String[] abis = Build.VERSION.SDK_INT >= 21
                    ? Build.SUPPORTED_ABIS
                    : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            for (String abi : abis) {
                ZipEntry entry = zipFile.getEntry(m104a(str, abi));
                if (entry != null && !entry.isDirectory() && entry.getSize() > 0) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m103a(String str) {
        return "lib" + str + ".so";
    }

    /* JADX INFO: renamed from: a */
    public static File m98a() {
        return m99a(m112c(), "apk");
    }

    /* JADX INFO: renamed from: a */
    public static String m104a(String str, String str2) {
        return "lib/" + str2 + "/" + m103a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m109b(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            return packageInfo == null ? "" : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

"""

MARKER_M97A = '    /* JADX INFO: renamed from: a */\n    public static int m97a(Context context, String str) {'
_s = read(P)
if 'public static String m103a(String str)' not in _s:
    write(P, _s.replace(MARKER_M97A, HELPERS + MARKER_M97A, 1))

# ---------------------------------------------------------------------------
# 2. Missing interface members in the AIDL stubs (jadx dropped the defaults)
# ---------------------------------------------------------------------------
DEFAULTS = {
    'void': '{}',
    'int': '{ return 0; }',
    'boolean': '{ return false; }',
}
DEFAULT_VALUE = '{ return null; }'

for fname, classes in {
    'IAdasService.java': ['Default', 'C0165a'],
    'IAdasServiceCallback.java': ['Default', 'C0166a'],
    'IDvrService.java': ['Default', 'C0167a'],
    'IDvrServiceCallback.java': ['Default', 'C0168a'],
}.items():
    path = os.path.join(ROOT, 'com/ankai/binddvr', fname)
    s = read(path)
    iface = re.findall(r'^    ([\w\.\[\]]+(?: [A-Za-z_]\w*)?) ([a-zA-Z_]\w*)\(([^)]*)\);\s*$', s, re.M)
    for cls in classes:
        start = s.index('public static class ' + cls + ' implements')
        brace = s.index('{', start)
        depth = 0
        for j in range(brace, len(s)):
            if s[j] == '{':
                depth += 1
            elif s[j] == '}':
                depth -= 1
                if depth == 0:
                    break
        body = s[brace:j + 1]
        have = set(re.findall(r'\b(\w+)\s*\(', body))
        additions = []
        for typ, name, args in iface:
            if name in have:
                continue
            impl = DEFAULTS.get(typ.strip(), DEFAULT_VALUE)
            additions.append('            public %s %s(%s) %s' % (typ, name, args, impl))
        if additions:
            s = s[:brace] + body[:-1] + '\n'.join(additions) + '\n        }' + s[j + 1:]
    write(path, s)

# ---------------------------------------------------------------------------
# 3. androidx.multidex.MultiDexExtractor - broken multi-catch decompilation
# ---------------------------------------------------------------------------
replace_block(os.path.join(ROOT, 'androidx/multidex/MultiDexExtractor.java'),
    '    public MultiDexExtractor(File file, File file2) {',
    '    private void clearDexDir() {',
'''    public MultiDexExtractor(File file, File file2) {
        StringBuilder sbM0a = C0000a.m0a("MultiDexExtractor(");
        sbM0a.append(file.getPath());
        sbM0a.append(", ");
        sbM0a.append(file2.getPath());
        sbM0a.append(")");
        Log.i("MultiDex", sbM0a.toString());
        this.sourceApk = file;
        this.dexDir = file2;
        this.sourceCrc = getZipCrc(file);
        File file3 = new File(file2, LOCK_FILENAME);
        this.lockRaf = new RandomAccessFile(file3, "rw");
        try {
            this.lockChannel = this.lockRaf.getChannel();
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.cacheLock = this.lockChannel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException | Error | RuntimeException e) {
                closeQuietly(this.lockChannel);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e4) {
            closeQuietly(this.lockRaf);
            throw e4;
        }
    }

''')
print('fix_decompiled.py: done')
