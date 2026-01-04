package C;

import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;

public final class N {

    /* renamed from: E  reason: collision with root package name */
    public static final float[][] f450E = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: F  reason: collision with root package name */
    public static final float[][] f451F = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: A  reason: collision with root package name */
    public final float f452A;

    /* renamed from: B  reason: collision with root package name */
    public final float f453B;

    /* renamed from: C  reason: collision with root package name */
    public final int f454C;

    /* renamed from: D  reason: collision with root package name */
    public final int f455D;

    /* renamed from: a  reason: collision with root package name */
    public final int f456a;

    /* renamed from: b  reason: collision with root package name */
    public final int f457b;

    /* renamed from: c  reason: collision with root package name */
    public int f458c;

    /* renamed from: d  reason: collision with root package name */
    public int f459d;

    /* renamed from: e  reason: collision with root package name */
    public final int f460e;

    /* renamed from: f  reason: collision with root package name */
    public final int f461f;

    /* renamed from: g  reason: collision with root package name */
    public float f462g;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public final int f463i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f464j;

    /* renamed from: k  reason: collision with root package name */
    public float f465k;

    /* renamed from: l  reason: collision with root package name */
    public float f466l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f467m;

    /* renamed from: n  reason: collision with root package name */
    public final float[] f468n;

    /* renamed from: o  reason: collision with root package name */
    public final int[] f469o;

    /* renamed from: p  reason: collision with root package name */
    public float f470p;

    /* renamed from: q  reason: collision with root package name */
    public float f471q;

    /* renamed from: r  reason: collision with root package name */
    public final H f472r;

    /* renamed from: s  reason: collision with root package name */
    public float f473s;

    /* renamed from: t  reason: collision with root package name */
    public float f474t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f475u;

    /* renamed from: v  reason: collision with root package name */
    public final float f476v;

    /* renamed from: w  reason: collision with root package name */
    public final int f477w;

    /* renamed from: x  reason: collision with root package name */
    public final float f478x;

    /* renamed from: y  reason: collision with root package name */
    public final float f479y;

    /* renamed from: z  reason: collision with root package name */
    public final float f480z;

    public N(Context context, H h2, XmlResourceParser xmlResourceParser) {
        this.f456a = 0;
        this.f457b = 0;
        this.f458c = 0;
        this.f459d = -1;
        this.f460e = -1;
        this.f461f = -1;
        this.f462g = 0.5f;
        this.h = 0.5f;
        this.f463i = -1;
        this.f464j = false;
        this.f465k = 0.0f;
        this.f466l = 1.0f;
        this.f467m = false;
        this.f468n = new float[2];
        this.f469o = new int[2];
        this.f473s = 4.0f;
        this.f474t = 1.2f;
        this.f475u = true;
        this.f476v = 1.0f;
        this.f477w = 0;
        this.f478x = 10.0f;
        this.f479y = 10.0f;
        this.f480z = 1.0f;
        this.f452A = Float.NaN;
        this.f453B = Float.NaN;
        this.f454C = 0;
        this.f455D = 0;
        this.f472r = h2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h.f743r);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 16) {
                this.f459d = obtainStyledAttributes.getResourceId(index, this.f459d);
            } else if (index == 17) {
                int i3 = obtainStyledAttributes.getInt(index, this.f456a);
                this.f456a = i3;
                float[] fArr = f450E[i3];
                this.h = fArr[0];
                this.f462g = fArr[1];
            } else if (index == 1) {
                int i4 = obtainStyledAttributes.getInt(index, this.f457b);
                this.f457b = i4;
                if (i4 < 6) {
                    float[] fArr2 = f451F[i4];
                    this.f465k = fArr2[0];
                    this.f466l = fArr2[1];
                } else {
                    this.f466l = Float.NaN;
                    this.f465k = Float.NaN;
                    this.f464j = true;
                }
            } else if (index == 6) {
                this.f473s = obtainStyledAttributes.getFloat(index, this.f473s);
            } else if (index == 5) {
                this.f474t = obtainStyledAttributes.getFloat(index, this.f474t);
            } else if (index == 7) {
                this.f475u = obtainStyledAttributes.getBoolean(index, this.f475u);
            } else if (index == 2) {
                this.f476v = obtainStyledAttributes.getFloat(index, this.f476v);
            } else if (index == 3) {
                this.f478x = obtainStyledAttributes.getFloat(index, this.f478x);
            } else if (index == 18) {
                this.f460e = obtainStyledAttributes.getResourceId(index, this.f460e);
            } else if (index == 9) {
                this.f458c = obtainStyledAttributes.getInt(index, this.f458c);
            } else if (index == 8) {
                this.f477w = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == 4) {
                this.f461f = obtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 10) {
                this.f463i = obtainStyledAttributes.getResourceId(index, this.f463i);
            } else if (index == 12) {
                this.f479y = obtainStyledAttributes.getFloat(index, this.f479y);
            } else if (index == 13) {
                this.f480z = obtainStyledAttributes.getFloat(index, this.f480z);
            } else if (index == 14) {
                this.f452A = obtainStyledAttributes.getFloat(index, this.f452A);
            } else if (index == 15) {
                this.f453B = obtainStyledAttributes.getFloat(index, this.f453B);
            } else if (index == 11) {
                this.f454C = obtainStyledAttributes.getInt(index, this.f454C);
            } else if (index == 0) {
                this.f455D = obtainStyledAttributes.getInt(index, this.f455D);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i2 = this.f461f;
        if (i2 == -1 || (findViewById = viewGroup.findViewById(i2)) == null) {
            return null;
        }
        rectF.set((float) findViewById.getLeft(), (float) findViewById.getTop(), (float) findViewById.getRight(), (float) findViewById.getBottom());
        return rectF;
    }

    public final RectF b(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i2 = this.f460e;
        if (i2 == -1 || (findViewById = viewGroup.findViewById(i2)) == null) {
            return null;
        }
        rectF.set((float) findViewById.getLeft(), (float) findViewById.getTop(), (float) findViewById.getRight(), (float) findViewById.getBottom());
        return rectF;
    }

    public void setAnchorId(int i2) {
        this.f459d = i2;
    }

    public void setMaxAcceleration(float f2) {
        this.f474t = f2;
    }

    public void setMaxVelocity(float f2) {
        this.f473s = f2;
    }

    public void setRTL(boolean z2) {
        float[][] fArr = f450E;
        float[][] fArr2 = f451F;
        if (z2) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f456a];
        this.h = fArr3[0];
        this.f462g = fArr3[1];
        int i2 = this.f457b;
        if (i2 < 6) {
            float[] fArr4 = fArr2[i2];
            this.f465k = fArr4[0];
            this.f466l = fArr4[1];
        }
    }

    public void setTouchAnchorLocation(float f2, float f3) {
        this.h = f2;
        this.f462g = f3;
    }

    public void setTouchUpMode(int i2) {
        this.f458c = i2;
    }

    public final String toString() {
        if (Float.isNaN(this.f465k)) {
            return "rotation";
        }
        return this.f465k + " , " + this.f466l;
    }

    public N(H h2, K k2) {
        this.f457b = 0;
        this.f458c = 0;
        this.f460e = -1;
        this.f461f = -1;
        this.f462g = 0.5f;
        this.h = 0.5f;
        this.f463i = -1;
        this.f464j = false;
        this.f465k = 0.0f;
        this.f466l = 1.0f;
        this.f467m = false;
        this.f468n = new float[2];
        this.f469o = new int[2];
        this.f473s = 4.0f;
        this.f474t = 1.2f;
        this.f475u = true;
        this.f476v = 1.0f;
        this.f477w = 0;
        this.f478x = 10.0f;
        this.f479y = 10.0f;
        this.f480z = 1.0f;
        this.f452A = Float.NaN;
        this.f453B = Float.NaN;
        this.f454C = 0;
        this.f455D = 0;
        this.f472r = h2;
        this.f459d = -1;
        this.f456a = 0;
        float[] fArr = f450E[0];
        this.h = fArr[0];
        this.f462g = fArr[1];
        this.f457b = 0;
        float[] fArr2 = f451F[0];
        this.f465k = fArr2[0];
        this.f466l = fArr2[1];
        this.f473s = 4.0f;
        this.f474t = 1.2f;
        this.f475u = true;
        this.f476v = 1.0f;
        this.f478x = 10.0f;
        this.f460e = -1;
        this.f458c = 0;
        this.f477w = 0;
        this.f461f = -1;
        this.f463i = -1;
        this.f454C = 0;
        this.f479y = Float.NaN;
        this.f480z = 1.0f;
        this.f452A = Float.NaN;
        this.f453B = Float.NaN;
        this.f455D = k2.f448a;
    }
}
