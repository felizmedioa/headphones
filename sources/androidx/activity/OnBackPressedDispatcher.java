package androidx.activity;

import G1.f;
import Q1.g;
import Q1.j;
import Q1.l;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

public final class OnBackPressedDispatcher {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f2171a;

    /* renamed from: b  reason: collision with root package name */
    public final R.a f2172b;

    /* renamed from: c  reason: collision with root package name */
    public final f f2173c;

    /* renamed from: d  reason: collision with root package name */
    public s f2174d;

    /* renamed from: e  reason: collision with root package name */
    public final OnBackInvokedCallback f2175e;

    /* renamed from: f  reason: collision with root package name */
    public OnBackInvokedDispatcher f2176f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2177g;
    public boolean h;

    public final class LifecycleOnBackPressedCancellable implements C0306v, C0232c {

        /* renamed from: a  reason: collision with root package name */
        public final C0302q f2178a;

        /* renamed from: b  reason: collision with root package name */
        public final s f2179b;

        /* renamed from: c  reason: collision with root package name */
        public a f2180c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f2181d;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, C0302q qVar, s sVar) {
            l.checkNotNullParameter(qVar, "lifecycle");
            l.checkNotNullParameter(sVar, "onBackPressedCallback");
            this.f2181d = onBackPressedDispatcher;
            this.f2178a = qVar;
            this.f2179b = sVar;
            qVar.addObserver(this);
        }

        public void cancel() {
            this.f2178a.removeObserver(this);
            this.f2179b.removeCancellable(this);
            a aVar = this.f2180c;
            if (aVar != null) {
                aVar.cancel();
            }
            this.f2180c = null;
        }

        public void onStateChanged(C0308x xVar, C0300o oVar) {
            l.checkNotNullParameter(xVar, "source");
            l.checkNotNullParameter(oVar, "event");
            if (oVar == C0300o.ON_START) {
                this.f2180c = this.f2181d.a(this.f2179b);
            } else if (oVar == C0300o.ON_STOP) {
                a aVar = this.f2180c;
                if (aVar != null) {
                    aVar.cancel();
                }
            } else if (oVar == C0300o.ON_DESTROY) {
                cancel();
            }
        }
    }

    public final class a implements C0232c {

        /* renamed from: a  reason: collision with root package name */
        public final s f2182a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f2183b;

        public a(OnBackPressedDispatcher onBackPressedDispatcher, s sVar) {
            l.checkNotNullParameter(sVar, "onBackPressedCallback");
            this.f2183b = onBackPressedDispatcher;
            this.f2182a = sVar;
        }

        public void cancel() {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f2183b;
            f fVar = onBackPressedDispatcher.f2173c;
            s sVar = this.f2182a;
            fVar.remove(sVar);
            if (l.a(onBackPressedDispatcher.f2174d, sVar)) {
                sVar.handleOnBackCancelled();
                onBackPressedDispatcher.f2174d = null;
            }
            sVar.removeCancellable(this);
            P1.a enabledChangedCallback$activity_release = sVar.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.b();
            }
            sVar.setEnabledChangedCallback$activity_release((P1.a) null);
        }
    }

    public OnBackPressedDispatcher() {
        this((Runnable) null, 1, (g) null);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [P1.a, Q1.j] */
    public final a a(s sVar) {
        l.checkNotNullParameter(sVar, "onBackPressedCallback");
        this.f2173c.addLast(sVar);
        a aVar = new a(this, sVar);
        sVar.addCancellable(aVar);
        f();
        sVar.setEnabledChangedCallback$activity_release(new j(0, this, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0));
        return aVar;
    }

    public final void addCallback(s sVar) {
        l.checkNotNullParameter(sVar, "onBackPressedCallback");
        a(sVar);
    }

    public final void b() {
        Object obj;
        s sVar = this.f2174d;
        if (sVar == null) {
            f fVar = this.f2173c;
            ListIterator listIterator = fVar.listIterator(fVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((s) obj).isEnabled()) {
                    break;
                }
            }
            sVar = (s) obj;
        }
        this.f2174d = null;
        if (sVar != null) {
            sVar.handleOnBackCancelled();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: androidx.activity.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: androidx.activity.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: androidx.activity.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: androidx.activity.s} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(androidx.activity.C0231b r4) {
        /*
            r3 = this;
            androidx.activity.s r0 = r3.f2174d
            if (r0 != 0) goto L_0x0026
            G1.f r0 = r3.f2173c
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L_0x000e:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L_0x0022
            java.lang.Object r1 = r0.previous()
            r2 = r1
            androidx.activity.s r2 = (androidx.activity.s) r2
            boolean r2 = r2.isEnabled()
            if (r2 == 0) goto L_0x000e
            goto L_0x0023
        L_0x0022:
            r1 = 0
        L_0x0023:
            r0 = r1
            androidx.activity.s r0 = (androidx.activity.s) r0
        L_0x0026:
            if (r0 == 0) goto L_0x002b
            r0.handleOnBackProgressed(r4)
        L_0x002b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.OnBackPressedDispatcher.c(androidx.activity.b):void");
    }

    public final void d(C0231b bVar) {
        Object obj;
        f fVar = this.f2173c;
        ListIterator listIterator = fVar.listIterator(fVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((s) obj).isEnabled()) {
                break;
            }
        }
        s sVar = (s) obj;
        if (this.f2174d != null) {
            b();
        }
        this.f2174d = sVar;
        if (sVar != null) {
            sVar.handleOnBackStarted(bVar);
        }
    }

    public final void dispatchOnBackCancelled() {
        b();
    }

    public final void dispatchOnBackProgressed(C0231b bVar) {
        l.checkNotNullParameter(bVar, "backEvent");
        c(bVar);
    }

    public final void dispatchOnBackStarted(C0231b bVar) {
        l.checkNotNullParameter(bVar, "backEvent");
        d(bVar);
    }

    public final void e(boolean z2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f2176f;
        OnBackInvokedCallback onBackInvokedCallback = this.f2175e;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            z zVar = z.f2222a;
            if (z2 && !this.f2177g) {
                zVar.registerOnBackInvokedCallback(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f2177g = true;
            } else if (!z2 && this.f2177g) {
                zVar.unregisterOnBackInvokedCallback(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f2177g = false;
            }
        }
    }

    public final void f() {
        boolean z2 = this.h;
        f fVar = this.f2173c;
        boolean z3 = false;
        if (!(fVar instanceof Collection) || !fVar.isEmpty()) {
            Iterator it = fVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((s) it.next()).isEnabled()) {
                        z3 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.h = z3;
        if (z3 != z2) {
            R.a aVar = this.f2172b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z3));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                e(z3);
            }
        }
    }

    public final void onBackPressed() {
        Object obj;
        s sVar = this.f2174d;
        if (sVar == null) {
            f fVar = this.f2173c;
            ListIterator listIterator = fVar.listIterator(fVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((s) obj).isEnabled()) {
                    break;
                }
            }
            sVar = (s) obj;
        }
        this.f2174d = null;
        if (sVar != null) {
            sVar.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.f2171a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void setOnBackInvokedDispatcher(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        l.checkNotNullParameter(onBackInvokedDispatcher, "invoker");
        this.f2176f = onBackInvokedDispatcher;
        e(this.h);
    }

    public OnBackPressedDispatcher(Runnable runnable, R.a aVar) {
        OnBackInvokedCallback onBackInvokedCallback;
        this.f2171a = runnable;
        this.f2172b = aVar;
        this.f2173c = new f();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            if (i2 >= 34) {
                t tVar = new t(this);
                u uVar = new u(this);
                v vVar = new v(this);
                w wVar = new w(this);
                l.checkNotNullParameter(tVar, "onBackStarted");
                l.checkNotNullParameter(uVar, "onBackProgressed");
                l.checkNotNullParameter(vVar, "onBackInvoked");
                l.checkNotNullParameter(wVar, "onBackCancelled");
                onBackInvokedCallback = new A(tVar, uVar, vVar, wVar);
            } else {
                x xVar = new x(this);
                l.checkNotNullParameter(xVar, "onBackInvoked");
                onBackInvokedCallback = new y(0, xVar);
            }
            this.f2175e = onBackInvokedCallback;
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [P1.a, Q1.j] */
    public final void addCallback(C0308x xVar, s sVar) {
        l.checkNotNullParameter(xVar, "owner");
        l.checkNotNullParameter(sVar, "onBackPressedCallback");
        C0302q lifecycle = xVar.getLifecycle();
        if (lifecycle.a() != C0301p.f3484a) {
            sVar.addCancellable(new LifecycleOnBackPressedCancellable(this, lifecycle, sVar));
            f();
            sVar.setEnabledChangedCallback$activity_release(new j(0, this, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0));
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, (R.a) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OnBackPressedDispatcher(Runnable runnable, int i2, g gVar) {
        this((i2 & 1) != 0 ? null : runnable);
    }
}
