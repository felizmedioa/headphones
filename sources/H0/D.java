package H0;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import x0.k;
import x0.m;
import z0.C0831I;

public final class D implements m {

    /* renamed from: a  reason: collision with root package name */
    public final C0114q f1027a;

    public D(C0114q qVar) {
        this.f1027a = qVar;
    }

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        C0114q qVar = this.f1027a;
        return qVar.a(new z((ParcelFileDescriptor) obj, qVar.f1085d, qVar.f1084c), i2, i3, kVar, C0114q.f1080k);
    }

    public final boolean b(Object obj, k kVar) {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
        String str = Build.MANUFACTURER;
        if (("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) && parcelFileDescriptor.getStatSize() > 536870912) {
            return false;
        }
        this.f1027a.getClass();
        if (!"robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        return false;
    }
}
