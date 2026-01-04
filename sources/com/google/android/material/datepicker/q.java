package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

public final class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ B f4587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f4588b;

    public q(s sVar, B b3) {
        this.f4588b = sVar;
        this.f4587a = b3;
    }

    public void onClick(View view) {
        s sVar = this.f4588b;
        int i02 = ((LinearLayoutManager) sVar.f4596i0.getLayoutManager()).i0() + 1;
        if (i02 < sVar.f4596i0.getAdapter().a()) {
            Calendar a3 = H.a(this.f4587a.f4551c.f4562a.f4631a);
            a3.add(2, i02);
            sVar.t(new x(a3));
        }
    }
}
