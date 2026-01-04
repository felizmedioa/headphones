package d1;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: d1.f  reason: case insensitive filesystem */
public final class C0397f extends C0399h {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f5014b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0397f(CarouselLayoutManager carouselLayoutManager) {
        super(1);
        this.f5014b = carouselLayoutManager;
    }

    public final float a(RecyclerView.g gVar) {
        return (float) (gVar.topMargin + gVar.bottomMargin);
    }

    public final int b() {
        return this.f5014b.f3652p;
    }

    public final int c() {
        return this.f5014b.f3652p;
    }

    public void containMaskWithinBounds(RectF rectF, RectF rectF2, RectF rectF3) {
        float f2 = rectF2.top;
        float f3 = rectF3.top;
        if (f2 < f3 && rectF2.bottom > f3) {
            float f4 = f3 - f2;
            rectF.top += f4;
            rectF3.top += f4;
        }
        float f5 = rectF2.bottom;
        float f6 = rectF3.bottom;
        if (f5 > f6 && rectF2.top < f6) {
            float f7 = f5 - f6;
            rectF.bottom = Math.max(rectF.bottom - f7, rectF.top);
            rectF2.bottom = Math.max(rectF2.bottom - f7, rectF2.top);
        }
    }

    public final int d() {
        return this.f5014b.z();
    }

    public final int e() {
        CarouselLayoutManager carouselLayoutManager = this.f5014b;
        return carouselLayoutManager.f3651o - carouselLayoutManager.A();
    }

    public final int f() {
        return 0;
    }

    public final int g() {
        return 0;
    }

    public void layoutDecoratedWithMargins(View view, int i2, int i3) {
        CarouselLayoutManager carouselLayoutManager = this.f5014b;
        int z2 = carouselLayoutManager.z();
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        carouselLayoutManager.layoutDecoratedWithMargins(view, z2, i2, RecyclerView.f.v(view) + gVar.leftMargin + gVar.rightMargin + z2, i3);
    }

    public void moveMaskOnEdgeOutsideBounds(RectF rectF, RectF rectF2, RectF rectF3) {
        if (rectF2.bottom <= rectF3.top) {
            float floor = ((float) Math.floor((double) rectF.bottom)) - 1.0f;
            rectF.bottom = floor;
            rectF.top = Math.min(rectF.top, floor);
        }
        if (rectF2.top >= rectF3.bottom) {
            float ceil = ((float) Math.ceil((double) rectF.top)) + 1.0f;
            rectF.top = ceil;
            rectF.bottom = Math.max(ceil, rectF.bottom);
        }
    }

    public void offsetChild(View view, Rect rect, float f2, float f3) {
        view.offsetTopAndBottom((int) (f3 - (((float) rect.top) + f2)));
    }
}
