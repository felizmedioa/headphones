package com.google.android.material.bottomsheet;

import S.S;
import S.Y0;
import android.view.View;

public final class b implements S {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f4470a;

    public b(e eVar) {
        this.f4470a = eVar;
    }

    public final Y0 i(View view, Y0 y02) {
        e eVar = this.f4470a;
        d dVar = eVar.f4483n;
        if (dVar != null) {
            eVar.f4476f.removeBottomSheetCallback(dVar);
        }
        d dVar2 = new d(eVar.f4478i, y02);
        eVar.f4483n = dVar2;
        dVar2.c(eVar.getWindow());
        eVar.f4476f.addBottomSheetCallback(eVar.f4483n);
        return y02;
    }
}
