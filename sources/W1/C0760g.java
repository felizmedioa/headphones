package w1;

import android.graphics.Matrix;
import java.util.ArrayList;

/* renamed from: w1.g  reason: case insensitive filesystem */
public final class C0760g implements C0767n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0761h f7317a;

    public C0760g(C0761h hVar) {
        this.f7317a = hVar;
    }

    public void onCornerPathCreated(q qVar, Matrix matrix, int i2) {
        C0761h hVar = this.f7317a;
        hVar.f7322d.set(i2, qVar.f7407i);
        qVar.a(qVar.f7405f);
        hVar.f7320b[i2] = new p(new ArrayList(qVar.h), new Matrix(matrix));
    }

    public void onEdgePathCreated(q qVar, Matrix matrix, int i2) {
        C0761h hVar = this.f7317a;
        hVar.f7322d.set(i2 + 4, qVar.f7407i);
        qVar.a(qVar.f7405f);
        hVar.f7321c[i2] = new p(new ArrayList(qVar.h), new Matrix(matrix));
    }
}
