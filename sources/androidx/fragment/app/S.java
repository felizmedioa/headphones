package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class S {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList f3221a = new CopyOnWriteArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final FragmentManager f3222b;

    public S(FragmentManager fragmentManager) {
        this.f3222b = fragmentManager;
    }

    public final void a(D d3, Bundle bundle, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.a(d3, bundle, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentActivityCreated(fragmentManager, d3, bundle);
            }
        }
    }

    public final void b(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        Context context = fragmentManager.f3178v.f3213b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.b(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentAttached(fragmentManager, d3, context);
            }
        }
    }

    public final void c(D d3, Bundle bundle, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.c(d3, bundle, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentCreated(fragmentManager, d3, bundle);
            }
        }
    }

    public final void d(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.d(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentDestroyed(fragmentManager, d3);
            }
        }
    }

    public final void e(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.e(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentDetached(fragmentManager, d3);
            }
        }
    }

    public final void f(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.f(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentPaused(fragmentManager, d3);
            }
        }
    }

    public final void g(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        Context context = fragmentManager.f3178v.f3213b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.g(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentPreAttached(fragmentManager, d3, context);
            }
        }
    }

    public final void h(D d3, Bundle bundle, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.h(d3, bundle, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentPreCreated(fragmentManager, d3, bundle);
            }
        }
    }

    public final void i(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.i(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentResumed(fragmentManager, d3);
            }
        }
    }

    public final void j(D d3, Bundle bundle, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.j(d3, bundle, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentSaveInstanceState(fragmentManager, d3, bundle);
            }
        }
    }

    public final void k(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.k(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentStarted(fragmentManager, d3);
            }
        }
    }

    public final void l(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.l(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentStopped(fragmentManager, d3);
            }
        }
    }

    public final void m(D d3, View view, Bundle bundle, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.m(d3, view, bundle, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentViewCreated(fragmentManager, d3, view, bundle);
            }
        }
    }

    public final void n(D d3, boolean z2) {
        FragmentManager fragmentManager = this.f3222b;
        D d4 = fragmentManager.f3180x;
        if (d4 != null) {
            d4.g().f3170n.n(d3, true);
        }
        Iterator it = this.f3221a.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (!z2 || q2.f3220b) {
                q2.f3219a.onFragmentViewDestroyed(fragmentManager, d3);
            }
        }
    }

    public void registerFragmentLifecycleCallbacks(FragmentManager.a aVar, boolean z2) {
        this.f3221a.add(new Q(aVar, z2));
    }

    public void unregisterFragmentLifecycleCallbacks(FragmentManager.a aVar) {
        synchronized (this.f3221a) {
            try {
                int size = this.f3221a.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    } else if (((Q) this.f3221a.get(i2)).f3219a == aVar) {
                        this.f3221a.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
