package A1;

import android.view.View;

/* renamed from: A1.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0017b implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f133a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f134b;

    public /* synthetic */ C0017b(w wVar, int i2) {
        this.f133a = i2;
        this.f134b = wVar;
    }

    public final void onFocusChange(View view, boolean z2) {
        switch (this.f133a) {
            case 0:
                C0022g gVar = (C0022g) this.f134b;
                gVar.p(gVar.q());
                return;
            default:
                q qVar = (q) this.f134b;
                qVar.f167l = z2;
                qVar.m();
                if (!z2) {
                    qVar.p(false);
                    qVar.f168m = false;
                    return;
                }
                return;
        }
    }
}
