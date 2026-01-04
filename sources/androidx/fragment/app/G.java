package androidx.fragment.app;

import R.a;
import android.content.Intent;
import android.content.res.Configuration;

public final /* synthetic */ class G implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3187a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ I f3188b;

    public /* synthetic */ G(I i2, int i3) {
        this.f3187a = i3;
        this.f3188b = i2;
    }

    public final void accept(Object obj) {
        switch (this.f3187a) {
            case 0:
                Configuration configuration = (Configuration) obj;
                this.f3188b.mFragments.noteStateNotSaved();
                return;
            default:
                Intent intent = (Intent) obj;
                this.f3188b.mFragments.noteStateNotSaved();
                return;
        }
    }
}
