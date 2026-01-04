package m0;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class q implements Parcelable {
    public static final Parcelable.Creator<q> CREATOR = new s(12);

    /* renamed from: a  reason: collision with root package name */
    public int f5912a;

    /* renamed from: b  reason: collision with root package name */
    public int f5913b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f5914c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5915d;

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f5912a + ", mGapDir=" + this.f5913b + ", mHasUnwantedGapAfter=" + this.f5915d + ", mGapPerSpan=" + Arrays.toString(this.f5914c) + '}';
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f5912a);
        parcel.writeInt(this.f5913b);
        parcel.writeInt(this.f5915d ? 1 : 0);
        int[] iArr = this.f5914c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(this.f5914c);
    }
}
