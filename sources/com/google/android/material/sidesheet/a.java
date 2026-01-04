package com.google.android.material.sidesheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final class a implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new SideSheetBehavior.a(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new SideSheetBehavior.a[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new SideSheetBehavior.a(parcel, (ClassLoader) null);
    }
}
