package com.google.android.material.datepicker;

import android.os.Build;
import android.widget.BaseAdapter;
import java.util.Calendar;

/* renamed from: com.google.android.material.datepicker.f  reason: case insensitive filesystem */
public class C0378f extends BaseAdapter {

    /* renamed from: d  reason: collision with root package name */
    public static final int f4570d;

    /* renamed from: a  reason: collision with root package name */
    public final Calendar f4571a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4572b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4573c;

    static {
        int i2;
        if (Build.VERSION.SDK_INT >= 26) {
            i2 = 4;
        } else {
            i2 = 1;
        }
        f4570d = i2;
    }

    public C0378f() {
        Calendar c3 = H.c((Calendar) null);
        this.f4571a = c3;
        this.f4572b = c3.getMaximum(7);
        this.f4573c = c3.getFirstDayOfWeek();
    }

    public final int getCount() {
        return this.f4572b;
    }

    public final Object getItem(int i2) {
        int i3 = this.f4572b;
        if (i2 >= i3) {
            return null;
        }
        int i4 = i2 + this.f4573c;
        if (i4 > i3) {
            i4 -= i3;
        }
        return Integer.valueOf(i4);
    }

    public final long getItemId(int i2) {
        return 0;
    }

    /* JADX WARNING: type inference failed for: r6v7, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = r6
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r6 != 0) goto L_0x0018
            android.content.Context r6 = r7.getContext()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r1 = 2131427408(0x7f0b0050, float:1.8476431E38)
            android.view.View r6 = r6.inflate(r1, r7, r0)
            r1 = r6
            android.widget.TextView r1 = (android.widget.TextView) r1
        L_0x0018:
            int r6 = r4.f4573c
            int r5 = r5 + r6
            int r6 = r4.f4572b
            if (r5 <= r6) goto L_0x0020
            int r5 = r5 - r6
        L_0x0020:
            java.util.Calendar r6 = r4.f4571a
            r2 = 7
            r6.set(r2, r5)
            android.content.res.Resources r5 = r1.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            java.util.Locale r5 = r5.locale
            int r3 = f4570d
            java.lang.String r5 = r6.getDisplayName(r2, r3, r5)
            r1.setText(r5)
            android.content.Context r5 = r7.getContext()
            r7 = 2131755134(0x7f10007e, float:1.9141139E38)
            java.lang.String r5 = r5.getString(r7)
            r7 = 2
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r6 = r6.getDisplayName(r2, r7, r3)
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r7[r0] = r6
            java.lang.String r5 = java.lang.String.format(r5, r7)
            r1.setContentDescription(r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C0378f.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public C0378f(int i2) {
        Calendar c3 = H.c((Calendar) null);
        this.f4571a = c3;
        this.f4572b = c3.getMaximum(7);
        this.f4573c = i2;
    }
}
