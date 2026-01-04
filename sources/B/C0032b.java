package B;

import C.u;
import x.v;
import x.x;
import x.y;

/* renamed from: B.b  reason: case insensitive filesystem */
public class C0032b extends u {

    /* renamed from: a  reason: collision with root package name */
    public final y f250a;

    /* renamed from: b  reason: collision with root package name */
    public v f251b;

    /* renamed from: c  reason: collision with root package name */
    public x f252c;

    public C0032b() {
        y yVar = new y();
        this.f250a = yVar;
        this.f252c = yVar;
    }

    public final float a() {
        return this.f252c.b();
    }

    public void config(float f2, float f3, float f4, float f5, float f6, float f7) {
        y yVar = this.f250a;
        this.f252c = yVar;
        yVar.config(f2, f3, f4, f5, f6, f7);
    }

    public final float getInterpolation(float f2) {
        return this.f252c.getInterpolation(f2);
    }

    public void springConfig(float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i2) {
        if (this.f251b == null) {
            this.f251b = new v();
        }
        v vVar = this.f251b;
        this.f252c = vVar;
        vVar.springConfig(f2, f3, f4, f5, f6, f7, f8, i2);
    }
}
