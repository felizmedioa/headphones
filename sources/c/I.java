package C;

import D.b;
import androidx.constraintlayout.widget.g;
import java.util.LinkedHashMap;
import x.C0775b;
import x.C0779f;

public final class I implements Comparable {

    /* renamed from: s  reason: collision with root package name */
    public static final String[] f391s = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: a  reason: collision with root package name */
    public C0779f f392a;

    /* renamed from: b  reason: collision with root package name */
    public int f393b = 0;

    /* renamed from: c  reason: collision with root package name */
    public float f394c;

    /* renamed from: d  reason: collision with root package name */
    public float f395d;

    /* renamed from: e  reason: collision with root package name */
    public float f396e;

    /* renamed from: f  reason: collision with root package name */
    public float f397f;

    /* renamed from: g  reason: collision with root package name */
    public float f398g;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public float f399i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f400j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public int f401k = -1;

    /* renamed from: l  reason: collision with root package name */
    public int f402l = -1;

    /* renamed from: m  reason: collision with root package name */
    public float f403m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public r f404n = null;

    /* renamed from: o  reason: collision with root package name */
    public LinkedHashMap f405o = new LinkedHashMap();

    /* renamed from: p  reason: collision with root package name */
    public int f406p = 0;

    /* renamed from: q  reason: collision with root package name */
    public double[] f407q = new double[18];

    /* renamed from: r  reason: collision with root package name */
    public double[] f408r = new double[18];

    public static boolean a(float f2, float f3) {
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            if (Float.isNaN(f2) != Float.isNaN(f3)) {
                return true;
            }
            return false;
        } else if (Math.abs(f2 - f3) > 1.0E-6f) {
            return true;
        } else {
            return false;
        }
    }

    public static void e(float f2, float f3, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f8 = (float) dArr[i2];
            double d3 = dArr2[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f4 = f8;
            } else if (i3 == 2) {
                f6 = f8;
            } else if (i3 == 3) {
                f5 = f8;
            } else if (i3 == 4) {
                f7 = f8;
            }
        }
        float f9 = f4 - ((0.0f * f5) / 2.0f);
        float f10 = f6 - ((0.0f * f7) / 2.0f);
        fArr[0] = (((f5 * 1.0f) + f9) * f2) + ((1.0f - f2) * f9) + 0.0f;
        fArr[1] = (((f7 * 1.0f) + f10) * f3) + ((1.0f - f3) * f10) + 0.0f;
    }

    public void applyParameters(g.a aVar) {
        int ordinal;
        this.f392a = C0779f.c(aVar.f2753d.f2828d);
        g.c cVar = aVar.f2753d;
        this.f401k = cVar.f2829e;
        this.f402l = cVar.f2826b;
        this.f399i = cVar.h;
        this.f393b = cVar.f2830f;
        this.f400j = aVar.f2752c.f2841e;
        this.f403m = aVar.f2754e.f2760C;
        for (String str : aVar.f2756g.keySet()) {
            b bVar = (b) aVar.f2756g.get(str);
            if (!(bVar == null || (ordinal = bVar.f706c.ordinal()) == 4 || ordinal == 5 || ordinal == 7)) {
                this.f405o.put(str, bVar);
            }
        }
    }

    public final void b(double d3, int[] iArr, double[] dArr, float[] fArr, int i2) {
        int[] iArr2 = iArr;
        float f2 = this.f396e;
        float f3 = this.f397f;
        float f4 = this.f398g;
        float f5 = this.h;
        for (int i3 = 0; i3 < iArr2.length; i3++) {
            float f6 = (float) dArr[i3];
            int i4 = iArr2[i3];
            if (i4 == 1) {
                f2 = f6;
            } else if (i4 == 2) {
                f3 = f6;
            } else if (i4 == 3) {
                f4 = f6;
            } else if (i4 == 4) {
                f5 = f6;
            }
        }
        r rVar = this.f404n;
        if (rVar != null) {
            float[] fArr2 = new float[2];
            rVar.getCenter(d3, fArr2, new float[2]);
            float f7 = fArr2[0];
            float f8 = fArr2[1];
            double d4 = (double) f7;
            double d5 = (double) f2;
            double d6 = (double) f3;
            f2 = (float) (((Math.sin(d6) * d5) + d4) - ((double) (f4 / 2.0f)));
            f3 = (float) ((((double) f8) - (Math.cos(d6) * d5)) - ((double) (f5 / 2.0f)));
        }
        fArr[i2] = (f4 / 2.0f) + f2 + 0.0f;
        fArr[i2 + 1] = (f5 / 2.0f) + f3 + 0.0f;
    }

    public final void c(int[] iArr, double[] dArr, float[] fArr, int i2) {
        float f2 = this.f396e;
        float f3 = this.f397f;
        float f4 = this.f398g;
        float f5 = this.h;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f6 = (float) dArr[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f2 = f6;
            } else if (i4 == 2) {
                f3 = f6;
            } else if (i4 == 3) {
                f4 = f6;
            } else if (i4 == 4) {
                f5 = f6;
            }
        }
        r rVar = this.f404n;
        if (rVar != null) {
            rVar.getClass();
            this.f404n.getClass();
            double d3 = (double) 0.0f;
            double d4 = (double) f2;
            double d5 = (double) f3;
            f3 = (float) ((d3 - (Math.cos(d5) * d4)) - ((double) (f5 / 2.0f)));
            f2 = (float) (((Math.sin(d5) * d4) + d3) - ((double) (f4 / 2.0f)));
        }
        float f7 = f4 + f2;
        float f8 = f5 + f3;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i2] = f2 + 0.0f;
        fArr[i2 + 1] = f3 + 0.0f;
        fArr[i2 + 2] = f7 + 0.0f;
        fArr[i2 + 3] = f3 + 0.0f;
        fArr[i2 + 4] = f7 + 0.0f;
        fArr[i2 + 5] = f8 + 0.0f;
        fArr[i2 + 6] = f2 + 0.0f;
        fArr[i2 + 7] = f8 + 0.0f;
    }

    public final int compareTo(Object obj) {
        return Float.compare(this.f395d, ((I) obj).f395d);
    }

    public void configureRelativeTo(r rVar) {
        double d3 = (double) this.f400j;
        rVar.f653j[0].getPos(d3, rVar.f659p);
        C0775b bVar = rVar.f654k;
        if (bVar != null) {
            double[] dArr = rVar.f659p;
            if (dArr.length > 0) {
                bVar.getPos(d3, dArr);
            }
        }
    }

    public final void d(float f2, float f3, float f4, float f5) {
        this.f396e = f2;
        this.f397f = f3;
        this.f398g = f4;
        this.h = f5;
    }

    public void setupRelative(r rVar, I i2) {
        double d3 = (double) ((((this.f398g / 2.0f) + this.f396e) - i2.f396e) - (i2.f398g / 2.0f));
        double d4 = (double) ((((this.h / 2.0f) + this.f397f) - i2.f397f) - (i2.h / 2.0f));
        this.f404n = rVar;
        this.f396e = (float) Math.hypot(d4, d3);
        if (Float.isNaN(this.f403m)) {
            this.f397f = (float) (Math.atan2(d4, d3) + 1.5707963267948966d);
        } else {
            this.f397f = (float) Math.toRadians((double) this.f403m);
        }
    }
}
