package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public final class A extends C0332w {

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ B f3505q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(B b3, Context context) {
        super(context);
        this.f3505q = b3;
    }

    public final void e(View view, RecyclerView.l.a aVar) {
        B b3 = this.f3505q;
        int[] b4 = b3.b(b3.f3766a.getLayoutManager(), view);
        int i2 = b4[0];
        int i3 = b4[1];
        int ceil = (int) Math.ceil(((double) k(Math.max(Math.abs(i2), Math.abs(i3)))) / 0.3356d);
        if (ceil > 0) {
            aVar.update(i2, i3, ceil, this.f3905j);
        }
    }

    public final float j(DisplayMetrics displayMetrics) {
        return 100.0f / ((float) displayMetrics.densityDpi);
    }

    public final int k(int i2) {
        return Math.min(100, super.k(i2));
    }
}
