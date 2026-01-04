package u0;

import u0.m;

/* renamed from: u0.g  reason: case insensitive filesystem */
public final class C0736g extends m.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f7014a;

    public C0736g(m mVar) {
        this.f7014a = mVar;
    }

    public void onPageScrollStateChanged(int i2) {
        if (i2 == 0) {
            this.f7014a.d();
        }
    }

    public void onPageSelected(int i2) {
        m mVar = this.f7014a;
        if (mVar.f7020d != i2) {
            mVar.f7020d = i2;
            mVar.f7035t.onSetNewCurrentItem();
        }
    }
}
