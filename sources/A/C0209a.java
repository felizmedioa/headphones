package a;

import android.app.Notification;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: a.a  reason: case insensitive filesystem */
public final class C0209a implements C0211c {

    /* renamed from: b  reason: collision with root package name */
    public IBinder f2071b;

    public final IBinder asBinder() {
        return this.f2071b;
    }

    public void cancel(String str, int i2, String str2) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0211c.f2073a);
            obtain.writeString(str);
            obtain.writeInt(i2);
            obtain.writeString(str2);
            this.f2071b.transact(2, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void cancelAll(String str) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0211c.f2073a);
            obtain.writeString(str);
            this.f2071b.transact(3, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public void notify(String str, int i2, String str2, Notification notification) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0211c.f2073a);
            obtain.writeString(str);
            obtain.writeInt(i2);
            obtain.writeString(str2);
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f2071b.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
