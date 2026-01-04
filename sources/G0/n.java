package g0;

import Q1.g;
import Q1.l;
import androidx.fragment.app.D;

public abstract class n extends o {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(D d3, String str, int i2, g gVar) {
        this(d3, (i2 & 2) != 0 ? null : str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(D d3, String str) {
        super(d3, str);
        l.checkNotNullParameter(d3, "fragment");
    }
}
