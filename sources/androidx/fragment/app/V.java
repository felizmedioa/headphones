package androidx.fragment.app;

import androidx.activity.s;

public final class V extends s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f3226a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public V(FragmentManager fragmentManager) {
        super(false);
        this.f3226a = fragmentManager;
    }

    public void handleOnBackPressed() {
        FragmentManager fragmentManager = this.f3226a;
        fragmentManager.w(true);
        if (fragmentManager.h.isEnabled()) {
            fragmentManager.N();
        } else {
            fragmentManager.f3164g.onBackPressed();
        }
    }
}
