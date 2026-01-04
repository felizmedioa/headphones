package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.C0295j;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0309y;
import androidx.lifecycle.P;
import androidx.lifecycle.T;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.savedstate.a;
import i0.c;
import i0.f;
import n0.C0598c;
import n0.C0599d;

public final class F0 implements C0295j, C0599d, b0 {

    /* renamed from: a  reason: collision with root package name */
    public final D f3131a;

    /* renamed from: b  reason: collision with root package name */
    public final a0 f3132b;

    /* renamed from: c  reason: collision with root package name */
    public Y f3133c;

    /* renamed from: d  reason: collision with root package name */
    public C0309y f3134d = null;

    /* renamed from: e  reason: collision with root package name */
    public C0598c f3135e = null;

    public F0(D d3, a0 a0Var) {
        this.f3131a = d3;
        this.f3132b = a0Var;
    }

    public final void a(C0300o oVar) {
        this.f3134d.handleLifecycleEvent(oVar);
    }

    public final void b() {
        if (this.f3134d == null) {
            this.f3134d = new C0309y(this);
            C0598c.f6273d.getClass();
            C0598c a3 = C0598c.a.a(this);
            this.f3135e = a3;
            a3.performAttach();
            P.enableSavedStateHandles(this);
        }
    }

    public final c getDefaultViewModelCreationExtras() {
        Application application;
        D d3 = this.f3131a;
        Context applicationContext = d3.q().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        f fVar = new f();
        if (application != null) {
            fVar.set(X.a.f3468g, application);
        }
        fVar.set(P.f3438a, this);
        fVar.set(P.f3439b, this);
        Bundle bundle = d3.f3104g;
        if (bundle != null) {
            fVar.set(P.f3440c, bundle);
        }
        return fVar;
    }

    public final Y getDefaultViewModelProviderFactory() {
        Application application;
        D d3 = this.f3131a;
        Y defaultViewModelProviderFactory = d3.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(d3.f3093U)) {
            this.f3133c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f3133c == null) {
            Context applicationContext = d3.q().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                } else if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                } else {
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                }
            }
            this.f3133c = new T(application, this, d3.f3104g);
        }
        return this.f3133c;
    }

    public final C0302q getLifecycle() {
        b();
        return this.f3134d;
    }

    public final a getSavedStateRegistry() {
        b();
        return this.f3135e.f6275b;
    }

    public final a0 getViewModelStore() {
        b();
        return this.f3132b;
    }
}
