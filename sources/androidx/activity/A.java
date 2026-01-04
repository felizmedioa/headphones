package androidx.activity;

import Q1.l;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

public final class A implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f2153a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f2154b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v f2155c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w f2156d;

    public A(t tVar, u uVar, v vVar, w wVar) {
        this.f2153a = tVar;
        this.f2154b = uVar;
        this.f2155c = vVar;
        this.f2156d = wVar;
    }

    public void onBackCancelled() {
        this.f2156d.b();
    }

    public void onBackInvoked() {
        this.f2155c.b();
    }

    public void onBackProgressed(BackEvent backEvent) {
        l.checkNotNullParameter(backEvent, "backEvent");
        this.f2154b.g(new C0231b(backEvent));
    }

    public void onBackStarted(BackEvent backEvent) {
        l.checkNotNullParameter(backEvent, "backEvent");
        this.f2153a.g(new C0231b(backEvent));
    }
}
