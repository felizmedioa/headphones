package S;

import android.view.Window;

public class m1 extends l1 {
    public final boolean d() {
        if ((this.f1653a.getDecorView().getSystemUiVisibility() & 8192) != 0) {
            return true;
        }
        return false;
    }

    public void setAppearanceLightStatusBars(boolean z2) {
        if (z2) {
            Window window = this.f1653a;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            h(8192);
            return;
        }
        i(8192);
    }
}
