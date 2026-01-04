package S;

import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

public class g1 extends e1 {
    public g1(Y0 y02, WindowInsets windowInsets) {
        super(y02, windowInsets);
    }

    public Y0 a() {
        return Y0.g((View) null, this.f1612c.consumeDisplayCutout());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        if (!Objects.equals(this.f1612c, g1Var.f1612c) || !Objects.equals(this.f1616g, g1Var.f1616g)) {
            return false;
        }
        return true;
    }

    public C0158t f() {
        DisplayCutout p2 = this.f1612c.getDisplayCutout();
        if (p2 == null) {
            return null;
        }
        return new C0158t(p2);
    }

    public int hashCode() {
        return this.f1612c.hashCode();
    }

    public g1(Y0 y02, g1 g1Var) {
        super(y02, (e1) g1Var);
    }
}
