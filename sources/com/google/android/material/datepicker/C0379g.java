package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* renamed from: com.google.android.material.datepicker.g  reason: case insensitive filesystem */
public final class C0379g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ B f4574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f4575b;

    public C0379g(s sVar, B b3) {
        this.f4575b = sVar;
        this.f4574a = b3;
    }

    public void onClick(View view) {
        s sVar = this.f4575b;
        int j02 = ((LinearLayoutManager) sVar.f4596i0.getLayoutManager()).j0() - 1;
        if (j02 >= 0) {
            Calendar a3 = H.a(this.f4574a.f4551c.f4562a.f4631a);
            a3.add(2, j02);
            sVar.t(new x(a3));
        }
    }
}
