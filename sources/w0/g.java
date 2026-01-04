package W0;

import I.c;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;

public class g implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f1812a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    public final float[] f1813b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    public final Matrix f1814c = new Matrix();

    /* renamed from: a */
    public Matrix evaluate(float f2, Matrix matrix, Matrix matrix2) {
        float[] fArr = this.f1812a;
        matrix.getValues(fArr);
        float[] fArr2 = this.f1813b;
        matrix2.getValues(fArr2);
        for (int i2 = 0; i2 < 9; i2++) {
            float f3 = fArr2[i2];
            float f4 = fArr[i2];
            fArr2[i2] = c.g(f3, f4, f2, f4);
        }
        Matrix matrix3 = this.f1814c;
        matrix3.setValues(fArr2);
        return matrix3;
    }
}
