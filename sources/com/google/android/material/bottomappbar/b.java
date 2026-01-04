package com.google.android.material.bottomappbar;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.bottomappbar.BottomAppBar;

public final class b implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new BottomAppBar.a(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new BottomAppBar.a[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new BottomAppBar.a(parcel, (ClassLoader) null);
    }
}
