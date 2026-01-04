package k0;

import B0.s;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import t.C0725g;
import t.C0726h;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final C0726h f5616a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f5617b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static s f5618c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return k.a(packageManager, context).lastUpdateTime;
        }
        return packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static s b() {
        s sVar = new s(17);
        f5618c = sVar;
        C0726h hVar = f5616a;
        hVar.getClass();
        if (C0725g.f6917f.i(hVar, (Object) null, sVar)) {
            C0725g.b(hVar);
        }
        return f5618c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:109:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        b();
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00ad */
    /* JADX WARNING: Missing exception handler attribute for start block: B:96:0x00f9 */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(android.content.Context r19, boolean r20) {
        /*
            if (r20 != 0) goto L_0x0008
            B0.s r0 = f5618c
            if (r0 == 0) goto L_0x0008
            goto L_0x0107
        L_0x0008:
            java.lang.Object r1 = f5617b
            monitor-enter(r1)
            if (r20 != 0) goto L_0x0016
            B0.s r0 = f5618c     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0016
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            return
        L_0x0013:
            r0 = move-exception
            goto L_0x0108
        L_0x0016:
            r2 = 0
            r4 = 1
            r5 = 0
            android.content.res.AssetManager r0 = r19.getAssets()     // Catch:{ IOException -> 0x0040 }
            java.lang.String r6 = "dexopt/baseline.prof"
            android.content.res.AssetFileDescriptor r6 = r0.openFd(r6)     // Catch:{ IOException -> 0x0040 }
            long r7 = r6.getLength()     // Catch:{ all -> 0x0033 }
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x002e
            r0 = 1
            goto L_0x002f
        L_0x002e:
            r0 = 0
        L_0x002f:
            r6.close()     // Catch:{ IOException -> 0x0040 }
            goto L_0x0041
        L_0x0033:
            r0 = move-exception
            r7 = r0
            if (r6 == 0) goto L_0x003f
            r6.close()     // Catch:{ all -> 0x003b }
            goto L_0x003f
        L_0x003b:
            r0 = move-exception
            r7.addSuppressed(r0)     // Catch:{ IOException -> 0x0040 }
        L_0x003f:
            throw r7     // Catch:{ IOException -> 0x0040 }
        L_0x0040:
            r0 = 0
        L_0x0041:
            int r6 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0013 }
            r7 = 28
            if (r6 < r7) goto L_0x0103
            r7 = 30
            if (r6 != r7) goto L_0x004d
            goto L_0x0103
        L_0x004d:
            java.io.File r6 = new java.io.File     // Catch:{ all -> 0x0013 }
            java.io.File r7 = new java.io.File     // Catch:{ all -> 0x0013 }
            java.lang.String r8 = "/data/misc/profiles/ref/"
            java.lang.String r9 = r19.getPackageName()     // Catch:{ all -> 0x0013 }
            r7.<init>(r8, r9)     // Catch:{ all -> 0x0013 }
            java.lang.String r8 = "primary.prof"
            r6.<init>(r7, r8)     // Catch:{ all -> 0x0013 }
            long r7 = r6.length()     // Catch:{ all -> 0x0013 }
            boolean r6 = r6.exists()     // Catch:{ all -> 0x0013 }
            if (r6 == 0) goto L_0x006f
            int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 <= 0) goto L_0x006f
            r6 = 1
            goto L_0x0070
        L_0x006f:
            r6 = 0
        L_0x0070:
            java.io.File r9 = new java.io.File     // Catch:{ all -> 0x0013 }
            java.io.File r10 = new java.io.File     // Catch:{ all -> 0x0013 }
            java.lang.String r11 = "/data/misc/profiles/cur/0/"
            java.lang.String r12 = r19.getPackageName()     // Catch:{ all -> 0x0013 }
            r10.<init>(r11, r12)     // Catch:{ all -> 0x0013 }
            java.lang.String r11 = "primary.prof"
            r9.<init>(r10, r11)     // Catch:{ all -> 0x0013 }
            long r17 = r9.length()     // Catch:{ all -> 0x0013 }
            boolean r9 = r9.exists()     // Catch:{ all -> 0x0013 }
            if (r9 == 0) goto L_0x0092
            int r9 = (r17 > r2 ? 1 : (r17 == r2 ? 0 : -1))
            if (r9 <= 0) goto L_0x0092
            r2 = 1
            goto L_0x0093
        L_0x0092:
            r2 = 0
        L_0x0093:
            long r15 = a(r19)     // Catch:{ NameNotFoundException -> 0x00fe }
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x0013 }
            java.io.File r9 = r19.getFilesDir()     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = "profileInstalled"
            r3.<init>(r9, r10)     // Catch:{ all -> 0x0013 }
            boolean r9 = r3.exists()     // Catch:{ all -> 0x0013 }
            if (r9 == 0) goto L_0x00b2
            k0.l r9 = k0.l.a(r3)     // Catch:{ IOException -> 0x00ad }
            goto L_0x00b3
        L_0x00ad:
            b()     // Catch:{ all -> 0x0013 }
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            goto L_0x0107
        L_0x00b2:
            r9 = 0
        L_0x00b3:
            r10 = 2
            if (r9 == 0) goto L_0x00c3
            long r11 = r9.f5614c     // Catch:{ all -> 0x0013 }
            int r13 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r13 != 0) goto L_0x00c3
            int r11 = r9.f5613b     // Catch:{ all -> 0x0013 }
            if (r11 != r10) goto L_0x00c1
            goto L_0x00c3
        L_0x00c1:
            r5 = r11
            goto L_0x00cf
        L_0x00c3:
            if (r0 != 0) goto L_0x00c8
            r5 = 327680(0x50000, float:4.59177E-40)
            goto L_0x00cf
        L_0x00c8:
            if (r6 == 0) goto L_0x00cc
            r5 = 1
            goto L_0x00cf
        L_0x00cc:
            if (r2 == 0) goto L_0x00cf
            r5 = 2
        L_0x00cf:
            if (r20 == 0) goto L_0x00d6
            if (r2 == 0) goto L_0x00d6
            if (r5 == r4) goto L_0x00d6
            r5 = 2
        L_0x00d6:
            if (r9 == 0) goto L_0x00e7
            int r0 = r9.f5613b     // Catch:{ all -> 0x0013 }
            if (r0 != r10) goto L_0x00e7
            if (r5 != r4) goto L_0x00e7
            long r10 = r9.f5615d     // Catch:{ all -> 0x0013 }
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 >= 0) goto L_0x00e7
            r5 = 3
            r14 = 3
            goto L_0x00e8
        L_0x00e7:
            r14 = r5
        L_0x00e8:
            k0.l r12 = new k0.l     // Catch:{ all -> 0x0013 }
            r13 = 1
            r12.<init>(r13, r14, r15, r17)     // Catch:{ all -> 0x0013 }
            if (r9 == 0) goto L_0x00f6
            boolean r0 = r9.equals(r12)     // Catch:{ all -> 0x0013 }
            if (r0 != 0) goto L_0x00f9
        L_0x00f6:
            r12.b(r3)     // Catch:{ IOException -> 0x00f9 }
        L_0x00f9:
            b()     // Catch:{ all -> 0x0013 }
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            goto L_0x0107
        L_0x00fe:
            b()     // Catch:{ all -> 0x0013 }
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            goto L_0x0107
        L_0x0103:
            b()     // Catch:{ all -> 0x0013 }
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
        L_0x0107:
            return
        L_0x0108:
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.m.c(android.content.Context, boolean):void");
    }
}
