package E0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;

/* renamed from: E0.o  reason: case insensitive filesystem */
public final class C0071o implements L, C0074s {

    /* renamed from: a  reason: collision with root package name */
    public final Context f878a;

    public C0071o(Context context) {
        this.f878a = context;
    }

    public final Class a() {
        return AssetFileDescriptor.class;
    }

    public final K b(S s2) {
        return new C0075t(this.f878a, (C0074s) this);
    }

    public final Object c(Resources resources, int i2, Resources.Theme theme) {
        return resources.openRawResourceFd(i2);
    }

    public void close(AssetFileDescriptor assetFileDescriptor) {
        assetFileDescriptor.close();
    }

    public void teardown() {
    }
}
