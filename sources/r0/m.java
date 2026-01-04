package r0;

import J.b;
import J.d;
import K.g;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

public final class m extends p {

    /* renamed from: d  reason: collision with root package name */
    public d f6755d;

    /* renamed from: e  reason: collision with root package name */
    public float f6756e;

    /* renamed from: f  reason: collision with root package name */
    public d f6757f;

    /* renamed from: g  reason: collision with root package name */
    public float f6758g;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public float f6759i;

    /* renamed from: j  reason: collision with root package name */
    public float f6760j;

    /* renamed from: k  reason: collision with root package name */
    public float f6761k;

    /* renamed from: l  reason: collision with root package name */
    public Paint.Cap f6762l;

    /* renamed from: m  reason: collision with root package name */
    public Paint.Join f6763m;

    /* renamed from: n  reason: collision with root package name */
    public float f6764n;

    public final boolean a() {
        if (this.f6757f.b() || this.f6755d.b()) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(int[] r7) {
        /*
            r6 = this;
            J.d r0 = r6.f6757f
            boolean r1 = r0.b()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001c
            android.content.res.ColorStateList r1 = r0.f1142b
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r7, r4)
            int r4 = r0.f1143c
            if (r1 == r4) goto L_0x001c
            r0.f1143c = r1
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            J.d r1 = r6.f6755d
            boolean r4 = r1.b()
            if (r4 == 0) goto L_0x0036
            android.content.res.ColorStateList r4 = r1.f1142b
            int r5 = r4.getDefaultColor()
            int r7 = r4.getColorForState(r7, r5)
            int r4 = r1.f1143c
            if (r7 == r4) goto L_0x0036
            r1.f1143c = r7
            r2 = 1
        L_0x0036:
            r7 = r0 | r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.m.b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.h;
    }

    public int getFillColor() {
        return this.f6757f.f1143c;
    }

    public float getStrokeAlpha() {
        return this.f6758g;
    }

    public int getStrokeColor() {
        return this.f6755d.f1143c;
    }

    public float getStrokeWidth() {
        return this.f6756e;
    }

    public float getTrimPathEnd() {
        return this.f6760j;
    }

    public float getTrimPathOffset() {
        return this.f6761k;
    }

    public float getTrimPathStart() {
        return this.f6759i;
    }

    public void inflate(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
        int i2;
        TypedArray h2 = b.h(resources, theme, attributeSet, C0694a.f6730c);
        if (b.d(xmlPullParser, "pathData")) {
            boolean z2 = false;
            String string = h2.getString(0);
            if (string != null) {
                this.f6776b = string;
            }
            String string2 = h2.getString(2);
            if (string2 != null) {
                this.f6775a = g.c(string2);
            }
            this.f6757f = b.a(h2, xmlPullParser, theme, "fillColor", 1);
            float f2 = this.h;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                f2 = h2.getFloat(12, f2);
            }
            this.h = f2;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                z2 = true;
            }
            int i3 = -1;
            if (!z2) {
                i2 = -1;
            } else {
                i2 = h2.getInt(8, -1);
            }
            Paint.Cap cap = this.f6762l;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else if (i2 == 2) {
                cap = Paint.Cap.SQUARE;
            }
            this.f6762l = cap;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                i3 = h2.getInt(9, -1);
            }
            Paint.Join join = this.f6763m;
            if (i3 == 0) {
                join = Paint.Join.MITER;
            } else if (i3 == 1) {
                join = Paint.Join.ROUND;
            } else if (i3 == 2) {
                join = Paint.Join.BEVEL;
            }
            this.f6763m = join;
            float f3 = this.f6764n;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                f3 = h2.getFloat(10, f3);
            }
            this.f6764n = f3;
            this.f6755d = b.a(h2, xmlPullParser, theme, "strokeColor", 3);
            float f4 = this.f6758g;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                f4 = h2.getFloat(11, f4);
            }
            this.f6758g = f4;
            float f5 = this.f6756e;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                f5 = h2.getFloat(4, f5);
            }
            this.f6756e = f5;
            float f6 = this.f6760j;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                f6 = h2.getFloat(6, f6);
            }
            this.f6760j = f6;
            float f7 = this.f6761k;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                f7 = h2.getFloat(7, f7);
            }
            this.f6761k = f7;
            float f8 = this.f6759i;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                f8 = h2.getFloat(5, f8);
            }
            this.f6759i = f8;
            int i4 = this.f6777c;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                i4 = h2.getInt(13, i4);
            }
            this.f6777c = i4;
        }
        h2.recycle();
    }

    public void setFillAlpha(float f2) {
        this.h = f2;
    }

    public void setFillColor(int i2) {
        this.f6757f.setColor(i2);
    }

    public void setStrokeAlpha(float f2) {
        this.f6758g = f2;
    }

    public void setStrokeColor(int i2) {
        this.f6755d.setColor(i2);
    }

    public void setStrokeWidth(float f2) {
        this.f6756e = f2;
    }

    public void setTrimPathEnd(float f2) {
        this.f6760j = f2;
    }

    public void setTrimPathOffset(float f2) {
        this.f6761k = f2;
    }

    public void setTrimPathStart(float f2) {
        this.f6759i = f2;
    }

    public void applyTheme(Resources.Theme theme) {
    }
}
