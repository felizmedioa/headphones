package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import m0.s;

public final class J implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.f f3527a;

    public J(RecyclerView.f fVar) {
        this.f3527a = fVar;
    }

    public final View a(int i2) {
        return this.f3527a.q(i2);
    }

    public final int b() {
        RecyclerView.f fVar = this.f3527a;
        return fVar.f3651o - fVar.A();
    }

    public final int c() {
        return this.f3527a.z();
    }

    public final int d(View view) {
        return view.getRight() + ((RecyclerView.g) view.getLayoutParams()).f3658b.right + ((RecyclerView.g) view.getLayoutParams()).rightMargin;
    }

    public final int e(View view) {
        return (view.getLeft() - ((RecyclerView.g) view.getLayoutParams()).f3658b.left) - ((RecyclerView.g) view.getLayoutParams()).leftMargin;
    }
}
