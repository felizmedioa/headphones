package Z0;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class e extends FloatingActionButton.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2043a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2044b;

    public e(BottomAppBar bottomAppBar, int i2) {
        this.f2044b = bottomAppBar;
        this.f2043a = i2;
    }

    public void onHidden(FloatingActionButton floatingActionButton) {
        int i2 = BottomAppBar.f4377v0;
        floatingActionButton.setTranslationX(this.f2044b.C(this.f2043a));
        floatingActionButton.show(new FloatingActionButton.a());
    }
}
