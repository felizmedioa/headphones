package androidx.fragment.app;

import H.L;
import H.t;
import R.a;
import android.content.res.Configuration;

public final /* synthetic */ class T implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3223a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f3224b;

    public /* synthetic */ T(FragmentManager fragmentManager, int i2) {
        this.f3223a = i2;
        this.f3224b = fragmentManager;
    }

    public final void accept(Object obj) {
        switch (this.f3223a) {
            case 0:
                Configuration configuration = (Configuration) obj;
                FragmentManager fragmentManager = this.f3224b;
                if (fragmentManager.H()) {
                    fragmentManager.h(false, configuration);
                    return;
                }
                return;
            case 1:
                Integer num = (Integer) obj;
                FragmentManager fragmentManager2 = this.f3224b;
                if (fragmentManager2.H() && num.intValue() == 80) {
                    fragmentManager2.l(false);
                    return;
                }
                return;
            case 2:
                t tVar = (t) obj;
                FragmentManager fragmentManager3 = this.f3224b;
                if (fragmentManager3.H()) {
                    fragmentManager3.m(tVar.f1023a, false);
                    return;
                }
                return;
            default:
                L l2 = (L) obj;
                FragmentManager fragmentManager4 = this.f3224b;
                if (fragmentManager4.H()) {
                    fragmentManager4.r(l2.f995a, false);
                    return;
                }
                return;
        }
    }
}
