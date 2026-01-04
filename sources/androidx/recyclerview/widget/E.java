package androidx.recyclerview.widget;

import I.c;
import S.C0167x0;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import m0.m;
import u0.C0738i;

public final class E implements C0313c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3510a;

    public E(RecyclerView recyclerView) {
        this.f3510a = recyclerView;
    }

    public void addView(View view, int i2) {
        RecyclerView recyclerView = this.f3510a;
        recyclerView.addView(view, i2);
        RecyclerView.o G2 = RecyclerView.G(view);
        recyclerView.onChildAttachedToWindow(view);
        RecyclerView.a aVar = recyclerView.f3603l;
        if (!(aVar == null || G2 == null)) {
            aVar.onViewAttachedToWindow(G2);
        }
        ArrayList arrayList = recyclerView.f3560A;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C0738i) ((m) recyclerView.f3560A.get(size))).onChildViewAttachedToWindow(view);
            }
        }
    }

    public void attachViewToParent(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        RecyclerView.o G2 = RecyclerView.G(view);
        RecyclerView recyclerView = this.f3510a;
        if (G2 != null) {
            if (G2.j() || G2.n()) {
                G2.f3708j &= -257;
            } else {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(G2);
                throw new IllegalArgumentException(c.i(recyclerView, sb));
            }
        }
        recyclerView.attachViewToParent(view, i2, layoutParams);
    }

    public void detachViewFromParent(int i2) {
        RecyclerView.o G2;
        RecyclerView recyclerView = this.f3510a;
        View childAt = recyclerView.getChildAt(i2);
        if (!(childAt == null || (G2 = RecyclerView.G(childAt)) == null)) {
            if (!G2.j() || G2.n()) {
                G2.a(256);
            } else {
                StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                sb.append(G2);
                throw new IllegalArgumentException(c.i(recyclerView, sb));
            }
        }
        recyclerView.detachViewFromParent(i2);
    }

    public void onEnteredHiddenState(View view) {
        RecyclerView.o G2 = RecyclerView.G(view);
        if (G2 != null) {
            int i2 = G2.f3715q;
            View view2 = G2.f3700a;
            if (i2 != -1) {
                G2.f3714p = i2;
            } else {
                Method method = C0167x0.f1675a;
                G2.f3714p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = this.f3510a;
            if (recyclerView.K()) {
                G2.f3715q = 4;
                recyclerView.f3618s0.add(G2);
                return;
            }
            C0167x0.setImportantForAccessibility(view2, 4);
        }
    }

    public void onLeftHiddenState(View view) {
        RecyclerView.o G2 = RecyclerView.G(view);
        if (G2 != null) {
            int i2 = G2.f3714p;
            RecyclerView recyclerView = this.f3510a;
            if (recyclerView.K()) {
                G2.f3715q = i2;
                recyclerView.f3618s0.add(G2);
            } else {
                C0167x0.setImportantForAccessibility(G2.f3700a, i2);
            }
            G2.f3714p = 0;
        }
    }

    public void removeAllViews() {
        RecyclerView recyclerView = this.f3510a;
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            recyclerView.m(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    public void removeViewAt(int i2) {
        RecyclerView recyclerView = this.f3510a;
        View childAt = recyclerView.getChildAt(i2);
        if (childAt != null) {
            recyclerView.m(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i2);
    }
}
