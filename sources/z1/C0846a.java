package z1;

import A1.N;
import a0.C0213b;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import s.C0709l;

/* renamed from: z1.a  reason: case insensitive filesystem */
public class C0846a extends C0213b {
    public static final Parcelable.Creator<C0846a> CREATOR = new N(5);

    /* renamed from: c  reason: collision with root package name */
    public final C0709l f8050c;

    public C0846a(Parcelable parcelable) {
        super(parcelable);
        this.f8050c = new C0709l();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f8050c + "}";
    }

    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        C0709l lVar = this.f8050c;
        int i3 = lVar.f6861c;
        parcel.writeInt(i3);
        String[] strArr = new String[i3];
        Bundle[] bundleArr = new Bundle[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            strArr[i4] = (String) lVar.g(i4);
            bundleArr[i4] = (Bundle) lVar.j(i4);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public C0846a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f8050c = new C0709l(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            this.f8050c.put(strArr[i2], bundleArr[i2]);
        }
    }
}
