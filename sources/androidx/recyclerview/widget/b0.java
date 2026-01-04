package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import m0.q;

public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3776a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public int f3777b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public int f3778c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    public int f3779d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final int f3780e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f3781f;

    public b0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i2) {
        this.f3781f = staggeredGridLayoutManager;
        this.f3780e = i2;
    }

    public final void a(View view) {
        StaggeredGridLayoutManager.a aVar = (StaggeredGridLayoutManager.a) view.getLayoutParams();
        aVar.f3747e = this;
        ArrayList arrayList = this.f3776a;
        arrayList.add(view);
        this.f3778c = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.f3777b = Integer.MIN_VALUE;
        }
        if (aVar.f3657a.h() || aVar.f3657a.k()) {
            this.f3779d = this.f3781f.f3739s.c(view) + this.f3779d;
        }
    }

    public final void b() {
        q d3;
        int i2;
        ArrayList arrayList = this.f3776a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        StaggeredGridLayoutManager.a aVar = (StaggeredGridLayoutManager.a) view.getLayoutParams();
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f3781f;
        this.f3778c = staggeredGridLayoutManager.f3739s.b(view);
        if (aVar.f3748f && (d3 = staggeredGridLayoutManager.f3726C.d(aVar.f3657a.b())) != null && d3.f5913b == 1) {
            int i3 = this.f3778c;
            int[] iArr = d3.f5914c;
            if (iArr == null) {
                i2 = 0;
            } else {
                i2 = iArr[this.f3780e];
            }
            this.f3778c = i2 + i3;
        }
    }

    public final void c() {
        q d3;
        int i2 = 0;
        View view = (View) this.f3776a.get(0);
        StaggeredGridLayoutManager.a aVar = (StaggeredGridLayoutManager.a) view.getLayoutParams();
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f3781f;
        this.f3777b = staggeredGridLayoutManager.f3739s.e(view);
        if (aVar.f3748f && (d3 = staggeredGridLayoutManager.f3726C.d(aVar.f3657a.b())) != null && d3.f5913b == -1) {
            int i3 = this.f3777b;
            int[] iArr = d3.f5914c;
            if (iArr != null) {
                i2 = iArr[this.f3780e];
            }
            this.f3777b = i3 - i2;
        }
    }

    public final void d() {
        this.f3776a.clear();
        this.f3777b = Integer.MIN_VALUE;
        this.f3778c = Integer.MIN_VALUE;
        this.f3779d = 0;
    }

    public final int e() {
        boolean z2 = this.f3781f.f3744x;
        ArrayList arrayList = this.f3776a;
        if (z2) {
            return g(arrayList.size() - 1, -1);
        }
        return g(0, arrayList.size());
    }

    public final int f() {
        boolean z2 = this.f3781f.f3744x;
        ArrayList arrayList = this.f3776a;
        if (z2) {
            return g(0, arrayList.size());
        }
        return g(arrayList.size() - 1, -1);
    }

    public final int g(int i2, int i3) {
        int i4;
        boolean z2;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f3781f;
        int k2 = staggeredGridLayoutManager.f3739s.k();
        int g2 = staggeredGridLayoutManager.f3739s.g();
        if (i3 > i2) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        while (i2 != i3) {
            View view = (View) this.f3776a.get(i2);
            int e2 = staggeredGridLayoutManager.f3739s.e(view);
            int b3 = staggeredGridLayoutManager.f3739s.b(view);
            boolean z3 = false;
            if (e2 <= g2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (b3 >= k2) {
                z3 = true;
            }
            if (z2 && z3 && (e2 < k2 || b3 > g2)) {
                return RecyclerView.f.C(view);
            }
            i2 += i4;
        }
        return -1;
    }

    public final int h(int i2) {
        int i3 = this.f3778c;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f3776a.size() == 0) {
            return i2;
        }
        b();
        return this.f3778c;
    }

    public final View i(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f3781f;
        ArrayList arrayList = this.f3776a;
        View view = null;
        if (i3 == -1) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                View view2 = (View) arrayList.get(i4);
                if ((staggeredGridLayoutManager.f3744x && RecyclerView.f.C(view2) <= i2) || ((!staggeredGridLayoutManager.f3744x && RecyclerView.f.C(view2) >= i2) || !view2.hasFocusable())) {
                    break;
                }
                i4++;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size() - 1;
        while (size2 >= 0) {
            View view3 = (View) arrayList.get(size2);
            if ((staggeredGridLayoutManager.f3744x && RecyclerView.f.C(view3) >= i2) || ((!staggeredGridLayoutManager.f3744x && RecyclerView.f.C(view3) <= i2) || !view3.hasFocusable())) {
                break;
            }
            size2--;
            view = view3;
        }
        return view;
    }

    public final int j(int i2) {
        int i3 = this.f3777b;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f3776a.size() == 0) {
            return i2;
        }
        c();
        return this.f3777b;
    }

    public final void k() {
        ArrayList arrayList = this.f3776a;
        int size = arrayList.size();
        View view = (View) arrayList.remove(size - 1);
        StaggeredGridLayoutManager.a aVar = (StaggeredGridLayoutManager.a) view.getLayoutParams();
        aVar.f3747e = null;
        if (aVar.f3657a.h() || aVar.f3657a.k()) {
            this.f3779d -= this.f3781f.f3739s.c(view);
        }
        if (size == 1) {
            this.f3777b = Integer.MIN_VALUE;
        }
        this.f3778c = Integer.MIN_VALUE;
    }

    public final void l() {
        ArrayList arrayList = this.f3776a;
        View view = (View) arrayList.remove(0);
        StaggeredGridLayoutManager.a aVar = (StaggeredGridLayoutManager.a) view.getLayoutParams();
        aVar.f3747e = null;
        if (arrayList.size() == 0) {
            this.f3778c = Integer.MIN_VALUE;
        }
        if (aVar.f3657a.h() || aVar.f3657a.k()) {
            this.f3779d -= this.f3781f.f3739s.c(view);
        }
        this.f3777b = Integer.MIN_VALUE;
    }

    public final void m(View view) {
        StaggeredGridLayoutManager.a aVar = (StaggeredGridLayoutManager.a) view.getLayoutParams();
        aVar.f3747e = this;
        ArrayList arrayList = this.f3776a;
        arrayList.add(0, view);
        this.f3777b = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.f3778c = Integer.MIN_VALUE;
        }
        if (aVar.f3657a.h() || aVar.f3657a.k()) {
            this.f3779d = this.f3781f.f3739s.c(view) + this.f3779d;
        }
    }
}
