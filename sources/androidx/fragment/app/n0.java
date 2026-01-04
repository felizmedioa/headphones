package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.V;
import androidx.lifecycle.a0;
import java.util.HashMap;
import java.util.Iterator;

public final class n0 extends V {

    /* renamed from: j  reason: collision with root package name */
    public static final C0273m0 f3303j = new C0273m0(0);

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f3304d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f3305e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f3306f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3307g;
    public boolean h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3308i = false;

    public n0(boolean z2) {
        this.f3307g = z2;
    }

    public final void b() {
        if (FragmentManager.F(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.h = true;
    }

    public final void c(D d3) {
        if (!this.f3308i) {
            HashMap hashMap = this.f3304d;
            if (!hashMap.containsKey(d3.f3103f)) {
                hashMap.put(d3.f3103f, d3);
                if (FragmentManager.F(2)) {
                    Log.v("FragmentManager", "Updating retained Fragments: Added " + d3);
                }
            }
        } else if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
        }
    }

    public final void d(D d3) {
        if (FragmentManager.F(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + d3);
        }
        e(d3.f3103f);
    }

    public final void e(String str) {
        HashMap hashMap = this.f3305e;
        n0 n0Var = (n0) hashMap.get(str);
        if (n0Var != null) {
            n0Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f3306f;
        a0 a0Var = (a0) hashMap2.get(str);
        if (a0Var != null) {
            a0Var.clear();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            n0 n0Var = (n0) obj;
            if (!this.f3304d.equals(n0Var.f3304d) || !this.f3305e.equals(n0Var.f3305e) || !this.f3306f.equals(n0Var.f3306f)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void f(D d3) {
        if (this.f3308i) {
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.f3304d.remove(d3.f3103f) != null && FragmentManager.F(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + d3);
        }
    }

    public final int hashCode() {
        int hashCode = this.f3305e.hashCode();
        return this.f3306f.hashCode() + ((hashCode + (this.f3304d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f3304d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f3305e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f3306f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
