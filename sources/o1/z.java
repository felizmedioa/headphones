package o1;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

public final class z {

    /* renamed from: m  reason: collision with root package name */
    public static final int f6506m;

    /* renamed from: n  reason: collision with root package name */
    public static boolean f6507n;

    /* renamed from: o  reason: collision with root package name */
    public static Constructor f6508o;

    /* renamed from: p  reason: collision with root package name */
    public static TextDirectionHeuristic f6509p;

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f6510a;

    /* renamed from: b  reason: collision with root package name */
    public final TextPaint f6511b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6512c;

    /* renamed from: d  reason: collision with root package name */
    public int f6513d;

    /* renamed from: e  reason: collision with root package name */
    public Layout.Alignment f6514e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f  reason: collision with root package name */
    public int f6515f = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    public float f6516g = 0.0f;
    public float h = 1.0f;

    /* renamed from: i  reason: collision with root package name */
    public int f6517i = f6506m;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6518j = true;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6519k;

    /* renamed from: l  reason: collision with root package name */
    public TextUtils.TruncateAt f6520l = null;

    static {
        int i2;
        if (Build.VERSION.SDK_INT >= 23) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        f6506m = i2;
    }

    public z(CharSequence charSequence, TextPaint textPaint, int i2) {
        this.f6510a = charSequence;
        this.f6511b = textPaint;
        this.f6512c = i2;
        this.f6513d = charSequence.length();
    }

    public final StaticLayout a() {
        char c3;
        boolean z2;
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2;
        if (this.f6510a == null) {
            this.f6510a = "";
        }
        int max = Math.max(0, this.f6512c);
        CharSequence charSequence = this.f6510a;
        int i2 = this.f6515f;
        TextPaint textPaint = this.f6511b;
        if (i2 == 1) {
            c3 = 9;
            charSequence = TextUtils.ellipsize(charSequence, textPaint, (float) max, this.f6520l);
        } else {
            c3 = 9;
        }
        int min = Math.min(charSequence.length(), this.f6513d);
        this.f6513d = min;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            if (this.f6519k && this.f6515f == 1) {
                this.f6514e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder e2 = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
            e2.setAlignment(this.f6514e);
            e2.setIncludePad(this.f6518j);
            if (this.f6519k) {
                textDirectionHeuristic2 = TextDirectionHeuristics.RTL;
            } else {
                textDirectionHeuristic2 = TextDirectionHeuristics.LTR;
            }
            e2.setTextDirection(textDirectionHeuristic2);
            TextUtils.TruncateAt truncateAt = this.f6520l;
            if (truncateAt != null) {
                e2.setEllipsize(truncateAt);
            }
            e2.setMaxLines(this.f6515f);
            float f2 = this.f6516g;
            if (!(f2 == 0.0f && this.h == 1.0f)) {
                e2.setLineSpacing(f2, this.h);
            }
            if (this.f6515f > 1) {
                e2.setHyphenationFrequency(this.f6517i);
            }
            return e2.build();
        }
        if (!f6507n) {
            try {
                if (!this.f6519k || i3 < 23) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                } else {
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                }
                f6509p = textDirectionHeuristic;
                Class[] clsArr = new Class[13];
                clsArr[0] = CharSequence.class;
                Class cls = Integer.TYPE;
                clsArr[1] = cls;
                clsArr[2] = cls;
                clsArr[3] = TextPaint.class;
                clsArr[4] = cls;
                clsArr[5] = Layout.Alignment.class;
                clsArr[6] = TextDirectionHeuristic.class;
                Class cls2 = Float.TYPE;
                clsArr[7] = cls2;
                clsArr[8] = cls2;
                clsArr[c3] = Boolean.TYPE;
                clsArr[10] = TextUtils.TruncateAt.class;
                clsArr[11] = cls;
                clsArr[12] = cls;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(clsArr);
                f6508o = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f6507n = true;
            } catch (Exception e3) {
                throw new y(e3);
            }
        }
        try {
            Constructor constructor = f6508o;
            constructor.getClass();
            Integer valueOf = Integer.valueOf(this.f6513d);
            Integer valueOf2 = Integer.valueOf(max);
            Layout.Alignment alignment = this.f6514e;
            TextDirectionHeuristic textDirectionHeuristic3 = f6509p;
            textDirectionHeuristic3.getClass();
            Float valueOf3 = Float.valueOf(1.0f);
            Float valueOf4 = Float.valueOf(0.0f);
            Boolean valueOf5 = Boolean.valueOf(this.f6518j);
            Integer valueOf6 = Integer.valueOf(max);
            Integer valueOf7 = Integer.valueOf(this.f6515f);
            Object[] objArr = new Object[13];
            objArr[0] = charSequence;
            objArr[1] = 0;
            objArr[2] = valueOf;
            objArr[3] = textPaint;
            objArr[4] = valueOf2;
            objArr[5] = alignment;
            objArr[6] = textDirectionHeuristic3;
            objArr[7] = valueOf3;
            objArr[8] = valueOf4;
            objArr[c3] = valueOf5;
            objArr[10] = null;
            objArr[11] = valueOf6;
            objArr[12] = valueOf7;
            return (StaticLayout) constructor.newInstance(objArr);
        } catch (Exception e4) {
            throw new y(e4);
        }
    }
}
