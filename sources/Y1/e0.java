package Y1;

import java.util.concurrent.CancellationException;

public abstract class e0 {
    public static /* synthetic */ P a(f0 f0Var, l0 l0Var, int i2) {
        boolean z2;
        boolean z3 = true;
        if ((i2 & 1) != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if ((i2 & 2) == 0) {
            z3 = false;
        }
        return ((m0) f0Var).x(z2, z3, l0Var);
    }

    public static /* synthetic */ void cancel$default(f0 f0Var, CancellationException cancellationException, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                cancellationException = null;
            }
            f0Var.cancel(cancellationException);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
    }

    public static /* synthetic */ void getParent$annotations() {
    }
}
