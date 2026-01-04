package com.google.android.material.datepicker;

import S.C0167x0;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.syrstore.buds3prosamsung.R;

public final class A extends RecyclerView.o {

    /* renamed from: t  reason: collision with root package name */
    public final TextView f4549t;

    /* renamed from: u  reason: collision with root package name */
    public final MaterialCalendarGridView f4550u;

    public A(LinearLayout linearLayout, boolean z2) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f4549t = textView;
        C0167x0.setAccessibilityHeading(textView, true);
        this.f4550u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (!z2) {
            textView.setVisibility(8);
        }
    }
}
