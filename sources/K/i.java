package K;

import Y1.H;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;
import s.C0703f;

public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final H f1204a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0703f f1205b = new C0703f(16);

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            f1204a = new n();
        } else if (i2 >= 28) {
            f1204a = new m();
        } else if (i2 >= 26) {
            f1204a = new l();
        } else {
            if (i2 >= 24) {
                Method method = k.f1213o;
                if (method == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                }
                if (method != null) {
                    f1204a = new H();
                }
            }
            f1204a = new H();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002a, code lost:
        if (r2.equals(r5) == false) goto L_0x002e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface a(android.content.Context r10, J.f r11, android.content.res.Resources r12, int r13, java.lang.String r14, int r15, int r16, J.o r17, android.os.Handler r18, boolean r19) {
        /*
            r4 = r16
            r0 = r17
            r1 = r18
            boolean r2 = r11 instanceof J.i
            r6 = -3
            if (r2 == 0) goto L_0x00e7
            J.i r11 = (J.i) r11
            java.lang.String r2 = r11.f1154d
            r7 = 0
            r3 = 0
            if (r2 == 0) goto L_0x002d
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto L_0x001a
            goto L_0x002d
        L_0x001a:
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r3)
            android.graphics.Typeface r5 = android.graphics.Typeface.DEFAULT
            android.graphics.Typeface r5 = android.graphics.Typeface.create(r5, r3)
            if (r2 == 0) goto L_0x002d
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r2 = r7
        L_0x002e:
            if (r2 == 0) goto L_0x0036
            if (r0 == 0) goto L_0x0035
            r0.callbackSuccessAsync(r2, r1)
        L_0x0035:
            return r2
        L_0x0036:
            r2 = 1
            if (r19 == 0) goto L_0x003f
            int r5 = r11.f1153c
            if (r5 != 0) goto L_0x0042
        L_0x003d:
            r3 = 1
            goto L_0x0042
        L_0x003f:
            if (r0 != 0) goto L_0x0042
            goto L_0x003d
        L_0x0042:
            r2 = -1
            if (r19 == 0) goto L_0x0049
            int r5 = r11.f1152b
            r8 = r5
            goto L_0x004a
        L_0x0049:
            r8 = -1
        L_0x004a:
            if (r1 != 0) goto L_0x0055
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            r1.<init>(r5)
        L_0x0055:
            K.h r5 = new K.h
            r5.<init>(r0)
            B0.g r9 = new B0.g
            r0 = 6
            r9.<init>((int) r0, (java.lang.Object) r5, (java.lang.Object) r1)
            P.h r11 = r11.f1151a
            if (r3 == 0) goto L_0x00e1
            s.f r0 = P.m.f1367a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r11.f1357f
            r0.append(r3)
            java.lang.String r3 = "-"
            r0.append(r3)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            s.f r3 = P.m.f1367a
            java.lang.Object r3 = r3.a(r0)
            android.graphics.Typeface r3 = (android.graphics.Typeface) r3
            if (r3 == 0) goto L_0x0091
            P.a r10 = new P.a
            r10.<init>(r5, r3)
            r1.post(r10)
            r7 = r3
            goto L_0x00fa
        L_0x0091:
            if (r8 != r2) goto L_0x009d
            P.l r10 = P.m.a(r0, r10, r11, r4)
            r9.o(r10)
            android.graphics.Typeface r7 = r10.f1365a
            goto L_0x00fa
        L_0x009d:
            r1 = r0
            P.i r0 = new P.i
            r5 = 0
            r2 = r10
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.concurrent.ThreadPoolExecutor r10 = P.m.f1368b     // Catch:{ InterruptedException -> 0x00d0 }
            java.util.concurrent.Future r10 = r10.submit(r0)     // Catch:{ InterruptedException -> 0x00d0 }
            long r0 = (long) r8
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ ExecutionException -> 0x00be, InterruptedException -> 0x00bb, TimeoutException -> 0x00c1 }
            java.lang.Object r10 = r10.get(r0, r11)     // Catch:{ ExecutionException -> 0x00be, InterruptedException -> 0x00bb, TimeoutException -> 0x00c1 }
            P.l r10 = (P.l) r10     // Catch:{ InterruptedException -> 0x00d0 }
            r9.o(r10)     // Catch:{ InterruptedException -> 0x00d0 }
            android.graphics.Typeface r7 = r10.f1365a     // Catch:{ InterruptedException -> 0x00d0 }
            goto L_0x00fa
        L_0x00bb:
            r0 = move-exception
            r10 = r0
            goto L_0x00c9
        L_0x00be:
            r0 = move-exception
            r10 = r0
            goto L_0x00ca
        L_0x00c1:
            java.lang.InterruptedException r10 = new java.lang.InterruptedException     // Catch:{ InterruptedException -> 0x00d0 }
            java.lang.String r11 = "timeout"
            r10.<init>(r11)     // Catch:{ InterruptedException -> 0x00d0 }
            throw r10     // Catch:{ InterruptedException -> 0x00d0 }
        L_0x00c9:
            throw r10     // Catch:{ InterruptedException -> 0x00d0 }
        L_0x00ca:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException     // Catch:{ InterruptedException -> 0x00d0 }
            r11.<init>(r10)     // Catch:{ InterruptedException -> 0x00d0 }
            throw r11     // Catch:{ InterruptedException -> 0x00d0 }
        L_0x00d0:
            P.b r10 = new P.b
            java.lang.Object r11 = r9.f262b
            P.p r11 = (P.p) r11
            r10.<init>(r11, r6)
            java.lang.Object r11 = r9.f263c
            android.os.Handler r11 = (android.os.Handler) r11
            r11.post(r10)
            goto L_0x00fa
        L_0x00e1:
            r3 = r11
            android.graphics.Typeface r7 = P.m.b(r10, r3, r4, r7, r9)
            goto L_0x00fa
        L_0x00e7:
            Y1.H r3 = f1204a
            J.g r11 = (J.g) r11
            android.graphics.Typeface r7 = r3.h(r10, r11, r12, r4)
            if (r0 == 0) goto L_0x00fa
            if (r7 == 0) goto L_0x00f7
            r0.callbackSuccessAsync(r7, r1)
            goto L_0x00fa
        L_0x00f7:
            r0.callbackFailAsync(r6, r1)
        L_0x00fa:
            if (r7 == 0) goto L_0x0105
            s.f r10 = f1205b
            java.lang.String r11 = b(r12, r13, r14, r15, r16)
            r10.b(r11, r7)
        L_0x0105:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: K.i.a(android.content.Context, J.f, android.content.res.Resources, int, java.lang.String, int, int, J.o, android.os.Handler, boolean):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i2, String str, int i3, int i4) {
        return resources.getResourcePackageName(i2) + '-' + str + '-' + i3 + '-' + i2 + '-' + i4;
    }

    public static void clearCache() {
        f1205b.evictAll();
    }
}
