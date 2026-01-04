package n;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class X extends View.BaseSavedState {
    public static final Parcelable.Creator<X> CREATOR = new s(14);

    /* renamed from: a  reason: collision with root package name */
    public boolean f6093a;

    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeByte(this.f6093a ? (byte) 1 : 0);
    }
}
