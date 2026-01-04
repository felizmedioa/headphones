package androidx.core.graphics.drawable;

import L.d;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    public static final PorterDuff.Mode f2928k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f2929a = -1;

    /* renamed from: b  reason: collision with root package name */
    public Object f2930b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f2931c = null;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f2932d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f2933e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f2934f = 0;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f2935g = null;
    public PorterDuff.Mode h = f2928k;

    /* renamed from: i  reason: collision with root package name */
    public String f2936i = null;

    /* renamed from: j  reason: collision with root package name */
    public String f2937j;

    public final String a() {
        int i2;
        int i3 = this.f2929a;
        if (i3 == -1 && (i2 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = this.f2930b;
            if (i2 >= 28) {
                return d.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e2) {
                Log.e("IconCompat", "Unable to get icon package", e2);
                return null;
            } catch (InvocationTargetException e3) {
                Log.e("IconCompat", "Unable to get icon package", e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.e("IconCompat", "Unable to get icon package", e4);
                return null;
            }
        } else if (i3 == 2) {
            String str = this.f2937j;
            if (str == null || TextUtils.isEmpty(str)) {
                return ((String) this.f2930b).split(":", -1)[0];
            }
            return this.f2937j;
        } else {
            throw new IllegalStateException("called getResPackage() on " + this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0127  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addToShortcutIntent(android.content.Intent r11, android.graphics.drawable.Drawable r12, android.content.Context r13) {
        /*
            r10 = this;
            r10.checkResource(r13)
            int r0 = r10.f2929a
            r1 = 1
            if (r0 == r1) goto L_0x0117
            r1 = 2
            if (r0 == r1) goto L_0x009f
            r13 = 5
            if (r0 != r13) goto L_0x0097
            java.lang.Object r13 = r10.f2930b
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            int r0 = r13.getWidth()
            int r1 = r13.getHeight()
            int r0 = java.lang.Math.min(r0, r1)
            float r0 = (float) r0
            r1 = 1059760811(0x3f2aaaab, float:0.6666667)
            float r0 = r0 * r1
            int r0 = (int) r0
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r0, r0, r1)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r1)
            android.graphics.Paint r3 = new android.graphics.Paint
            r4 = 3
            r3.<init>(r4)
            float r4 = (float) r0
            r5 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r4
            r6 = 1063955115(0x3f6aaaab, float:0.9166667)
            float r6 = r6 * r5
            r7 = 1009429163(0x3c2aaaab, float:0.010416667)
            float r7 = r7 * r4
            r8 = 0
            r3.setColor(r8)
            r8 = 1017817771(0x3caaaaab, float:0.020833334)
            float r4 = r4 * r8
            r8 = 0
            r9 = 1023410176(0x3d000000, float:0.03125)
            r3.setShadowLayer(r7, r8, r4, r9)
            r2.drawCircle(r5, r5, r6, r3)
            r4 = 503316480(0x1e000000, float:6.7762636E-21)
            r3.setShadowLayer(r7, r8, r8, r4)
            r2.drawCircle(r5, r5, r6, r3)
            r3.clearShadowLayer()
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3.setColor(r4)
            android.graphics.BitmapShader r4 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r7 = android.graphics.Shader.TileMode.CLAMP
            r4.<init>(r13, r7, r7)
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            int r8 = r13.getWidth()
            int r8 = r8 - r0
            int r8 = -r8
            float r8 = (float) r8
            r9 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r9
            int r13 = r13.getHeight()
            int r13 = r13 - r0
            int r13 = -r13
            float r13 = (float) r13
            float r13 = r13 / r9
            r7.setTranslate(r8, r13)
            r4.setLocalMatrix(r7)
            r3.setShader(r4)
            r2.drawCircle(r5, r5, r6, r3)
            r13 = 0
            r2.setBitmap(r13)
            goto L_0x0125
        L_0x0097:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Icon type not supported for intent shortcuts"
            r11.<init>(r12)
            throw r11
        L_0x009f:
            java.lang.String r0 = r10.a()     // Catch:{ NameNotFoundException -> 0x00b6 }
            r1 = 0
            android.content.Context r13 = r13.createPackageContext(r0, r1)     // Catch:{ NameNotFoundException -> 0x00b6 }
            if (r12 != 0) goto L_0x00b8
            java.lang.String r12 = "android.intent.extra.shortcut.ICON_RESOURCE"
            int r0 = r10.f2933e     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.content.Intent$ShortcutIconResource r13 = android.content.Intent.ShortcutIconResource.fromContext(r13, r0)     // Catch:{ NameNotFoundException -> 0x00b6 }
            r11.putExtra(r12, r13)     // Catch:{ NameNotFoundException -> 0x00b6 }
            return
        L_0x00b6:
            r11 = move-exception
            goto L_0x0101
        L_0x00b8:
            int r0 = r10.f2933e     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.graphics.drawable.Drawable r0 = I.a.b(r13, r0)     // Catch:{ NameNotFoundException -> 0x00b6 }
            int r2 = r0.getIntrinsicWidth()     // Catch:{ NameNotFoundException -> 0x00b6 }
            if (r2 <= 0) goto L_0x00da
            int r2 = r0.getIntrinsicHeight()     // Catch:{ NameNotFoundException -> 0x00b6 }
            if (r2 > 0) goto L_0x00cb
            goto L_0x00da
        L_0x00cb:
            int r13 = r0.getIntrinsicWidth()     // Catch:{ NameNotFoundException -> 0x00b6 }
            int r2 = r0.getIntrinsicHeight()     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createBitmap(r13, r2, r3)     // Catch:{ NameNotFoundException -> 0x00b6 }
            goto L_0x00ec
        L_0x00da:
            java.lang.String r2 = "activity"
            java.lang.Object r13 = r13.getSystemService(r2)     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.app.ActivityManager r13 = (android.app.ActivityManager) r13     // Catch:{ NameNotFoundException -> 0x00b6 }
            int r13 = r13.getLauncherLargeIconSize()     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createBitmap(r13, r13, r2)     // Catch:{ NameNotFoundException -> 0x00b6 }
        L_0x00ec:
            int r2 = r13.getWidth()     // Catch:{ NameNotFoundException -> 0x00b6 }
            int r3 = r13.getHeight()     // Catch:{ NameNotFoundException -> 0x00b6 }
            r0.setBounds(r1, r1, r2, r3)     // Catch:{ NameNotFoundException -> 0x00b6 }
            android.graphics.Canvas r1 = new android.graphics.Canvas     // Catch:{ NameNotFoundException -> 0x00b6 }
            r1.<init>(r13)     // Catch:{ NameNotFoundException -> 0x00b6 }
            r0.draw(r1)     // Catch:{ NameNotFoundException -> 0x00b6 }
        L_0x00ff:
            r1 = r13
            goto L_0x0125
        L_0x0101:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Can't find package "
            r13.<init>(r0)
            java.lang.Object r0 = r10.f2930b
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13, r11)
            throw r12
        L_0x0117:
            java.lang.Object r13 = r10.f2930b
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            if (r12 == 0) goto L_0x00ff
            android.graphics.Bitmap$Config r0 = r13.getConfig()
            android.graphics.Bitmap r1 = r13.copy(r0, r1)
        L_0x0125:
            if (r12 == 0) goto L_0x013e
            int r13 = r1.getWidth()
            int r0 = r1.getHeight()
            int r2 = r13 / 2
            int r3 = r0 / 2
            r12.setBounds(r2, r3, r13, r0)
            android.graphics.Canvas r13 = new android.graphics.Canvas
            r13.<init>(r1)
            r12.draw(r13)
        L_0x013e:
            java.lang.String r12 = "android.intent.extra.shortcut.ICON"
            r11.putExtra(r12, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.addToShortcutIntent(android.content.Intent, android.graphics.drawable.Drawable, android.content.Context):void");
    }

    public void checkResource(Context context) {
        Object obj;
        Resources resources;
        if (this.f2929a == 2 && (obj = this.f2930b) != null) {
            String str = (String) obj;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                if ("0_resource_name_obfuscated".equals(str4)) {
                    Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                    return;
                }
                String a3 = a();
                if ("android".equals(a3)) {
                    resources = Resources.getSystem();
                } else {
                    PackageManager packageManager = context.getPackageManager();
                    try {
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(a3, 8192);
                        if (applicationInfo != null) {
                            resources = packageManager.getResourcesForApplication(applicationInfo);
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        Log.e("IconCompat", "Unable to find pkg=" + a3 + " for icon", e2);
                    }
                    resources = null;
                }
                int identifier = resources.getIdentifier(str4, str3, str5);
                if (this.f2933e != identifier) {
                    Log.i("IconCompat", "Id has changed for " + a3 + " " + str);
                    this.f2933e = identifier;
                }
            }
        }
    }

    public void onPostParceling() {
        this.h = PorterDuff.Mode.valueOf(this.f2936i);
        switch (this.f2929a) {
            case -1:
                Parcelable parcelable = this.f2932d;
                if (parcelable != null) {
                    this.f2930b = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                Parcelable parcelable2 = this.f2932d;
                if (parcelable2 != null) {
                    this.f2930b = parcelable2;
                    return;
                }
                byte[] bArr = this.f2931c;
                this.f2930b = bArr;
                this.f2929a = 3;
                this.f2933e = 0;
                this.f2934f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f2931c, Charset.forName("UTF-16"));
                this.f2930b = str;
                if (this.f2929a == 2 && this.f2937j == null) {
                    this.f2937j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f2930b = this.f2931c;
                return;
            default:
                return;
        }
    }

    public void onPreParceling(boolean z2) {
        this.f2936i = this.h.name();
        switch (this.f2929a) {
            case -1:
                if (!z2) {
                    this.f2932d = (Parcelable) this.f2930b;
                    return;
                }
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            case 1:
            case 5:
                if (z2) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f2930b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f2931c = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.f2932d = (Parcelable) this.f2930b;
                return;
            case 2:
                this.f2931c = ((String) this.f2930b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2931c = (byte[]) this.f2930b;
                return;
            case 4:
            case 6:
                this.f2931c = this.f2930b.toString().getBytes(Charset.forName("UTF-16"));
                return;
            default:
                return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r8 = this;
            r0 = 0
            int r1 = r8.f2929a
            r2 = -1
            if (r1 != r2) goto L_0x000d
            java.lang.Object r0 = r8.f2930b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L_0x000d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Icon(typ="
            r1.<init>(r3)
            int r3 = r8.f2929a
            switch(r3) {
                case 1: goto L_0x002b;
                case 2: goto L_0x0028;
                case 3: goto L_0x0025;
                case 4: goto L_0x0022;
                case 5: goto L_0x001f;
                case 6: goto L_0x001c;
                default: goto L_0x0019;
            }
        L_0x0019:
            java.lang.String r3 = "UNKNOWN"
            goto L_0x002d
        L_0x001c:
            java.lang.String r3 = "URI_MASKABLE"
            goto L_0x002d
        L_0x001f:
            java.lang.String r3 = "BITMAP_MASKABLE"
            goto L_0x002d
        L_0x0022:
            java.lang.String r3 = "URI"
            goto L_0x002d
        L_0x0025:
            java.lang.String r3 = "DATA"
            goto L_0x002d
        L_0x0028:
            java.lang.String r3 = "RESOURCE"
            goto L_0x002d
        L_0x002b:
            java.lang.String r3 = "BITMAP"
        L_0x002d:
            r1.append(r3)
            int r3 = r8.f2929a
            switch(r3) {
                case 1: goto L_0x00dd;
                case 2: goto L_0x005d;
                case 3: goto L_0x0043;
                case 4: goto L_0x0037;
                case 5: goto L_0x00dd;
                case 6: goto L_0x0037;
                default: goto L_0x0035;
            }
        L_0x0035:
            goto L_0x00fd
        L_0x0037:
            java.lang.String r0 = " uri="
            r1.append(r0)
            java.lang.Object r0 = r8.f2930b
            r1.append(r0)
            goto L_0x00fd
        L_0x0043:
            java.lang.String r0 = " len="
            r1.append(r0)
            int r0 = r8.f2933e
            r1.append(r0)
            int r0 = r8.f2934f
            if (r0 == 0) goto L_0x00fd
            java.lang.String r0 = " off="
            r1.append(r0)
            int r0 = r8.f2934f
            r1.append(r0)
            goto L_0x00fd
        L_0x005d:
            java.lang.String r3 = " pkg="
            r1.append(r3)
            java.lang.String r3 = r8.f2937j
            r1.append(r3)
            java.lang.String r3 = " id="
            r1.append(r3)
            int r3 = r8.f2929a
            if (r3 != r2) goto L_0x00b1
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 23
            if (r2 < r4) goto L_0x00b1
            java.lang.Object r3 = r8.f2930b
            java.lang.String r4 = "Unable to get icon resource"
            java.lang.String r5 = "IconCompat"
            r6 = 28
            if (r2 < r6) goto L_0x0085
            int r2 = L.d.a(r3)
            goto L_0x00b6
        L_0x0085:
            java.lang.Class r2 = r3.getClass()     // Catch:{ IllegalAccessException -> 0x00a2, InvocationTargetException -> 0x00a0, NoSuchMethodException -> 0x009e }
            java.lang.String r6 = "getResId"
            java.lang.Class[] r7 = new java.lang.Class[r0]     // Catch:{ IllegalAccessException -> 0x00a2, InvocationTargetException -> 0x00a0, NoSuchMethodException -> 0x009e }
            java.lang.reflect.Method r2 = r2.getMethod(r6, r7)     // Catch:{ IllegalAccessException -> 0x00a2, InvocationTargetException -> 0x00a0, NoSuchMethodException -> 0x009e }
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch:{ IllegalAccessException -> 0x00a2, InvocationTargetException -> 0x00a0, NoSuchMethodException -> 0x009e }
            java.lang.Object r2 = r2.invoke(r3, r6)     // Catch:{ IllegalAccessException -> 0x00a2, InvocationTargetException -> 0x00a0, NoSuchMethodException -> 0x009e }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ IllegalAccessException -> 0x00a2, InvocationTargetException -> 0x00a0, NoSuchMethodException -> 0x009e }
            int r2 = r2.intValue()     // Catch:{ IllegalAccessException -> 0x00a2, InvocationTargetException -> 0x00a0, NoSuchMethodException -> 0x009e }
            goto L_0x00b6
        L_0x009e:
            r2 = move-exception
            goto L_0x00a4
        L_0x00a0:
            r2 = move-exception
            goto L_0x00a8
        L_0x00a2:
            r2 = move-exception
            goto L_0x00ac
        L_0x00a4:
            android.util.Log.e(r5, r4, r2)
            goto L_0x00af
        L_0x00a8:
            android.util.Log.e(r5, r4, r2)
            goto L_0x00af
        L_0x00ac:
            android.util.Log.e(r5, r4, r2)
        L_0x00af:
            r2 = 0
            goto L_0x00b6
        L_0x00b1:
            r2 = 2
            if (r3 != r2) goto L_0x00c9
            int r2 = r8.f2933e
        L_0x00b6:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r0] = r2
            java.lang.String r0 = "0x%08x"
            java.lang.String r0 = java.lang.String.format(r0, r3)
            r1.append(r0)
            goto L_0x00fd
        L_0x00c9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "called getResId() on "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00dd:
            java.lang.String r0 = " size="
            r1.append(r0)
            java.lang.Object r0 = r8.f2930b
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            int r0 = r0.getWidth()
            r1.append(r0)
            java.lang.String r0 = "x"
            r1.append(r0)
            java.lang.Object r0 = r8.f2930b
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            int r0 = r0.getHeight()
            r1.append(r0)
        L_0x00fd:
            android.content.res.ColorStateList r0 = r8.f2935g
            if (r0 == 0) goto L_0x010b
            java.lang.String r0 = " tint="
            r1.append(r0)
            android.content.res.ColorStateList r0 = r8.f2935g
            r1.append(r0)
        L_0x010b:
            android.graphics.PorterDuff$Mode r0 = r8.h
            android.graphics.PorterDuff$Mode r2 = f2928k
            if (r0 == r2) goto L_0x011b
            java.lang.String r0 = " mode="
            r1.append(r0)
            android.graphics.PorterDuff$Mode r0 = r8.h
            r1.append(r0)
        L_0x011b:
            java.lang.String r0 = ")"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.toString():java.lang.String");
    }
}
