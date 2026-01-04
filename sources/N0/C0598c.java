package n0;

import Q1.g;
import Q1.l;
import android.os.Bundle;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.savedstate.Recreator;

/* renamed from: n0.c  reason: case insensitive filesystem */
public final class C0598c {

    /* renamed from: d  reason: collision with root package name */
    public static final a f6273d = new a((g) null);

    /* renamed from: a  reason: collision with root package name */
    public final C0599d f6274a;

    /* renamed from: b  reason: collision with root package name */
    public final androidx.savedstate.a f6275b = new androidx.savedstate.a();

    /* renamed from: c  reason: collision with root package name */
    public boolean f6276c;

    /* renamed from: n0.c$a */
    public static final class a {
        public a(g gVar) {
        }

        public static C0598c a(C0599d dVar) {
            l.checkNotNullParameter(dVar, "owner");
            return new C0598c(dVar, (g) null);
        }
    }

    public C0598c(C0599d dVar, g gVar) {
        this.f6274a = dVar;
    }

    public final void performAttach() {
        C0599d dVar = this.f6274a;
        C0302q lifecycle = dVar.getLifecycle();
        if (lifecycle.a() == C0301p.f3485b) {
            lifecycle.addObserver(new Recreator(dVar));
            this.f6275b.performAttach$savedstate_release(lifecycle);
            this.f6276c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public final void performRestore(Bundle bundle) {
        if (!this.f6276c) {
            performAttach();
        }
        C0302q lifecycle = this.f6274a.getLifecycle();
        if (!lifecycle.a().a(C0301p.f3487d)) {
            this.f6275b.performRestore$savedstate_release(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.a()).toString());
    }

    public final void performSave(Bundle bundle) {
        l.checkNotNullParameter(bundle, "outBundle");
        this.f6275b.performSave(bundle);
    }
}
