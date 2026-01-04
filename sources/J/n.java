package J;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1160a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1161b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1162c;

    public /* synthetic */ n(int i2, int i3, Object obj) {
        this.f1160a = i3;
        this.f1162c = obj;
        this.f1161b = i2;
    }

    public final void run() {
        switch (this.f1160a) {
            case 0:
                ((o) this.f1162c).onFontRetrievalFailed(this.f1161b);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1162c;
                View view = (View) sideSheetBehavior.f4784p.get();
                if (view != null) {
                    sideSheetBehavior.n(view, this.f1161b, false);
                    return;
                }
                return;
        }
    }
}
