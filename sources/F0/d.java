package F0;

import E0.K;
import E0.L;
import E0.S;
import android.content.Context;
import android.net.Uri;
import java.io.File;

public abstract class d implements L {

    /* renamed from: a  reason: collision with root package name */
    public final Context f917a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f918b;

    public d(Context context, Class cls) {
        this.f917a = context;
        this.f918b = cls;
    }

    public final K b(S s2) {
        Class cls = this.f918b;
        return new i(this.f917a, s2.c(File.class, cls), s2.c(Uri.class, cls), cls);
    }

    public final void teardown() {
    }
}
