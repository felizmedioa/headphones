package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.y  reason: case insensitive filesystem */
public final class C0334y extends C0335z {
    public final int b(View view) {
        this.f3912a.getClass();
        return view.getBottom() + ((RecyclerView.g) view.getLayoutParams()).f3658b.bottom + ((RecyclerView.g) view.getLayoutParams()).bottomMargin;
    }

    public final int c(View view) {
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        this.f3912a.getClass();
        return RecyclerView.f.u(view) + gVar.topMargin + gVar.bottomMargin;
    }

    public final int d(View view) {
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        this.f3912a.getClass();
        return RecyclerView.f.v(view) + gVar.leftMargin + gVar.rightMargin;
    }

    public final int e(View view) {
        this.f3912a.getClass();
        return (view.getTop() - ((RecyclerView.g) view.getLayoutParams()).f3658b.top) - ((RecyclerView.g) view.getLayoutParams()).topMargin;
    }

    public final int f() {
        return this.f3912a.f3652p;
    }

    public final int g() {
        RecyclerView.f fVar = this.f3912a;
        return fVar.f3652p - fVar.y();
    }

    public final int h() {
        return this.f3912a.y();
    }

    public final int i() {
        return this.f3912a.f3650n;
    }

    public final int j() {
        return this.f3912a.f3649m;
    }

    public final int k() {
        return this.f3912a.B();
    }

    public final int l() {
        RecyclerView.f fVar = this.f3912a;
        return (fVar.f3652p - fVar.B()) - fVar.y();
    }

    public final int m(View view) {
        RecyclerView.f fVar = this.f3912a;
        Rect rect = this.f3914c;
        fVar.getTransformedBoundingBox(view, true, rect);
        return rect.bottom;
    }

    public final int n(View view) {
        RecyclerView.f fVar = this.f3912a;
        Rect rect = this.f3914c;
        fVar.getTransformedBoundingBox(view, true, rect);
        return rect.top;
    }

    public void offsetChild(View view, int i2) {
        view.offsetTopAndBottom(i2);
    }

    public void offsetChildren(int i2) {
        this.f3912a.offsetChildrenVertical(i2);
    }
}
