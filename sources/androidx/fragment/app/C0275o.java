package androidx.fragment.app;

import I.c;
import M.b;
import O.e;
import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import g.H;
import g.M;
import m.u;
import s.C0709l;

/* renamed from: androidx.fragment.app.o  reason: case insensitive filesystem */
public abstract class C0275o {

    /* renamed from: a  reason: collision with root package name */
    public Object f3309a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3310b;

    public C0275o(Context context) {
        this.f3309a = context;
    }

    public void c() {
        H h = (H) this.f3309a;
        if (h != null) {
            try {
                ((M) this.f3310b).f5324k.unregisterReceiver(h);
            } catch (IllegalArgumentException unused) {
            }
            this.f3309a = null;
        }
    }

    public void d() {
        ((L0) this.f3309a).completeSpecialEffect((e) this.f3310b);
    }

    public abstract IntentFilter e();

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof b)) {
            return menuItem;
        }
        b bVar = (b) menuItem;
        if (((C0709l) this.f3310b) == null) {
            this.f3310b = new C0709l();
        }
        MenuItem menuItem2 = (MenuItem) ((C0709l) this.f3310b).getOrDefault(bVar, (Object) null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        u uVar = new u((Context) this.f3309a, bVar);
        ((C0709l) this.f3310b).put(bVar, uVar);
        return uVar;
    }

    public boolean h() {
        L0 l02 = (L0) this.f3309a;
        int c3 = c.c(l02.f3206c.f3082I);
        int i2 = l02.f3204a;
        if (c3 == i2) {
            return true;
        }
        if (c3 == 2 || i2 == 2) {
            return false;
        }
        return true;
    }

    public void i() {
        c();
        IntentFilter e2 = e();
        if (e2.countActions() != 0) {
            if (((H) this.f3309a) == null) {
                this.f3309a = new H(this);
            }
            ((M) this.f3310b).f5324k.registerReceiver((H) this.f3309a, e2);
        }
    }

    public abstract void onChange();

    public C0275o(L0 l02, e eVar) {
        this.f3309a = l02;
        this.f3310b = eVar;
    }

    public C0275o(M m2) {
        this.f3310b = m2;
    }
}
