package Y1;

import A0.b;
import B0.s;
import H0.F;
import I1.e;
import I1.i;
import I1.j;
import I1.k;
import K.g;
import P.o;
import Q1.l;
import T0.c;
import U.a;
import a2.h;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.TextView;
import com.bumptech.glide.d;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import e0.C0403b;
import e0.C0404c;
import e0.C0409h;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import n.C0532b1;
import s1.C0716c;
import x0.C0788f;

public abstract class H {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1930a = false;

    /* renamed from: b  reason: collision with root package name */
    public static Method f1931b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1932c = false;

    /* renamed from: d  reason: collision with root package name */
    public static Field f1933d;

    /* renamed from: e  reason: collision with root package name */
    public static Field f1934e;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f1935f;

    /* renamed from: g  reason: collision with root package name */
    public static Class f1936g;
    public static boolean h;

    /* renamed from: i  reason: collision with root package name */
    public static Field f1937i;

    /* renamed from: j  reason: collision with root package name */
    public static boolean f1938j;

    /* renamed from: k  reason: collision with root package name */
    public static Field f1939k;

    /* renamed from: l  reason: collision with root package name */
    public static boolean f1940l;

    public H() {
        new ConcurrentHashMap();
    }

    public static boolean A(String str, String str2) {
        if (!str.startsWith(str2.concat("(")) || !str.endsWith(")")) {
            return false;
        }
        return true;
    }

    public static boolean B(Uri uri) {
        if (uri == null || !"content".equals(uri.getScheme()) || !"media".equals(uri.getAuthority())) {
            return false;
        }
        return true;
    }

    public static Typeface C(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, d.k(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    public static k D(i iVar, j jVar) {
        l.checkNotNullParameter(jVar, "key");
        if (l.a(iVar.getKey(), jVar)) {
            return I1.l.f1126a;
        }
        return iVar;
    }

    public static void E(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
    }

    public static k F(k kVar, i iVar) {
        l.checkNotNullParameter(kVar, "context");
        return d.Q(iVar, kVar);
    }

    public static final Object G(Object obj) {
        if (obj instanceof r) {
            int i2 = F1.j.f937a;
            return F1.k.a(((r) obj).f2012a);
        }
        int i3 = F1.j.f937a;
        return obj;
    }

    public static int H(Context context, int i2, int i3) {
        TypedValue a3 = C0716c.a(context, i2);
        if (a3 == null || a3.type != 16) {
            return i3;
        }
        return a3.data;
    }

    public static TimeInterpolator I(Context context, int i2, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type == 3) {
            String valueOf = String.valueOf(typedValue.string);
            if (!A(valueOf, "cubic-bezier") && !A(valueOf, "path")) {
                return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
            }
            if (A(valueOf, "cubic-bezier")) {
                String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
                if (split.length == 4) {
                    return a.b(u(split, 0), u(split, 1), u(split, 2), u(split, 3));
                }
                throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
            } else if (A(valueOf, "path")) {
                return a.c(g.d(valueOf.substring(5, valueOf.length() - 1)));
            } else {
                throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
            }
        } else {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
    }

    public static int L(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i2});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final String M(e eVar) {
        Object obj;
        if (eVar instanceof h) {
            return eVar.toString();
        }
        try {
            int i2 = F1.j.f937a;
            obj = eVar + '@' + t(eVar);
        } catch (Throwable th) {
            int i3 = F1.j.f937a;
            obj = F1.k.a(th);
        }
        if (F1.j.a(obj) != null) {
            obj = eVar.getClass().getName() + '@' + t(eVar);
        }
        return (String) obj;
    }

    public static final Object N(Object obj, P1.l lVar) {
        Throwable a3 = F1.j.a(obj);
        if (a3 != null) {
            return new r(a3, false, 2, (Q1.g) null);
        }
        if (lVar != null) {
            return new C0201s(obj, lVar);
        }
        return obj;
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            sb.append(String.format("%02x", new Object[]{Byte.valueOf(bArr[i2])}));
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0084 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int b(android.content.Context r9, java.lang.String r10) {
        /*
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            java.lang.String r2 = r9.getPackageName()
            int r0 = r9.checkPermission(r10, r0, r1)
            r3 = -1
            if (r0 != r3) goto L_0x0014
            goto L_0x0037
        L_0x0014:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 23
            if (r0 < r4) goto L_0x001f
            java.lang.String r10 = H.q.d(r10)
            goto L_0x0020
        L_0x001f:
            r10 = 0
        L_0x0020:
            r5 = 0
            if (r10 != 0) goto L_0x0024
            goto L_0x0083
        L_0x0024:
            if (r2 != 0) goto L_0x0038
            android.content.pm.PackageManager r2 = r9.getPackageManager()
            java.lang.String[] r2 = r2.getPackagesForUid(r1)
            if (r2 == 0) goto L_0x0037
            int r6 = r2.length
            if (r6 > 0) goto L_0x0034
            goto L_0x0037
        L_0x0034:
            r2 = r2[r5]
            goto L_0x0038
        L_0x0037:
            return r3
        L_0x0038:
            int r3 = android.os.Process.myUid()
            java.lang.String r6 = r9.getPackageName()
            r7 = 1
            java.lang.Class<android.app.AppOpsManager> r8 = android.app.AppOpsManager.class
            if (r3 != r1) goto L_0x0074
            boolean r3 = java.util.Objects.equals(r6, r2)
            if (r3 == 0) goto L_0x0074
            r3 = 29
            if (r0 < r3) goto L_0x0067
            android.app.AppOpsManager r0 = H.r.c(r9)
            int r3 = android.os.Binder.getCallingUid()
            int r2 = H.r.a(r0, r10, r3, r2)
            if (r2 == 0) goto L_0x005e
            goto L_0x0081
        L_0x005e:
            java.lang.String r9 = H.r.b(r9)
            int r2 = H.r.a(r0, r10, r1, r9)
            goto L_0x0081
        L_0x0067:
            if (r0 < r4) goto L_0x0080
            java.lang.Object r9 = H.q.a(r9, r8)
            android.app.AppOpsManager r9 = (android.app.AppOpsManager) r9
            int r7 = H.q.c(r9, r10, r2)
            goto L_0x0080
        L_0x0074:
            if (r0 < r4) goto L_0x0080
            java.lang.Object r9 = H.q.a(r9, r8)
            android.app.AppOpsManager r9 = (android.app.AppOpsManager) r9
            int r7 = H.q.c(r9, r10, r2)
        L_0x0080:
            r2 = r7
        L_0x0081:
            if (r2 != 0) goto L_0x0084
        L_0x0083:
            return r5
        L_0x0084:
            r9 = -2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.H.b(android.content.Context, java.lang.String):int");
    }

    public static void c(FileDescriptor fileDescriptor) {
        try {
            C0409h.a(fileDescriptor);
        } catch (Exception unused) {
            Log.e("ExifInterfaceUtils", "Error closing fd.");
        }
    }

    public static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static long[] e(Serializable serializable) {
        if (serializable instanceof int[]) {
            int[] iArr = (int[]) serializable;
            long[] jArr = new long[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                jArr[i2] = (long) iArr[i2];
            }
            return jArr;
        } else if (serializable instanceof long[]) {
            return (long[]) serializable;
        } else {
            return null;
        }
    }

    public static void f(C0403b bVar, C0404c.a aVar, int i2) {
        byte[] bArr = new byte[8192];
        while (i2 > 0) {
            int min = Math.min(i2, 8192);
            int read = bVar.read(bArr, 0, min);
            if (read == min) {
                i2 -= read;
                aVar.write(bArr, 0, read);
            } else {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
        }
    }

    public static void g(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.ref.WeakReference} */
    /* JADX WARNING: type inference failed for: r1v5, types: [S.w0, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean l(android.view.View r3, android.view.KeyEvent r4) {
        /*
            java.lang.reflect.Method r0 = S.C0167x0.f1675a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L_0x000a
            goto L_0x009d
        L_0x000a:
            java.util.ArrayList r0 = S.C0165w0.f1671d
            r0 = 2131231197(0x7f0801dd, float:1.8078468E38)
            java.lang.Object r1 = r3.getTag(r0)
            S.w0 r1 = (S.C0165w0) r1
            r2 = 0
            if (r1 != 0) goto L_0x0026
            S.w0 r1 = new S.w0
            r1.<init>()
            r1.f1672a = r2
            r1.f1673b = r2
            r1.f1674c = r2
            r3.setTag(r0, r1)
        L_0x0026:
            java.lang.ref.WeakReference r3 = r1.f1674c
            if (r3 == 0) goto L_0x0031
            java.lang.Object r3 = r3.get()
            if (r3 != r4) goto L_0x0031
            goto L_0x009d
        L_0x0031:
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r4)
            r1.f1674c = r3
            android.util.SparseArray r3 = r1.f1673b
            if (r3 != 0) goto L_0x0043
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            r1.f1673b = r3
        L_0x0043:
            android.util.SparseArray r3 = r1.f1673b
            int r0 = r4.getAction()
            r1 = 1
            if (r0 != r1) goto L_0x005f
            int r0 = r4.getKeyCode()
            int r0 = r3.indexOfKey(r0)
            if (r0 < 0) goto L_0x005f
            java.lang.Object r2 = r3.valueAt(r0)
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            r3.removeAt(r0)
        L_0x005f:
            if (r2 != 0) goto L_0x006c
            int r4 = r4.getKeyCode()
            java.lang.Object r3 = r3.get(r4)
            r2 = r3
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
        L_0x006c:
            if (r2 == 0) goto L_0x009d
            java.lang.Object r3 = r2.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L_0x009c
            boolean r4 = r3.isAttachedToWindow()
            if (r4 == 0) goto L_0x009c
            r4 = 2131231198(0x7f0801de, float:1.807847E38)
            java.lang.Object r3 = r3.getTag(r4)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto L_0x009c
            int r4 = r3.size()
            int r4 = r4 - r1
            if (r4 >= 0) goto L_0x008f
            goto L_0x009c
        L_0x008f:
            java.lang.Object r3 = r3.get(r4)
            r3.getClass()
            java.lang.ClassCastException r3 = new java.lang.ClassCastException
            r3.<init>()
            throw r3
        L_0x009c:
            return r1
        L_0x009d:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.H.l(android.view.View, android.view.KeyEvent):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean m(S.C0162v r7, android.view.View r8, android.view.Window.Callback r9, android.view.KeyEvent r10) {
        /*
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L_0x0006
            goto L_0x00e7
        L_0x0006:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r2 < r3) goto L_0x0011
            boolean r7 = r7.superDispatchKeyEvent(r10)
            return r7
        L_0x0011:
            boolean r2 = r9 instanceof android.app.Activity
            r3 = 0
            if (r2 == 0) goto L_0x0084
            android.app.Activity r9 = (android.app.Activity) r9
            r9.onUserInteraction()
            android.view.Window r7 = r9.getWindow()
            r8 = 8
            boolean r8 = r7.hasFeature(r8)
            if (r8 == 0) goto L_0x0067
            android.app.ActionBar r8 = r9.getActionBar()
            int r2 = r10.getKeyCode()
            r4 = 82
            if (r2 != r4) goto L_0x0067
            if (r8 == 0) goto L_0x0067
            boolean r2 = f1930a
            if (r2 != 0) goto L_0x004d
            java.lang.Class r2 = r8.getClass()     // Catch:{ NoSuchMethodException -> 0x004b }
            java.lang.String r4 = "onMenuKeyEvent"
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch:{ NoSuchMethodException -> 0x004b }
            java.lang.Class<android.view.KeyEvent> r6 = android.view.KeyEvent.class
            r5[r1] = r6     // Catch:{ NoSuchMethodException -> 0x004b }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ NoSuchMethodException -> 0x004b }
            f1931b = r2     // Catch:{ NoSuchMethodException -> 0x004b }
        L_0x004b:
            f1930a = r0
        L_0x004d:
            java.lang.reflect.Method r2 = f1931b
            if (r2 == 0) goto L_0x0064
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0063 }
            r4[r1] = r10     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0063 }
            java.lang.Object r8 = r2.invoke(r8, r4)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0063 }
            if (r8 != 0) goto L_0x005c
            goto L_0x0064
        L_0x005c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0063 }
            boolean r1 = r8.booleanValue()     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0063 }
            goto L_0x0064
        L_0x0063:
        L_0x0064:
            if (r1 == 0) goto L_0x0067
            goto L_0x0083
        L_0x0067:
            boolean r8 = r7.superDispatchKeyEvent(r10)
            if (r8 == 0) goto L_0x006e
            goto L_0x0083
        L_0x006e:
            android.view.View r7 = r7.getDecorView()
            boolean r8 = S.C0167x0.c(r7, r10)
            if (r8 == 0) goto L_0x0079
            goto L_0x0083
        L_0x0079:
            if (r7 == 0) goto L_0x007f
            android.view.KeyEvent$DispatcherState r3 = r7.getKeyDispatcherState()
        L_0x007f:
            boolean r0 = r10.dispatch(r9, r3, r9)
        L_0x0083:
            return r0
        L_0x0084:
            boolean r2 = r9 instanceof android.app.Dialog
            if (r2 == 0) goto L_0x00d8
            android.app.Dialog r9 = (android.app.Dialog) r9
            boolean r7 = f1932c
            if (r7 != 0) goto L_0x009d
            java.lang.Class<android.app.Dialog> r7 = android.app.Dialog.class
            java.lang.String r8 = "mOnKeyListener"
            java.lang.reflect.Field r7 = r7.getDeclaredField(r8)     // Catch:{ NoSuchFieldException -> 0x009b }
            f1933d = r7     // Catch:{ NoSuchFieldException -> 0x009b }
            r7.setAccessible(r0)     // Catch:{ NoSuchFieldException -> 0x009b }
        L_0x009b:
            f1932c = r0
        L_0x009d:
            java.lang.reflect.Field r7 = f1933d
            if (r7 == 0) goto L_0x00a9
            java.lang.Object r7 = r7.get(r9)     // Catch:{ IllegalAccessException -> 0x00a8 }
            android.content.DialogInterface$OnKeyListener r7 = (android.content.DialogInterface.OnKeyListener) r7     // Catch:{ IllegalAccessException -> 0x00a8 }
            goto L_0x00aa
        L_0x00a8:
        L_0x00a9:
            r7 = r3
        L_0x00aa:
            if (r7 == 0) goto L_0x00b7
            int r8 = r10.getKeyCode()
            boolean r7 = r7.onKey(r9, r8, r10)
            if (r7 == 0) goto L_0x00b7
            goto L_0x00d7
        L_0x00b7:
            android.view.Window r7 = r9.getWindow()
            boolean r8 = r7.superDispatchKeyEvent(r10)
            if (r8 == 0) goto L_0x00c2
            goto L_0x00d7
        L_0x00c2:
            android.view.View r7 = r7.getDecorView()
            boolean r8 = S.C0167x0.c(r7, r10)
            if (r8 == 0) goto L_0x00cd
            goto L_0x00d7
        L_0x00cd:
            if (r7 == 0) goto L_0x00d3
            android.view.KeyEvent$DispatcherState r3 = r7.getKeyDispatcherState()
        L_0x00d3:
            boolean r0 = r10.dispatch(r9, r3, r9)
        L_0x00d7:
            return r0
        L_0x00d8:
            if (r8 == 0) goto L_0x00e0
            boolean r8 = S.C0167x0.c(r8, r10)
            if (r8 != 0) goto L_0x00e6
        L_0x00e0:
            boolean r7 = r7.superDispatchKeyEvent(r10)
            if (r7 == 0) goto L_0x00e7
        L_0x00e6:
            return r0
        L_0x00e7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.H.m(S.v, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    public static void o(Object obj) {
        LongSparseArray longSparseArray;
        if (!h) {
            try {
                f1936g = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e2) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e2);
            }
            h = true;
        }
        Class cls = f1936g;
        if (cls != null) {
            if (!f1938j) {
                try {
                    Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                    f1937i = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e3) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e3);
                }
                f1938j = true;
            }
            Field field = f1937i;
            if (field != null) {
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e4) {
                    Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e4);
                    longSparseArray = null;
                }
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
    }

    public static i p(i iVar, j jVar) {
        l.checkNotNullParameter(jVar, "key");
        if (!l.a(iVar.getKey(), jVar)) {
            return null;
        }
        l.checkNotNull(iVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
        return iVar;
    }

    public static Drawable q(Context context, int i2) {
        return C0532b1.d().f(context, i2);
    }

    public static Set r() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]).invoke((Object) null, new Object[0]);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set<Object> set = (Set) invoke;
            for (Object obj : set) {
                if (!(obj instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final String t(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static float u(String[] strArr, int i2) {
        float parseFloat = Float.parseFloat(strArr[i2]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static int v(List list, InputStream inputStream, b bVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new F(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            try {
                int b3 = ((C0788f) list.get(i2)).b(inputStream, bVar);
                if (b3 != -1) {
                    return b3;
                }
                i2++;
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    /* JADX INFO: finally extract failed */
    public static ImageHeaderParser$ImageType w(List list, InputStream inputStream, b bVar) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new F(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            try {
                ImageHeaderParser$ImageType c3 = ((C0788f) list.get(i2)).c(inputStream);
                inputStream.reset();
                if (c3 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return c3;
                }
                i2++;
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* JADX INFO: finally extract failed */
    public static ImageHeaderParser$ImageType x(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            try {
                ImageHeaderParser$ImageType a3 = ((C0788f) list.get(i2)).a(byteBuffer);
                AtomicReference atomicReference = c.f1724a;
                ByteBuffer byteBuffer2 = (ByteBuffer) byteBuffer.position(0);
                if (a3 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return a3;
                }
                i2++;
            } catch (Throwable th) {
                AtomicReference atomicReference2 = c.f1724a;
                ByteBuffer byteBuffer3 = (ByteBuffer) byteBuffer.position(0);
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static boolean y(EditText editText) {
        if (editText.getInputType() != 0) {
            return true;
        }
        return false;
    }

    public abstract void J(boolean z2);

    public abstract void K(boolean z2);

    public abstract void O();

    public abstract TransformationMethod P(TransformationMethod transformationMethod);

    public abstract Typeface h(Context context, J.g gVar, Resources resources, int i2);

    public abstract Typeface i(Context context, o[] oVarArr, int i2);

    public Typeface j(Context context, InputStream inputStream) {
        File c3 = K.o.c(context);
        if (c3 == null) {
            return null;
        }
        try {
            if (!K.o.b(c3, inputStream)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(c3.getPath());
            c3.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            c3.delete();
        }
    }

    public Typeface k(Context context, Resources resources, int i2, String str, int i3) {
        File c3 = K.o.c(context);
        if (c3 == null) {
            return null;
        }
        try {
            if (!K.o.a(c3, resources, i2)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(c3.getPath());
            c3.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            c3.delete();
        }
    }

    public o n(int i2, o[] oVarArr) {
        int i3;
        boolean z2;
        int i4;
        new s(4);
        if ((i2 & 1) == 0) {
            i3 = 400;
        } else {
            i3 = 700;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        o oVar = null;
        int i5 = Integer.MAX_VALUE;
        for (o oVar2 : oVarArr) {
            int abs = Math.abs(oVar2.f1375c - i3) * 2;
            if (oVar2.f1376d == z2) {
                i4 = 0;
            } else {
                i4 = 1;
            }
            int i6 = abs + i4;
            if (oVar == null || i5 > i6) {
                oVar = oVar2;
                i5 = i6;
            }
        }
        return oVar;
    }

    public abstract InputFilter[] s(InputFilter[] inputFilterArr);

    public abstract boolean z();
}
