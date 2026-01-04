package B;

import D.b;
import android.view.View;

/* renamed from: B.d  reason: case insensitive filesystem */
public final class C0034d extends C0036f {

    /* renamed from: g  reason: collision with root package name */
    public final float[] f253g = new float[1];
    public b h;

    public final void c(Object obj) {
        this.h = (b) obj;
    }

    public void setProperty(View view, float f2) {
        float a3 = a(f2);
        float[] fArr = this.f253g;
        fArr[0] = a3;
        C0031a.setInterpolatedValue(this.h, view, fArr);
    }
}
