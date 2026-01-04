package u0;

import T.z;
import android.view.View;

public final class n implements z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7036a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f7037b;

    public /* synthetic */ n(p pVar, int i2) {
        this.f7036a = i2;
        this.f7037b = pVar;
    }

    public final boolean c(View view) {
        switch (this.f7036a) {
            case 0:
                int currentItem = ((m) view).getCurrentItem() + 1;
                m mVar = this.f7037b.f7042d;
                if (mVar.f7033r) {
                    mVar.c(currentItem, true);
                }
                return true;
            default:
                int currentItem2 = ((m) view).getCurrentItem() - 1;
                m mVar2 = this.f7037b.f7042d;
                if (mVar2.f7033r) {
                    mVar2.c(currentItem2, true);
                }
                return true;
        }
    }
}
