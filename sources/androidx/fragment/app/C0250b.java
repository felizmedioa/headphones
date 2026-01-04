package androidx.fragment.app;

import Y.s;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.C0301p;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b  reason: case insensitive filesystem */
public final class C0250b implements Parcelable {
    public static final Parcelable.Creator<C0250b> CREATOR = new s(1);

    /* renamed from: a  reason: collision with root package name */
    public final int[] f3236a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3237b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f3238c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f3239d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3240e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3241f;

    /* renamed from: g  reason: collision with root package name */
    public final int f3242g;
    public final int h;

    /* renamed from: i  reason: collision with root package name */
    public final CharSequence f3243i;

    /* renamed from: j  reason: collision with root package name */
    public final int f3244j;

    /* renamed from: k  reason: collision with root package name */
    public final CharSequence f3245k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f3246l;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f3247m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f3248n;

    public C0250b(C0248a aVar) {
        int size = aVar.f3371a.size();
        this.f3236a = new int[(size * 6)];
        if (aVar.f3377g) {
            this.f3237b = new ArrayList(size);
            this.f3238c = new int[size];
            this.f3239d = new int[size];
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                v0 v0Var = (v0) aVar.f3371a.get(i3);
                int i4 = i2 + 1;
                this.f3236a[i2] = v0Var.f3347a;
                ArrayList arrayList = this.f3237b;
                D d3 = v0Var.f3348b;
                arrayList.add(d3 != null ? d3.f3103f : null);
                int[] iArr = this.f3236a;
                iArr[i4] = v0Var.f3349c;
                iArr[i2 + 2] = v0Var.f3350d;
                iArr[i2 + 3] = v0Var.f3351e;
                int i5 = i2 + 5;
                iArr[i2 + 4] = v0Var.f3352f;
                i2 += 6;
                iArr[i5] = v0Var.f3353g;
                this.f3238c[i3] = v0Var.h.ordinal();
                this.f3239d[i3] = v0Var.f3354i.ordinal();
            }
            this.f3240e = aVar.f3376f;
            this.f3241f = aVar.h;
            this.f3242g = aVar.f3233r;
            this.h = aVar.f3378i;
            this.f3243i = aVar.f3379j;
            this.f3244j = aVar.f3380k;
            this.f3245k = aVar.f3381l;
            this.f3246l = aVar.f3382m;
            this.f3247m = aVar.f3383n;
            this.f3248n = aVar.f3384o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, androidx.fragment.app.v0] */
    public final void a(C0248a aVar) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f3236a;
            boolean z2 = true;
            if (i2 < iArr.length) {
                ? obj = new Object();
                int i4 = i2 + 1;
                obj.f3347a = iArr[i2];
                if (FragmentManager.F(2)) {
                    Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i3 + " base fragment #" + iArr[i4]);
                }
                obj.h = C0301p.values()[this.f3238c[i3]];
                obj.f3354i = C0301p.values()[this.f3239d[i3]];
                int i5 = i2 + 2;
                if (iArr[i4] == 0) {
                    z2 = false;
                }
                obj.f3349c = z2;
                int i6 = iArr[i5];
                obj.f3350d = i6;
                int i7 = iArr[i2 + 3];
                obj.f3351e = i7;
                int i8 = i2 + 5;
                int i9 = iArr[i2 + 4];
                obj.f3352f = i9;
                i2 += 6;
                int i10 = iArr[i8];
                obj.f3353g = i10;
                aVar.f3372b = i6;
                aVar.f3373c = i7;
                aVar.f3374d = i9;
                aVar.f3375e = i10;
                aVar.b(obj);
                i3++;
            } else {
                aVar.f3376f = this.f3240e;
                aVar.h = this.f3241f;
                aVar.f3377g = true;
                aVar.f3378i = this.h;
                aVar.f3379j = this.f3243i;
                aVar.f3380k = this.f3244j;
                aVar.f3381l = this.f3245k;
                aVar.f3382m = this.f3246l;
                aVar.f3383n = this.f3247m;
                aVar.f3384o = this.f3248n;
                return;
            }
        }
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.f3236a);
        parcel.writeStringList(this.f3237b);
        parcel.writeIntArray(this.f3238c);
        parcel.writeIntArray(this.f3239d);
        parcel.writeInt(this.f3240e);
        parcel.writeString(this.f3241f);
        parcel.writeInt(this.f3242g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.f3243i, parcel, 0);
        parcel.writeInt(this.f3244j);
        TextUtils.writeToParcel(this.f3245k, parcel, 0);
        parcel.writeStringList(this.f3246l);
        parcel.writeStringList(this.f3247m);
        parcel.writeInt(this.f3248n ? 1 : 0);
    }

    public C0250b(Parcel parcel) {
        this.f3236a = parcel.createIntArray();
        this.f3237b = parcel.createStringArrayList();
        this.f3238c = parcel.createIntArray();
        this.f3239d = parcel.createIntArray();
        this.f3240e = parcel.readInt();
        this.f3241f = parcel.readString();
        this.f3242g = parcel.readInt();
        this.h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3243i = (CharSequence) creator.createFromParcel(parcel);
        this.f3244j = parcel.readInt();
        this.f3245k = (CharSequence) creator.createFromParcel(parcel);
        this.f3246l = parcel.createStringArrayList();
        this.f3247m = parcel.createStringArrayList();
        this.f3248n = parcel.readInt() != 0;
    }
}
