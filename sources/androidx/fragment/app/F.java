package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.C0300o;
import n0.C0597b;

public final /* synthetic */ class F implements C0597b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3129a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3130b;

    public /* synthetic */ F(int i2, Object obj) {
        this.f3129a = i2;
        this.f3130b = obj;
    }

    public final Bundle a() {
        Object obj = this.f3130b;
        switch (this.f3129a) {
            case 0:
                String str = I.LIFECYCLE_TAG;
                I i2 = (I) obj;
                i2.markFragmentsCreated();
                i2.mFragmentLifecycleRegistry.handleLifecycleEvent(C0300o.ON_STOP);
                return new Bundle();
            default:
                return ((C0267j0) obj).U();
        }
    }
}
