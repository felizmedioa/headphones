package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import m0.C0518b;

/* renamed from: androidx.recyclerview.widget.d  reason: case insensitive filesystem */
public final class C0314d {

    /* renamed from: a  reason: collision with root package name */
    public final E f3786a;

    /* renamed from: b  reason: collision with root package name */
    public final C0518b f3787b = new C0518b();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3788c = new ArrayList();

    public C0314d(E e2) {
        this.f3786a = e2;
    }

    public final void a(View view, int i2, boolean z2) {
        int i3;
        E e2 = this.f3786a;
        if (i2 < 0) {
            i3 = e2.f3510a.getChildCount();
        } else {
            i3 = e(i2);
        }
        this.f3787b.e(i3, z2);
        if (z2) {
            this.f3788c.add(view);
            e2.onEnteredHiddenState(view);
        }
        e2.addView(view, i3);
    }

    public final void b(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z2) {
        int i3;
        E e2 = this.f3786a;
        if (i2 < 0) {
            i3 = e2.f3510a.getChildCount();
        } else {
            i3 = e(i2);
        }
        this.f3787b.e(i3, z2);
        if (z2) {
            this.f3788c.add(view);
            e2.onEnteredHiddenState(view);
        }
        e2.attachViewToParent(view, i3, layoutParams);
    }

    public final View c(int i2) {
        return this.f3786a.f3510a.getChildAt(e(i2));
    }

    public final int d() {
        return this.f3786a.f3510a.getChildCount() - this.f3788c.size();
    }

    public final int e(int i2) {
        if (i2 < 0) {
            return -1;
        }
        int childCount = this.f3786a.f3510a.getChildCount();
        int i3 = i2;
        while (i3 < childCount) {
            C0518b bVar = this.f3787b;
            int b3 = i2 - (i3 - bVar.b(i3));
            if (b3 == 0) {
                while (bVar.d(i3)) {
                    i3++;
                }
                return i3;
            }
            i3 += b3;
        }
        return -1;
    }

    public final View f(int i2) {
        return this.f3786a.f3510a.getChildAt(i2);
    }

    public final int g() {
        return this.f3786a.f3510a.getChildCount();
    }

    public final int h(View view) {
        int indexOfChild = this.f3786a.f3510a.indexOfChild(view);
        if (indexOfChild != -1) {
            C0518b bVar = this.f3787b;
            if (!bVar.d(indexOfChild)) {
                return indexOfChild - bVar.b(indexOfChild);
            }
        }
        return -1;
    }

    public final void i(int i2) {
        int e2 = e(i2);
        E e3 = this.f3786a;
        View childAt = e3.f3510a.getChildAt(e2);
        if (childAt != null) {
            if (this.f3787b.f(e2)) {
                j(childAt);
            }
            e3.removeViewAt(e2);
        }
    }

    public final void j(View view) {
        if (this.f3788c.remove(view)) {
            this.f3786a.onLeftHiddenState(view);
        }
    }

    public final String toString() {
        return this.f3787b.toString() + ", hidden list:" + this.f3788c.size();
    }
}
