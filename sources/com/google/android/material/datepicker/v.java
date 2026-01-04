package com.google.android.material.datepicker;

import java.util.Iterator;

public final class v extends C {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f4628a;

    public v(w wVar) {
        this.f4628a = wVar;
    }

    public void onIncompleteSelectionChanged() {
        Iterator it = this.f4628a.f4555a0.iterator();
        while (it.hasNext()) {
            ((C) it.next()).onIncompleteSelectionChanged();
        }
    }

    public void onSelectionChanged(Object obj) {
        Iterator it = this.f4628a.f4555a0.iterator();
        while (it.hasNext()) {
            ((C) it.next()).onSelectionChanged(obj);
        }
    }
}
