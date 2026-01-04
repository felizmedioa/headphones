package K;

import J.g;
import J.h;
import P.o;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class l extends j {

    /* renamed from: r  reason: collision with root package name */
    public final Class f1215r;

    /* renamed from: s  reason: collision with root package name */
    public final Constructor f1216s;

    /* renamed from: t  reason: collision with root package name */
    public final Method f1217t;

    /* renamed from: u  reason: collision with root package name */
    public final Method f1218u;

    /* renamed from: v  reason: collision with root package name */
    public final Method f1219v;

    /* renamed from: w  reason: collision with root package name */
    public final Method f1220w;

    /* renamed from: x  reason: collision with root package name */
    public final Method f1221x;

    public l() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor;
        Class<?> cls;
        Method method5;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method4 = X(cls);
            Class cls2 = Integer.TYPE;
            method3 = cls.getMethod("addFontFromBuffer", new Class[]{ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2});
            method2 = cls.getMethod("freeze", new Class[0]);
            method5 = cls.getMethod("abortCreation", new Class[0]);
            method = Y(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e2.getClass().getName()), e2);
            cls = null;
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f1215r = cls;
        this.f1216s = constructor;
        this.f1217t = method4;
        this.f1218u = method3;
        this.f1219v = method2;
        this.f1220w = method5;
        this.f1221x = method;
    }

    public static Method X(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", new Class[]{AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class});
    }

    public final void S(Object obj) {
        try {
            this.f1220w.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean T(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f1217t.invoke(obj, new Object[]{context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface U(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f1215r, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f1221x.invoke((Object) null, new Object[]{newInstance, -1, -1});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean V(Object obj) {
        try {
            return ((Boolean) this.f1219v.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object W() {
        try {
            return this.f1216s.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method Y(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass(), cls2, cls2});
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public final Typeface h(Context context, g gVar, Resources resources, int i2) {
        Method method = this.f1217t;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            Object W2 = W();
            if (W2 != null) {
                h[] hVarArr = gVar.f1144a;
                int length = hVarArr.length;
                int i3 = 0;
                while (i3 < length) {
                    h hVar = hVarArr[i3];
                    String str = hVar.f1145a;
                    FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(hVar.f1148d);
                    Context context2 = context;
                    if (!T(context2, W2, str, hVar.f1149e, hVar.f1146b, hVar.f1147c ? 1 : 0, fromFontVariationSettings)) {
                        S(W2);
                        return null;
                    }
                    i3++;
                    context = context2;
                }
                if (V(W2)) {
                    return U(W2);
                }
            }
            return null;
        }
        return super.h(context, gVar, resources, i2);
    }

    public final Typeface i(Context context, o[] oVarArr, int i2) {
        ParcelFileDescriptor openFileDescriptor;
        Typeface U2;
        boolean z2;
        if (oVarArr.length >= 1) {
            Method method = this.f1217t;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            if (method != null) {
                HashMap hashMap = new HashMap();
                for (o oVar : oVarArr) {
                    if (oVar.f1377e == 0) {
                        Uri uri = oVar.f1373a;
                        if (!hashMap.containsKey(uri)) {
                            hashMap.put(uri, o.d(context, uri));
                        }
                    }
                }
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                Object W2 = W();
                if (W2 != null) {
                    boolean z3 = false;
                    for (o oVar2 : oVarArr) {
                        ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(oVar2.f1373a);
                        if (byteBuffer != null) {
                            try {
                                z2 = ((Boolean) this.f1218u.invoke(W2, new Object[]{byteBuffer, Integer.valueOf(oVar2.f1374b), null, Integer.valueOf(oVar2.f1375c), Integer.valueOf(oVar2.f1376d ? 1 : 0)})).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                                z2 = false;
                            }
                            if (!z2) {
                                S(W2);
                                return null;
                            }
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        S(W2);
                        return null;
                    } else if (V(W2) && (U2 = U(W2)) != null) {
                        return Typeface.create(U2, i2);
                    }
                }
            } else {
                o n2 = n(i2, oVarArr);
                try {
                    openFileDescriptor = context.getContentResolver().openFileDescriptor(n2.f1373a, "r", (CancellationSignal) null);
                    if (openFileDescriptor != null) {
                        Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(n2.f1375c).setItalic(n2.f1376d).build();
                        openFileDescriptor.close();
                        return build;
                    } else if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        }
        return null;
        throw th;
    }

    public final Typeface k(Context context, Resources resources, int i2, String str, int i3) {
        Method method = this.f1217t;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.k(context, resources, i2, str, i3);
        }
        Object W2 = W();
        if (W2 != null) {
            if (!T(context, W2, str, 0, -1, -1, (FontVariationAxis[]) null)) {
                S(W2);
                return null;
            } else if (V(W2)) {
                return U(W2);
            }
        }
        return null;
    }
}
