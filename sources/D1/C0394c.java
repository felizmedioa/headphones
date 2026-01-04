package d1;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.C0332w;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: d1.c  reason: case insensitive filesystem */
public final class C0394c extends C0332w {

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f5008q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0394c(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
        this.f5008q = carouselLayoutManager;
    }

    public final PointF a(int i2) {
        return this.f5008q.a(i2);
    }

    public final int h(View view, int i2) {
        CarouselLayoutManager carouselLayoutManager = this.f5008q;
        if (carouselLayoutManager.f4524w == null || !carouselLayoutManager.l0()) {
            return 0;
        }
        int C2 = RecyclerView.f.C(view);
        return (int) (((float) carouselLayoutManager.f4518q) - ((float) carouselLayoutManager.i0(C2, carouselLayoutManager.h0(C2))));
    }

    public final int i(View view, int i2) {
        CarouselLayoutManager carouselLayoutManager = this.f5008q;
        if (carouselLayoutManager.f4524w == null || carouselLayoutManager.l0()) {
            return 0;
        }
        int C2 = RecyclerView.f.C(view);
        return (int) (((float) carouselLayoutManager.f4518q) - ((float) carouselLayoutManager.i0(C2, carouselLayoutManager.h0(C2))));
    }
}
