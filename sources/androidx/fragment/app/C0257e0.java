package androidx.fragment.app;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: androidx.fragment.app.e0  reason: case insensitive filesystem */
public final class C0257e0 implements Parcelable {
    public static final Parcelable.Creator<C0257e0> CREATOR = new s(3);

    /* renamed from: a  reason: collision with root package name */
    public String f3263a;

    /* renamed from: b  reason: collision with root package name */
    public int f3264b;

    public C0257e0(String str, int i2) {
        this.f3263a = str;
        this.f3264b = i2;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3263a);
        parcel.writeInt(this.f3264b);
    }
}
