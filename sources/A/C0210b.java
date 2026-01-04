package a;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: a.b  reason: case insensitive filesystem */
public abstract class C0210b extends Binder implements C0211c {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f2072b = 0;

    public C0210b() {
        attachInterface(this, C0211c.f2073a);
    }

    public abstract /* synthetic */ void cancel(String str, int i2, String str2);

    public abstract /* synthetic */ void cancelAll(String str);

    public abstract /* synthetic */ void notify(String str, int i2, String str2, Notification notification);

    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        Object obj;
        String str = C0211c.f2073a;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i2 == 1) {
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            String readString2 = parcel.readString();
            Parcelable.Creator creator = Notification.CREATOR;
            if (parcel.readInt() != 0) {
                obj = creator.createFromParcel(parcel);
            } else {
                obj = null;
            }
            notify(readString, readInt, readString2, (Notification) obj);
        } else if (i2 == 2) {
            cancel(parcel.readString(), parcel.readInt(), parcel.readString());
        } else if (i2 != 3) {
            return super.onTransact(i2, parcel, parcel2, i3);
        } else {
            cancelAll(parcel.readString());
        }
        return true;
    }

    public final IBinder asBinder() {
        return this;
    }
}
