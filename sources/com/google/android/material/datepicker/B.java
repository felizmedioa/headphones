package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.syrstore.buds3prosamsung.R;
import java.util.Calendar;

public final class B extends RecyclerView.a {

    /* renamed from: c  reason: collision with root package name */
    public final C0374b f4551c;

    /* renamed from: d  reason: collision with root package name */
    public final C0377e f4552d;

    /* renamed from: e  reason: collision with root package name */
    public final k f4553e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4554f;

    public B(ContextThemeWrapper contextThemeWrapper, C0374b bVar, C0377e eVar, k kVar) {
        int i2;
        x xVar = bVar.f4562a;
        x xVar2 = bVar.f4565d;
        if (xVar.f4631a.compareTo(xVar2.f4631a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (xVar2.f4631a.compareTo(bVar.f4563b.f4631a) <= 0) {
            int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * y.f4638d;
            if (u.x(contextThemeWrapper, 16843277)) {
                i2 = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
            } else {
                i2 = 0;
            }
            this.f4554f = dimensionPixelSize + i2;
            this.f4551c = bVar;
            this.f4552d = eVar;
            this.f4553e = kVar;
            setHasStableIds(true);
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    public final int a() {
        return this.f4551c.f4568g;
    }

    public final long b(int i2) {
        Calendar a3 = H.a(this.f4551c.f4562a.f4631a);
        a3.add(2, i2);
        a3.set(5, 1);
        Calendar a4 = H.a(a3);
        a4.get(2);
        a4.get(1);
        a4.getMaximum(7);
        a4.getActualMaximum(5);
        a4.getTimeInMillis();
        return a4.getTimeInMillis();
    }

    public final RecyclerView.o c(ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!u.x(viewGroup.getContext(), 16843277)) {
            return new A(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.g(-1, this.f4554f));
        return new A(linearLayout, true);
    }

    public void onBindViewHolder(A a3, int i2) {
        C0374b bVar = this.f4551c;
        Calendar a4 = H.a(bVar.f4562a.f4631a);
        a4.add(2, i2);
        x xVar = new x(a4);
        a3.f4549t.setText(xVar.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) a3.f4550u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !xVar.equals(materialCalendarGridView.a().f4640a)) {
            new y(xVar, bVar, this.f4552d);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().updateSelectedStates(materialCalendarGridView);
        materialCalendarGridView.setOnItemClickListener(new z(this, materialCalendarGridView));
    }
}
