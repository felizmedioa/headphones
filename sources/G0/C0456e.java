package g0;

import C.O;
import Q1.l;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.D;
import androidx.fragment.app.FragmentManager;
import java.util.Set;

/* renamed from: g0.e  reason: case insensitive filesystem */
public abstract class C0456e {

    /* renamed from: a  reason: collision with root package name */
    public static final C0455d f5461a = C0455d.f5458c;

    public static C0455d a(D d3) {
        while (d3 != null) {
            if (d3.j()) {
                FragmentManager g2 = d3.g();
                l.checkNotNullExpressionValue(g2, "declaringFragment.parentFragmentManager");
                C0455d dVar = g2.f3156P;
                if (dVar != null) {
                    l.checkNotNull(dVar);
                    return dVar;
                }
            }
            d3 = d3.f3119w;
        }
        return f5461a;
    }

    public static void b(C0455d dVar, o oVar) {
        D d3 = oVar.f5462a;
        String name = d3.getClass().getName();
        C0453b bVar = C0453b.f5450a;
        Set set = dVar.f5459a;
        if (set.contains(bVar)) {
            Log.d("FragmentStrictMode", "Policy violation in ".concat(name), oVar);
        }
        if (set.contains(C0453b.f5451b)) {
            O o2 = new O(4, name, oVar);
            if (d3.j()) {
                Handler handler = d3.g().f3178v.f3214c;
                l.checkNotNullExpressionValue(handler, "fragment.parentFragmentManager.host.handler");
                if (!l.a(handler.getLooper(), Looper.myLooper())) {
                    handler.post(o2);
                } else {
                    o2.run();
                    throw null;
                }
            } else {
                o2.run();
                throw null;
            }
        }
    }

    public static void c(o oVar) {
        if (FragmentManager.F(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(oVar.f5462a.getClass().getName()), oVar);
        }
    }

    public static boolean d(C0455d dVar, Class cls, Class cls2) {
        Set set = (Set) dVar.f5460b.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (!l.a(cls2.getSuperclass(), o.class)) {
            Class superclass = cls2.getSuperclass();
            l.checkNotNullParameter(set, "<this>");
            if (set.contains(superclass)) {
                return false;
            }
        }
        return !set.contains(cls2);
    }

    public static final void onFragmentReuse(D d3, String str) {
        l.checkNotNullParameter(d3, "fragment");
        l.checkNotNullParameter(str, "previousFragmentId");
        C0452a aVar = new C0452a(d3, str);
        c(aVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5452c) && d(a3, d3.getClass(), C0452a.class)) {
            b(a3, aVar);
        }
    }

    public static final void onFragmentTagUsage(D d3, ViewGroup viewGroup) {
        l.checkNotNullParameter(d3, "fragment");
        f fVar = new f(d3, viewGroup);
        c(fVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5453d) && d(a3, d3.getClass(), f.class)) {
            b(a3, fVar);
        }
    }

    public static final void onGetRetainInstanceUsage(D d3) {
        l.checkNotNullParameter(d3, "fragment");
        g gVar = new g(d3);
        c(gVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5454e) && d(a3, d3.getClass(), g.class)) {
            b(a3, gVar);
        }
    }

    public static final void onGetTargetFragmentRequestCodeUsage(D d3) {
        l.checkNotNullParameter(d3, "fragment");
        h hVar = new h(d3);
        c(hVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5456g) && d(a3, d3.getClass(), h.class)) {
            b(a3, hVar);
        }
    }

    public static final void onGetTargetFragmentUsage(D d3) {
        l.checkNotNullParameter(d3, "fragment");
        i iVar = new i(d3);
        c(iVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5456g) && d(a3, d3.getClass(), i.class)) {
            b(a3, iVar);
        }
    }

    public static final void onSetRetainInstanceUsage(D d3) {
        l.checkNotNullParameter(d3, "fragment");
        k kVar = new k(d3);
        c(kVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5454e) && d(a3, d3.getClass(), k.class)) {
            b(a3, kVar);
        }
    }

    public static final void onSetTargetFragmentUsage(D d3, D d4, int i2) {
        l.checkNotNullParameter(d3, "violatingFragment");
        l.checkNotNullParameter(d4, "targetFragment");
        l lVar = new l(d3, d4, i2);
        c(lVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5456g) && d(a3, d3.getClass(), l.class)) {
            b(a3, lVar);
        }
    }

    public static final void onSetUserVisibleHint(D d3, boolean z2) {
        l.checkNotNullParameter(d3, "fragment");
        m mVar = new m(d3, z2);
        c(mVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.f5455f) && d(a3, d3.getClass(), m.class)) {
            b(a3, mVar);
        }
    }

    public static final void onWrongFragmentContainer(D d3, ViewGroup viewGroup) {
        l.checkNotNullParameter(d3, "fragment");
        l.checkNotNullParameter(viewGroup, "container");
        p pVar = new p(d3, viewGroup);
        c(pVar);
        C0455d a3 = a(d3);
        if (a3.f5459a.contains(C0453b.h) && d(a3, d3.getClass(), p.class)) {
            b(a3, pVar);
        }
    }
}
