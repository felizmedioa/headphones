package g;

import android.content.Context;

/* renamed from: g.n  reason: case insensitive filesystem */
public final /* synthetic */ class C0440n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5429a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f5430b;

    public /* synthetic */ C0440n(Context context, int i2) {
        this.f5429a = i2;
        this.f5430b = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0060, code lost:
        if (r2 != null) goto L_0x0065;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            int r0 = r8.f5429a
            switch(r0) {
                case 0: goto L_0x002d;
                case 1: goto L_0x0027;
                case 2: goto L_0x000b;
                default: goto L_0x0005;
            }
        L_0x0005:
            android.content.Context r0 = r8.f5430b
            k0.h.writeProfile(r0)
            return
        L_0x000b:
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r7 = new java.util.concurrent.LinkedBlockingQueue
            r7.<init>()
            r3 = 1
            r4 = 0
            r2 = 0
            r1.<init>(r2, r3, r4, r6, r7)
            g.n r0 = new g.n
            android.content.Context r2 = r8.f5430b
            r3 = 3
            r0.<init>(r2, r3)
            r1.execute(r0)
            return
        L_0x0027:
            android.content.Context r0 = r8.f5430b
            g.C0444s.h(r0)
            return
        L_0x002d:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 33
            if (r0 < r2) goto L_0x0087
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.Context r4 = r8.f5430b
            java.lang.String r5 = "androidx.appcompat.app.AppLocalesMetadataHolderService"
            r3.<init>(r4, r5)
            android.content.pm.PackageManager r5 = r4.getPackageManager()
            int r5 = r5.getComponentEnabledSetting(r3)
            if (r5 == r1) goto L_0x0087
            if (r0 < r2) goto L_0x005e
            java.lang.Object r0 = g.C0444s.c()
            if (r0 == 0) goto L_0x0063
            android.os.LocaleList r0 = g.C0442p.a(r0)
            O.h r2 = new O.h
            O.l r5 = new O.l
            r5.<init>(r0)
            r2.<init>(r5)
            goto L_0x0065
        L_0x005e:
            O.h r2 = g.C0444s.f5437c
            if (r2 == 0) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            O.h r2 = O.h.f1318b
        L_0x0065:
            O.j r0 = r2.f1319a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0080
            java.lang.String r0 = H.C0097p.a(r4)
            java.lang.String r2 = "locale"
            java.lang.Object r2 = r4.getSystemService(r2)
            if (r2 == 0) goto L_0x0080
            android.os.LocaleList r0 = g.C0441o.a(r0)
            g.C0442p.b(r2, r0)
        L_0x0080:
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            r0.setComponentEnabledSetting(r3, r1, r1)
        L_0x0087:
            g.C0444s.f5440f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.C0440n.run():void");
    }
}
