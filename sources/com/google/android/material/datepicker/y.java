package com.google.android.material.datepicker;

import B0.g;
import android.widget.BaseAdapter;
import java.util.Calendar;

public final class y extends BaseAdapter {

    /* renamed from: d  reason: collision with root package name */
    public static final int f4638d = H.c((Calendar) null).getMaximum(4);

    /* renamed from: e  reason: collision with root package name */
    public static final int f4639e = ((H.c((Calendar) null).getMaximum(7) + H.c((Calendar) null).getMaximum(5)) - 1);

    /* renamed from: a  reason: collision with root package name */
    public final x f4640a;

    /* renamed from: b  reason: collision with root package name */
    public g f4641b;

    /* renamed from: c  reason: collision with root package name */
    public final C0374b f4642c;

    public y(x xVar, C0374b bVar, C0377e eVar) {
        this.f4640a = xVar;
        this.f4642c = bVar;
        throw null;
    }

    public final int a() {
        int i2 = this.f4642c.f4566e;
        x xVar = this.f4640a;
        Calendar calendar = xVar.f4631a;
        int i3 = calendar.get(7);
        if (i2 <= 0) {
            i2 = calendar.getFirstDayOfWeek();
        }
        int i4 = i3 - i2;
        if (i4 < 0) {
            return i4 + xVar.f4634d;
        }
        return i4;
    }

    /* renamed from: b */
    public final Long getItem(int i2) {
        if (i2 < a() || i2 > c()) {
            return null;
        }
        Calendar a3 = H.a(this.f4640a.f4631a);
        a3.set(5, (i2 - a()) + 1);
        return Long.valueOf(a3.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f4640a.f4635e) - 1;
    }

    public final int getCount() {
        return f4639e;
    }

    public final long getItemId(int i2) {
        return (long) (i2 / this.f4640a.f4634d);
    }

    /* JADX WARNING: type inference failed for: r6v10, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            android.content.Context r2 = r7.getContext()
            B0.g r3 = r4.f4641b
            if (r3 != 0) goto L_0x0011
            B0.g r3 = new B0.g
            r3.<init>((android.content.Context) r2)
            r4.f4641b = r3
        L_0x0011:
            r2 = r6
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r6 != 0) goto L_0x0028
            android.content.Context r6 = r7.getContext()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r2 = 2131427407(0x7f0b004f, float:1.847643E38)
            android.view.View r6 = r6.inflate(r2, r7, r1)
            r2 = r6
            android.widget.TextView r2 = (android.widget.TextView) r2
        L_0x0028:
            int r6 = r4.a()
            int r6 = r5 - r6
            if (r6 < 0) goto L_0x005d
            com.google.android.material.datepicker.x r7 = r4.f4640a
            int r3 = r7.f4635e
            if (r6 < r3) goto L_0x0037
            goto L_0x005d
        L_0x0037:
            int r6 = r6 + r0
            r2.setTag(r7)
            android.content.res.Resources r7 = r2.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[r0]
            r3[r1] = r6
            java.lang.String r6 = "%d"
            java.lang.String r6 = java.lang.String.format(r7, r6, r3)
            r2.setText(r6)
            r2.setVisibility(r1)
            r2.setEnabled(r0)
            goto L_0x0065
        L_0x005d:
            r6 = 8
            r2.setVisibility(r6)
            r2.setEnabled(r1)
        L_0x0065:
            java.lang.Long r5 = r4.getItem(r5)
            if (r5 != 0) goto L_0x006c
            goto L_0x006e
        L_0x006c:
            if (r2 != 0) goto L_0x006f
        L_0x006e:
            return r2
        L_0x006f:
            r2.getContext()
            java.util.Calendar r5 = com.google.android.material.datepicker.H.b()
            r5.getTimeInMillis()
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.y.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public final boolean hasStableIds() {
        return true;
    }

    public void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        throw null;
    }
}
