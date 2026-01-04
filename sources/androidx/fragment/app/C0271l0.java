package androidx.fragment.app;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.l0  reason: case insensitive filesystem */
public final class C0271l0 implements Parcelable {
    public static final Parcelable.Creator<C0271l0> CREATOR = new s(4);

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f3290a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f3291b;

    /* renamed from: c  reason: collision with root package name */
    public C0250b[] f3292c;

    /* renamed from: d  reason: collision with root package name */
    public int f3293d;

    /* renamed from: e  reason: collision with root package name */
    public String f3294e = null;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f3295f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f3296g = new ArrayList();
    public ArrayList h;

    public C0271l0() {
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f3290a);
        parcel.writeStringList(this.f3291b);
        parcel.writeTypedArray(this.f3292c, i2);
        parcel.writeInt(this.f3293d);
        parcel.writeString(this.f3294e);
        parcel.writeStringList(this.f3295f);
        parcel.writeTypedList(this.f3296g);
        parcel.writeTypedList(this.h);
    }

    public C0271l0(Parcel parcel) {
        this.f3290a = parcel.createStringArrayList();
        this.f3291b = parcel.createStringArrayList();
        this.f3292c = (C0250b[]) parcel.createTypedArray(C0250b.CREATOR);
        this.f3293d = parcel.readInt();
        this.f3294e = parcel.readString();
        this.f3295f = parcel.createStringArrayList();
        this.f3296g = parcel.createTypedArrayList(C0252c.CREATOR);
        this.h = parcel.createTypedArrayList(C0257e0.CREATOR);
    }
}
