package K;

import J.g;
import J.h;
import Y1.H;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class j extends H {

    /* renamed from: m  reason: collision with root package name */
    public static Class f1206m = null;

    /* renamed from: n  reason: collision with root package name */
    public static Constructor f1207n = null;

    /* renamed from: o  reason: collision with root package name */
    public static Method f1208o = null;

    /* renamed from: p  reason: collision with root package name */
    public static Method f1209p = null;

    /* renamed from: q  reason: collision with root package name */
    public static boolean f1210q = false;

    public static boolean Q(Object obj, String str, int i2, boolean z2) {
        R();
        try {
            try {
                return ((Boolean) f1208o.invoke(obj, new Object[]{str, Integer.valueOf(i2), Boolean.valueOf(z2)})).booleanValue();
            } catch (InvocationTargetException e2) {
                e = e2;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e3) {
            e = e3;
            throw new RuntimeException(e);
        }
    }

    public static void R() {
        Method method;
        Constructor<?> constructor;
        Class<?> cls;
        Method method2;
        if (!f1210q) {
            f1210q = true;
            try {
                cls = Class.forName("android.graphics.FontFamily");
                constructor = cls.getConstructor(new Class[0]);
                try {
                    method = cls.getMethod("addFontWeightStyle", new Class[]{String.class, Integer.TYPE, Boolean.TYPE});
                    method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass()});
                } catch (NoSuchMethodException e2) {
                    e = e2;
                    Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
                    cls = null;
                    method2 = null;
                    constructor = null;
                    method = null;
                    f1207n = constructor;
                    f1206m = cls;
                    f1208o = method;
                    f1209p = method2;
                }
            } catch (ClassNotFoundException | NoSuchMethodException e3) {
                e = e3;
                Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
                cls = null;
                method2 = null;
                constructor = null;
                method = null;
                f1207n = constructor;
                f1206m = cls;
                f1208o = method;
                f1209p = method2;
            }
            f1207n = constructor;
            f1206m = cls;
            f1208o = method;
            f1209p = method2;
        }
    }

    public Typeface h(Context context, g gVar, Resources resources, int i2) {
        R();
        try {
            Object newInstance = f1207n.newInstance(new Object[0]);
            h[] hVarArr = gVar.f1144a;
            int length = hVarArr.length;
            int i3 = 0;
            while (i3 < length) {
                h hVar = hVarArr[i3];
                File c3 = o.c(context);
                if (c3 == null) {
                    return null;
                }
                try {
                    if (!o.a(c3, resources, hVar.f1150f)) {
                        c3.delete();
                        return null;
                    } else if (!Q(newInstance, c3.getPath(), hVar.f1146b, hVar.f1147c)) {
                        return null;
                    } else {
                        c3.delete();
                        i3++;
                    }
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    c3.delete();
                }
            }
            R();
            try {
                Object newInstance2 = Array.newInstance(f1206m, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f1209p.invoke((Object) null, new Object[]{newInstance2});
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004b A[SYNTHETIC, Splitter:B:17:0x004b] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Typeface i(android.content.Context r4, P.o[] r5, int r6) {
        /*
            r3 = this;
            int r0 = r5.length
            r1 = 1
            r2 = 0
            if (r0 >= r1) goto L_0x0007
            goto L_0x0083
        L_0x0007:
            P.o r5 = r3.n(r6, r5)
            android.content.ContentResolver r6 = r4.getContentResolver()
            android.net.Uri r5 = r5.f1373a     // Catch:{ IOException -> 0x0083 }
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r5 = r6.openFileDescriptor(r5, r0, r2)     // Catch:{ IOException -> 0x0083 }
            if (r5 != 0) goto L_0x001f
            if (r5 == 0) goto L_0x0083
            r5.close()     // Catch:{ IOException -> 0x0083 }
            return r2
        L_0x001f:
            java.lang.String r6 = "/proc/self/fd/"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ ErrnoException -> 0x0047 }
            r0.<init>(r6)     // Catch:{ ErrnoException -> 0x0047 }
            int r6 = r5.getFd()     // Catch:{ ErrnoException -> 0x0047 }
            r0.append(r6)     // Catch:{ ErrnoException -> 0x0047 }
            java.lang.String r6 = r0.toString()     // Catch:{ ErrnoException -> 0x0047 }
            java.lang.String r6 = android.system.Os.readlink(r6)     // Catch:{ ErrnoException -> 0x0047 }
            android.system.StructStat r0 = android.system.Os.stat(r6)     // Catch:{ ErrnoException -> 0x0047 }
            int r0 = r0.st_mode     // Catch:{ ErrnoException -> 0x0047 }
            boolean r0 = android.system.OsConstants.S_ISREG(r0)     // Catch:{ ErrnoException -> 0x0047 }
            if (r0 == 0) goto L_0x0048
            java.io.File r0 = new java.io.File     // Catch:{ ErrnoException -> 0x0047 }
            r0.<init>(r6)     // Catch:{ ErrnoException -> 0x0047 }
            goto L_0x0049
        L_0x0047:
        L_0x0048:
            r0 = r2
        L_0x0049:
            if (r0 == 0) goto L_0x005c
            boolean r6 = r0.canRead()     // Catch:{ all -> 0x005a }
            if (r6 != 0) goto L_0x0052
            goto L_0x005c
        L_0x0052:
            android.graphics.Typeface r4 = android.graphics.Typeface.createFromFile(r0)     // Catch:{ all -> 0x005a }
            r5.close()     // Catch:{ IOException -> 0x0083 }
            return r4
        L_0x005a:
            r4 = move-exception
            goto L_0x007a
        L_0x005c:
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ all -> 0x005a }
            java.io.FileDescriptor r0 = r5.getFileDescriptor()     // Catch:{ all -> 0x005a }
            r6.<init>(r0)     // Catch:{ all -> 0x005a }
            android.graphics.Typeface r4 = r3.j(r4, r6)     // Catch:{ all -> 0x0070 }
            r6.close()     // Catch:{ all -> 0x005a }
            r5.close()     // Catch:{ IOException -> 0x0083 }
            return r4
        L_0x0070:
            r4 = move-exception
            r6.close()     // Catch:{ all -> 0x0075 }
            goto L_0x0079
        L_0x0075:
            r6 = move-exception
            r4.addSuppressed(r6)     // Catch:{ all -> 0x005a }
        L_0x0079:
            throw r4     // Catch:{ all -> 0x005a }
        L_0x007a:
            r5.close()     // Catch:{ all -> 0x007e }
            goto L_0x0082
        L_0x007e:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch:{ IOException -> 0x0083 }
        L_0x0082:
            throw r4     // Catch:{ IOException -> 0x0083 }
        L_0x0083:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: K.j.i(android.content.Context, P.o[], int):android.graphics.Typeface");
    }
}
