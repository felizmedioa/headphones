package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.CheckableImageButton;

public final class a implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new CheckableImageButton.a(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new CheckableImageButton.a[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new CheckableImageButton.a(parcel, (ClassLoader) null);
    }
}
