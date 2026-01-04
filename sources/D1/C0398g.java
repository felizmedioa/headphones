package d1;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: d1.g  reason: case insensitive filesystem */
public final class C0398g extends C0399h {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f5015b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0398g(CarouselLayoutManager carouselLayoutManager) {
        super(0);
        this.f5015b = carouselLayoutManager;
    }

    public final float a(RecyclerView.g gVar) {
        return (float) (gVar.rightMargin + gVar.leftMargin);
    }

    public final int b() {
        CarouselLayoutManager carouselLayoutManager = this.f5015b;
        return carouselLayoutManager.f3652p - carouselLayoutManager.y();
    }

    public final int c() {
        CarouselLayoutManager carouselLayoutManager = this.f5015b;
        if (carouselLayoutManager.m0()) {
            return 0;
        }
        return carouselLayoutManager.f3651o;
    }

    public void containMaskWithinBounds(RectF rectF, RectF rectF2, RectF rectF3) {
        float f2 = rectF2.left;
        float f3 = rectF3.left;
        if (f2 < f3 && rectF2.right > f3) {
            float f4 = f3 - f2;
            rectF.left += f4;
            rectF2.left += f4;
        }
        float f5 = rectF2.right;
        float f6 = rectF3.right;
        if (f5 > f6 && rectF2.left < f6) {
            float f7 = f5 - f6;
            rectF.right = Math.max(rectF.right - f7, rectF.left);
            rectF2.right = Math.max(rectF2.right - f7, rectF2.left);
        }
    }

    public final int d() {
        return 0;
    }

    public final int e() {
        return this.f5015b.f3651o;
    }

    public final int f() {
        CarouselLayoutManager carouselLayoutManager = this.f5015b;
        if (carouselLayoutManager.m0()) {
            return carouselLayoutManager.f3651o;
        }
        return 0;
    }

    public final int g() {
        return this.f5015b.B();
    }

    public void layoutDecoratedWithMargins(View view, int i2, int i3) {
        CarouselLayoutManager carouselLayoutManager = this.f5015b;
        int B2 = carouselLayoutManager.B();
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        carouselLayoutManager.layoutDecoratedWithMargins(view, i2, B2, i3, RecyclerView.f.u(view) + gVar.topMargin + gVar.bottomMargin + B2);
    }

    public void moveMaskOnEdgeOutsideBounds(RectF rectF, RectF rectF2, RectF rectF3) {
        if (rectF2.right <= rectF3.left) {
            float floor = ((float) Math.floor((double) rectF.right)) - 1.0f;
            rectF.right = floor;
            rectF.left = Math.min(rectF.left, floor);
        }
        if (rectF2.left >= rectF3.right) {
            float ceil = ((float) Math.ceil((double) rectF.left)) + 1.0f;
            rectF.left = ceil;
            rectF.right = Math.max(ceil, rectF.right);
        }
    }

    public void offsetChild(View view, Rect rect, float f2, float f3) {
        view.offsetLeftAndRight((int) (f3 - (((float) rect.left) + f2)));
    }
}
