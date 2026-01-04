package com.google.android.material.datepicker;

import Y.s;
import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

public final class x implements Comparable, Parcelable {
    public static final Parcelable.Creator<x> CREATOR = new s(10);

    /* renamed from: a  reason: collision with root package name */
    public final Calendar f4631a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4632b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4633c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4634d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4635e;

    /* renamed from: f  reason: collision with root package name */
    public final long f4636f;

    /* renamed from: g  reason: collision with root package name */
    public String f4637g;

    public x(Calendar calendar) {
        calendar.set(5, 1);
        Calendar a3 = H.a(calendar);
        this.f4631a = a3;
        this.f4632b = a3.get(2);
        this.f4633c = a3.get(1);
        this.f4634d = a3.getMaximum(7);
        this.f4635e = a3.getActualMaximum(5);
        this.f4636f = a3.getTimeInMillis();
    }

    public static x a(int i2, int i3) {
        Calendar c3 = H.c((Calendar) null);
        c3.set(1, i2);
        c3.set(2, i3);
        return new x(c3);
    }

    public static x b(long j2) {
        Calendar c3 = H.c((Calendar) null);
        c3.setTimeInMillis(j2);
        return new x(c3);
    }

    public final String c() {
        String str;
        if (this.f4637g == null) {
            long timeInMillis = this.f4631a.getTimeInMillis();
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
            this.f4637g = str;
        }
        return this.f4637g;
    }

    public final int compareTo(Object obj) {
        return this.f4631a.compareTo(((x) obj).f4631a);
    }

    public final int d(x xVar) {
        if (this.f4631a instanceof GregorianCalendar) {
            return (xVar.f4632b - this.f4632b) + ((xVar.f4633c - this.f4633c) * 12);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    public final int describeContents() {
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.google.android.material.datepicker.x) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.material.datepicker.x
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.google.android.material.datepicker.x r5 = (com.google.android.material.datepicker.x) r5
            int r1 = r5.f4632b
            int r3 = r4.f4632b
            if (r3 != r1) goto L_0x0019
            int r1 = r4.f4633c
            int r5 = r5.f4633c
            if (r1 != r5) goto L_0x0019
            return r0
        L_0x0019:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.x.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4632b), Integer.valueOf(this.f4633c)});
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f4633c);
        parcel.writeInt(this.f4632b);
    }
}
