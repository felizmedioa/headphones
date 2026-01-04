package A1;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import w1.C0761h;

/* renamed from: A1.k  reason: case insensitive filesystem */
public abstract class C0026k extends C0761h {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f151z = 0;

    /* renamed from: y  reason: collision with root package name */
    public C0024i f152y;

    public final Drawable mutate() {
        this.f152y = new C0024i(this.f152y);
        return this;
    }

    public final void n(float f2, float f3, float f4, float f5) {
        RectF rectF = this.f152y.f150v;
        if (f2 != rectF.left || f3 != rectF.top || f4 != rectF.right || f5 != rectF.bottom) {
            rectF.set(f2, f3, f4, f5);
            invalidateSelf();
        }
    }
}
