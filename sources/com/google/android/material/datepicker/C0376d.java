package com.google.android.material.datepicker;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: com.google.android.material.datepicker.d  reason: case insensitive filesystem */
public final class C0376d implements Parcelable {
    public static final Parcelable.Creator<C0376d> CREATOR = new s(9);

    /* renamed from: a  reason: collision with root package name */
    public final long f4569a;

    public C0376d(long j2) {
        this.f4569a = j2;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0376d) && this.f4569a == ((C0376d) obj).f4569a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f4569a)});
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f4569a);
    }
}
