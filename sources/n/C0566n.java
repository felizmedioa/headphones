package n;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: n.n  reason: case insensitive filesystem */
public final class C0566n implements Parcelable {
    public static final Parcelable.Creator<C0566n> CREATOR = new s(13);

    /* renamed from: a  reason: collision with root package name */
    public int f6176a;

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f6176a);
    }
}
