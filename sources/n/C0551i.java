package n;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: n.i  reason: case insensitive filesystem */
public final class C0551i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f6158a;

    public C0551i(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f6158a = actionBarOverlayLayout;
    }

    public void run() {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6158a;
        actionBarOverlayLayout.c();
        actionBarOverlayLayout.f2358w = actionBarOverlayLayout.f2340d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f2359x);
    }
}
