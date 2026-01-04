package S;

import android.view.WindowInsetsController;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class Z implements WindowInsetsController.OnControllableInsetsChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1591a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1592b;

    public /* synthetic */ Z(int i2, Object obj) {
        this.f1591a = i2;
        this.f1592b = obj;
    }

    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i2) {
        boolean z2;
        switch (this.f1591a) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1592b;
                if ((i2 & 8) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                atomicBoolean.set(z2);
                return;
            default:
                if (((q1) this.f1592b).f1664a == windowInsetsController) {
                    throw null;
                }
                return;
        }
    }
}
