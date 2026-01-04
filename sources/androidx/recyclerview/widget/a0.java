package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import m0.q;

public final class a0 implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, androidx.recyclerview.widget.StaggeredGridLayoutManager$b] */
    public final Object createFromParcel(Parcel parcel) {
        boolean z2;
        boolean z3;
        ? obj = new Object();
        obj.f3749a = parcel.readInt();
        obj.f3750b = parcel.readInt();
        int readInt = parcel.readInt();
        obj.f3751c = readInt;
        if (readInt > 0) {
            int[] iArr = new int[readInt];
            obj.f3752d = iArr;
            parcel.readIntArray(iArr);
        }
        int readInt2 = parcel.readInt();
        obj.f3753e = readInt2;
        if (readInt2 > 0) {
            int[] iArr2 = new int[readInt2];
            obj.f3754f = iArr2;
            parcel.readIntArray(iArr2);
        }
        boolean z4 = false;
        if (parcel.readInt() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        obj.h = z2;
        if (parcel.readInt() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        obj.f3756i = z3;
        if (parcel.readInt() == 1) {
            z4 = true;
        }
        obj.f3757j = z4;
        obj.f3755g = parcel.readArrayList(q.class.getClassLoader());
        return obj;
    }

    public final Object[] newArray(int i2) {
        return new StaggeredGridLayoutManager.b[i2];
    }
}
