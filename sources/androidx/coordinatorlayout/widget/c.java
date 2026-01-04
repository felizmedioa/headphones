package androidx.coordinatorlayout.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class c implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new CoordinatorLayout.c(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new CoordinatorLayout.c[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new CoordinatorLayout.c(parcel, (ClassLoader) null);
    }
}
