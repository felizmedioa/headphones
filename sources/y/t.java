package Y;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class t extends View.BaseSavedState {
    public static final Parcelable.Creator<t> CREATOR = new s(0);

    /* renamed from: a  reason: collision with root package name */
    public int f1910a;

    public final String toString() {
        return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f1910a + "}";
    }

    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f1910a);
    }
}
