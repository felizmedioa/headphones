package c;

import Q1.g;
import Q1.l;
import Y.s;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.a  reason: case insensitive filesystem */
public final class C0349a implements Parcelable {
    public static final Parcelable.Creator<C0349a> CREATOR = new s(6);

    /* renamed from: c  reason: collision with root package name */
    public static final C0010a f4025c = new C0010a((g) null);

    /* renamed from: a  reason: collision with root package name */
    public final int f4026a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f4027b;

    public C0349a(int i2, Intent intent) {
        this.f4026a = i2;
        this.f4027b = intent;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        f4025c.getClass();
        int i2 = this.f4026a;
        if (i2 == -1) {
            str = "RESULT_OK";
        } else if (i2 != 0) {
            str = String.valueOf(i2);
        } else {
            str = "RESULT_CANCELED";
        }
        sb.append(str);
        sb.append(", data=");
        sb.append(this.f4027b);
        sb.append('}');
        return sb.toString();
    }

    public void writeToParcel(Parcel parcel, int i2) {
        int i3;
        l.checkNotNullParameter(parcel, "dest");
        parcel.writeInt(this.f4026a);
        Intent intent = this.f4027b;
        if (intent == null) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        parcel.writeInt(i3);
        if (intent != null) {
            intent.writeToParcel(parcel, i2);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0349a(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
        l.checkNotNullParameter(parcel, "parcel");
    }

    /* renamed from: c.a$a  reason: collision with other inner class name */
    public static final class C0010a {
        public C0010a(g gVar) {
        }

        public static /* synthetic */ void getCREATOR$annotations() {
        }
    }
}
