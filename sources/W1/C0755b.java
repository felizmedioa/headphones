package w1;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: w1.b  reason: case insensitive filesystem */
public final class C0755b implements C0756c {

    /* renamed from: a  reason: collision with root package name */
    public final C0756c f7314a;

    /* renamed from: b  reason: collision with root package name */
    public final float f7315b;

    public C0755b(float f2, C0756c cVar) {
        while (cVar instanceof C0755b) {
            cVar = ((C0755b) cVar).f7314a;
            f2 += ((C0755b) cVar).f7315b;
        }
        this.f7314a = cVar;
        this.f7315b = f2;
    }

    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f7314a.a(rectF) + this.f7315b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0755b)) {
            return false;
        }
        C0755b bVar = (C0755b) obj;
        if (!this.f7314a.equals(bVar.f7314a) || this.f7315b != bVar.f7315b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7314a, Float.valueOf(this.f7315b)});
    }
}
