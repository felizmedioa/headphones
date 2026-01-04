package x;

/* renamed from: x.E  reason: case insensitive filesystem */
public class C0772E {

    /* renamed from: a  reason: collision with root package name */
    public float f7448a;

    /* renamed from: b  reason: collision with root package name */
    public float f7449b;

    /* renamed from: c  reason: collision with root package name */
    public float f7450c;

    /* renamed from: d  reason: collision with root package name */
    public float f7451d;

    /* renamed from: e  reason: collision with root package name */
    public float f7452e;

    /* renamed from: f  reason: collision with root package name */
    public float f7453f;

    public void applyTransform(float f2, float f3, int i2, int i3, float[] fArr) {
        int i4 = i2;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = (f3 - 0.5f) * 2.0f;
        float f8 = f4 + this.f7450c;
        float f9 = f5 + this.f7451d;
        float f10 = (this.f7448a * f6) + f8;
        float f11 = (this.f7449b * f7) + f9;
        float radians = (float) Math.toRadians((double) this.f7453f);
        float radians2 = (float) Math.toRadians((double) this.f7452e);
        double d3 = (double) radians;
        double sin = Math.sin(d3);
        double d4 = (double) (((float) i3) * f7);
        double cos = Math.cos(d3);
        fArr[0] = (((float) ((sin * ((double) (((float) (-i4)) * f6))) - (Math.cos(d3) * d4))) * radians2) + f10;
        fArr[1] = (radians2 * ((float) ((cos * ((double) (((float) i4) * f6))) - (Math.sin(d3) * d4)))) + f11;
    }

    public void clear() {
        this.f7452e = 0.0f;
        this.f7451d = 0.0f;
        this.f7450c = 0.0f;
        this.f7449b = 0.0f;
        this.f7448a = 0.0f;
    }

    public void setRotationVelocity(k kVar, float f2) {
        if (kVar != null) {
            this.f7452e = kVar.b(f2);
        }
    }

    public void setScaleVelocity(u uVar, u uVar2, float f2) {
        if (uVar != null) {
            this.f7448a = (float) uVar.f7538a.c((double) f2);
        }
        if (uVar2 != null) {
            this.f7449b = (float) uVar2.f7538a.c((double) f2);
        }
    }

    public void setTranslationVelocity(u uVar, u uVar2, float f2) {
        if (uVar != null) {
            this.f7450c = (float) uVar.f7538a.c((double) f2);
        }
        if (uVar2 != null) {
            this.f7451d = (float) uVar2.f7538a.c((double) f2);
        }
    }

    public void setRotationVelocity(u uVar, float f2) {
        if (uVar != null) {
            this.f7452e = (float) uVar.f7538a.c((double) f2);
            this.f7453f = uVar.a(f2);
        }
    }

    public void setScaleVelocity(k kVar, k kVar2, float f2) {
        if (kVar != null) {
            this.f7448a = kVar.b(f2);
        }
        if (kVar2 != null) {
            this.f7449b = kVar2.b(f2);
        }
    }

    public void setTranslationVelocity(k kVar, k kVar2, float f2) {
        if (kVar != null) {
            this.f7450c = kVar.b(f2);
        }
        if (kVar2 != null) {
            this.f7451d = kVar2.b(f2);
        }
    }
}
