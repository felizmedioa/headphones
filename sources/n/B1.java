package n;

import androidx.appcompat.widget.Toolbar;

public final /* synthetic */ class B1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Toolbar f5940b;

    public /* synthetic */ B1(Toolbar toolbar, int i2) {
        this.f5939a = i2;
        this.f5940b = toolbar;
    }

    public final void run() {
        switch (this.f5939a) {
            case 0:
                this.f5940b.collapseActionView();
                return;
            default:
                this.f5940b.invalidateMenu();
                return;
        }
    }
}
