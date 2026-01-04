package androidx.versionedparcelable;

import Y.s;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import s0.C0712b;
import s0.C0713c;

@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new s(15);

    /* renamed from: a  reason: collision with root package name */
    public final C0713c f3924a;

    public ParcelImpl(C0713c cVar) {
        this.f3924a = cVar;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        new C0712b(parcel).q(this.f3924a);
    }

    public ParcelImpl(Parcel parcel) {
        this.f3924a = new C0712b(parcel).m();
    }
}
