package A1;

import a0.C0213b;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.E;
import androidx.recyclerview.widget.P;
import u0.t;
import z1.C0846a;

public final class N implements Parcelable.ClassLoaderCreator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f128a;

    public /* synthetic */ N(int i2) {
        this.f128a = i2;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [android.view.View$BaseSavedState, u0.t, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f128a) {
            case 0:
                return new O(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return C0213b.f2074b;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new E(parcel, classLoader);
            case 3:
                return new P(parcel, classLoader);
            case 4:
                if (Build.VERSION.SDK_INT >= 24) {
                    return new t(parcel, classLoader);
                }
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.f7045a = parcel.readInt();
                baseSavedState.f7046b = parcel.readInt();
                baseSavedState.f7047c = parcel.readParcelable((ClassLoader) null);
                return baseSavedState;
            default:
                return new C0846a(parcel, classLoader);
        }
    }

    public final Object[] newArray(int i2) {
        switch (this.f128a) {
            case 0:
                return new O[i2];
            case 1:
                return new C0213b[i2];
            case 2:
                return new E[i2];
            case 3:
                return new P[i2];
            case 4:
                return new t[i2];
            default:
                return new C0846a[i2];
        }
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [android.view.View$BaseSavedState, u0.t, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f128a) {
            case 0:
                return new O(parcel, (ClassLoader) null);
            case 1:
                if (parcel.readParcelable((ClassLoader) null) == null) {
                    return C0213b.f2074b;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new E(parcel, (ClassLoader) null);
            case 3:
                return new P(parcel, (ClassLoader) null);
            case 4:
                if (Build.VERSION.SDK_INT >= 24) {
                    return new t(parcel, (ClassLoader) null);
                }
                ? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.f7045a = parcel.readInt();
                baseSavedState.f7046b = parcel.readInt();
                baseSavedState.f7047c = parcel.readParcelable((ClassLoader) null);
                return baseSavedState;
            default:
                return new C0846a(parcel, (ClassLoader) null);
        }
    }
}
