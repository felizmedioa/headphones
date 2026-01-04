package Z0;

import W0.k;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import w1.C0761h;

public final class b implements k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2041a;

    public b(BottomAppBar bottomAppBar) {
        this.f2041a = bottomAppBar;
    }

    public void onScaleChanged(FloatingActionButton floatingActionButton) {
        BottomAppBar bottomAppBar = this.f2041a;
        bottomAppBar.f4379V.setInterpolation((floatingActionButton.getVisibility() == 0 && bottomAppBar.f4384d0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
    }

    public void onTranslationChanged(FloatingActionButton floatingActionButton) {
        BottomAppBar bottomAppBar = this.f2041a;
        if (bottomAppBar.f4384d0 == 1) {
            float translationX = floatingActionButton.getTranslationX();
            float f2 = bottomAppBar.getTopEdgeTreatment().f2060e;
            C0761h hVar = bottomAppBar.f4379V;
            if (f2 != translationX) {
                bottomAppBar.getTopEdgeTreatment().f2060e = translationX;
                hVar.invalidateSelf();
            }
            float f3 = 0.0f;
            float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (bottomAppBar.getTopEdgeTreatment().f2059d != max) {
                bottomAppBar.getTopEdgeTreatment().a(max);
                hVar.invalidateSelf();
            }
            if (floatingActionButton.getVisibility() == 0) {
                f3 = floatingActionButton.getScaleY();
            }
            hVar.setInterpolation(f3);
        }
    }
}
