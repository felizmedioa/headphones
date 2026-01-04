package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import m0.s;

public final class K implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView.f f3528a;

    public K(RecyclerView.f fVar) {
        this.f3528a = fVar;
    }

    public final View a(int i2) {
        return this.f3528a.q(i2);
    }

    public final int b() {
        RecyclerView.f fVar = this.f3528a;
        return fVar.f3652p - fVar.y();
    }

    public final int c() {
        return this.f3528a.B();
    }

    public final int d(View view) {
        return view.getBottom() + ((RecyclerView.g) view.getLayoutParams()).f3658b.bottom + ((RecyclerView.g) view.getLayoutParams()).bottomMargin;
    }

    public final int e(View view) {
        return (view.getTop() - ((RecyclerView.g) view.getLayoutParams()).f3658b.top) - ((RecyclerView.g) view.getLayoutParams()).topMargin;
    }
}
