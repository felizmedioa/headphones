package K;

import P.o;
import Y1.H;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import s.C0709l;

public final class k extends H {

    /* renamed from: m  reason: collision with root package name */
    public static final Class f1211m;

    /* renamed from: n  reason: collision with root package name */
    public static final Constructor f1212n;

    /* renamed from: o  reason: collision with root package name */
    public static final Method f1213o;

    /* renamed from: p  reason: collision with root package name */
    public static final Method f1214p;

    static {
        Method method;
        Constructor<?> constructor;
        Class<?> cls;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            try {
                Class cls2 = Integer.TYPE;
                method = cls.getMethod("addFontWeightStyle", new Class[]{ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE});
                method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass()});
            } catch (NoSuchMethodException e2) {
                e = e2;
                Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
                cls = null;
                method2 = null;
                constructor = null;
                method = null;
                f1212n = constructor;
                f1211m = cls;
                f1213o = method;
                f1214p = method2;
            }
        } catch (ClassNotFoundException | NoSuchMethodException e3) {
            e = e3;
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method2 = null;
            constructor = null;
            method = null;
            f1212n = constructor;
            f1211m = cls;
            f1213o = method;
            f1214p = method2;
        }
        f1212n = constructor;
        f1211m = cls;
        f1213o = method;
        f1214p = method2;
    }

    public static boolean Q(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z2) {
        try {
            return ((Boolean) f1213o.invoke(obj, new Object[]{byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z2)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface R(Object obj) {
        try {
            Object newInstance = Array.newInstance(f1211m, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f1214p.invoke((Object) null, new Object[]{newInstance});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0069 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Typeface h(android.content.Context r17, J.g r18, android.content.res.Resources r19, int r20) {
        /*
            r16 = this;
            r1 = 0
            r0 = 0
            java.lang.reflect.Constructor r2 = f1212n     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x000b }
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x000b }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x000b }
            goto L_0x000d
        L_0x000b:
            r2 = r1
        L_0x000d:
            if (r2 != 0) goto L_0x0010
            goto L_0x0069
        L_0x0010:
            r3 = r18
            J.h[] r3 = r3.f1144a
            int r4 = r3.length
            r5 = 0
        L_0x0016:
            if (r5 >= r4) goto L_0x0072
            r6 = r3[r5]
            int r0 = r6.f1150f
            java.io.File r7 = K.o.c(r17)
            if (r7 != 0) goto L_0x0026
            r8 = r19
        L_0x0024:
            r0 = r1
            goto L_0x005a
        L_0x0026:
            r8 = r19
            boolean r0 = K.o.a(r7, r8, r0)     // Catch:{ all -> 0x006d }
            if (r0 != 0) goto L_0x0032
            r7.delete()
            goto L_0x0024
        L_0x0032:
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0056 }
            r9.<init>(r7)     // Catch:{ IOException -> 0x0056 }
            java.nio.channels.FileChannel r10 = r9.getChannel()     // Catch:{ all -> 0x004b }
            long r14 = r10.size()     // Catch:{ all -> 0x004b }
            java.nio.channels.FileChannel$MapMode r11 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch:{ all -> 0x004b }
            r12 = 0
            java.nio.MappedByteBuffer r0 = r10.map(r11, r12, r14)     // Catch:{ all -> 0x004b }
            r9.close()     // Catch:{ IOException -> 0x0056 }
            goto L_0x0057
        L_0x004b:
            r0 = move-exception
            r10 = r0
            r9.close()     // Catch:{ all -> 0x0051 }
            goto L_0x0055
        L_0x0051:
            r0 = move-exception
            r10.addSuppressed(r0)     // Catch:{ IOException -> 0x0056 }
        L_0x0055:
            throw r10     // Catch:{ IOException -> 0x0056 }
        L_0x0056:
            r0 = r1
        L_0x0057:
            r7.delete()
        L_0x005a:
            if (r0 != 0) goto L_0x005d
            goto L_0x0069
        L_0x005d:
            int r7 = r6.f1146b
            boolean r9 = r6.f1147c
            int r6 = r6.f1149e
            boolean r0 = Q(r2, r0, r6, r7, r9)
            if (r0 != 0) goto L_0x006a
        L_0x0069:
            return r1
        L_0x006a:
            int r5 = r5 + 1
            goto L_0x0016
        L_0x006d:
            r0 = move-exception
            r7.delete()
            throw r0
        L_0x0072:
            android.graphics.Typeface r0 = R(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K.k.h(android.content.Context, J.g, android.content.res.Resources, int):android.graphics.Typeface");
    }

    public final Typeface i(Context context, o[] oVarArr, int i2) {
        Object obj;
        int i3 = 0;
        try {
            obj = f1212n.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            C0709l lVar = new C0709l();
            int length = oVarArr.length;
            while (true) {
                if (i3 >= length) {
                    Typeface R2 = R(obj);
                    if (R2 != null) {
                        return Typeface.create(R2, i2);
                    }
                } else {
                    o oVar = oVarArr[i3];
                    Uri uri = oVar.f1373a;
                    ByteBuffer byteBuffer = (ByteBuffer) lVar.getOrDefault(uri, (Object) null);
                    if (byteBuffer == null) {
                        byteBuffer = o.d(context, uri);
                        lVar.put(uri, byteBuffer);
                    }
                    if (byteBuffer == null) {
                        break;
                    }
                    if (!Q(obj, byteBuffer, oVar.f1374b, oVar.f1375c, oVar.f1376d)) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return null;
    }
}
