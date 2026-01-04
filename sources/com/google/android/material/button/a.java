package com.google.android.material.button;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.button.MaterialButton;

public final class a implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new MaterialButton.a(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new MaterialButton.a[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new MaterialButton.a(parcel, (ClassLoader) null);
    }
}
