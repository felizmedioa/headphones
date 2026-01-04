package J;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.Iterator;
import java.util.WeakHashMap;

public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f1163a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final WeakHashMap f1164b = new WeakHashMap(0);

    /* renamed from: c  reason: collision with root package name */
    public static final Object f1165c = new Object();

    public static void a(m mVar, int i2, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f1165c) {
            try {
                WeakHashMap weakHashMap = f1164b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(mVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(mVar, sparseArray);
                }
                sparseArray.append(i2, new l(colorStateList, mVar.f1158a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface b(Context context, int i2) {
        if (context.isRestricted()) {
            return null;
        }
        return c(context, i2, new TypedValue(), 0, (o) null, (Handler) null, false, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b5 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface c(android.content.Context r13, int r14, android.util.TypedValue r15, int r16, J.o r17, android.os.Handler r18, boolean r19, boolean r20) {
        /*
            r5 = r16
            r7 = r17
            r8 = r18
            android.content.res.Resources r2 = r13.getResources()
            r0 = 1
            r2.getValue(r14, r15, r0)
            java.lang.String r10 = "ResourcesCompat"
            java.lang.CharSequence r0 = r15.string
            if (r0 == 0) goto L_0x00d8
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "res/"
            boolean r0 = r4.startsWith(r0)
            r11 = 0
            r12 = -3
            if (r0 != 0) goto L_0x0029
            if (r7 == 0) goto L_0x00b3
            r7.callbackFailAsync(r12, r8)
            goto L_0x00b3
        L_0x0029:
            int r0 = r15.assetCookie
            s.f r6 = K.i.f1205b
            java.lang.String r0 = K.i.b(r2, r14, r4, r0, r5)
            java.lang.Object r0 = r6.a(r0)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L_0x0041
            if (r7 == 0) goto L_0x003e
            r7.callbackSuccessAsync(r0, r8)
        L_0x003e:
            r11 = r0
            goto L_0x00b3
        L_0x0041:
            if (r20 == 0) goto L_0x0045
            goto L_0x00b3
        L_0x0045:
            java.lang.String r0 = r4.toLowerCase()     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            java.lang.String r1 = ".xml"
            boolean r0 = r0.endsWith(r1)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            if (r0 == 0) goto L_0x0079
            android.content.res.XmlResourceParser r0 = r2.getXml(r14)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            J.f r1 = J.b.i(r0, r2)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            if (r1 != 0) goto L_0x006c
            java.lang.String r13 = "Failed to find font-family tag"
            android.util.Log.e(r10, r13)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            if (r7 == 0) goto L_0x00b3
            r7.callbackFailAsync(r12, r8)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            goto L_0x00b3
        L_0x0066:
            r0 = move-exception
            r13 = r0
            goto L_0x009b
        L_0x0069:
            r0 = move-exception
            r13 = r0
            goto L_0x00a5
        L_0x006c:
            int r5 = r15.assetCookie     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            r0 = r13
            r3 = r14
            r6 = r16
            r9 = r19
            android.graphics.Typeface r11 = K.i.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            goto L_0x00b3
        L_0x0079:
            int r15 = r15.assetCookie     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            Y1.H r0 = K.i.f1204a     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            r1 = r13
            r3 = r14
            r5 = r16
            android.graphics.Typeface r13 = r0.k(r1, r2, r3, r4, r5)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            if (r13 == 0) goto L_0x008e
            java.lang.String r15 = K.i.b(r2, r14, r4, r15, r5)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            r6.b(r15, r13)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
        L_0x008e:
            if (r7 == 0) goto L_0x0095
            if (r13 == 0) goto L_0x0097
            r7.callbackSuccessAsync(r13, r8)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
        L_0x0095:
            r11 = r13
            goto L_0x00b3
        L_0x0097:
            r7.callbackFailAsync(r12, r8)     // Catch:{ XmlPullParserException -> 0x0069, IOException -> 0x0066 }
            goto L_0x0095
        L_0x009b:
            java.lang.String r15 = "Failed to read xml resource "
            java.lang.String r15 = r15.concat(r4)
            android.util.Log.e(r10, r15, r13)
            goto L_0x00ae
        L_0x00a5:
            java.lang.String r15 = "Failed to parse xml resource "
            java.lang.String r15 = r15.concat(r4)
            android.util.Log.e(r10, r15, r13)
        L_0x00ae:
            if (r7 == 0) goto L_0x00b3
            r7.callbackFailAsync(r12, r8)
        L_0x00b3:
            if (r11 != 0) goto L_0x00d7
            if (r7 != 0) goto L_0x00d7
            if (r20 == 0) goto L_0x00ba
            goto L_0x00d7
        L_0x00ba:
            android.content.res.Resources$NotFoundException r13 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "Font resource ID #0x"
            r15.<init>(r0)
            java.lang.String r14 = java.lang.Integer.toHexString(r14)
            r15.append(r14)
            java.lang.String r14 = " could not be retrieved."
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            r13.<init>(r14)
            throw r13
        L_0x00d7:
            return r11
        L_0x00d8:
            android.content.res.Resources$NotFoundException r13 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Resource \""
            r0.<init>(r1)
            java.lang.String r1 = r2.getResourceName(r14)
            r0.append(r1)
            java.lang.String r1 = "\" ("
            r0.append(r1)
            java.lang.String r14 = java.lang.Integer.toHexString(r14)
            r0.append(r14)
            java.lang.String r14 = ") is not a Font: "
            r0.append(r14)
            r0.append(r15)
            java.lang.String r14 = r0.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: J.r.c(android.content.Context, int, android.util.TypedValue, int, J.o, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }

    public static void clearCachesForTheme(Resources.Theme theme) {
        synchronized (f1165c) {
            try {
                Iterator it = f1164b.keySet().iterator();
                while (it.hasNext()) {
                    m mVar = (m) it.next();
                    if (mVar != null && theme.equals(mVar.f1159b)) {
                        it.remove();
                    }
                }
            } finally {
            }
        }
    }

    public static void getFont(Context context, int i2, o oVar, Handler handler) {
        oVar.getClass();
        if (context.isRestricted()) {
            oVar.callbackFailAsync(-4, handler);
            return;
        }
        c(context, i2, new TypedValue(), 0, oVar, handler, false, false);
    }
}
