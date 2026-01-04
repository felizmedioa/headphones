package H;

import Q1.l;
import android.content.res.Configuration;

public final class t {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1023a;

    public t(boolean z2) {
        this.f1023a = z2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public t(boolean z2, Configuration configuration) {
        this(z2);
        l.checkNotNullParameter(configuration, "newConfig");
    }
}
