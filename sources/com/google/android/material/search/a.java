package com.google.android.material.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.search.SearchBar;

public final class a implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new SearchBar.b(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new SearchBar.b[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new SearchBar.b(parcel);
    }
}
