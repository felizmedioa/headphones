package B;

import android.view.View;
import x.C0781h;

public final class E extends F {

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ int f244k;

    public /* synthetic */ E(int i2) {
        this.f244k = i2;
    }

    public final boolean c(float f2, long j2, View view, C0781h hVar) {
        switch (this.f244k) {
            case 0:
                view.setAlpha(b(f2, j2, view, hVar));
                return this.h;
            case 1:
                view.setElevation(b(f2, j2, view, hVar));
                return this.h;
            case 2:
                view.setRotation(b(f2, j2, view, hVar));
                return this.h;
            case 3:
                view.setRotationX(b(f2, j2, view, hVar));
                return this.h;
            case 4:
                view.setRotationY(b(f2, j2, view, hVar));
                return this.h;
            case 5:
                view.setScaleX(b(f2, j2, view, hVar));
                return this.h;
            case 6:
                view.setScaleY(b(f2, j2, view, hVar));
                return this.h;
            case 7:
                view.setTranslationX(b(f2, j2, view, hVar));
                return this.h;
            case 8:
                view.setTranslationY(b(f2, j2, view, hVar));
                return this.h;
            default:
                view.setTranslationZ(b(f2, j2, view, hVar));
                return this.h;
        }
    }
}
