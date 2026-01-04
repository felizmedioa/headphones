package androidx.fragment.app;

import android.annotation.SuppressLint;

public final class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0282w f3319a;

    public r(C0282w wVar) {
        this.f3319a = wVar;
    }

    @SuppressLint({"SyntheticAccessor"})
    public void run() {
        C0282w wVar = this.f3319a;
        wVar.f3358d0.onDismiss(wVar.f3366l0);
    }
}
