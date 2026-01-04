package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;

public final class y0 extends Transition.EpicenterCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3389a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Rect f3390b;

    public /* synthetic */ y0(int i2, Rect rect) {
        this.f3389a = i2;
        this.f3390b = rect;
    }

    public final Rect onGetEpicenter(Transition transition) {
        switch (this.f3389a) {
            case 0:
                return this.f3390b;
            default:
                Rect rect = this.f3390b;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
