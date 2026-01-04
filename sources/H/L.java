package H;

import Q1.l;
import android.content.res.Configuration;

public final class L {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f995a;

    public L(boolean z2) {
        this.f995a = z2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public L(boolean z2, Configuration configuration) {
        this(z2);
        l.checkNotNullParameter(configuration, "newConfig");
    }
}
