package e1;

import I.c;
import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class d extends View.BaseSavedState {
    public static final Parcelable.Creator<d> CREATOR = new s(11);

    /* renamed from: a  reason: collision with root package name */
    public int f5128a;

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i2 = this.f5128a;
        if (i2 == 1) {
            str = "checked";
        } else if (i2 != 2) {
            str = "unchecked";
        } else {
            str = "indeterminate";
        }
        return c.m(sb, str, "}");
    }

    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeValue(Integer.valueOf(this.f5128a));
    }
}
