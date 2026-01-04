package d1;

import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: d1.i  reason: case insensitive filesystem */
public abstract class C0400i {

    /* renamed from: a  reason: collision with root package name */
    public float f5017a;

    /* renamed from: b  reason: collision with root package name */
    public float f5018b;

    public static float a(float f2, float f3, float f4) {
        return 1.0f - ((f2 - f4) / (f3 - f4));
    }

    public abstract l b(CarouselLayoutManager carouselLayoutManager, View view);

    public boolean c(CarouselLayoutManager carouselLayoutManager, int i2) {
        return false;
    }

    public void setSmallItemSizeMax(float f2) {
        this.f5018b = f2;
    }

    public void setSmallItemSizeMin(float f2) {
        this.f5017a = f2;
    }
}
