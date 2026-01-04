package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.D;
import androidx.fragment.app.FragmentManager;

public final class b extends FragmentManager.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f3933a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f3934b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f3935c;

    public b(h hVar, D d3, FrameLayout frameLayout) {
        this.f3935c = hVar;
        this.f3933a = d3;
        this.f3934b = frameLayout;
    }

    public void onFragmentViewCreated(FragmentManager fragmentManager, D d3, View view, Bundle bundle) {
        if (d3 == this.f3933a) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(this);
            FrameLayout frameLayout = this.f3934b;
            this.f3935c.getClass();
            h.e(view, frameLayout);
        }
    }
}
