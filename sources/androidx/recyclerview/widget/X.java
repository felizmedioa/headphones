package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public final class X extends C0332w {

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ Y f3765q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public X(Y y2, Context context) {
        super(context);
        this.f3765q = y2;
    }

    public final void e(View view, RecyclerView.l.a aVar) {
        Y y2 = this.f3765q;
        RecyclerView recyclerView = y2.f3766a;
        if (recyclerView != null) {
            int[] b3 = y2.b(recyclerView.getLayoutManager(), view);
            int i2 = b3[0];
            int i3 = b3[1];
            int ceil = (int) Math.ceil(((double) k(Math.max(Math.abs(i2), Math.abs(i3)))) / 0.3356d);
            if (ceil > 0) {
                aVar.update(i2, i3, ceil, this.f3905j);
            }
        }
    }

    public final float j(DisplayMetrics displayMetrics) {
        return 100.0f / ((float) displayMetrics.densityDpi);
    }
}
