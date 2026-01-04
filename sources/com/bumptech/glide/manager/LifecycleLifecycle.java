package com.bumptech.glide.manager;

import T0.s;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0307w;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.G;
import java.util.HashSet;
import java.util.Iterator;

final class LifecycleLifecycle implements k, C0307w {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f4248a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    public final C0302q f4249b;

    public LifecycleLifecycle(C0302q qVar) {
        this.f4249b = qVar;
        qVar.addObserver(this);
    }

    public void addListener(l lVar) {
        this.f4248a.add(lVar);
        C0302q qVar = this.f4249b;
        if (qVar.a() == C0301p.f3484a) {
            lVar.onDestroy();
        } else if (qVar.a().a(C0301p.f3487d)) {
            lVar.onStart();
        } else {
            lVar.onStop();
        }
    }

    @G(C0300o.ON_DESTROY)
    public void onDestroy(C0308x xVar) {
        Iterator it = s.d(this.f4248a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onDestroy();
        }
        xVar.getLifecycle().removeObserver(this);
    }

    @G(C0300o.ON_START)
    public void onStart(C0308x xVar) {
        Iterator it = s.d(this.f4248a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStart();
        }
    }

    @G(C0300o.ON_STOP)
    public void onStop(C0308x xVar) {
        Iterator it = s.d(this.f4248a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStop();
        }
    }

    public void removeListener(l lVar) {
        this.f4248a.remove(lVar);
    }
}
