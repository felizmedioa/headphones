package Y;

import Q1.l;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.C0250b;
import androidx.fragment.app.C0252c;
import androidx.fragment.app.C0257e0;
import androidx.fragment.app.C0271l0;
import androidx.fragment.app.r0;
import androidx.versionedparcelable.ParcelImpl;
import c.C0349a;
import c.C0358j;
import com.google.android.material.datepicker.C0374b;
import com.google.android.material.datepicker.C0376d;
import com.google.android.material.datepicker.x;
import e1.d;
import m0.q;
import n.C0566n;
import n.X;

public final class s implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1909a;

    public /* synthetic */ s(int i2) {
        this.f1909a = i2;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.view.View$BaseSavedState, java.lang.Object, Y.t] */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, androidx.fragment.app.e0] */
    /* JADX WARNING: type inference failed for: r0v19, types: [android.view.View$BaseSavedState, java.lang.Object, e1.d] */
    /* JADX WARNING: type inference failed for: r0v20, types: [m0.q, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v21, types: [java.lang.Object, n.n] */
    /* JADX WARNING: type inference failed for: r0v22, types: [android.view.View$BaseSavedState, n.X, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        boolean z2;
        switch (this.f1909a) {
            case 0:
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.f1910a = parcel.readInt();
                return baseSavedState;
            case 1:
                return new C0250b(parcel);
            case 2:
                return new C0252c(parcel);
            case 3:
                ? obj = new Object();
                obj.f3263a = parcel.readString();
                obj.f3264b = parcel.readInt();
                return obj;
            case 4:
                return new C0271l0(parcel);
            case 5:
                return new r0(parcel);
            case 6:
                l.checkNotNullParameter(parcel, "parcel");
                return new C0349a(parcel);
            case 7:
                l.checkNotNullParameter(parcel, "inParcel");
                return new C0358j(parcel);
            case 8:
                Class<x> cls = x.class;
                return new C0374b((x) parcel.readParcelable(cls.getClassLoader()), (x) parcel.readParcelable(cls.getClassLoader()), (C0376d) parcel.readParcelable(C0376d.class.getClassLoader()), (x) parcel.readParcelable(cls.getClassLoader()), parcel.readInt());
            case 9:
                return new C0376d(parcel.readLong());
            case 10:
                return x.a(parcel.readInt(), parcel.readInt());
            case 11:
                ? baseSavedState2 = new View.BaseSavedState(parcel);
                baseSavedState2.f5128a = ((Integer) parcel.readValue(d.class.getClassLoader())).intValue();
                return baseSavedState2;
            case 12:
                ? obj2 = new Object();
                obj2.f5912a = parcel.readInt();
                obj2.f5913b = parcel.readInt();
                boolean z3 = true;
                if (parcel.readInt() != 1) {
                    z3 = false;
                }
                obj2.f5915d = z3;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    obj2.f5914c = iArr;
                    parcel.readIntArray(iArr);
                }
                return obj2;
            case 13:
                ? obj3 = new Object();
                obj3.f6176a = parcel.readInt();
                return obj3;
            case 14:
                ? baseSavedState3 = new View.BaseSavedState(parcel);
                if (parcel.readByte() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                baseSavedState3.f6093a = z2;
                return baseSavedState3;
            default:
                return new ParcelImpl(parcel);
        }
    }

    public final Object[] newArray(int i2) {
        switch (this.f1909a) {
            case 0:
                return new t[i2];
            case 1:
                return new C0250b[i2];
            case 2:
                return new C0252c[i2];
            case 3:
                return new C0257e0[i2];
            case 4:
                return new C0271l0[i2];
            case 5:
                return new r0[i2];
            case 6:
                return new C0349a[i2];
            case 7:
                return new C0358j[i2];
            case 8:
                return new C0374b[i2];
            case 9:
                return new C0376d[i2];
            case 10:
                return new x[i2];
            case 11:
                return new d[i2];
            case 12:
                return new q[i2];
            case 13:
                return new C0566n[i2];
            case 14:
                return new X[i2];
            default:
                return new ParcelImpl[i2];
        }
    }
}
