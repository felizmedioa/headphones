package A1;

import a0.C0213b;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

public final class O extends C0213b {
    public static final Parcelable.Creator<O> CREATOR = new N(0);

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f129c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f130d;

    public O(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f129c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f130d = parcel.readInt() != 1 ? false : true;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + this.f129c + "}";
    }

    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        TextUtils.writeToParcel(this.f129c, parcel, i2);
        parcel.writeInt(this.f130d ? 1 : 0);
    }
}
