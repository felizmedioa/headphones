package androidx.fragment.app;

import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import s.C0699b;
import s.C0702e;

public final class u0 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3341a;

    /* renamed from: b  reason: collision with root package name */
    public final Cloneable f3342b;

    /* renamed from: c  reason: collision with root package name */
    public final Cloneable f3343c;

    /* renamed from: d  reason: collision with root package name */
    public Object f3344d;

    public u0(int i2) {
        switch (i2) {
            case 1:
                this.f3341a = new C0699b();
                this.f3342b = new SparseArray();
                this.f3343c = new C0702e();
                this.f3344d = new C0699b();
                return;
            default:
                this.f3341a = new ArrayList();
                this.f3342b = new HashMap();
                this.f3343c = new HashMap();
                return;
        }
    }

    public void a(D d3) {
        if (!((ArrayList) this.f3341a).contains(d3)) {
            synchronized (((ArrayList) this.f3341a)) {
                ((ArrayList) this.f3341a).add(d3);
            }
            d3.f3108l = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + d3);
    }

    public D b(String str) {
        t0 t0Var = (t0) ((HashMap) this.f3342b).get(str);
        if (t0Var != null) {
            return t0Var.f3337c;
        }
        return null;
    }

    public D c(String str) {
        for (t0 t0Var : ((HashMap) this.f3342b).values()) {
            if (t0Var != null) {
                D d3 = t0Var.f3337c;
                if (!str.equals(d3.f3103f)) {
                    d3 = d3.f3118v.f3160c.c(str);
                }
                if (d3 != null) {
                    return d3;
                }
            }
        }
        return null;
    }

    public ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (t0 t0Var : ((HashMap) this.f3342b).values()) {
            if (t0Var != null) {
                arrayList.add(t0Var);
            }
        }
        return arrayList;
    }

    public ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (t0 t0Var : ((HashMap) this.f3342b).values()) {
            if (t0Var != null) {
                arrayList.add(t0Var.f3337c);
            } else {
                arrayList.add((Object) null);
            }
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        if (((ArrayList) this.f3341a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f3341a)) {
            arrayList = new ArrayList((ArrayList) this.f3341a);
        }
        return arrayList;
    }

    public void g(t0 t0Var) {
        D d3 = t0Var.f3337c;
        String str = d3.f3103f;
        HashMap hashMap = (HashMap) this.f3342b;
        if (hashMap.get(str) == null) {
            hashMap.put(d3.f3103f, t0Var);
            if (d3.f3077D) {
                if (d3.f3076C) {
                    ((n0) this.f3344d).c(d3);
                } else {
                    ((n0) this.f3344d).f(d3);
                }
                d3.f3077D = false;
            }
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "Added fragment to active set " + d3);
            }
        }
    }

    public void h(t0 t0Var) {
        D d3 = t0Var.f3337c;
        if (d3.f3076C) {
            ((n0) this.f3344d).f(d3);
        }
        if (((t0) ((HashMap) this.f3342b).put(d3.f3103f, (Object) null)) != null && FragmentManager.F(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + d3);
        }
    }

    public r0 i(String str, r0 r0Var) {
        HashMap hashMap = (HashMap) this.f3343c;
        if (r0Var != null) {
            return (r0) hashMap.put(str, r0Var);
        }
        return (r0) hashMap.remove(str);
    }
}
