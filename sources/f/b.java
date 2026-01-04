package F;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import n1.w;

public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f901a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f902b;

    public /* synthetic */ b(int i2, Object obj) {
        this.f901a = i2;
        this.f902b = obj;
    }

    public final boolean onPreDraw() {
        switch (this.f901a) {
            case 0:
                ((CoordinatorLayout) this.f902b).j(0);
                return true;
            default:
                w wVar = (w) this.f902b;
                float rotation = wVar.f6362v.getRotation();
                if (wVar.f6355o == rotation) {
                    return true;
                }
                wVar.f6355o = rotation;
                wVar.p();
                return true;
        }
    }
}
