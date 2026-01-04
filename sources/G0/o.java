package g0;

import Q1.g;
import Q1.l;
import androidx.fragment.app.D;

public abstract class o extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final D f5462a;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(D d3, String str, int i2, g gVar) {
        this(d3, (i2 & 2) != 0 ? null : str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(D d3, String str) {
        super(str);
        l.checkNotNullParameter(d3, "fragment");
        this.f5462a = d3;
    }
}
