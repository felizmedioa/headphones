package w1;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: w1.a  reason: case insensitive filesystem */
public final class C0754a implements C0756c {

    /* renamed from: a  reason: collision with root package name */
    public final float f7313a;

    public C0754a(float f2) {
        this.f7313a = f2;
    }

    public final float a(RectF rectF) {
        return this.f7313a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0754a) && this.f7313a == ((C0754a) obj).f7313a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f7313a)});
    }
}
