package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.SearchView;

public final class k implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new SearchView.a(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new SearchView.a[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new SearchView.a(parcel, (ClassLoader) null);
    }
}
