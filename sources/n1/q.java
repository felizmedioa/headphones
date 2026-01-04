package n1;

import K.f;
import K.g;
import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;

public final class q implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6321a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6322b;

    public /* synthetic */ q(int i2) {
        this.f6321a = i2;
    }

    public final Object evaluate(float f2, Object obj, Object obj2) {
        switch (this.f6321a) {
            case 0:
                float floatValue = ((FloatEvaluator) this.f6322b).evaluate(f2, (Float) obj, (Float) obj2).floatValue();
                if (floatValue < 0.1f) {
                    floatValue = 0.0f;
                }
                return Float.valueOf(floatValue);
            default:
                f[] fVarArr = (f[]) obj;
                f[] fVarArr2 = (f[]) obj2;
                if (g.a(fVarArr, fVarArr2)) {
                    if (!g.a((f[]) this.f6322b, fVarArr)) {
                        this.f6322b = g.e(fVarArr);
                    }
                    for (int i2 = 0; i2 < fVarArr.length; i2++) {
                        ((f[]) this.f6322b)[i2].interpolatePathDataNode(fVarArr[i2], fVarArr2[i2], f2);
                    }
                    return (f[]) this.f6322b;
                }
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }
}
