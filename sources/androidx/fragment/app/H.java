package androidx.fragment.app;

import android.content.Context;
import b.C0338c;

public final /* synthetic */ class H implements C0338c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ I f3191a;

    public /* synthetic */ H(I i2) {
        this.f3191a = i2;
    }

    public final void onContextAvailable(Context context) {
        this.f3191a.mFragments.attachHost((D) null);
    }
}
