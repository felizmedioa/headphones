package S;

import android.content.ClipData;
import android.os.Build;

/* renamed from: S.g  reason: case insensitive filesystem */
public final class C0133g {

    /* renamed from: a  reason: collision with root package name */
    public final C0137i f1626a;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, S.j, S.i] */
    public C0133g(C0145m mVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            this.f1626a = new C0135h(mVar);
            return;
        }
        ? obj = new Object();
        obj.f1638a = mVar.f1655a.b();
        C0141k kVar = mVar.f1655a;
        obj.f1639b = kVar.g();
        obj.f1640c = kVar.d();
        obj.f1641d = kVar.a();
        obj.f1642e = kVar.f();
        this.f1626a = obj;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, S.j, S.i] */
    public C0133g(ClipData clipData, int i2) {
        if (Build.VERSION.SDK_INT >= 31) {
            this.f1626a = new C0135h(clipData, i2);
            return;
        }
        ? obj = new Object();
        obj.f1638a = clipData;
        obj.f1639b = i2;
        this.f1626a = obj;
    }
}
