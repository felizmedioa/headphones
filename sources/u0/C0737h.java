package u0;

import u0.m;

/* renamed from: u0.h  reason: case insensitive filesystem */
public final class C0737h extends m.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f7015a;

    public C0737h(m mVar) {
        this.f7015a = mVar;
    }

    public void onPageSelected(int i2) {
        m mVar = this.f7015a;
        mVar.clearFocus();
        if (mVar.hasFocus()) {
            mVar.f7025j.requestFocus(2);
        }
    }
}
