package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

public final class z implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f4643a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ B f4644b;

    public z(B b3, MaterialCalendarGridView materialCalendarGridView) {
        this.f4644b = b3;
        this.f4643a = materialCalendarGridView;
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        MaterialCalendarGridView materialCalendarGridView = this.f4643a;
        y a3 = materialCalendarGridView.a();
        if (i2 >= a3.a() && i2 <= a3.c()) {
            B b3 = this.f4644b;
            b3.f4553e.onDayClick(materialCalendarGridView.a().getItem(i2).longValue());
        }
    }
}
