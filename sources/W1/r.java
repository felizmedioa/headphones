package w1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import v1.C0745a;

public abstract class r {

    /* renamed from: b  reason: collision with root package name */
    public static final Matrix f7435b = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f7436a = new Matrix();

    public abstract void draw(Matrix matrix, C0745a aVar, int i2, Canvas canvas);

    public final void draw(C0745a aVar, int i2, Canvas canvas) {
        draw(f7435b, aVar, i2, canvas);
    }
}
