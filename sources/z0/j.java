package Z0;

import I.c;
import w1.C0759f;
import w1.q;

public class j extends C0759f implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public float f2056a;

    /* renamed from: b  reason: collision with root package name */
    public float f2057b;

    /* renamed from: c  reason: collision with root package name */
    public float f2058c;

    /* renamed from: d  reason: collision with root package name */
    public float f2059d;

    /* renamed from: e  reason: collision with root package name */
    public float f2060e;

    /* renamed from: f  reason: collision with root package name */
    public float f2061f = -1.0f;

    public j(float f2, float f3, float f4) {
        this.f2057b = f2;
        this.f2056a = f3;
        a(f4);
        this.f2060e = 0.0f;
    }

    public final void a(float f2) {
        if (f2 >= 0.0f) {
            this.f2059d = f2;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    public void getEdgePath(float f2, float f3, float f4, q qVar) {
        boolean z2;
        float f5;
        float f6;
        float f7 = f2;
        float f8 = f4;
        q qVar2 = qVar;
        float f9 = this.f2058c;
        if (f9 == 0.0f) {
            qVar2.lineTo(f7, 0.0f);
            return;
        }
        float f10 = ((this.f2057b * 2.0f) + f9) / 2.0f;
        float f11 = f8 * this.f2056a;
        float f12 = f3 + this.f2060e;
        float g2 = c.g(1.0f, f8, f10, this.f2059d * f8);
        if (g2 / f10 >= 1.0f) {
            qVar2.lineTo(f7, 0.0f);
            return;
        }
        float f13 = this.f2061f;
        float f14 = f13 * f8;
        if (f13 == -1.0f || Math.abs((f13 * 2.0f) - f9) < 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            f6 = 1.75f;
            f5 = 0.0f;
        } else {
            f5 = g2;
            f6 = 0.0f;
        }
        float f15 = f10 + f11;
        float f16 = f5 + f11;
        float sqrt = (float) Math.sqrt((double) ((f15 * f15) - (f16 * f16)));
        float f17 = f12 - sqrt;
        float f18 = f12 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan((double) (sqrt / f16)));
        float f19 = (90.0f - degrees) + f6;
        qVar2.lineTo(f17, 0.0f);
        float f20 = f17 - f11;
        float f21 = f17 + f11;
        float f22 = f11 * 2.0f;
        qVar.addArc(f20, 0.0f, f21, f22, 270.0f, degrees);
        float f23 = f22;
        float f24 = degrees;
        if (z2) {
            qVar.addArc(f12 - f10, (-f10) - f5, f12 + f10, f10 - f5, 180.0f - f19, (f19 * 2.0f) - 180.0f);
        } else {
            float f25 = this.f2057b;
            float f26 = f14 * 2.0f;
            float f27 = f25 + f26;
            float f28 = f25;
            float f29 = f12 - f10;
            float f30 = f28 + f14;
            float f31 = f27 + f29;
            float f32 = f30;
            q qVar3 = qVar;
            qVar3.addArc(f29, -(f14 + f28), f31, f32, 180.0f - f19, ((f19 * 2.0f) - 180.0f) / 2.0f);
            float f33 = f12 + f10;
            float f34 = this.f2057b;
            qVar3.lineTo(f33 - ((f34 / 2.0f) + f14), f34 + f14);
            float f35 = this.f2057b;
            float f36 = -(f14 + f35);
            float f37 = f35 + f14;
            qVar3.addArc(f33 - (f26 + f35), f36, f33, f37, 90.0f, f19 - 0.049804688f);
        }
        q qVar4 = qVar;
        qVar4.addArc(f18 - f11, 0.0f, f18 + f11, f23, 270.0f - f24, f24);
        qVar4.lineTo(f7, 0.0f);
    }

    public void setFabCornerSize(float f2) {
        this.f2061f = f2;
    }

    public void setFabDiameter(float f2) {
        this.f2058c = f2;
    }
}
