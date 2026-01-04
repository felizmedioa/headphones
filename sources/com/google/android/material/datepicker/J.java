package com.google.android.material.datepicker;

import B0.g;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.syrstore.buds3prosamsung.R;
import java.util.Locale;

public final class J extends RecyclerView.a {

    /* renamed from: c  reason: collision with root package name */
    public final s f4558c;

    public J(s sVar) {
        this.f4558c = sVar;
    }

    public final int a() {
        return this.f4558c.f4590c0.f4567f;
    }

    public final RecyclerView.o c(ViewGroup viewGroup) {
        return new I((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }

    public void onBindViewHolder(I i2, int i3) {
        String str;
        s sVar = this.f4558c;
        int i4 = sVar.f4590c0.f4562a.f4633c + i3;
        i2.f4557t.setText(String.format(Locale.getDefault(), "%d", new Object[]{Integer.valueOf(i4)}));
        TextView textView = i2.f4557t;
        Context context = textView.getContext();
        if (H.b().get(1) == i4) {
            str = String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), new Object[]{Integer.valueOf(i4)});
        } else {
            str = String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), new Object[]{Integer.valueOf(i4)});
        }
        textView.setContentDescription(str);
        g gVar = sVar.f4594g0;
        if (H.b().get(1) == i4) {
            Object obj = gVar.f263c;
        } else {
            Object obj2 = gVar.f262b;
        }
        sVar.getClass();
        throw null;
    }
}
