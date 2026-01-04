package androidx.lifecycle;

import F1.e;
import F1.l;
import android.os.Bundle;
import androidx.savedstate.a;
import java.util.Map;
import n0.C0597b;

public final class Q implements C0597b {

    /* renamed from: a  reason: collision with root package name */
    public final a f3441a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3442b;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f3443c;

    /* renamed from: d  reason: collision with root package name */
    public final l f3444d;

    public Q(a aVar, b0 b0Var) {
        Q1.l.checkNotNullParameter(aVar, "savedStateRegistry");
        Q1.l.checkNotNullParameter(b0Var, "viewModelStoreOwner");
        this.f3441a = aVar;
        this.f3444d = e.a(new androidx.activity.l(b0Var, 3));
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3443c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((S) this.f3444d.a()).f3447d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a3 = ((N) entry.getValue()).f3436e.a();
            if (!Q1.l.a(a3, Bundle.EMPTY)) {
                bundle.putBundle(str, a3);
            }
        }
        this.f3442b = false;
        return bundle;
    }

    public final void performRestore() {
        if (!this.f3442b) {
            Bundle a3 = this.f3441a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.f3443c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (a3 != null) {
                bundle.putAll(a3);
            }
            this.f3443c = bundle;
            this.f3442b = true;
            S s2 = (S) this.f3444d.a();
        }
    }
}
