package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.x  reason: case insensitive filesystem */
public final class C0333x extends C0335z {
    public final int b(View view) {
        this.f3912a.getClass();
        return view.getRight() + ((RecyclerView.g) view.getLayoutParams()).f3658b.right + ((RecyclerView.g) view.getLayoutParams()).rightMargin;
    }

    public final int c(View view) {
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        this.f3912a.getClass();
        return RecyclerView.f.v(view) + gVar.leftMargin + gVar.rightMargin;
    }

    public final int d(View view) {
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        this.f3912a.getClass();
        return RecyclerView.f.u(view) + gVar.topMargin + gVar.bottomMargin;
    }

    public final int e(View view) {
        this.f3912a.getClass();
        return (view.getLeft() - ((RecyclerView.g) view.getLayoutParams()).f3658b.left) - ((RecyclerView.g) view.getLayoutParams()).leftMargin;
    }

    public final int f() {
        return this.f3912a.f3651o;
    }

    public final int g() {
        RecyclerView.f fVar = this.f3912a;
        return fVar.f3651o - fVar.A();
    }

    public final int h() {
        return this.f3912a.A();
    }

    public final int i() {
        return this.f3912a.f3649m;
    }

    public final int j() {
        return this.f3912a.f3650n;
    }

    public final int k() {
        return this.f3912a.z();
    }

    public final int l() {
        RecyclerView.f fVar = this.f3912a;
        return (fVar.f3651o - fVar.z()) - fVar.A();
    }

    public final int m(View view) {
        RecyclerView.f fVar = this.f3912a;
        Rect rect = this.f3914c;
        fVar.getTransformedBoundingBox(view, true, rect);
        return rect.right;
    }

    public final int n(View view) {
        RecyclerView.f fVar = this.f3912a;
        Rect rect = this.f3914c;
        fVar.getTransformedBoundingBox(view, true, rect);
        return rect.left;
    }

    public void offsetChild(View view, int i2) {
        view.offsetLeftAndRight(i2);
    }

    public void offsetChildren(int i2) {
        this.f3912a.offsetChildrenHorizontal(i2);
    }
}
