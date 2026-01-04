package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.F;

/* renamed from: androidx.fragment.app.u  reason: case insensitive filesystem */
public final class C0280u implements F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0282w f3340a;

    public C0280u(C0282w wVar) {
        this.f3340a = wVar;
    }

    @SuppressLint({"SyntheticAccessor"})
    public void onChanged(C0308x xVar) {
        if (xVar != null) {
            C0282w wVar = this.f3340a;
            if (wVar.f3362h0) {
                View r2 = wVar.r();
                if (r2.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                } else if (wVar.f3366l0 != null) {
                    if (FragmentManager.F(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + wVar.f3366l0);
                    }
                    wVar.f3366l0.setContentView(r2);
                }
            }
        }
    }
}
