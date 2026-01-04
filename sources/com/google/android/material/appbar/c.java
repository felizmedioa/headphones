package com.google.android.material.appbar;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.appbar.AppBarLayout;

public final class c implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new AppBarLayout.BaseBehavior.b(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new AppBarLayout.BaseBehavior.b[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new AppBarLayout.BaseBehavior.b(parcel, (ClassLoader) null);
    }
}
