package P;

import C0.b;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import s.C0703f;
import s.C0709l;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final C0703f f1367a = new C0703f(16);

    /* renamed from: b  reason: collision with root package name */
    public static final ThreadPoolExecutor f1368b;

    /* renamed from: c  reason: collision with root package name */
    public static final Object f1369c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final C0709l f1370d = new C0709l();

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, (long) 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new b(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f1368b = threadPoolExecutor;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static P.l a(java.lang.String r6, android.content.Context r7, P.h r8, int r9) {
        /*
            s.f r0 = f1367a
            java.lang.Object r1 = r0.a(r6)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L_0x0010
            P.l r6 = new P.l
            r6.<init>((android.graphics.Typeface) r1)
            return r6
        L_0x0010:
            P.n r8 = P.g.a(r7, r8)     // Catch:{ NameNotFoundException -> 0x005a }
            r1 = 1
            r2 = -3
            P.o[] r3 = r8.f1372b
            int r8 = r8.f1371a
            if (r8 == 0) goto L_0x0022
            if (r8 == r1) goto L_0x0020
        L_0x001e:
            r1 = -3
            goto L_0x003b
        L_0x0020:
            r1 = -2
            goto L_0x003b
        L_0x0022:
            if (r3 == 0) goto L_0x003b
            int r8 = r3.length
            if (r8 != 0) goto L_0x0028
            goto L_0x003b
        L_0x0028:
            int r8 = r3.length
            r1 = 0
            r4 = 0
        L_0x002b:
            if (r4 >= r8) goto L_0x003b
            r5 = r3[r4]
            int r5 = r5.f1377e
            if (r5 == 0) goto L_0x0038
            if (r5 >= 0) goto L_0x0036
            goto L_0x001e
        L_0x0036:
            r1 = r5
            goto L_0x003b
        L_0x0038:
            int r4 = r4 + 1
            goto L_0x002b
        L_0x003b:
            if (r1 == 0) goto L_0x0043
            P.l r6 = new P.l
            r6.<init>((int) r1)
            return r6
        L_0x0043:
            Y1.H r8 = K.i.f1204a
            android.graphics.Typeface r7 = r8.i(r7, r3, r9)
            if (r7 == 0) goto L_0x0054
            r0.b(r6, r7)
            P.l r6 = new P.l
            r6.<init>((android.graphics.Typeface) r7)
            return r6
        L_0x0054:
            P.l r6 = new P.l
            r6.<init>((int) r2)
            return r6
        L_0x005a:
            P.l r6 = new P.l
            r7 = -1
            r6.<init>((int) r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: P.m.a(java.lang.String, android.content.Context, P.h, int):P.l");
    }

    /* JADX WARNING: type inference failed for: r11v6, types: [P.t, java.lang.Object, java.lang.Runnable] */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        r1 = new P.i(r2, r8, r9, r10, 1);
        r8 = f1368b;
        r9 = new P.k(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006c, code lost:
        if (android.os.Looper.myLooper() != null) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006e, code lost:
        r10 = new android.os.Handler(android.os.Looper.getMainLooper());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0078, code lost:
        r10 = new android.os.Handler();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007d, code lost:
        r11 = new java.lang.Object();
        r11.f1381a = r1;
        r11.f1382b = r9;
        r11.f1383c = r10;
        r8.execute(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008b, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface b(android.content.Context r8, P.h r9, int r10, P.r r11, B0.g r12) {
        /*
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = r9.f1357f
            r11.append(r0)
            java.lang.String r0 = "-"
            r11.append(r0)
            r11.append(r10)
            java.lang.String r2 = r11.toString()
            s.f r11 = f1367a
            java.lang.Object r11 = r11.a(r2)
            android.graphics.Typeface r11 = (android.graphics.Typeface) r11
            if (r11 == 0) goto L_0x0031
            java.lang.Object r8 = r12.f263c
            android.os.Handler r8 = (android.os.Handler) r8
            java.lang.Object r9 = r12.f262b
            P.p r9 = (P.p) r9
            P.a r10 = new P.a
            r10.<init>(r9, r11)
            r8.post(r10)
            return r11
        L_0x0031:
            P.j r11 = new P.j
            r11.<init>(r12)
            java.lang.Object r12 = f1369c
            monitor-enter(r12)
            s.l r0 = f1370d     // Catch:{ all -> 0x0049 }
            r7 = 0
            java.lang.Object r1 = r0.getOrDefault(r2, r7)     // Catch:{ all -> 0x0049 }
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch:{ all -> 0x0049 }
            if (r1 == 0) goto L_0x004c
            r1.add(r11)     // Catch:{ all -> 0x0049 }
            monitor-exit(r12)     // Catch:{ all -> 0x0049 }
            return r7
        L_0x0049:
            r0 = move-exception
            r8 = r0
            goto L_0x008c
        L_0x004c:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0049 }
            r1.<init>()     // Catch:{ all -> 0x0049 }
            r1.add(r11)     // Catch:{ all -> 0x0049 }
            r0.put(r2, r1)     // Catch:{ all -> 0x0049 }
            monitor-exit(r12)     // Catch:{ all -> 0x0049 }
            P.i r1 = new P.i
            r6 = 1
            r3 = r8
            r4 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ThreadPoolExecutor r8 = f1368b
            P.k r9 = new P.k
            r9.<init>(r2)
            android.os.Looper r10 = android.os.Looper.myLooper()
            if (r10 != 0) goto L_0x0078
            android.os.Handler r10 = new android.os.Handler
            android.os.Looper r11 = android.os.Looper.getMainLooper()
            r10.<init>(r11)
            goto L_0x007d
        L_0x0078:
            android.os.Handler r10 = new android.os.Handler
            r10.<init>()
        L_0x007d:
            P.t r11 = new P.t
            r11.<init>()
            r11.f1381a = r1
            r11.f1382b = r9
            r11.f1383c = r10
            r8.execute(r11)
            return r7
        L_0x008c:
            monitor-exit(r12)     // Catch:{ all -> 0x0049 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: P.m.b(android.content.Context, P.h, int, P.r, B0.g):android.graphics.Typeface");
    }
}
