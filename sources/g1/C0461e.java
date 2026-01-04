package g1;

import android.animation.TypeEvaluator;

/* renamed from: g1.e  reason: case insensitive filesystem */
public class C0461e implements TypeEvaluator {

    /* renamed from: b  reason: collision with root package name */
    public static final C0461e f5470b = new C0461e();

    /* renamed from: a  reason: collision with root package name */
    public final C0464h f5471a = new Object();

    public final Object evaluate(float f2, Object obj, Object obj2) {
        C0464h hVar = (C0464h) obj;
        C0464h hVar2 = (C0464h) obj2;
        float f3 = hVar.f5474a;
        float f4 = 1.0f - f2;
        float f5 = (hVar2.f5474a * f2) + (f3 * f4);
        float f6 = hVar.f5475b;
        float f7 = hVar2.f5475b * f2;
        float f8 = hVar.f5476c;
        float f9 = f2 * hVar2.f5476c;
        C0464h hVar3 = this.f5471a;
        hVar3.set(f5, f7 + (f6 * f4), f9 + (f4 * f8));
        return hVar3;
    }
}
