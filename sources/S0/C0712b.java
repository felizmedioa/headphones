package s0;

import I.c;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import s.C0699b;

/* renamed from: s0.b  reason: case insensitive filesystem */
public final class C0712b extends C0711a {

    /* renamed from: d  reason: collision with root package name */
    public final SparseIntArray f6870d;

    /* renamed from: e  reason: collision with root package name */
    public final Parcel f6871e;

    /* renamed from: f  reason: collision with root package name */
    public final int f6872f;

    /* renamed from: g  reason: collision with root package name */
    public final int f6873g;
    public final String h;

    /* renamed from: i  reason: collision with root package name */
    public int f6874i;

    /* renamed from: j  reason: collision with root package name */
    public int f6875j;

    /* renamed from: k  reason: collision with root package name */
    public int f6876k;

    public C0712b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0699b(), new C0699b(), new C0699b());
    }

    public final C0712b a() {
        Parcel parcel = this.f6871e;
        int dataPosition = parcel.dataPosition();
        int i2 = this.f6875j;
        if (i2 == this.f6872f) {
            i2 = this.f6873g;
        }
        return new C0712b(parcel, dataPosition, i2, c.m(new StringBuilder(), this.h, "  "), this.f6867a, this.f6868b, this.f6869c);
    }

    public void closeField() {
        int i2 = this.f6874i;
        if (i2 >= 0) {
            int i3 = this.f6870d.get(i2);
            Parcel parcel = this.f6871e;
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(dataPosition - i3);
            parcel.setDataPosition(dataPosition);
        }
    }

    public final boolean f() {
        if (this.f6871e.readInt() != 0) {
            return true;
        }
        return false;
    }

    public final byte[] g() {
        Parcel parcel = this.f6871e;
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        parcel.readByteArray(bArr);
        return bArr;
    }

    public final CharSequence h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f6871e);
    }

    public final boolean i(int i2) {
        while (this.f6875j < this.f6873g) {
            int i3 = this.f6876k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i4 = this.f6875j;
            Parcel parcel = this.f6871e;
            parcel.setDataPosition(i4);
            int readInt = parcel.readInt();
            this.f6876k = parcel.readInt();
            this.f6875j += readInt;
        }
        if (this.f6876k == i2) {
            return true;
        }
        return false;
    }

    public final int j() {
        return this.f6871e.readInt();
    }

    public final Parcelable k() {
        return this.f6871e.readParcelable(C0712b.class.getClassLoader());
    }

    public final String l() {
        return this.f6871e.readString();
    }

    public final void n(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f6871e, 0);
    }

    public void setOutputField(int i2) {
        closeField();
        this.f6874i = i2;
        this.f6870d.put(i2, this.f6871e.dataPosition());
        writeInt(0);
        writeInt(i2);
    }

    public void writeBoolean(boolean z2) {
        this.f6871e.writeInt(z2 ? 1 : 0);
    }

    public void writeBundle(Bundle bundle) {
        this.f6871e.writeBundle(bundle);
    }

    public void writeByteArray(byte[] bArr) {
        Parcel parcel = this.f6871e;
        if (bArr != null) {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
            return;
        }
        parcel.writeInt(-1);
    }

    public void writeDouble(double d3) {
        this.f6871e.writeDouble(d3);
    }

    public void writeFloat(float f2) {
        this.f6871e.writeFloat(f2);
    }

    public void writeInt(int i2) {
        this.f6871e.writeInt(i2);
    }

    public void writeLong(long j2) {
        this.f6871e.writeLong(j2);
    }

    public void writeParcelable(Parcelable parcelable) {
        this.f6871e.writeParcelable(parcelable, 0);
    }

    public void writeString(String str) {
        this.f6871e.writeString(str);
    }

    public void writeStrongBinder(IBinder iBinder) {
        this.f6871e.writeStrongBinder(iBinder);
    }

    public void writeStrongInterface(IInterface iInterface) {
        this.f6871e.writeStrongInterface(iInterface);
    }

    public C0712b(Parcel parcel, int i2, int i3, String str, C0699b bVar, C0699b bVar2, C0699b bVar3) {
        super(bVar, bVar2, bVar3);
        this.f6870d = new SparseIntArray();
        this.f6874i = -1;
        this.f6876k = -1;
        this.f6871e = parcel;
        this.f6872f = i2;
        this.f6873g = i3;
        this.f6875j = i2;
        this.h = str;
    }

    public void writeByteArray(byte[] bArr, int i2, int i3) {
        Parcel parcel = this.f6871e;
        if (bArr != null) {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr, i2, i3);
            return;
        }
        parcel.writeInt(-1);
    }
}
