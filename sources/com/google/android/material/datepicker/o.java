package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Build;
import android.text.format.DateUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

public final class o extends RecyclerView.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ B f4583a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialButton f4584b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ s f4585c;

    public o(s sVar, B b3, MaterialButton materialButton) {
        this.f4585c = sVar;
        this.f4583a = b3;
        this.f4584b = materialButton;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            recyclerView.announceForAccessibility(this.f4584b.getText());
        }
    }

    public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        int i4;
        String str;
        s sVar = this.f4585c;
        if (i2 < 0) {
            i4 = ((LinearLayoutManager) sVar.f4596i0.getLayoutManager()).i0();
        } else {
            i4 = ((LinearLayoutManager) sVar.f4596i0.getLayoutManager()).j0();
        }
        C0374b bVar = this.f4583a.f4551c;
        Calendar a3 = H.a(bVar.f4562a.f4631a);
        a3.add(2, i4);
        sVar.f4592e0 = new x(a3);
        Calendar a4 = H.a(bVar.f4562a.f4631a);
        a4.add(2, i4);
        a4.set(5, 1);
        Calendar a5 = H.a(a4);
        a5.get(2);
        a5.get(1);
        a5.getMaximum(7);
        a5.getActualMaximum(5);
        a5.getTimeInMillis();
        long timeInMillis = a5.getTimeInMillis();
        if (Build.VERSION.SDK_INT >= 24) {
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = H.f4556a;
            DateFormat d3 = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            d3.setTimeZone(TimeZone.getTimeZone("UTC"));
            DisplayContext unused = DisplayContext.CAPITALIZATION_FOR_STANDALONE;
            d3.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            str = d3.format(new Date(timeInMillis));
        } else {
            str = DateUtils.formatDateTime((Context) null, timeInMillis, 8228);
        }
        this.f4584b.setText(str);
    }
}
