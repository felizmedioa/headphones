package U0;

import B0.b;
import B0.g;
import R.f;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.emoji2.text.J;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import n1.e;
import n1.j;
import x0.C0785c;
import x0.C0789g;
import x0.k;
import x0.n;
import z0.C0830H;

public final class d implements R.d, j, b {

    /* renamed from: d  reason: collision with root package name */
    public static d f1751d;

    /* renamed from: a  reason: collision with root package name */
    public Object f1752a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1753b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1754c;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3) {
        this.f1754c = obj;
        this.f1752a = obj2;
        this.f1753b = obj3;
    }

    public static boolean h(Editable editable, KeyEvent keyEvent, boolean z2) {
        J[] jArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (!(selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd || (jArr = (J[]) editable.getSpans(selectionStart, selectionEnd, J.class)) == null || jArr.length <= 0)) {
                int length = jArr.length;
                int i2 = 0;
                while (i2 < length) {
                    J j2 = jArr[i2];
                    int spanStart = editable.getSpanStart(j2);
                    int spanEnd = editable.getSpanEnd(j2);
                    if ((!z2 || spanStart != selectionStart) && ((z2 || spanEnd != selectionStart) && (selectionStart <= spanStart || selectionStart >= spanEnd))) {
                        i2++;
                    } else {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void k() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }

    public boolean a(Object obj) {
        if (obj instanceof e) {
            ((e) obj).a().setRecycled(true);
        }
        ((f) this.f1753b).reset(obj);
        return ((f) this.f1754c).a(obj);
    }

    public int b() {
        int i2 = ((ExtendedFloatingActionButton) this.f1754c).f4655G;
        if (i2 == -1) {
            return ((g) this.f1752a).b();
        }
        if (i2 == 0 || i2 == -2) {
            return ((e) this.f1753b).b();
        }
        return i2;
    }

    public int c() {
        int i2 = ((ExtendedFloatingActionButton) this.f1754c).f4656H;
        if (i2 == -1) {
            return ((g) this.f1752a).c();
        }
        if (i2 == 0 || i2 == -2) {
            return ((e) this.f1753b).f6301b.getMeasuredHeight();
        }
        return i2;
    }

    public int d() {
        return ((ExtendedFloatingActionButton) this.f1754c).f4649A;
    }

    public Object e() {
        Object e2 = ((f) this.f1754c).e();
        if (e2 == null) {
            e2 = ((c) this.f1752a).j();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + e2.getClass());
            }
        }
        if (e2 instanceof e) {
            ((e) e2).a().setRecycled(false);
        }
        return e2;
    }

    public int f() {
        return ((ExtendedFloatingActionButton) this.f1754c).f4663z;
    }

    public ViewGroup.LayoutParams g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f1754c;
        int i2 = extendedFloatingActionButton.f4655G;
        int i3 = -2;
        if (i2 == 0) {
            i2 = -2;
        }
        int i4 = extendedFloatingActionButton.f4656H;
        if (i4 != 0) {
            i3 = i4;
        }
        return new ViewGroup.LayoutParams(i2, i3);
    }

    public void i(T0.j jVar, k kVar) {
        h.beginSection("DecodeJob.encode");
        try {
            jVar.a().put((C0789g) this.f1752a, new d((C0785c) (n) this.f1753b, (Object) (C0830H) this.f1754c, kVar));
        } finally {
            ((C0830H) this.f1754c).d();
            h.endSection();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b7, code lost:
        if (r6 >= r7) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j(java.lang.CharSequence r10, int r11, int r12, androidx.emoji2.text.I r13) {
        /*
            r9 = this;
            r0 = 1
            int r1 = r13.f2995c
            r1 = r1 & 3
            r2 = 2
            r3 = 0
            if (r1 != 0) goto L_0x0103
            java.lang.Object r1 = r9.f1754c
            androidx.emoji2.text.g r1 = (androidx.emoji2.text.C0242g) r1
            c0.c r4 = r13.b()
            r5 = 8
            int r5 = r4.a(r5)
            if (r5 == 0) goto L_0x0023
            java.nio.ByteBuffer r6 = r4.f4067b
            int r4 = r4.f4066a
            int r5 = r5 + r4
            short r4 = r6.getShort(r5)
            goto L_0x0024
        L_0x0023:
            r4 = 0
        L_0x0024:
            r1.getClass()
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 23
            if (r5 >= r6) goto L_0x0032
            if (r4 <= r5) goto L_0x0032
        L_0x002f:
            r10 = 0
            goto L_0x0100
        L_0x0032:
            java.lang.ThreadLocal r4 = androidx.emoji2.text.C0242g.f3005b
            java.lang.Object r5 = r4.get()
            if (r5 != 0) goto L_0x0042
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r4.set(r5)
        L_0x0042:
            java.lang.Object r4 = r4.get()
            java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
            r4.setLength(r3)
        L_0x004b:
            if (r11 >= r12) goto L_0x0056
            char r5 = r10.charAt(r11)
            r4.append(r5)
            int r11 = r11 + r0
            goto L_0x004b
        L_0x0056:
            android.text.TextPaint r10 = r1.f3006a
            java.lang.String r11 = r4.toString()
            java.lang.ThreadLocal r12 = K.e.f1200a
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 < r6) goto L_0x0068
            boolean r10 = K.d.a(r10, r11)
            goto L_0x0100
        L_0x0068:
            int r12 = r11.length()
            if (r12 != r0) goto L_0x0079
            char r1 = r11.charAt(r3)
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto L_0x0079
            goto L_0x00bf
        L_0x0079:
            java.lang.String r1 = "󟿽"
            float r4 = r10.measureText(r1)
            java.lang.String r5 = "m"
            float r5 = r10.measureText(r5)
            float r6 = r10.measureText(r11)
            r7 = 0
            int r8 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r8 != 0) goto L_0x008f
            goto L_0x00b9
        L_0x008f:
            int r8 = r11.length()
            int r8 = r11.codePointCount(r3, r8)
            if (r8 <= r0) goto L_0x00bb
            r8 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 * r8
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x00a2
            goto L_0x00b9
        L_0x00a2:
            r5 = 0
        L_0x00a3:
            if (r5 >= r12) goto L_0x00b5
            int r8 = r11.codePointAt(r5)
            int r8 = java.lang.Character.charCount(r8)
            int r8 = r8 + r5
            float r5 = r10.measureText(r11, r5, r8)
            float r7 = r7 + r5
            r5 = r8
            goto L_0x00a3
        L_0x00b5:
            int r5 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x00bb
        L_0x00b9:
            goto L_0x002f
        L_0x00bb:
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x00c1
        L_0x00bf:
            r10 = 1
            goto L_0x0100
        L_0x00c1:
            java.lang.ThreadLocal r4 = K.e.f1200a
            java.lang.Object r5 = r4.get()
            R.c r5 = (R.c) r5
            if (r5 != 0) goto L_0x00de
            R.c r5 = new R.c
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r5.<init>(r6, r7)
            r4.set(r5)
            goto L_0x00ec
        L_0x00de:
            java.lang.Object r4 = r5.f1516a
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            r4.setEmpty()
            java.lang.Object r4 = r5.f1517b
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            r4.setEmpty()
        L_0x00ec:
            java.lang.Object r4 = r5.f1516a
            android.graphics.Rect r4 = (android.graphics.Rect) r4
            r10.getTextBounds(r1, r3, r2, r4)
            java.lang.Object r1 = r5.f1517b
            r5 = r1
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            r10.getTextBounds(r11, r3, r12, r5)
            boolean r10 = r4.equals(r1)
            r10 = r10 ^ r0
        L_0x0100:
            r13.setHasGlyph(r10)
        L_0x0103:
            int r10 = r13.f2995c
            r10 = r10 & 3
            if (r10 != r2) goto L_0x010a
            return r0
        L_0x010a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: U0.d.j(java.lang.CharSequence, int, int, androidx.emoji2.text.I):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object l(java.lang.CharSequence r17, int r18, int r19, int r20, boolean r21, androidx.emoji2.text.w r22) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r22
            androidx.emoji2.text.x r5 = new androidx.emoji2.text.x
            java.lang.Object r6 = r0.f1753b
            androidx.emoji2.text.F r6 = (androidx.emoji2.text.F) r6
            androidx.emoji2.text.E r6 = r6.f2986c
            r5.<init>(r6)
            int r6 = java.lang.Character.codePointAt(r17, r18)
            r7 = 1
            r8 = 0
            r8 = r18
            r9 = r6
            r10 = 0
            r11 = 1
            r6 = r8
        L_0x0021:
            r12 = 2
            if (r6 >= r2) goto L_0x00cc
            if (r10 >= r3) goto L_0x00cc
            if (r11 == 0) goto L_0x00cc
            androidx.emoji2.text.E r13 = r5.f3036c
            android.util.SparseArray r13 = r13.f2980a
            if (r13 != 0) goto L_0x0030
            r13 = 0
            goto L_0x0036
        L_0x0030:
            java.lang.Object r13 = r13.get(r9)
            androidx.emoji2.text.E r13 = (androidx.emoji2.text.E) r13
        L_0x0036:
            int r14 = r5.f3034a
            r15 = 3
            if (r14 == r12) goto L_0x004a
            if (r13 != 0) goto L_0x0042
            r5.a()
        L_0x0040:
            r13 = 1
            goto L_0x008a
        L_0x0042:
            r5.f3034a = r12
            r5.f3036c = r13
            r5.f3039f = r7
        L_0x0048:
            r13 = 2
            goto L_0x008a
        L_0x004a:
            if (r13 == 0) goto L_0x0054
            r5.f3036c = r13
            int r13 = r5.f3039f
            int r13 = r13 + r7
            r5.f3039f = r13
            goto L_0x0048
        L_0x0054:
            r13 = 65038(0xfe0e, float:9.1138E-41)
            if (r9 != r13) goto L_0x005d
            r5.a()
            goto L_0x0040
        L_0x005d:
            r13 = 65039(0xfe0f, float:9.1139E-41)
            if (r9 != r13) goto L_0x0063
            goto L_0x0048
        L_0x0063:
            androidx.emoji2.text.E r13 = r5.f3036c
            androidx.emoji2.text.I r14 = r13.f2981b
            if (r14 == 0) goto L_0x0086
            int r14 = r5.f3039f
            if (r14 != r7) goto L_0x0080
            boolean r13 = r5.b()
            if (r13 == 0) goto L_0x007c
            androidx.emoji2.text.E r13 = r5.f3036c
            r5.f3037d = r13
            r5.a()
        L_0x007a:
            r13 = 3
            goto L_0x008a
        L_0x007c:
            r5.a()
            goto L_0x0040
        L_0x0080:
            r5.f3037d = r13
            r5.a()
            goto L_0x007a
        L_0x0086:
            r5.a()
            goto L_0x0040
        L_0x008a:
            r5.f3038e = r9
            if (r13 == r7) goto L_0x00bb
            if (r13 == r12) goto L_0x00ac
            if (r13 == r15) goto L_0x0093
            goto L_0x0021
        L_0x0093:
            if (r21 != 0) goto L_0x009f
            androidx.emoji2.text.E r12 = r5.f3037d
            androidx.emoji2.text.I r12 = r12.f2981b
            boolean r12 = r0.j(r1, r8, r6, r12)
            if (r12 != 0) goto L_0x00a9
        L_0x009f:
            androidx.emoji2.text.E r11 = r5.f3037d
            androidx.emoji2.text.I r11 = r11.f2981b
            boolean r11 = r4.e(r1, r8, r6, r11)
            int r10 = r10 + 1
        L_0x00a9:
            r8 = r6
            goto L_0x0021
        L_0x00ac:
            int r12 = java.lang.Character.charCount(r9)
            int r12 = r12 + r6
            if (r12 >= r2) goto L_0x00b8
            int r6 = java.lang.Character.codePointAt(r1, r12)
            r9 = r6
        L_0x00b8:
            r6 = r12
            goto L_0x0021
        L_0x00bb:
            int r6 = java.lang.Character.codePointAt(r1, r8)
            int r6 = java.lang.Character.charCount(r6)
            int r6 = r6 + r8
            if (r6 >= r2) goto L_0x00a9
            int r8 = java.lang.Character.codePointAt(r1, r6)
            r9 = r8
            goto L_0x00a9
        L_0x00cc:
            int r2 = r5.f3034a
            if (r2 != r12) goto L_0x00f7
            androidx.emoji2.text.E r2 = r5.f3036c
            androidx.emoji2.text.I r2 = r2.f2981b
            if (r2 == 0) goto L_0x00f7
            int r2 = r5.f3039f
            if (r2 > r7) goto L_0x00e0
            boolean r2 = r5.b()
            if (r2 == 0) goto L_0x00f7
        L_0x00e0:
            if (r10 >= r3) goto L_0x00f7
            if (r11 == 0) goto L_0x00f7
            if (r21 != 0) goto L_0x00f0
            androidx.emoji2.text.E r2 = r5.f3036c
            androidx.emoji2.text.I r2 = r2.f2981b
            boolean r2 = r0.j(r1, r8, r6, r2)
            if (r2 != 0) goto L_0x00f7
        L_0x00f0:
            androidx.emoji2.text.E r2 = r5.f3036c
            androidx.emoji2.text.I r2 = r2.f2981b
            r4.e(r1, r8, r6, r2)
        L_0x00f7:
            java.lang.Object r1 = r4.a()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: U0.d.l(java.lang.CharSequence, int, int, int, boolean, androidx.emoji2.text.w):java.lang.Object");
    }

    public d(C0785c cVar, Object obj, k kVar) {
        this.f1752a = cVar;
        this.f1753b = obj;
        this.f1754c = kVar;
    }
}
