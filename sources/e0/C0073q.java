package E0;

import android.content.Context;
import android.content.res.Resources;
import java.io.InputStream;

/* renamed from: E0.q  reason: case insensitive filesystem */
public final class C0073q implements L, C0074s {

    /* renamed from: a  reason: collision with root package name */
    public final Context f880a;

    public C0073q(Context context) {
        this.f880a = context;
    }

    public final Class a() {
        return InputStream.class;
    }

    public final K b(S s2) {
        return new C0075t(this.f880a, (C0074s) this);
    }

    public final Object c(Resources resources, int i2, Resources.Theme theme) {
        return resources.openRawResource(i2);
    }

    public void close(InputStream inputStream) {
        inputStream.close();
    }

    public void teardown() {
    }
}
