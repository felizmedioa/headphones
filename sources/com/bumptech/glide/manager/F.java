package com.bumptech.glide.manager;

import Q0.k;
import T0.s;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

public final class F implements l {

    /* renamed from: a  reason: collision with root package name */
    public final Set f4247a = Collections.newSetFromMap(new WeakHashMap());

    public void clear() {
        this.f4247a.clear();
    }

    public void onDestroy() {
        Iterator it = s.d(this.f4247a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onDestroy();
        }
    }

    public void onStart() {
        Iterator it = s.d(this.f4247a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onStart();
        }
    }

    public void onStop() {
        Iterator it = s.d(this.f4247a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onStop();
        }
    }

    public void track(k kVar) {
        this.f4247a.add(kVar);
    }

    public void untrack(k kVar) {
        this.f4247a.remove(kVar);
    }
}
