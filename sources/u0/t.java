package u0;

import A1.N;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class t extends View.BaseSavedState {
    public static final Parcelable.Creator<t> CREATOR = new N(4);

    /* renamed from: a  reason: collision with root package name */
    public int f7045a;

    /* renamed from: b  reason: collision with root package name */
    public int f7046b;

    /* renamed from: c  reason: collision with root package name */
    public Parcelable f7047c;

    public t(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f7045a = parcel.readInt();
        this.f7046b = parcel.readInt();
        this.f7047c = parcel.readParcelable(classLoader);
    }

    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f7045a);
        parcel.writeInt(this.f7046b);
        parcel.writeParcelable(this.f7047c, i2);
    }
}
