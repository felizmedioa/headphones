package n;

import I.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import f.C0412a;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: n.h0  reason: case insensitive filesystem */
public final class C0549h0 {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f6143a;

    /* renamed from: b  reason: collision with root package name */
    public y1 f6144b;

    /* renamed from: c  reason: collision with root package name */
    public y1 f6145c;

    /* renamed from: d  reason: collision with root package name */
    public y1 f6146d;

    /* renamed from: e  reason: collision with root package name */
    public y1 f6147e;

    /* renamed from: f  reason: collision with root package name */
    public y1 f6148f;

    /* renamed from: g  reason: collision with root package name */
    public y1 f6149g;
    public y1 h;

    /* renamed from: i  reason: collision with root package name */
    public final C0581s0 f6150i;

    /* renamed from: j  reason: collision with root package name */
    public int f6151j = 0;

    /* renamed from: k  reason: collision with root package name */
    public int f6152k = -1;

    /* renamed from: l  reason: collision with root package name */
    public Typeface f6153l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6154m;

    public C0549h0(TextView textView) {
        this.f6143a = textView;
        this.f6150i = new C0581s0(textView);
    }

    public static y1 c(Context context, C0592y yVar, int i2) {
        ColorStateList i3;
        synchronized (yVar) {
            i3 = yVar.f6263a.i(context, i2);
        }
        if (i3 == null) {
            return null;
        }
        y1 y1Var = new y1();
        y1Var.f6267d = true;
        y1Var.f6264a = i3;
        return y1Var;
    }

    public final void a(Drawable drawable, y1 y1Var) {
        if (drawable != null && y1Var != null) {
            C0592y.d(drawable, y1Var, this.f6143a.getDrawableState());
        }
    }

    public final void b() {
        y1 y1Var = this.f6144b;
        TextView textView = this.f6143a;
        if (!(y1Var == null && this.f6145c == null && this.f6146d == null && this.f6147e == null)) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f6144b);
            a(compoundDrawables[1], this.f6145c);
            a(compoundDrawables[2], this.f6146d);
            a(compoundDrawables[3], this.f6147e);
        }
        if (this.f6148f != null || this.f6149g != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f6148f);
            a(compoundDrawablesRelative[2], this.f6149g);
        }
    }

    public final ColorStateList d() {
        y1 y1Var = this.h;
        if (y1Var != null) {
            return y1Var.f6264a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        y1 y1Var = this.h;
        if (y1Var != null) {
            return y1Var.f6265b;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:114:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0229  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0236  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0245  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0290  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x02d5  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x030d  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x0314  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x031c  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0321  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x032a  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0330  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0338  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x033d  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x0353  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x0358  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x03be  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x03c5  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x03cc  */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x03db  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x03eb  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x040b  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x0429  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0432  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0437  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x043e  */
    /* JADX WARNING: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0119  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.util.AttributeSet r30, int r31) {
        /*
            r29 = this;
            r0 = r29
            r4 = r30
            r6 = r31
            android.widget.TextView r1 = r0.f6143a
            android.content.Context r8 = r1.getContext()
            n.y r9 = n.C0592y.a()
            int[] r3 = f.C0412a.h
            r10 = 0
            n.A1 r11 = n.A1.e(r8, r4, r3, r6, r10)
            android.content.Context r2 = r1.getContext()
            r7 = 0
            android.content.res.TypedArray r5 = r11.f5931b
            S.C0167x0.saveAttributeDataForStyleable(r1, r2, r3, r4, r5, r6, r7)
            r12 = r1
            android.content.res.TypedArray r1 = r11.f5931b
            r13 = -1
            int r2 = r1.getResourceId(r10, r13)
            r14 = 3
            boolean r3 = r1.hasValue(r14)
            if (r3 == 0) goto L_0x003a
            int r3 = r1.getResourceId(r14, r10)
            n.y1 r3 = c(r8, r9, r3)
            r0.f6144b = r3
        L_0x003a:
            r15 = 1
            boolean r3 = r1.hasValue(r15)
            if (r3 == 0) goto L_0x004b
            int r3 = r1.getResourceId(r15, r10)
            n.y1 r3 = c(r8, r9, r3)
            r0.f6145c = r3
        L_0x004b:
            r3 = 4
            boolean r5 = r1.hasValue(r3)
            if (r5 == 0) goto L_0x005c
            int r5 = r1.getResourceId(r3, r10)
            n.y1 r5 = c(r8, r9, r5)
            r0.f6146d = r5
        L_0x005c:
            r5 = 2
            boolean r7 = r1.hasValue(r5)
            if (r7 == 0) goto L_0x006d
            int r7 = r1.getResourceId(r5, r10)
            n.y1 r7 = c(r8, r9, r7)
            r0.f6147e = r7
        L_0x006d:
            r7 = 5
            boolean r16 = r1.hasValue(r7)
            if (r16 == 0) goto L_0x007e
            int r5 = r1.getResourceId(r7, r10)
            n.y1 r5 = c(r8, r9, r5)
            r0.f6148f = r5
        L_0x007e:
            r5 = 6
            boolean r17 = r1.hasValue(r5)
            if (r17 == 0) goto L_0x008f
            int r1 = r1.getResourceId(r5, r10)
            n.y1 r1 = c(r8, r9, r1)
            r0.f6149g = r1
        L_0x008f:
            r11.recycle()
            android.text.method.TransformationMethod r1 = r12.getTransformationMethod()
            boolean r1 = r1 instanceof android.text.method.PasswordTransformationMethod
            int[] r11 = f.C0412a.f5178y
            r5 = 23
            r15 = 14
            if (r2 == r13) goto L_0x011e
            n.A1 r7 = new n.A1
            android.content.res.TypedArray r2 = r8.obtainStyledAttributes(r2, r11)
            r7.<init>(r8, r2)
            if (r1 != 0) goto L_0x00ba
            boolean r23 = r2.hasValue(r15)
            if (r23 == 0) goto L_0x00ba
            boolean r23 = r2.getBoolean(r15, r10)
            r24 = r23
            r23 = 1
            goto L_0x00be
        L_0x00ba:
            r23 = 0
            r24 = 0
        L_0x00be:
            r0.m(r8, r7)
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 >= r5) goto L_0x00f3
            boolean r25 = r2.hasValue(r14)
            if (r25 == 0) goto L_0x00d0
            android.content.res.ColorStateList r25 = r7.a(r14)
            goto L_0x00d2
        L_0x00d0:
            r25 = 0
        L_0x00d2:
            boolean r26 = r2.hasValue(r3)
            if (r26 == 0) goto L_0x00de
            android.content.res.ColorStateList r26 = r7.a(r3)
        L_0x00dc:
            r3 = 5
            goto L_0x00e1
        L_0x00de:
            r26 = 0
            goto L_0x00dc
        L_0x00e1:
            boolean r21 = r2.hasValue(r3)
            if (r21 == 0) goto L_0x00ee
            android.content.res.ColorStateList r27 = r7.a(r3)
            r3 = 15
            goto L_0x00fa
        L_0x00ee:
            r3 = 15
        L_0x00f0:
            r27 = 0
            goto L_0x00fa
        L_0x00f3:
            r3 = 15
            r25 = 0
            r26 = 0
            goto L_0x00f0
        L_0x00fa:
            boolean r20 = r2.hasValue(r3)
            if (r20 == 0) goto L_0x0107
            java.lang.String r28 = r2.getString(r3)
        L_0x0104:
            r3 = 26
            goto L_0x010a
        L_0x0107:
            r28 = 0
            goto L_0x0104
        L_0x010a:
            if (r13 < r3) goto L_0x0119
            r3 = 13
            boolean r13 = r2.hasValue(r3)
            if (r13 == 0) goto L_0x0119
            java.lang.String r2 = r2.getString(r3)
            goto L_0x011a
        L_0x0119:
            r2 = 0
        L_0x011a:
            r7.recycle()
            goto L_0x012b
        L_0x011e:
            r2 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
        L_0x012b:
            n.A1 r3 = new n.A1
            android.content.res.TypedArray r7 = r8.obtainStyledAttributes(r4, r11, r6, r10)
            r3.<init>(r8, r7)
            if (r1 != 0) goto L_0x0142
            boolean r11 = r7.hasValue(r15)
            if (r11 == 0) goto L_0x0142
            boolean r24 = r7.getBoolean(r15, r10)
            r23 = 1
        L_0x0142:
            r11 = r24
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 >= r5) goto L_0x0168
            boolean r5 = r7.hasValue(r14)
            if (r5 == 0) goto L_0x0152
            android.content.res.ColorStateList r25 = r3.a(r14)
        L_0x0152:
            r5 = 4
            boolean r15 = r7.hasValue(r5)
            if (r15 == 0) goto L_0x015d
            android.content.res.ColorStateList r26 = r3.a(r5)
        L_0x015d:
            r15 = 5
            boolean r21 = r7.hasValue(r15)
            if (r21 == 0) goto L_0x0168
            android.content.res.ColorStateList r27 = r3.a(r15)
        L_0x0168:
            r5 = r25
            r15 = r26
            r14 = r27
            r10 = 15
            boolean r20 = r7.hasValue(r10)
            if (r20 == 0) goto L_0x017a
            java.lang.String r28 = r7.getString(r10)
        L_0x017a:
            r19 = r1
            r10 = r28
            r1 = 26
            if (r13 < r1) goto L_0x018f
            r1 = 13
            boolean r22 = r7.hasValue(r1)
            if (r22 == 0) goto L_0x0191
            java.lang.String r2 = r7.getString(r1)
            goto L_0x0191
        L_0x018f:
            r1 = 13
        L_0x0191:
            r1 = 28
            if (r13 < r1) goto L_0x01aa
            r1 = 0
            boolean r25 = r7.hasValue(r1)
            if (r25 == 0) goto L_0x01aa
            r26 = r9
            r9 = -1
            int r7 = r7.getDimensionPixelSize(r1, r9)
            if (r7 != 0) goto L_0x01ac
            r7 = 0
            r12.setTextSize(r1, r7)
            goto L_0x01ac
        L_0x01aa:
            r26 = r9
        L_0x01ac:
            r0.m(r8, r3)
            r3.recycle()
            if (r5 == 0) goto L_0x01b7
            r12.setTextColor(r5)
        L_0x01b7:
            if (r15 == 0) goto L_0x01bc
            r12.setHintTextColor(r15)
        L_0x01bc:
            if (r14 == 0) goto L_0x01c1
            r12.setLinkTextColor(r14)
        L_0x01c1:
            if (r19 != 0) goto L_0x01c8
            if (r23 == 0) goto L_0x01c8
            r12.setAllCaps(r11)
        L_0x01c8:
            android.graphics.Typeface r1 = r0.f6153l
            if (r1 == 0) goto L_0x01da
            int r3 = r0.f6152k
            r9 = -1
            if (r3 != r9) goto L_0x01d7
            int r3 = r0.f6151j
            r12.setTypeface(r1, r3)
            goto L_0x01da
        L_0x01d7:
            r12.setTypeface(r1)
        L_0x01da:
            if (r2 == 0) goto L_0x01df
            n.C0543f0.d(r12, r2)
        L_0x01df:
            if (r10 == 0) goto L_0x01ec
            r1 = 24
            if (r13 < r1) goto L_0x01ee
            android.os.LocaleList r1 = n.C0540e0.a(r10)
            n.C0540e0.b(r12, r1)
        L_0x01ec:
            r9 = 0
            goto L_0x01fe
        L_0x01ee:
            java.lang.String r1 = ","
            java.lang.String[] r1 = r10.split(r1)
            r9 = 0
            r1 = r1[r9]
            java.util.Locale r1 = n.C0537d0.a(r1)
            r12.setTextLocale(r1)
        L_0x01fe:
            int[] r3 = f.C0412a.f5162i
            n.s0 r10 = r0.f6150i
            android.content.Context r11 = r10.f6195j
            android.content.res.TypedArray r5 = r11.obtainStyledAttributes(r4, r3, r6, r9)
            android.widget.TextView r1 = r10.f6194i
            android.content.Context r2 = r1.getContext()
            r7 = 0
            r13 = 5
            r14 = 4
            r15 = 2
            S.C0167x0.saveAttributeDataForStyleable(r1, r2, r3, r4, r5, r6, r7)
            boolean r1 = r5.hasValue(r13)
            if (r1 == 0) goto L_0x0221
            int r1 = r5.getInt(r13, r9)
            r10.f6187a = r1
        L_0x0221:
            boolean r1 = r5.hasValue(r14)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 == 0) goto L_0x022e
            float r1 = r5.getDimension(r14, r2)
            goto L_0x0230
        L_0x022e:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x0230:
            boolean r6 = r5.hasValue(r15)
            if (r6 == 0) goto L_0x023c
            float r6 = r5.getDimension(r15, r2)
        L_0x023a:
            r7 = 1
            goto L_0x023f
        L_0x023c:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x023a
        L_0x023f:
            boolean r9 = r5.hasValue(r7)
            if (r9 == 0) goto L_0x024b
            float r9 = r5.getDimension(r7, r2)
        L_0x0249:
            r7 = 3
            goto L_0x024e
        L_0x024b:
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x0249
        L_0x024e:
            boolean r14 = r5.hasValue(r7)
            r31 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r14 == 0) goto L_0x0287
            r14 = 0
            int r2 = r5.getResourceId(r7, r14)
            if (r2 <= 0) goto L_0x0287
            android.content.res.Resources r7 = r5.getResources()
            android.content.res.TypedArray r2 = r7.obtainTypedArray(r2)
            int r7 = r2.length()
            int[] r14 = new int[r7]
            if (r7 <= 0) goto L_0x0284
            r13 = 0
        L_0x026e:
            if (r13 >= r7) goto L_0x027b
            r15 = -1
            int r18 = r2.getDimensionPixelSize(r13, r15)
            r14[r13] = r18
            int r13 = r13 + 1
            r15 = 2
            goto L_0x026e
        L_0x027b:
            int[] r7 = n.C0581s0.b(r14)
            r10.f6192f = r7
            r10.i()
        L_0x0284:
            r2.recycle()
        L_0x0287:
            r5.recycle()
            boolean r2 = r10.j()
            if (r2 == 0) goto L_0x02c5
            int r2 = r10.f6187a
            r7 = 1
            if (r2 != r7) goto L_0x02c8
            boolean r2 = r10.f6193g
            if (r2 != 0) goto L_0x02c1
            android.content.res.Resources r2 = r11.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r5 = (r6 > r31 ? 1 : (r6 == r31 ? 0 : -1))
            if (r5 != 0) goto L_0x02ad
            r5 = 1094713344(0x41400000, float:12.0)
            r15 = 2
            float r6 = android.util.TypedValue.applyDimension(r15, r5, r2)
            goto L_0x02ae
        L_0x02ad:
            r15 = 2
        L_0x02ae:
            int r5 = (r9 > r31 ? 1 : (r9 == r31 ? 0 : -1))
            if (r5 != 0) goto L_0x02b8
            r5 = 1121976320(0x42e00000, float:112.0)
            float r9 = android.util.TypedValue.applyDimension(r15, r5, r2)
        L_0x02b8:
            int r2 = (r1 > r31 ? 1 : (r1 == r31 ? 0 : -1))
            if (r2 != 0) goto L_0x02be
            r1 = 1065353216(0x3f800000, float:1.0)
        L_0x02be:
            r10.k(r6, r9, r1)
        L_0x02c1:
            r10.h()
            goto L_0x02c8
        L_0x02c5:
            r14 = 0
            r10.f6187a = r14
        L_0x02c8:
            boolean r1 = n.R1.f6032c
            if (r1 == 0) goto L_0x02f9
            int r1 = r10.f6187a
            if (r1 == 0) goto L_0x02f9
            int[] r1 = r10.f6192f
            int r2 = r1.length
            if (r2 <= 0) goto L_0x02f9
            int r2 = n.C0543f0.a(r12)
            float r2 = (float) r2
            int r2 = (r2 > r31 ? 1 : (r2 == r31 ? 0 : -1))
            if (r2 == 0) goto L_0x02f5
            float r1 = r10.f6190d
            int r1 = java.lang.Math.round(r1)
            float r2 = r10.f6191e
            int r2 = java.lang.Math.round(r2)
            float r5 = r10.f6189c
            int r5 = java.lang.Math.round(r5)
            r14 = 0
            n.C0543f0.b(r12, r1, r2, r5, r14)
            goto L_0x02f9
        L_0x02f5:
            r14 = 0
            n.C0543f0.c(r12, r1, r14)
        L_0x02f9:
            n.A1 r1 = new n.A1
            android.content.res.TypedArray r2 = r8.obtainStyledAttributes(r4, r3)
            r1.<init>(r8, r2)
            r3 = 8
            r9 = -1
            int r3 = r2.getResourceId(r3, r9)
            r4 = r26
            if (r3 == r9) goto L_0x0314
            android.graphics.drawable.Drawable r7 = r4.b(r8, r3)
        L_0x0311:
            r3 = 13
            goto L_0x0316
        L_0x0314:
            r7 = 0
            goto L_0x0311
        L_0x0316:
            int r3 = r2.getResourceId(r3, r9)
            if (r3 == r9) goto L_0x0321
            android.graphics.drawable.Drawable r3 = r4.b(r8, r3)
            goto L_0x0322
        L_0x0321:
            r3 = 0
        L_0x0322:
            r5 = 9
            int r5 = r2.getResourceId(r5, r9)
            if (r5 == r9) goto L_0x0330
            android.graphics.drawable.Drawable r5 = r4.b(r8, r5)
        L_0x032e:
            r6 = 6
            goto L_0x0332
        L_0x0330:
            r5 = 0
            goto L_0x032e
        L_0x0332:
            int r6 = r2.getResourceId(r6, r9)
            if (r6 == r9) goto L_0x033d
            android.graphics.drawable.Drawable r6 = r4.b(r8, r6)
            goto L_0x033e
        L_0x033d:
            r6 = 0
        L_0x033e:
            r10 = 10
            int r10 = r2.getResourceId(r10, r9)
            if (r10 == r9) goto L_0x034b
            android.graphics.drawable.Drawable r10 = r4.b(r8, r10)
            goto L_0x034c
        L_0x034b:
            r10 = 0
        L_0x034c:
            r11 = 7
            int r11 = r2.getResourceId(r11, r9)
            if (r11 == r9) goto L_0x0358
            android.graphics.drawable.Drawable r4 = r4.b(r8, r11)
            goto L_0x0359
        L_0x0358:
            r4 = 0
        L_0x0359:
            if (r10 != 0) goto L_0x03b0
            if (r4 == 0) goto L_0x035e
            goto L_0x03b0
        L_0x035e:
            if (r7 != 0) goto L_0x0366
            if (r3 != 0) goto L_0x0366
            if (r5 != 0) goto L_0x0366
            if (r6 == 0) goto L_0x03d3
        L_0x0366:
            android.graphics.drawable.Drawable[] r4 = r12.getCompoundDrawablesRelative()
            r25 = 0
            r8 = r4[r25]
            if (r8 != 0) goto L_0x0376
            r16 = 2
            r9 = r4[r16]
            if (r9 == 0) goto L_0x0379
        L_0x0376:
            r24 = 3
            goto L_0x039b
        L_0x0379:
            android.graphics.drawable.Drawable[] r4 = r12.getCompoundDrawables()
            if (r7 == 0) goto L_0x0380
            goto L_0x0382
        L_0x0380:
            r7 = r4[r25]
        L_0x0382:
            if (r3 == 0) goto L_0x0385
            goto L_0x0389
        L_0x0385:
            r17 = 1
            r3 = r4[r17]
        L_0x0389:
            if (r5 == 0) goto L_0x038c
            goto L_0x0390
        L_0x038c:
            r16 = 2
            r5 = r4[r16]
        L_0x0390:
            if (r6 == 0) goto L_0x0393
            goto L_0x0397
        L_0x0393:
            r24 = 3
            r6 = r4[r24]
        L_0x0397:
            r12.setCompoundDrawablesWithIntrinsicBounds(r7, r3, r5, r6)
            goto L_0x03d3
        L_0x039b:
            if (r3 == 0) goto L_0x039e
            goto L_0x03a2
        L_0x039e:
            r17 = 1
            r3 = r4[r17]
        L_0x03a2:
            if (r6 == 0) goto L_0x03a7
        L_0x03a4:
            r16 = 2
            goto L_0x03aa
        L_0x03a7:
            r6 = r4[r24]
            goto L_0x03a4
        L_0x03aa:
            r4 = r4[r16]
            r12.setCompoundDrawablesRelativeWithIntrinsicBounds(r8, r3, r4, r6)
            goto L_0x03d3
        L_0x03b0:
            android.graphics.drawable.Drawable[] r5 = r12.getCompoundDrawablesRelative()
            if (r10 == 0) goto L_0x03b7
            goto L_0x03bb
        L_0x03b7:
            r25 = 0
            r10 = r5[r25]
        L_0x03bb:
            if (r3 == 0) goto L_0x03be
            goto L_0x03c2
        L_0x03be:
            r17 = 1
            r3 = r5[r17]
        L_0x03c2:
            if (r4 == 0) goto L_0x03c5
            goto L_0x03c9
        L_0x03c5:
            r16 = 2
            r4 = r5[r16]
        L_0x03c9:
            if (r6 == 0) goto L_0x03cc
            goto L_0x03d0
        L_0x03cc:
            r24 = 3
            r6 = r5[r24]
        L_0x03d0:
            r12.setCompoundDrawablesRelativeWithIntrinsicBounds(r10, r3, r4, r6)
        L_0x03d3:
            r3 = 11
            boolean r4 = r2.hasValue(r3)
            if (r4 == 0) goto L_0x03e2
            android.content.res.ColorStateList r3 = r1.a(r3)
            Y.C.setCompoundDrawableTintList(r12, r3)
        L_0x03e2:
            r3 = 12
            boolean r4 = r2.hasValue(r3)
            r9 = -1
            if (r4 == 0) goto L_0x03f7
            int r3 = r2.getInt(r3, r9)
            r4 = 0
            android.graphics.PorterDuff$Mode r3 = n.C0595z0.c(r3, r4)
            Y.C.setCompoundDrawableTintMode(r12, r3)
        L_0x03f7:
            r3 = 15
            int r3 = r2.getDimensionPixelSize(r3, r9)
            r4 = 18
            int r4 = r2.getDimensionPixelSize(r4, r9)
            r5 = 19
            boolean r6 = r2.hasValue(r5)
            if (r6 == 0) goto L_0x0429
            android.util.TypedValue r6 = r2.peekValue(r5)
            if (r6 == 0) goto L_0x0421
            int r7 = r6.type
            r13 = 5
            if (r7 != r13) goto L_0x0421
            int r2 = r6.data
            r9 = r2 & 15
            float r2 = android.util.TypedValue.complexToFloat(r2)
            r5 = r9
            r9 = -1
            goto L_0x042d
        L_0x0421:
            r9 = -1
            int r2 = r2.getDimensionPixelSize(r5, r9)
            float r2 = (float) r2
        L_0x0427:
            r5 = -1
            goto L_0x042d
        L_0x0429:
            r9 = -1
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x0427
        L_0x042d:
            r1.recycle()
            if (r3 == r9) goto L_0x0435
            Y.C.setFirstBaselineToTopHeight(r12, r3)
        L_0x0435:
            if (r4 == r9) goto L_0x043a
            Y.C.setLastBaselineToBottomHeight(r12, r4)
        L_0x043a:
            int r1 = (r2 > r31 ? 1 : (r2 == r31 ? 0 : -1))
            if (r1 == 0) goto L_0x0448
            if (r5 != r9) goto L_0x0445
            int r1 = (int) r2
            Y.C.setLineHeight(r12, r1)
            return
        L_0x0445:
            Y.C.setLineHeight(r12, r5, r2)
        L_0x0448:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C0549h0.f(android.util.AttributeSet, int):void");
    }

    public final void g(Context context, int i2) {
        String string;
        ColorStateList a3;
        ColorStateList a4;
        ColorStateList a5;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, C0412a.f5178y);
        A1 a12 = new A1(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f6143a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            if (obtainStyledAttributes.hasValue(3) && (a5 = a12.a(3)) != null) {
                textView.setTextColor(a5);
            }
            if (obtainStyledAttributes.hasValue(5) && (a4 = a12.a(5)) != null) {
                textView.setLinkTextColor(a4);
            }
            if (obtainStyledAttributes.hasValue(4) && (a3 = a12.a(4)) != null) {
                textView.setHintTextColor(a3);
            }
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m(context, a12);
        if (i3 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            C0543f0.d(textView, string);
        }
        a12.recycle();
        Typeface typeface = this.f6153l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f6151j);
        }
    }

    public final void h(int i2, int i3, int i4, int i5) {
        C0581s0 s0Var = this.f6150i;
        if (s0Var.j()) {
            DisplayMetrics displayMetrics = s0Var.f6195j.getResources().getDisplayMetrics();
            s0Var.k(TypedValue.applyDimension(i5, (float) i2, displayMetrics), TypedValue.applyDimension(i5, (float) i3, displayMetrics), TypedValue.applyDimension(i5, (float) i4, displayMetrics));
            if (s0Var.h()) {
                s0Var.a();
            }
        }
    }

    public final void i(int[] iArr, int i2) {
        C0581s0 s0Var = this.f6150i;
        if (s0Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i2 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = s0Var.f6195j.getResources().getDisplayMetrics();
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr2[i3] = Math.round(TypedValue.applyDimension(i2, (float) iArr[i3], displayMetrics));
                    }
                }
                s0Var.f6192f = C0581s0.b(iArr2);
                if (!s0Var.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                s0Var.f6193g = false;
            }
            if (s0Var.h()) {
                s0Var.a();
            }
        }
    }

    public final void j(int i2) {
        C0581s0 s0Var = this.f6150i;
        if (!s0Var.j()) {
            return;
        }
        if (i2 == 0) {
            s0Var.f6187a = 0;
            s0Var.f6190d = -1.0f;
            s0Var.f6191e = -1.0f;
            s0Var.f6189c = -1.0f;
            s0Var.f6192f = new int[0];
            s0Var.f6188b = false;
        } else if (i2 == 1) {
            DisplayMetrics displayMetrics = s0Var.f6195j.getResources().getDisplayMetrics();
            s0Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (s0Var.h()) {
                s0Var.a();
            }
        } else {
            throw new IllegalArgumentException(c.h(i2, "Unknown auto-size text type: "));
        }
    }

    public final void k(ColorStateList colorStateList) {
        boolean z2;
        if (this.h == null) {
            this.h = new y1();
        }
        y1 y1Var = this.h;
        y1Var.f6264a = colorStateList;
        if (colorStateList != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        y1Var.f6267d = z2;
        this.f6144b = y1Var;
        this.f6145c = y1Var;
        this.f6146d = y1Var;
        this.f6147e = y1Var;
        this.f6148f = y1Var;
        this.f6149g = y1Var;
    }

    public final void l(PorterDuff.Mode mode) {
        boolean z2;
        if (this.h == null) {
            this.h = new y1();
        }
        y1 y1Var = this.h;
        y1Var.f6265b = mode;
        if (mode != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        y1Var.f6266c = z2;
        this.f6144b = y1Var;
        this.f6145c = y1Var;
        this.f6146d = y1Var;
        this.f6147e = y1Var;
        this.f6148f = y1Var;
        this.f6149g = y1Var;
    }

    public final void m(Context context, A1 a12) {
        String string;
        boolean z2;
        boolean z3;
        int i2 = this.f6151j;
        TypedArray typedArray = a12.f5931b;
        this.f6151j = typedArray.getInt(2, i2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int i4 = typedArray.getInt(11, -1);
            this.f6152k = i4;
            if (i4 != -1) {
                this.f6151j &= 2;
            }
        }
        int i5 = 10;
        boolean z4 = false;
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.f6153l = null;
            if (typedArray.hasValue(12)) {
                i5 = 12;
            }
            int i6 = this.f6152k;
            int i7 = this.f6151j;
            if (!context.isRestricted()) {
                try {
                    Typeface d3 = a12.d(i5, this.f6151j, new C0531b0(this, i6, i7, new WeakReference(this.f6143a)));
                    if (d3 != null) {
                        if (i3 < 28 || this.f6152k == -1) {
                            this.f6153l = d3;
                        } else {
                            Typeface create = Typeface.create(d3, 0);
                            int i8 = this.f6152k;
                            if ((this.f6151j & 2) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.f6153l = C0546g0.a(create, i8, z3);
                        }
                    }
                    if (this.f6153l == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.f6154m = z2;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f6153l == null && (string = typedArray.getString(i5)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f6152k == -1) {
                    this.f6153l = Typeface.create(string, this.f6151j);
                    return;
                }
                Typeface create2 = Typeface.create(string, 0);
                int i9 = this.f6152k;
                if ((this.f6151j & 2) != 0) {
                    z4 = true;
                }
                this.f6153l = C0546g0.a(create2, i9, z4);
            }
        } else if (typedArray.hasValue(1)) {
            this.f6154m = false;
            int i10 = typedArray.getInt(1, 1);
            if (i10 == 1) {
                this.f6153l = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f6153l = Typeface.SERIF;
            } else if (i10 == 3) {
                this.f6153l = Typeface.MONOSPACE;
            }
        }
    }
}
