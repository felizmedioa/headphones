package Z0;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

public final class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f2051a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2052b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f2053c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2054d;

    public h(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i2, boolean z2) {
        this.f2054d = bottomAppBar;
        this.f2051a = actionMenuView;
        this.f2052b = i2;
        this.f2053c = z2;
    }

    public void run() {
        int i2 = this.f2052b;
        boolean z2 = this.f2053c;
        BottomAppBar bottomAppBar = this.f2054d;
        ActionMenuView actionMenuView = this.f2051a;
        actionMenuView.setTranslationX((float) bottomAppBar.B(actionMenuView, i2, z2));
    }
}
