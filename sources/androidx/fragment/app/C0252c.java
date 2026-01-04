package androidx.fragment.app;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.c  reason: case insensitive filesystem */
public final class C0252c implements Parcelable {
    public static final Parcelable.Creator<C0252c> CREATOR = new s(2);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3250a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3251b;

    public C0252c(ArrayList arrayList, ArrayList arrayList2) {
        this.f3250a = arrayList;
        this.f3251b = arrayList2;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStringList(this.f3250a);
        parcel.writeTypedList(this.f3251b);
    }

    public C0252c(Parcel parcel) {
        this.f3250a = parcel.createStringArrayList();
        this.f3251b = parcel.createTypedArrayList(C0250b.CREATOR);
    }
}
