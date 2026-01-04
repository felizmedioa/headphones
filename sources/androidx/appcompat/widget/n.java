package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.Toolbar;

public final class n implements Parcelable.ClassLoaderCreator {
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new Toolbar.b(parcel, classLoader);
    }

    public final Object[] newArray(int i2) {
        return new Toolbar.b[i2];
    }

    public final Object createFromParcel(Parcel parcel) {
        return new Toolbar.b(parcel, (ClassLoader) null);
    }
}
