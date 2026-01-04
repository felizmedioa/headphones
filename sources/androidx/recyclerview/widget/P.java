package androidx.recyclerview.widget;

import A1.N;
import a0.C0213b;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;

public final class P extends C0213b {
    public static final Parcelable.Creator<P> CREATOR = new N(3);

    /* renamed from: c  reason: collision with root package name */
    public Parcelable f3553c;

    public P(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3553c = parcel.readParcelable(classLoader == null ? RecyclerView.f.class.getClassLoader() : classLoader);
    }

    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeParcelable(this.f3553c, 0);
    }
}
