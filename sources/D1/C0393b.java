package d1;

import A1.C0019d;
import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: d1.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0393b implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f5007a;

    public /* synthetic */ C0393b(CarouselLayoutManager carouselLayoutManager) {
        this.f5007a = carouselLayoutManager;
    }

    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        CarouselLayoutManager carouselLayoutManager = this.f5007a;
        if (i2 != i6 || i3 != i7 || i4 != i8 || i5 != i9) {
            view.post(new C0019d(9, carouselLayoutManager));
        }
    }
}
