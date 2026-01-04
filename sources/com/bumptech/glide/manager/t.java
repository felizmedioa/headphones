package com.bumptech.glide.manager;

import T0.s;
import java.util.ArrayList;
import java.util.Iterator;

public final class t implements C0368b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ E f4269a;

    public t(E e2) {
        this.f4269a = e2;
    }

    public void onConnectivityChanged(boolean z2) {
        ArrayList arrayList;
        s.assertMainThread();
        synchronized (this.f4269a) {
            arrayList = new ArrayList(this.f4269a.f4245b);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C0368b) it.next()).onConnectivityChanged(z2);
        }
    }
}
