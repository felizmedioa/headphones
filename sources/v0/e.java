package v0;

import B0.q;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class e implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final File f7182a;

    /* renamed from: b  reason: collision with root package name */
    public final File f7183b;

    /* renamed from: c  reason: collision with root package name */
    public final File f7184c;

    /* renamed from: d  reason: collision with root package name */
    public final File f7185d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7186e;

    /* renamed from: f  reason: collision with root package name */
    public long f7187f;

    /* renamed from: g  reason: collision with root package name */
    public final int f7188g;
    public long h = 0;

    /* renamed from: i  reason: collision with root package name */
    public BufferedWriter f7189i;

    /* renamed from: j  reason: collision with root package name */
    public final LinkedHashMap f7190j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: k  reason: collision with root package name */
    public int f7191k;

    /* renamed from: l  reason: collision with root package name */
    public long f7192l = 0;

    /* renamed from: m  reason: collision with root package name */
    public final ThreadPoolExecutor f7193m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new Object());

    /* renamed from: n  reason: collision with root package name */
    public final C0744a f7194n = new C0744a(this);

    /* JADX WARNING: type inference failed for: r15v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public e(File file, long j2) {
        File file2 = file;
        this.f7182a = file2;
        this.f7186e = 1;
        this.f7183b = new File(file2, "journal");
        this.f7184c = new File(file2, "journal.tmp");
        this.f7185d = new File(file2, "journal.bkp");
        this.f7188g = 1;
        this.f7187f = j2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00f1, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(v0.e r9, v0.c r10, boolean r11) {
        /*
            monitor-enter(r9)
            v0.d r0 = r10.f7171a     // Catch:{ all -> 0x0028 }
            v0.c r1 = r0.f7180f     // Catch:{ all -> 0x0028 }
            if (r1 != r10) goto L_0x00f2
            r1 = 0
            if (r11 == 0) goto L_0x0048
            boolean r2 = r0.f7179e     // Catch:{ all -> 0x0028 }
            if (r2 != 0) goto L_0x0048
            r2 = 0
        L_0x000f:
            int r3 = r9.f7188g     // Catch:{ all -> 0x0028 }
            if (r2 >= r3) goto L_0x0048
            boolean[] r3 = r10.f7172b     // Catch:{ all -> 0x0028 }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x0028 }
            if (r3 == 0) goto L_0x002e
            java.io.File[] r3 = r0.f7178d     // Catch:{ all -> 0x0028 }
            r3 = r3[r2]     // Catch:{ all -> 0x0028 }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0028 }
            if (r3 != 0) goto L_0x002b
            r10.abort()     // Catch:{ all -> 0x0028 }
            monitor-exit(r9)
            return
        L_0x0028:
            r10 = move-exception
            goto L_0x00f8
        L_0x002b:
            int r2 = r2 + 1
            goto L_0x000f
        L_0x002e:
            r10.abort()     // Catch:{ all -> 0x0028 }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0028 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0028 }
            r11.<init>()     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch:{ all -> 0x0028 }
            r11.append(r2)     // Catch:{ all -> 0x0028 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0028 }
            r10.<init>(r11)     // Catch:{ all -> 0x0028 }
            throw r10     // Catch:{ all -> 0x0028 }
        L_0x0048:
            int r10 = r9.f7188g     // Catch:{ all -> 0x0028 }
            if (r1 >= r10) goto L_0x0078
            java.io.File[] r10 = r0.f7178d     // Catch:{ all -> 0x0028 }
            r10 = r10[r1]     // Catch:{ all -> 0x0028 }
            if (r11 == 0) goto L_0x0072
            boolean r2 = r10.exists()     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x0075
            java.io.File[] r2 = r0.f7177c     // Catch:{ all -> 0x0028 }
            r2 = r2[r1]     // Catch:{ all -> 0x0028 }
            r10.renameTo(r2)     // Catch:{ all -> 0x0028 }
            long[] r10 = r0.f7176b     // Catch:{ all -> 0x0028 }
            r3 = r10[r1]     // Catch:{ all -> 0x0028 }
            long r5 = r2.length()     // Catch:{ all -> 0x0028 }
            long[] r10 = r0.f7176b     // Catch:{ all -> 0x0028 }
            r10[r1] = r5     // Catch:{ all -> 0x0028 }
            long r7 = r9.h     // Catch:{ all -> 0x0028 }
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.h = r7     // Catch:{ all -> 0x0028 }
            goto L_0x0075
        L_0x0072:
            c(r10)     // Catch:{ all -> 0x0028 }
        L_0x0075:
            int r1 = r1 + 1
            goto L_0x0048
        L_0x0078:
            int r10 = r9.f7191k     // Catch:{ all -> 0x0028 }
            r1 = 1
            int r10 = r10 + r1
            r9.f7191k = r10     // Catch:{ all -> 0x0028 }
            r10 = 0
            r0.f7180f = r10     // Catch:{ all -> 0x0028 }
            boolean r10 = r0.f7179e     // Catch:{ all -> 0x0028 }
            r10 = r10 | r11
            r2 = 10
            r3 = 32
            if (r10 == 0) goto L_0x00b7
            r0.f7179e = r1     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "CLEAN"
            r10.append(r1)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            r10.append(r3)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = r0.f7175a     // Catch:{ all -> 0x0028 }
            r10.append(r1)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = r0.a()     // Catch:{ all -> 0x0028 }
            r10.append(r0)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            r10.append(r2)     // Catch:{ all -> 0x0028 }
            if (r11 == 0) goto L_0x00d6
            long r10 = r9.f7192l     // Catch:{ all -> 0x0028 }
            r0 = 1
            long r10 = r10 + r0
            r9.f7192l = r10     // Catch:{ all -> 0x0028 }
            goto L_0x00d6
        L_0x00b7:
            java.util.LinkedHashMap r10 = r9.f7190j     // Catch:{ all -> 0x0028 }
            java.lang.String r11 = r0.f7175a     // Catch:{ all -> 0x0028 }
            r10.remove(r11)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            java.lang.String r11 = "REMOVE"
            r10.append(r11)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            r10.append(r3)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            java.lang.String r11 = r0.f7175a     // Catch:{ all -> 0x0028 }
            r10.append(r11)     // Catch:{ all -> 0x0028 }
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            r10.append(r2)     // Catch:{ all -> 0x0028 }
        L_0x00d6:
            java.io.BufferedWriter r10 = r9.f7189i     // Catch:{ all -> 0x0028 }
            e(r10)     // Catch:{ all -> 0x0028 }
            long r10 = r9.h     // Catch:{ all -> 0x0028 }
            long r0 = r9.f7187f     // Catch:{ all -> 0x0028 }
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x00e9
            boolean r10 = r9.g()     // Catch:{ all -> 0x0028 }
            if (r10 == 0) goto L_0x00f0
        L_0x00e9:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.f7193m     // Catch:{ all -> 0x0028 }
            v0.a r11 = r9.f7194n     // Catch:{ all -> 0x0028 }
            r10.submit(r11)     // Catch:{ all -> 0x0028 }
        L_0x00f0:
            monitor-exit(r9)
            return
        L_0x00f2:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0028 }
            r10.<init>()     // Catch:{ all -> 0x0028 }
            throw r10     // Catch:{ all -> 0x0028 }
        L_0x00f8:
            monitor-exit(r9)     // Catch:{ all -> 0x0028 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.a(v0.e, v0.c, boolean):void");
    }

    public static void b(BufferedWriter bufferedWriter) {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void c(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void e(BufferedWriter bufferedWriter) {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static e h(File file, long j2) {
        if (j2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    n(file2, file3, false);
                }
            }
            e eVar = new e(file, j2);
            if (eVar.f7183b.exists()) {
                try {
                    eVar.j();
                    eVar.i();
                    return eVar;
                } catch (IOException e2) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    eVar.delete();
                }
            }
            file.mkdirs();
            e eVar2 = new e(file, j2);
            eVar2.l();
            return eVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void n(File file, File file2, boolean z2) {
        if (z2) {
            c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized void close() {
        try {
            if (this.f7189i != null) {
                Iterator it = new ArrayList(this.f7190j.values()).iterator();
                while (it.hasNext()) {
                    c cVar = ((d) it.next()).f7180f;
                    if (cVar != null) {
                        cVar.abort();
                    }
                }
                o();
                b(this.f7189i);
                this.f7189i = null;
            }
        } finally {
            while (true) {
            }
        }
    }

    public final c d(String str) {
        synchronized (this) {
            try {
                if (this.f7189i != null) {
                    d dVar = (d) this.f7190j.get(str);
                    if (dVar == null) {
                        dVar = new d(this, str);
                        this.f7190j.put(str, dVar);
                    } else if (dVar.f7180f != null) {
                        return null;
                    }
                    c cVar = new c(this, dVar);
                    dVar.f7180f = cVar;
                    this.f7189i.append("DIRTY");
                    this.f7189i.append(' ');
                    this.f7189i.append(str);
                    this.f7189i.append(10);
                    e(this.f7189i);
                    return cVar;
                }
                throw new IllegalStateException("cache is closed");
            } finally {
            }
        }
    }

    public void delete() {
        close();
        h.a(this.f7182a);
    }

    public final synchronized q f(String str) {
        if (this.f7189i != null) {
            d dVar = (d) this.f7190j.get(str);
            if (dVar == null) {
                return null;
            }
            if (!dVar.f7179e) {
                return null;
            }
            for (File exists : dVar.f7177c) {
                if (!exists.exists()) {
                    return null;
                }
            }
            this.f7191k++;
            this.f7189i.append("READ");
            this.f7189i.append(' ');
            this.f7189i.append(str);
            this.f7189i.append(10);
            if (g()) {
                this.f7193m.submit(this.f7194n);
            }
            return new q(14, dVar.f7177c);
        }
        throw new IllegalStateException("cache is closed");
    }

    public synchronized void flush() {
        if (this.f7189i != null) {
            o();
            e(this.f7189i);
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final boolean g() {
        int i2 = this.f7191k;
        if (i2 < 2000 || i2 < this.f7190j.size()) {
            return false;
        }
        return true;
    }

    public final void i() {
        c(this.f7184c);
        Iterator it = this.f7190j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            c cVar = dVar.f7180f;
            int i2 = this.f7188g;
            int i3 = 0;
            if (cVar == null) {
                while (i3 < i2) {
                    this.h += dVar.f7176b[i3];
                    i3++;
                }
            } else {
                dVar.f7180f = null;
                while (i3 < i2) {
                    c(dVar.f7177c[i3]);
                    c(dVar.f7178d[i3]);
                    i3++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:17|18|(1:20)(1:21)|(3:22|23|36)) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r10.f7191k = r0 - r10.f7190j.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006f, code lost:
        if (r2.f7200e == -1) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0071, code lost:
        l();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0075, code lost:
        r10.f7189i = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(r4, true), v0.h.f7201a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008e, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0063 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:17:0x0063=Splitter:B:17:0x0063, B:27:0x008f=Splitter:B:27:0x008f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r10 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            v0.g r2 = new v0.g
            java.io.FileInputStream r3 = new java.io.FileInputStream
            java.io.File r4 = r10.f7183b
            r3.<init>(r4)
            java.nio.charset.Charset r5 = v0.h.f7201a
            r2.<init>(r3, r5)
            java.lang.String r3 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r7 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = "libcore.io.DiskLruCache"
            boolean r9 = r9.equals(r3)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x008f
            java.lang.String r9 = "1"
            boolean r9 = r9.equals(r5)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x008f
            int r9 = r10.f7186e     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch:{ all -> 0x0061 }
            boolean r6 = r9.equals(r6)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x008f
            int r6 = r10.f7188g     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch:{ all -> 0x0061 }
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x008f
            java.lang.String r6 = ""
            boolean r6 = r6.equals(r8)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x008f
            r0 = 0
        L_0x0057:
            java.lang.String r1 = r2.a()     // Catch:{ EOFException -> 0x0063 }
            r10.k(r1)     // Catch:{ EOFException -> 0x0063 }
            int r0 = r0 + 1
            goto L_0x0057
        L_0x0061:
            r0 = move-exception
            goto L_0x00b8
        L_0x0063:
            java.util.LinkedHashMap r1 = r10.f7190j     // Catch:{ all -> 0x0061 }
            int r1 = r1.size()     // Catch:{ all -> 0x0061 }
            int r0 = r0 - r1
            r10.f7191k = r0     // Catch:{ all -> 0x0061 }
            int r0 = r2.f7200e     // Catch:{ all -> 0x0061 }
            r1 = -1
            if (r0 != r1) goto L_0x0075
            r10.l()     // Catch:{ all -> 0x0061 }
            goto L_0x0089
        L_0x0075:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x0061 }
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x0061 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x0061 }
            r5 = 1
            r3.<init>(r4, r5)     // Catch:{ all -> 0x0061 }
            java.nio.charset.Charset r4 = v0.h.f7201a     // Catch:{ all -> 0x0061 }
            r1.<init>(r3, r4)     // Catch:{ all -> 0x0061 }
            r0.<init>(r1)     // Catch:{ all -> 0x0061 }
            r10.f7189i = r0     // Catch:{ all -> 0x0061 }
        L_0x0089:
            r2.close()     // Catch:{ RuntimeException -> 0x008d, Exception -> 0x008c }
        L_0x008c:
            return
        L_0x008d:
            r0 = move-exception
            throw r0
        L_0x008f:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x0061 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0061 }
            r6.<init>(r1)     // Catch:{ all -> 0x0061 }
            r6.append(r3)     // Catch:{ all -> 0x0061 }
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            r6.append(r5)     // Catch:{ all -> 0x0061 }
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            r6.append(r7)     // Catch:{ all -> 0x0061 }
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            r6.append(r8)     // Catch:{ all -> 0x0061 }
            java.lang.String r0 = "]"
            r6.append(r0)     // Catch:{ all -> 0x0061 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x0061 }
            r4.<init>(r0)     // Catch:{ all -> 0x0061 }
            throw r4     // Catch:{ all -> 0x0061 }
        L_0x00b8:
            r2.close()     // Catch:{ RuntimeException -> 0x00bc, Exception -> 0x00bb }
        L_0x00bb:
            throw r0
        L_0x00bc:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.j():void");
    }

    public final void k(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i2 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i2);
            LinkedHashMap linkedHashMap = this.f7190j;
            if (indexOf2 == -1) {
                str2 = str.substring(i2);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    linkedHashMap.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i2, indexOf2);
            }
            d dVar = (d) linkedHashMap.get(str2);
            if (dVar == null) {
                dVar = new d(this, str2);
                linkedHashMap.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f7179e = true;
                dVar.f7180f = null;
                if (split.length == dVar.f7181g.f7188g) {
                    int i3 = 0;
                    while (i3 < split.length) {
                        try {
                            dVar.f7176b[i3] = Long.parseLong(split[i3]);
                            i3++;
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f7180f = new c(this, dVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0086, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        b(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00e6, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void l() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.io.BufferedWriter r0 = r6.f7189i     // Catch:{ all -> 0x00bd }
            if (r0 == 0) goto L_0x0008
            b(r0)     // Catch:{ all -> 0x00bd }
        L_0x0008:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x00bd }
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00bd }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x00bd }
            java.io.File r3 = r6.f7184c     // Catch:{ all -> 0x00bd }
            r2.<init>(r3)     // Catch:{ all -> 0x00bd }
            java.nio.charset.Charset r3 = v0.h.f7201a     // Catch:{ all -> 0x00bd }
            r1.<init>(r2, r3)     // Catch:{ all -> 0x00bd }
            r0.<init>(r1)     // Catch:{ all -> 0x00bd }
            java.lang.String r1 = "libcore.io.DiskLruCache"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "1"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            int r1 = r6.f7186e     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch:{ all -> 0x0086 }
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            int r1 = r6.f7188g     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch:{ all -> 0x0086 }
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = "\n"
            r0.write(r1)     // Catch:{ all -> 0x0086 }
            java.util.LinkedHashMap r1 = r6.f7190j     // Catch:{ all -> 0x0086 }
            java.util.Collection r1 = r1.values()     // Catch:{ all -> 0x0086 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0086 }
        L_0x005a:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0086 }
            if (r2 == 0) goto L_0x00a9
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0086 }
            v0.d r2 = (v0.d) r2     // Catch:{ all -> 0x0086 }
            v0.c r3 = r2.f7180f     // Catch:{ all -> 0x0086 }
            r4 = 10
            if (r3 == 0) goto L_0x0088
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0086 }
            r3.<init>()     // Catch:{ all -> 0x0086 }
            java.lang.String r5 = "DIRTY "
            r3.append(r5)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r2.f7175a     // Catch:{ all -> 0x0086 }
            r3.append(r2)     // Catch:{ all -> 0x0086 }
            r3.append(r4)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0086 }
            r0.write(r2)     // Catch:{ all -> 0x0086 }
            goto L_0x005a
        L_0x0086:
            r1 = move-exception
            goto L_0x00e3
        L_0x0088:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0086 }
            r3.<init>()     // Catch:{ all -> 0x0086 }
            java.lang.String r5 = "CLEAN "
            r3.append(r5)     // Catch:{ all -> 0x0086 }
            java.lang.String r5 = r2.f7175a     // Catch:{ all -> 0x0086 }
            r3.append(r5)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x0086 }
            r3.append(r2)     // Catch:{ all -> 0x0086 }
            r3.append(r4)     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0086 }
            r0.write(r2)     // Catch:{ all -> 0x0086 }
            goto L_0x005a
        L_0x00a9:
            b(r0)     // Catch:{ all -> 0x00bd }
            java.io.File r0 = r6.f7183b     // Catch:{ all -> 0x00bd }
            boolean r0 = r0.exists()     // Catch:{ all -> 0x00bd }
            r1 = 1
            if (r0 == 0) goto L_0x00bf
            java.io.File r0 = r6.f7183b     // Catch:{ all -> 0x00bd }
            java.io.File r2 = r6.f7185d     // Catch:{ all -> 0x00bd }
            n(r0, r2, r1)     // Catch:{ all -> 0x00bd }
            goto L_0x00bf
        L_0x00bd:
            r0 = move-exception
            goto L_0x00e7
        L_0x00bf:
            java.io.File r0 = r6.f7184c     // Catch:{ all -> 0x00bd }
            java.io.File r2 = r6.f7183b     // Catch:{ all -> 0x00bd }
            r3 = 0
            n(r0, r2, r3)     // Catch:{ all -> 0x00bd }
            java.io.File r0 = r6.f7185d     // Catch:{ all -> 0x00bd }
            r0.delete()     // Catch:{ all -> 0x00bd }
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x00bd }
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00bd }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x00bd }
            java.io.File r4 = r6.f7183b     // Catch:{ all -> 0x00bd }
            r3.<init>(r4, r1)     // Catch:{ all -> 0x00bd }
            java.nio.charset.Charset r1 = v0.h.f7201a     // Catch:{ all -> 0x00bd }
            r2.<init>(r3, r1)     // Catch:{ all -> 0x00bd }
            r0.<init>(r2)     // Catch:{ all -> 0x00bd }
            r6.f7189i = r0     // Catch:{ all -> 0x00bd }
            monitor-exit(r6)
            return
        L_0x00e3:
            b(r0)     // Catch:{ all -> 0x00bd }
            throw r1     // Catch:{ all -> 0x00bd }
        L_0x00e7:
            monitor-exit(r6)     // Catch:{ all -> 0x00bd }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.l():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0087, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0089, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void m(java.lang.String r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.io.BufferedWriter r0 = r7.f7189i     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x008a
            java.util.LinkedHashMap r0 = r7.f7190j     // Catch:{ all -> 0x0042 }
            java.lang.Object r0 = r0.get(r8)     // Catch:{ all -> 0x0042 }
            v0.d r0 = (v0.d) r0     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x0088
            v0.c r1 = r0.f7180f     // Catch:{ all -> 0x0042 }
            if (r1 == 0) goto L_0x0015
            goto L_0x0088
        L_0x0015:
            r1 = 0
        L_0x0016:
            int r2 = r7.f7188g     // Catch:{ all -> 0x0042 }
            if (r1 >= r2) goto L_0x0054
            java.io.File[] r2 = r0.f7177c     // Catch:{ all -> 0x0042 }
            r2 = r2[r1]     // Catch:{ all -> 0x0042 }
            boolean r3 = r2.exists()     // Catch:{ all -> 0x0042 }
            if (r3 == 0) goto L_0x0044
            boolean r3 = r2.delete()     // Catch:{ all -> 0x0042 }
            if (r3 == 0) goto L_0x002b
            goto L_0x0044
        L_0x002b:
            java.io.IOException r8 = new java.io.IOException     // Catch:{ all -> 0x0042 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0042 }
            r0.<init>()     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = "failed to delete "
            r0.append(r1)     // Catch:{ all -> 0x0042 }
            r0.append(r2)     // Catch:{ all -> 0x0042 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0042 }
            r8.<init>(r0)     // Catch:{ all -> 0x0042 }
            throw r8     // Catch:{ all -> 0x0042 }
        L_0x0042:
            r8 = move-exception
            goto L_0x0092
        L_0x0044:
            long r2 = r7.h     // Catch:{ all -> 0x0042 }
            long[] r4 = r0.f7176b     // Catch:{ all -> 0x0042 }
            r5 = r4[r1]     // Catch:{ all -> 0x0042 }
            long r2 = r2 - r5
            r7.h = r2     // Catch:{ all -> 0x0042 }
            r2 = 0
            r4[r1] = r2     // Catch:{ all -> 0x0042 }
            int r1 = r1 + 1
            goto L_0x0016
        L_0x0054:
            int r0 = r7.f7191k     // Catch:{ all -> 0x0042 }
            int r0 = r0 + 1
            r7.f7191k = r0     // Catch:{ all -> 0x0042 }
            java.io.BufferedWriter r0 = r7.f7189i     // Catch:{ all -> 0x0042 }
            java.lang.String r1 = "REMOVE"
            r0.append(r1)     // Catch:{ all -> 0x0042 }
            java.io.BufferedWriter r0 = r7.f7189i     // Catch:{ all -> 0x0042 }
            r1 = 32
            r0.append(r1)     // Catch:{ all -> 0x0042 }
            java.io.BufferedWriter r0 = r7.f7189i     // Catch:{ all -> 0x0042 }
            r0.append(r8)     // Catch:{ all -> 0x0042 }
            java.io.BufferedWriter r0 = r7.f7189i     // Catch:{ all -> 0x0042 }
            r1 = 10
            r0.append(r1)     // Catch:{ all -> 0x0042 }
            java.util.LinkedHashMap r0 = r7.f7190j     // Catch:{ all -> 0x0042 }
            r0.remove(r8)     // Catch:{ all -> 0x0042 }
            boolean r8 = r7.g()     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x0086
            java.util.concurrent.ThreadPoolExecutor r8 = r7.f7193m     // Catch:{ all -> 0x0042 }
            v0.a r0 = r7.f7194n     // Catch:{ all -> 0x0042 }
            r8.submit(r0)     // Catch:{ all -> 0x0042 }
        L_0x0086:
            monitor-exit(r7)
            return
        L_0x0088:
            monitor-exit(r7)
            return
        L_0x008a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0042 }
            java.lang.String r0 = "cache is closed"
            r8.<init>(r0)     // Catch:{ all -> 0x0042 }
            throw r8     // Catch:{ all -> 0x0042 }
        L_0x0092:
            monitor-exit(r7)     // Catch:{ all -> 0x0042 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.m(java.lang.String):void");
    }

    public final void o() {
        while (this.h > this.f7187f) {
            m((String) ((Map.Entry) this.f7190j.entrySet().iterator().next()).getKey());
        }
    }

    public synchronized void setMaxSize(long j2) {
        this.f7187f = j2;
        this.f7193m.submit(this.f7194n);
    }
}
