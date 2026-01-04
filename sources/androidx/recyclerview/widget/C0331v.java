package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: androidx.recyclerview.widget.v  reason: case insensitive filesystem */
public final class C0331v implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, androidx.recyclerview.widget.LinearLayoutManager$a] */
    public final Object createFromParcel(Parcel parcel) {
        ? obj = new Object();
        obj.f3545a = parcel.readInt();
        obj.f3546b = parcel.readInt();
        boolean z2 = true;
        if (parcel.readInt() != 1) {
            z2 = false;
        }
        obj.f3547c = z2;
        return obj;
    }

    public final Object[] newArray(int i2) {
        return new LinearLayoutManager.a[i2];
    }
}
