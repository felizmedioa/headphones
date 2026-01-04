package v;

import I.c;
import java.util.HashMap;
import v.g;
import w.d;
import x.C0775b;
import x.C0779f;
import y.C0804d;
import z.g;

public class f implements Comparable {

    /* renamed from: p  reason: collision with root package name */
    public static final String[] f7147p = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: a  reason: collision with root package name */
    public C0779f f7148a;

    /* renamed from: b  reason: collision with root package name */
    public float f7149b;

    /* renamed from: c  reason: collision with root package name */
    public float f7150c;

    /* renamed from: d  reason: collision with root package name */
    public float f7151d;

    /* renamed from: e  reason: collision with root package name */
    public float f7152e;

    /* renamed from: f  reason: collision with root package name */
    public float f7153f;

    /* renamed from: g  reason: collision with root package name */
    public float f7154g;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public int f7155i = -1;

    /* renamed from: j  reason: collision with root package name */
    public String f7156j = null;

    /* renamed from: k  reason: collision with root package name */
    public float f7157k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public d f7158l = null;

    /* renamed from: m  reason: collision with root package name */
    public final HashMap f7159m = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    public double[] f7160n = new double[18];

    /* renamed from: o  reason: collision with root package name */
    public double[] f7161o = new double[18];

    public f() {
    }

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

    public static void c(float f2, float f3, float[] fArr, int[] iArr, double[] dArr) {
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f8 = (float) dArr[i2];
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

    public void applyParameters(g gVar) {
        int i2;
        g gVar2;
        this.f7148a = C0779f.c(gVar.f7163b.f7166b);
        g.a aVar = gVar.f7163b;
        this.f7155i = aVar.f7167c;
        this.f7156j = aVar.f7165a;
        this.h = aVar.f7168d;
        gVar.f7164c.getClass();
        C0804d dVar = gVar.f7162a;
        if (!(dVar == null || (gVar2 = dVar.f7624a) == null)) {
            this.f7157k = gVar2.f7712F;
        }
        for (String str : dVar.f7639q.keySet()) {
            c cVar = (c) gVar.f7162a.f7639q.get(str);
            if (!(cVar == null || (i2 = cVar.f7101b) == 903 || i2 == 904 || i2 == 906)) {
                this.f7159m.put(str, cVar);
            }
        }
    }

    public final void b(double d3, int[] iArr, double[] dArr, float[] fArr, int i2) {
        int[] iArr2 = iArr;
        float f2 = this.f7151d;
        float f3 = this.f7152e;
        float f4 = this.f7153f;
        float f5 = this.f7154g;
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
        d dVar = this.f7158l;
        if (dVar != null) {
            float[] fArr2 = new float[2];
            dVar.getCenter(d3, fArr2, new float[2]);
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

    public final int compareTo(Object obj) {
        return Float.compare(this.f7150c, ((f) obj).f7150c);
    }

    public void configureRelativeTo(d dVar) {
        double d3 = (double) Float.NaN;
        dVar.f7116g[0].getPos(d3, dVar.f7121m);
        C0775b bVar = dVar.h;
        if (bVar != null) {
            double[] dArr = dVar.f7121m;
            if (dArr.length > 0) {
                bVar.getPos(d3, dArr);
            }
        }
    }

    public void setupRelative(d dVar, f fVar) {
        double d3 = (double) ((((this.f7153f / 2.0f) + this.f7151d) - fVar.f7151d) - (fVar.f7153f / 2.0f));
        double d4 = (double) ((((this.f7154g / 2.0f) + this.f7152e) - fVar.f7152e) - (fVar.f7154g / 2.0f));
        this.f7158l = dVar;
        this.f7151d = (float) Math.hypot(d4, d3);
        if (Float.isNaN(this.f7157k)) {
            this.f7152e = (float) (Math.atan2(d4, d3) + 1.5707963267948966d);
        } else {
            this.f7152e = (float) Math.toRadians((double) this.f7157k);
        }
    }

    public f(int i2, int i3, d dVar, f fVar, f fVar2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        d dVar2 = dVar;
        f fVar3 = fVar;
        f fVar4 = fVar2;
        if (fVar3.f7156j != null) {
            float f7 = ((float) dVar2.f7214a) / 100.0f;
            this.f7149b = f7;
            float f8 = Float.isNaN(dVar2.f7249f) ? f7 : dVar2.f7249f;
            float f9 = Float.isNaN(dVar2.f7250g) ? f7 : dVar2.f7250g;
            float f10 = fVar4.f7153f;
            float f11 = fVar3.f7153f;
            float f12 = fVar4.f7154g;
            float f13 = fVar3.f7154g;
            this.f7150c = this.f7149b;
            this.f7153f = (float) ((int) (((f10 - f11) * f8) + f11));
            this.f7154g = (float) ((int) (((f12 - f13) * f9) + f13));
            int i4 = dVar2.f7254l;
            if (i4 == 1) {
                if (Float.isNaN(dVar2.h)) {
                    f3 = f7;
                } else {
                    f3 = dVar2.h;
                }
                float f14 = fVar4.f7151d;
                float f15 = fVar3.f7151d;
                this.f7151d = c.g(f14, f15, f3, f15);
                f7 = !Float.isNaN(dVar2.f7251i) ? dVar2.f7251i : f7;
                float f16 = fVar4.f7152e;
                float f17 = fVar3.f7152e;
                this.f7152e = c.g(f16, f17, f7, f17);
            } else if (i4 != 2) {
                if (Float.isNaN(dVar2.h)) {
                    f6 = f7;
                } else {
                    f6 = dVar2.h;
                }
                float f18 = fVar4.f7151d;
                float f19 = fVar3.f7151d;
                this.f7151d = c.g(f18, f19, f6, f19);
                f7 = !Float.isNaN(dVar2.f7251i) ? dVar2.f7251i : f7;
                float f20 = fVar4.f7152e;
                float f21 = fVar3.f7152e;
                this.f7152e = c.g(f20, f21, f7, f21);
            } else {
                if (Float.isNaN(dVar2.h)) {
                    float f22 = fVar4.f7151d;
                    float f23 = fVar3.f7151d;
                    f4 = c.g(f22, f23, f7, f23);
                } else {
                    f4 = dVar2.h * Math.min(f9, f8);
                }
                this.f7151d = f4;
                if (Float.isNaN(dVar2.f7251i)) {
                    float f24 = fVar4.f7152e;
                    float f25 = fVar3.f7152e;
                    f5 = c.g(f24, f25, f7, f25);
                } else {
                    f5 = dVar2.f7251i;
                }
                this.f7152e = f5;
            }
            this.f7156j = fVar3.f7156j;
            this.f7148a = C0779f.c(dVar2.f7247d);
            this.f7155i = dVar2.f7248e;
            return;
        }
        int i5 = dVar2.f7254l;
        if (i5 == 1) {
            float f26 = ((float) dVar2.f7214a) / 100.0f;
            this.f7149b = f26;
            float f27 = Float.isNaN(dVar2.f7249f) ? f26 : dVar2.f7249f;
            float f28 = Float.isNaN(dVar2.f7250g) ? f26 : dVar2.f7250g;
            float f29 = fVar4.f7153f - fVar3.f7153f;
            float f30 = fVar4.f7154g - fVar3.f7154g;
            this.f7150c = this.f7149b;
            f26 = !Float.isNaN(dVar2.h) ? dVar2.h : f26;
            float f31 = fVar3.f7151d;
            float f32 = fVar3.f7153f;
            float f33 = fVar3.f7152e;
            float f34 = fVar3.f7154g;
            float f35 = f26;
            float f36 = ((fVar4.f7153f / 2.0f) + fVar4.f7151d) - ((f32 / 2.0f) + f31);
            float f37 = ((fVar4.f7154g / 2.0f) + fVar4.f7152e) - ((f34 / 2.0f) + f33);
            float f38 = f36 * f35;
            float f39 = f29 * f27;
            float f40 = f39 / 2.0f;
            this.f7151d = (float) ((int) ((f31 + f38) - f40));
            float f41 = f37 * f35;
            float f42 = f30 * f28;
            float f43 = f42 / 2.0f;
            this.f7152e = (float) ((int) ((f33 + f41) - f43));
            this.f7153f = (float) ((int) (f32 + f39));
            this.f7154g = (float) ((int) (f34 + f42));
            if (Float.isNaN(dVar2.f7251i)) {
                f2 = 0.0f;
            } else {
                f2 = dVar2.f7251i;
            }
            float f44 = (float) ((int) ((fVar3.f7151d + f38) - f40));
            float f45 = (float) ((int) ((fVar3.f7152e + f41) - f43));
            this.f7151d = f44 + ((-f37) * f2);
            this.f7152e = f45 + (f36 * f2);
            this.f7156j = this.f7156j;
            this.f7148a = C0779f.c(dVar2.f7247d);
            this.f7155i = dVar2.f7248e;
        } else if (i5 != 2) {
            float f46 = ((float) dVar2.f7214a) / 100.0f;
            this.f7149b = f46;
            float f47 = Float.isNaN(dVar2.f7249f) ? f46 : dVar2.f7249f;
            float f48 = Float.isNaN(dVar2.f7250g) ? f46 : dVar2.f7250g;
            float f49 = fVar4.f7153f;
            float f50 = fVar3.f7153f;
            float f51 = f49 - f50;
            float f52 = fVar4.f7154g;
            float f53 = fVar3.f7154g;
            float f54 = f52 - f53;
            this.f7150c = this.f7149b;
            float f55 = fVar3.f7151d;
            float f56 = fVar3.f7152e;
            float f57 = ((f49 / 2.0f) + fVar4.f7151d) - ((f50 / 2.0f) + f55);
            float f58 = ((f52 / 2.0f) + fVar4.f7152e) - ((f53 / 2.0f) + f56);
            float f59 = f51 * f47;
            float f60 = f59 / 2.0f;
            this.f7151d = (float) ((int) (((f57 * f46) + f55) - f60));
            float f61 = f54 * f48;
            float f62 = f61 / 2.0f;
            this.f7152e = (float) ((int) (((f58 * f46) + f56) - f62));
            this.f7153f = (float) ((int) (f50 + f59));
            this.f7154g = (float) ((int) (f53 + f61));
            float f63 = Float.isNaN(dVar2.h) ? f46 : dVar2.h;
            float f64 = Float.isNaN(dVar2.f7253k) ? 0.0f : dVar2.f7253k;
            f46 = !Float.isNaN(dVar2.f7251i) ? dVar2.f7251i : f46;
            this.f7151d = (float) ((int) ((((Float.isNaN(dVar2.f7252j) ? 0.0f : dVar2.f7252j) * f58) + ((f63 * f57) + fVar3.f7151d)) - f60));
            this.f7152e = (float) ((int) (((f58 * f46) + ((f57 * f64) + fVar3.f7152e)) - f62));
            this.f7148a = C0779f.c(dVar2.f7247d);
            this.f7155i = dVar2.f7248e;
        } else {
            float f65 = ((float) dVar2.f7214a) / 100.0f;
            this.f7149b = f65;
            float f66 = Float.isNaN(dVar2.f7249f) ? f65 : dVar2.f7249f;
            float f67 = Float.isNaN(dVar2.f7250g) ? f65 : dVar2.f7250g;
            float f68 = fVar4.f7153f;
            float f69 = fVar3.f7153f;
            float f70 = fVar4.f7154g;
            float f71 = fVar3.f7154g;
            this.f7150c = this.f7149b;
            float f72 = fVar3.f7151d;
            float f73 = fVar3.f7152e;
            float f74 = (f68 - f69) * f66;
            this.f7151d = (float) ((int) ((((((f68 / 2.0f) + fVar4.f7151d) - ((f69 / 2.0f) + f72)) * f65) + f72) - (f74 / 2.0f)));
            float f75 = (f70 - f71) * f67;
            this.f7152e = (float) ((int) ((((((f70 / 2.0f) + fVar4.f7152e) - ((f71 / 2.0f) + f73)) * f65) + f73) - (f75 / 2.0f)));
            this.f7153f = (float) ((int) (f69 + f74));
            this.f7154g = (float) ((int) (f71 + f75));
            if (!Float.isNaN(dVar2.h)) {
                this.f7151d = (float) ((int) (dVar2.h * ((float) (i2 - ((int) this.f7153f)))));
            }
            if (!Float.isNaN(dVar2.f7251i)) {
                this.f7152e = (float) ((int) (dVar2.f7251i * ((float) (i3 - ((int) this.f7154g)))));
            }
            this.f7156j = this.f7156j;
            this.f7148a = C0779f.c(dVar2.f7247d);
            this.f7155i = dVar2.f7248e;
        }
    }
}
