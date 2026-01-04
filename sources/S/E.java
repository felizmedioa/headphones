package S;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import androidx.fragment.app.W;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0308x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class E {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f1532a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f1533b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f1534c = new HashMap();

    public E(Runnable runnable) {
        this.f1532a = runnable;
    }

    public final boolean a() {
        Iterator it = this.f1533b.iterator();
        while (it.hasNext()) {
            if (((W) ((I) it.next())).f3227a.o()) {
                return true;
            }
        }
        return false;
    }

    public void addMenuProvider(I i2) {
        this.f1533b.add(i2);
        this.f1532a.run();
    }

    public void onCreateMenu(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f1533b.iterator();
        while (it.hasNext()) {
            ((W) ((I) it.next())).onCreateMenu(menu, menuInflater);
        }
    }

    public void onMenuClosed(Menu menu) {
        Iterator it = this.f1533b.iterator();
        while (it.hasNext()) {
            ((W) ((I) it.next())).onMenuClosed(menu);
        }
    }

    public void onPrepareMenu(Menu menu) {
        Iterator it = this.f1533b.iterator();
        while (it.hasNext()) {
            ((W) ((I) it.next())).onPrepareMenu(menu);
        }
    }

    public void removeMenuProvider(I i2) {
        this.f1533b.remove(i2);
        D d3 = (D) this.f1534c.remove(i2);
        if (d3 != null) {
            d3.f1530a.removeObserver(d3.f1531b);
            d3.f1531b = null;
        }
        this.f1532a.run();
    }

    public void addMenuProvider(I i2, C0308x xVar) {
        addMenuProvider(i2);
        C0302q lifecycle = xVar.getLifecycle();
        HashMap hashMap = this.f1534c;
        D d3 = (D) hashMap.remove(i2);
        if (d3 != null) {
            d3.f1530a.removeObserver(d3.f1531b);
            d3.f1531b = null;
        }
        hashMap.put(i2, new D(lifecycle, new C(0, this, i2)));
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(I i2, C0308x xVar, C0301p pVar) {
        C0302q lifecycle = xVar.getLifecycle();
        HashMap hashMap = this.f1534c;
        D d3 = (D) hashMap.remove(i2);
        if (d3 != null) {
            d3.f1530a.removeObserver(d3.f1531b);
            d3.f1531b = null;
        }
        hashMap.put(i2, new D(lifecycle, new B(this, pVar, i2)));
    }
}
