package g;

import android.content.Context;
import b.C0338c;

/* renamed from: g.k  reason: case insensitive filesystem */
public final class C0437k implements C0338c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0438l f5428a;

    public C0437k(C0438l lVar) {
        this.f5428a = lVar;
    }

    public void onContextAvailable(Context context) {
        C0438l lVar = this.f5428a;
        C0444s delegate = lVar.getDelegate();
        delegate.installViewFactory();
        delegate.onCreate(lVar.getSavedStateRegistry().a("androidx:appcompat"));
    }
}
