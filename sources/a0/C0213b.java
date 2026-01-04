package a0;

import A1.N;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: a0.b  reason: case insensitive filesystem */
public abstract class C0213b implements Parcelable {
    public static final Parcelable.Creator<C0213b> CREATOR = new N(1);

    /* renamed from: b  reason: collision with root package name */
    public static final C0212a f2074b = new C0213b();

    /* renamed from: a  reason: collision with root package name */
    public final Parcelable f2075a;

    public C0213b() {
        this.f2075a = null;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.f2075a, i2);
    }

    public C0213b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f2075a = parcelable == f2074b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public C0213b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f2075a = readParcelable == null ? f2074b : readParcelable;
    }
}
