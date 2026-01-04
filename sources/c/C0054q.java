package C;

import android.view.animation.Interpolator;
import x.C0779f;

/* renamed from: C.q  reason: case insensitive filesystem */
public final class C0054q implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f635a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0779f f636b;

    public /* synthetic */ C0054q(C0779f fVar, int i2) {
        this.f635a = i2;
        this.f636b = fVar;
    }

    public final float getInterpolation(float f2) {
        switch (this.f635a) {
            case 0:
                return (float) this.f636b.a((double) f2);
            case 1:
                return (float) this.f636b.a((double) f2);
            default:
                return (float) this.f636b.a((double) f2);
        }
    }
}
