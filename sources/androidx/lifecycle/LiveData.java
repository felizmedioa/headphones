package androidx.lifecycle;

import I.c;
import androidx.fragment.app.C0280u;
import java.util.Iterator;
import java.util.Map;
import o.C0603a;
import p.C0629c;
import p.C0630d;
import p.C0631e;
import p.C0632f;

public abstract class LiveData {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f3416k = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f3417a;

    /* renamed from: b  reason: collision with root package name */
    public final C0632f f3418b;

    /* renamed from: c  reason: collision with root package name */
    public int f3419c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3420d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f3421e;

    /* renamed from: f  reason: collision with root package name */
    public volatile Object f3422f;

    /* renamed from: g  reason: collision with root package name */
    public int f3423g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3424i;

    /* renamed from: j  reason: collision with root package name */
    public final A f3425j;

    public class LifecycleBoundObserver extends C implements C0306v {

        /* renamed from: e  reason: collision with root package name */
        public final C0308x f3426e;

        public LifecycleBoundObserver(C0308x xVar, F f2) {
            super(LiveData.this, f2);
            this.f3426e = xVar;
        }

        public final void b() {
            this.f3426e.getLifecycle().removeObserver(this);
        }

        public final boolean c(C0308x xVar) {
            if (this.f3426e == xVar) {
                return true;
            }
            return false;
        }

        public final boolean d() {
            return this.f3426e.getLifecycle().a().a(C0301p.f3487d);
        }

        public void onStateChanged(C0308x xVar, C0300o oVar) {
            C0308x xVar2 = this.f3426e;
            C0301p a3 = xVar2.getLifecycle().a();
            if (a3 == C0301p.f3484a) {
                LiveData.this.removeObserver(this.f3395a);
                return;
            }
            C0301p pVar = null;
            while (pVar != a3) {
                a(d());
                pVar = a3;
                a3 = xVar2.getLifecycle().a();
            }
        }
    }

    public LiveData(Object obj) {
        this.f3417a = new Object();
        this.f3418b = new C0632f();
        this.f3419c = 0;
        this.f3422f = f3416k;
        this.f3425j = new A(this);
        this.f3421e = obj;
        this.f3423g = 0;
    }

    public static void a(String str) {
        if (!C0603a.b().f6368a.a()) {
            throw new IllegalStateException(c.l("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(C c3) {
        if (c3.f3396b) {
            if (!c3.d()) {
                c3.a(false);
                return;
            }
            int i2 = c3.f3397c;
            int i3 = this.f3423g;
            if (i2 < i3) {
                c3.f3397c = i3;
                ((C0280u) c3.f3395a).onChanged(this.f3421e);
            }
        }
    }

    public final void c(C c3) {
        if (this.h) {
            this.f3424i = true;
            return;
        }
        this.h = true;
        do {
            this.f3424i = false;
            if (c3 == null) {
                C0632f fVar = this.f3418b;
                fVar.getClass();
                C0630d dVar = new C0630d(fVar);
                fVar.f6534c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((C) ((Map.Entry) dVar.next()).getValue());
                    if (this.f3424i) {
                        break;
                    }
                }
            } else {
                b(c3);
                c3 = null;
            }
        } while (this.f3424i);
        this.h = false;
    }

    public void observe(C0308x xVar, F f2) {
        Object obj;
        a("observe");
        if (xVar.getLifecycle().a() != C0301p.f3484a) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(xVar, f2);
            C0632f fVar = this.f3418b;
            C0629c a3 = fVar.a(f2);
            if (a3 != null) {
                obj = a3.f6524b;
            } else {
                C0629c cVar = new C0629c(f2, lifecycleBoundObserver);
                fVar.f6535d++;
                C0629c cVar2 = fVar.f6533b;
                if (cVar2 == null) {
                    fVar.f6532a = cVar;
                    fVar.f6533b = cVar;
                } else {
                    cVar2.f6525c = cVar;
                    cVar.f6526d = cVar2;
                    fVar.f6533b = cVar;
                }
                obj = null;
            }
            C c3 = (C) obj;
            if (c3 != null && !c3.c(xVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (c3 == null) {
                xVar.getLifecycle().addObserver(lifecycleBoundObserver);
            }
        }
    }

    public void observeForever(F f2) {
        Object obj;
        a("observeForever");
        C c3 = new C(this, f2);
        C0632f fVar = this.f3418b;
        C0629c a3 = fVar.a(f2);
        if (a3 != null) {
            obj = a3.f6524b;
        } else {
            C0629c cVar = new C0629c(f2, c3);
            fVar.f6535d++;
            C0629c cVar2 = fVar.f6533b;
            if (cVar2 == null) {
                fVar.f6532a = cVar;
                fVar.f6533b = cVar;
            } else {
                cVar2.f6525c = cVar;
                cVar.f6526d = cVar2;
                fVar.f6533b = cVar;
            }
            obj = null;
        }
        C c4 = (C) obj;
        if (c4 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (c4 == null) {
            c3.a(true);
        }
    }

    public void removeObserver(F f2) {
        a("removeObserver");
        C c3 = (C) this.f3418b.b(f2);
        if (c3 != null) {
            c3.b();
            c3.a(false);
        }
    }

    public void removeObservers(C0308x xVar) {
        a("removeObservers");
        Iterator it = this.f3418b.iterator();
        while (true) {
            C0631e eVar = (C0631e) it;
            if (eVar.hasNext()) {
                Map.Entry entry = (Map.Entry) eVar.next();
                if (((C) entry.getValue()).c(xVar)) {
                    removeObserver((F) entry.getKey());
                }
            } else {
                return;
            }
        }
    }

    public void setValue(Object obj) {
        a("setValue");
        this.f3423g++;
        this.f3421e = obj;
        c((C) null);
    }

    public LiveData() {
        this.f3417a = new Object();
        this.f3418b = new C0632f();
        this.f3419c = 0;
        Object obj = f3416k;
        this.f3422f = obj;
        this.f3425j = new A(this);
        this.f3421e = obj;
        this.f3423g = -1;
    }
}
