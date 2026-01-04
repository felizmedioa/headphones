package Y;

import S.C0151p;
import androidx.core.widget.NestedScrollView;

public final class q implements C0151p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NestedScrollView f1908a;

    public q(NestedScrollView nestedScrollView) {
        this.f1908a = nestedScrollView;
    }

    public void stopDifferentialMotionFling() {
        this.f1908a.f2946d.abortAnimation();
    }
}
