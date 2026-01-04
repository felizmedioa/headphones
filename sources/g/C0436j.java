package g;

import android.os.Bundle;
import n0.C0597b;

/* renamed from: g.j  reason: case insensitive filesystem */
public final class C0436j implements C0597b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0438l f5427a;

    public C0436j(C0438l lVar) {
        this.f5427a = lVar;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        this.f5427a.getDelegate().onSaveInstanceState(bundle);
        return bundle;
    }
}
