package com.google.android.material.datepicker;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Objects;

/* renamed from: com.google.android.material.datepicker.b  reason: case insensitive filesystem */
public final class C0374b implements Parcelable {
    public static final Parcelable.Creator<C0374b> CREATOR = new s(8);

    /* renamed from: a  reason: collision with root package name */
    public final x f4562a;

    /* renamed from: b  reason: collision with root package name */
    public final x f4563b;

    /* renamed from: c  reason: collision with root package name */
    public final C0376d f4564c;

    /* renamed from: d  reason: collision with root package name */
    public final x f4565d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4566e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4567f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4568g;

    public C0374b(x xVar, x xVar2, C0376d dVar, x xVar3, int i2) {
        Objects.requireNonNull(xVar, "start cannot be null");
        Objects.requireNonNull(xVar2, "end cannot be null");
        Objects.requireNonNull(dVar, "validator cannot be null");
        this.f4562a = xVar;
        this.f4563b = xVar2;
        this.f4565d = xVar3;
        this.f4566e = i2;
        this.f4564c = dVar;
        if (xVar3 != null && xVar.f4631a.compareTo(xVar3.f4631a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (xVar3 != null && xVar3.f4631a.compareTo(xVar2.f4631a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        } else if (i2 < 0 || i2 > H.c((Calendar) null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        } else {
            this.f4568g = xVar.d(xVar2) + 1;
            this.f4567f = (xVar2.f4633c - xVar.f4633c) + 1;
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0374b)) {
            return false;
        }
        C0374b bVar = (C0374b) obj;
        if (!this.f4562a.equals(bVar.f4562a) || !this.f4563b.equals(bVar.f4563b) || !Objects.equals(this.f4565d, bVar.f4565d) || this.f4566e != bVar.f4566e || !this.f4564c.equals(bVar.f4564c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f4566e);
        C0376d dVar = this.f4564c;
        return Arrays.hashCode(new Object[]{this.f4562a, this.f4563b, this.f4565d, valueOf, dVar});
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.f4562a, 0);
        parcel.writeParcelable(this.f4563b, 0);
        parcel.writeParcelable(this.f4565d, 0);
        parcel.writeParcelable(this.f4564c, 0);
        parcel.writeInt(this.f4566e);
    }
}
