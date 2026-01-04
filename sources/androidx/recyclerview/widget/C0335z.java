package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.z  reason: case insensitive filesystem */
public abstract class C0335z {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView.f f3912a;

    /* renamed from: b  reason: collision with root package name */
    public int f3913b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public final Rect f3914c = new Rect();

    public C0335z(RecyclerView.f fVar) {
        this.f3912a = fVar;
    }

    public static C0335z a(RecyclerView.f fVar, int i2) {
        if (i2 == 0) {
            return new C0335z(fVar);
        }
        if (i2 == 1) {
            return new C0335z(fVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void offsetChild(View view, int i2);

    public abstract void offsetChildren(int i2);

    public void onLayoutComplete() {
        this.f3913b = l();
    }
}
