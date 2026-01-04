package androidx.fragment.app;

import Y.s;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.C0301p;

public final class r0 implements Parcelable {
    public static final Parcelable.Creator<r0> CREATOR = new s(5);

    /* renamed from: a  reason: collision with root package name */
    public final String f3320a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3321b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3322c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3323d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3324e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3325f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3326g;
    public final boolean h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f3327i;

    /* renamed from: j  reason: collision with root package name */
    public final Bundle f3328j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f3329k;

    /* renamed from: l  reason: collision with root package name */
    public final int f3330l;

    /* renamed from: m  reason: collision with root package name */
    public Bundle f3331m;

    public r0(D d3) {
        this.f3320a = d3.getClass().getName();
        this.f3321b = d3.f3103f;
        this.f3322c = d3.f3111o;
        this.f3323d = d3.f3120x;
        this.f3324e = d3.f3121y;
        this.f3325f = d3.f3122z;
        this.f3326g = d3.f3076C;
        this.h = d3.f3109m;
        this.f3327i = d3.f3075B;
        this.f3328j = d3.f3104g;
        this.f3329k = d3.f3074A;
        this.f3330l = d3.f3089Q.ordinal();
    }

    public final D a(M m2, ClassLoader classLoader) {
        D a3 = m2.a(classLoader, this.f3320a);
        Bundle bundle = this.f3328j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a3.setArguments(bundle);
        a3.f3103f = this.f3321b;
        a3.f3111o = this.f3322c;
        a3.f3113q = true;
        a3.f3120x = this.f3323d;
        a3.f3121y = this.f3324e;
        a3.f3122z = this.f3325f;
        a3.f3076C = this.f3326g;
        a3.f3109m = this.h;
        a3.f3075B = this.f3327i;
        a3.f3074A = this.f3329k;
        a3.f3089Q = C0301p.values()[this.f3330l];
        Bundle bundle2 = this.f3331m;
        if (bundle2 != null) {
            a3.f3099b = bundle2;
            return a3;
        }
        a3.f3099b = new Bundle();
        return a3;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3320a);
        sb.append(" (");
        sb.append(this.f3321b);
        sb.append(")}:");
        if (this.f3322c) {
            sb.append(" fromLayout");
        }
        int i2 = this.f3324e;
        if (i2 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i2));
        }
        String str = this.f3325f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f3326g) {
            sb.append(" retainInstance");
        }
        if (this.h) {
            sb.append(" removing");
        }
        if (this.f3327i) {
            sb.append(" detached");
        }
        if (this.f3329k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f3320a);
        parcel.writeString(this.f3321b);
        parcel.writeInt(this.f3322c ? 1 : 0);
        parcel.writeInt(this.f3323d);
        parcel.writeInt(this.f3324e);
        parcel.writeString(this.f3325f);
        parcel.writeInt(this.f3326g ? 1 : 0);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.f3327i ? 1 : 0);
        parcel.writeBundle(this.f3328j);
        parcel.writeInt(this.f3329k ? 1 : 0);
        parcel.writeBundle(this.f3331m);
        parcel.writeInt(this.f3330l);
    }

    public r0(Parcel parcel) {
        this.f3320a = parcel.readString();
        this.f3321b = parcel.readString();
        boolean z2 = false;
        this.f3322c = parcel.readInt() != 0;
        this.f3323d = parcel.readInt();
        this.f3324e = parcel.readInt();
        this.f3325f = parcel.readString();
        this.f3326g = parcel.readInt() != 0;
        this.h = parcel.readInt() != 0;
        this.f3327i = parcel.readInt() != 0;
        this.f3328j = parcel.readBundle();
        this.f3329k = parcel.readInt() != 0 ? true : z2;
        this.f3331m = parcel.readBundle();
        this.f3330l = parcel.readInt();
    }
}
