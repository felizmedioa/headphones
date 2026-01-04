package Z1;

import I1.a;
import Y1.A;
import Y1.C0208z;

public final class b extends a implements A {
    private volatile Object _preHandler = this;

    public b() {
        super(C0208z.f2023a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        if (java.lang.reflect.Modifier.isStatic(r5.getModifiers()) != false) goto L_0x0033;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleException(I1.k r5, java.lang.Throwable r6) {
        /*
            r4 = this;
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r0 > r5) goto L_0x004f
            r0 = 28
            if (r5 >= r0) goto L_0x004f
            java.lang.Object r5 = r4._preHandler
            r0 = 0
            r1 = 0
            if (r5 == r4) goto L_0x0013
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5
            goto L_0x0035
        L_0x0013:
            java.lang.Class<java.lang.Thread> r5 = java.lang.Thread.class
            java.lang.String r2 = "getUncaughtExceptionPreHandler"
            java.lang.Class[] r3 = new java.lang.Class[r0]     // Catch:{ all -> 0x0032 }
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r2, r3)     // Catch:{ all -> 0x0032 }
            int r2 = r5.getModifiers()     // Catch:{ all -> 0x0032 }
            boolean r2 = java.lang.reflect.Modifier.isPublic(r2)     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0032
            int r2 = r5.getModifiers()     // Catch:{ all -> 0x0032 }
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0032
            goto L_0x0033
        L_0x0032:
            r5 = r1
        L_0x0033:
            r4._preHandler = r5
        L_0x0035:
            if (r5 == 0) goto L_0x003e
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object r5 = r5.invoke(r1, r0)
            goto L_0x003f
        L_0x003e:
            r5 = r1
        L_0x003f:
            boolean r0 = r5 instanceof java.lang.Thread.UncaughtExceptionHandler
            if (r0 == 0) goto L_0x0046
            r1 = r5
            java.lang.Thread$UncaughtExceptionHandler r1 = (java.lang.Thread.UncaughtExceptionHandler) r1
        L_0x0046:
            if (r1 == 0) goto L_0x004f
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            r1.uncaughtException(r5, r6)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.b.handleException(I1.k, java.lang.Throwable):void");
    }
}
