package n;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: n.j  reason: case insensitive filesystem */
public final class C0554j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f6160a;

    public C0554j(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f6160a = actionBarOverlayLayout;
    }

    public void run() {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6160a;
        actionBarOverlayLayout.c();
        actionBarOverlayLayout.f2358w = actionBarOverlayLayout.f2340d.animate().translationY((float) (-actionBarOverlayLayout.f2340d.getHeight())).setListener(actionBarOverlayLayout.f2359x);
    }
}
