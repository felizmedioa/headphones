package w1;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: w1.j  reason: case insensitive filesystem */
public final class C0763j implements C0756c {

    /* renamed from: a  reason: collision with root package name */
    public final float f7361a;

    public C0763j(float f2) {
        this.f7361a = f2;
    }

    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f7361a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0763j) && this.f7361a == ((C0763j) obj).f7361a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f7361a)});
    }
}
