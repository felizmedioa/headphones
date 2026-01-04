package S;

import S.N0;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class T0 extends WindowInsetsAnimation.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final N0.b f1570a;

    /* renamed from: b  reason: collision with root package name */
    public List f1571b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f1572c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f1573d = new HashMap();

    public T0(N0.b bVar) {
        super(bVar.f1551b);
        this.f1570a = bVar;
    }

    public final N0 a(WindowInsetsAnimation windowInsetsAnimation) {
        N0 n02 = (N0) this.f1573d.get(windowInsetsAnimation);
        if (n02 == null) {
            n02 = new N0(0, (Interpolator) null, 0);
            if (Build.VERSION.SDK_INT >= 30) {
                n02.f1547a = new U0(windowInsetsAnimation);
            }
            this.f1573d.put(windowInsetsAnimation, n02);
        }
        return n02;
    }

    public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f1570a.onEnd(a(windowInsetsAnimation));
        this.f1573d.remove(windowInsetsAnimation);
    }

    public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f1570a.onPrepare(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f1572c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f1572c = arrayList2;
            this.f1571b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation j2 = Y.j(list.get(size));
            N0 a3 = a(j2);
            a3.setFraction(j2.getFraction());
            this.f1572c.add(a3);
        }
        return this.f1570a.a(Y0.g((View) null, windowInsets), this.f1571b).f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        N0.b bVar = this.f1570a;
        a(windowInsetsAnimation);
        N0.a b3 = bVar.b(new N0.a(bounds));
        b3.getClass();
        Y.l();
        return Y.h(b3.f1548a.d(), b3.f1549b.d());
    }
}
