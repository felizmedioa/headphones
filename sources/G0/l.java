package g0;

import androidx.fragment.app.D;

public final class l extends n {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(D d3, D d4, int i2) {
        super(d3, "Attempting to set target fragment " + d4 + " with request code " + i2 + " for fragment " + d3);
        Q1.l.checkNotNullParameter(d3, "fragment");
        Q1.l.checkNotNullParameter(d4, "targetFragment");
    }
}
