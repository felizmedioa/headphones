package g;

import S.I0;
import S.J0;
import android.view.View;

/* renamed from: g.v  reason: case insensitive filesystem */
public final class C0447v extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0448w f5445a;

    public C0447v(C0448w wVar) {
        this.f5445a = wVar;
    }

    public void onAnimationEnd(View view) {
        M m2 = this.f5445a.f5446a;
        m2.f5335v.setAlpha(1.0f);
        m2.f5338y.c((I0) null);
        m2.f5338y = null;
    }

    public void onAnimationStart(View view) {
        this.f5445a.f5446a.f5335v.setVisibility(0);
    }
}
