package androidx.fragment.app;

import A1.N;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class E implements Parcelable {
    public static final Parcelable.Creator<E> CREATOR = new N(2);

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f3128a;

    public E(Bundle bundle) {
        this.f3128a = bundle;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeBundle(this.f3128a);
    }

    public E(Parcel parcel, ClassLoader classLoader) {
        Bundle readBundle = parcel.readBundle();
        this.f3128a = readBundle;
        if (classLoader != null && readBundle != null) {
            readBundle.setClassLoader(classLoader);
        }
    }
}
