package androidx.fragment.app;

import android.view.View;

public final class B extends K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f3051a;

    public B(D d3) {
        this.f3051a = d3;
    }

    public final View a(int i2) {
        D d3 = this.f3051a;
        View view = d3.f3082I;
        if (view != null) {
            return view.findViewById(i2);
        }
        throw new IllegalStateException("Fragment " + d3 + " does not have a view");
    }

    public final boolean b() {
        if (this.f3051a.f3082I != null) {
            return true;
        }
        return false;
    }
}
