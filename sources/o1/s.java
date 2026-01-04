package o1;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

public class s implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f6497a;

    public s(Rect rect) {
        this.f6497a = rect;
    }

    public final Object evaluate(float f2, Object obj, Object obj2) {
        Rect rect = (Rect) obj;
        Rect rect2 = (Rect) obj2;
        int i2 = rect.left;
        int i3 = i2 + ((int) (((float) (rect2.left - i2)) * f2));
        int i4 = rect.top;
        int i5 = i4 + ((int) (((float) (rect2.top - i4)) * f2));
        int i6 = rect.right;
        int i7 = rect.bottom;
        int i8 = i7 + ((int) (((float) (rect2.bottom - i7)) * f2));
        Rect rect3 = this.f6497a;
        rect3.set(i3, i5, i6 + ((int) (((float) (rect2.right - i6)) * f2)), i8);
        return rect3;
    }
}
