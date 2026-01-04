package androidx.fragment.app;

import S.I;
import android.view.Menu;
import android.view.MenuInflater;

public final class W implements I {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f3227a;

    public W(FragmentManager fragmentManager) {
        this.f3227a = fragmentManager;
    }

    public void onCreateMenu(Menu menu, MenuInflater menuInflater) {
        this.f3227a.j(menu, menuInflater);
    }

    public void onMenuClosed(Menu menu) {
        this.f3227a.p(menu);
    }

    public void onPrepareMenu(Menu menu) {
        this.f3227a.s(menu);
    }
}
