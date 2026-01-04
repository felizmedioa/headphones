package n1;

import K.a;
import L0.c;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import k1.C0495c;
import w1.C0756c;
import w1.C0765l;
import w1.C0766m;
import w1.o;

public final class d extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final o f6285a = C0766m.f7386a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f6286b;

    /* renamed from: c  reason: collision with root package name */
    public final Path f6287c = new Path();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f6288d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public final RectF f6289e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public final RectF f6290f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    public final c f6291g = new c(this);
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public int f6292i;

    /* renamed from: j  reason: collision with root package name */
    public int f6293j;

    /* renamed from: k  reason: collision with root package name */
    public int f6294k;

    /* renamed from: l  reason: collision with root package name */
    public int f6295l;

    /* renamed from: m  reason: collision with root package name */
    public int f6296m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6297n = true;

    /* renamed from: o  reason: collision with root package name */
    public C0765l f6298o;

    /* renamed from: p  reason: collision with root package name */
    public ColorStateList f6299p;

    public d(C0765l lVar) {
        this.f6298o = lVar;
        Paint paint = new Paint(1);
        this.f6286b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public void draw(Canvas canvas) {
        boolean z2 = this.f6297n;
        Paint paint = this.f6286b;
        Rect rect = this.f6288d;
        if (z2) {
            copyBounds(rect);
            float height = this.h / ((float) rect.height());
            paint.setShader(new LinearGradient(0.0f, (float) rect.top, 0.0f, (float) rect.bottom, new int[]{a.b(this.f6292i, this.f6296m), a.b(this.f6293j, this.f6296m), a.b(a.e(this.f6293j, 0), this.f6296m), a.b(a.e(this.f6295l, 0), this.f6296m), a.b(this.f6295l, this.f6296m), a.b(this.f6294k, this.f6296m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP));
            this.f6297n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f6289e;
        rectF.set(rect);
        C0756c cVar = this.f6298o.f7368e;
        RectF rectF2 = this.f6290f;
        rectF2.set(getBounds());
        float min = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        C0765l lVar = this.f6298o;
        rectF2.set(getBounds());
        if (lVar.e(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, min, min, paint);
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f6291g;
    }

    public final int getOpacity() {
        if (this.h > 0.0f) {
            return -3;
        }
        return -2;
    }

    @TargetApi(21)
    public void getOutline(Outline outline) {
        C0765l lVar = this.f6298o;
        RectF rectF = this.f6290f;
        rectF.set(getBounds());
        if (lVar.e(rectF)) {
            C0756c cVar = this.f6298o.f7368e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f6288d;
        copyBounds(rect);
        RectF rectF2 = this.f6289e;
        rectF2.set(rect);
        C0765l lVar2 = this.f6298o;
        Path path = this.f6287c;
        this.f6285a.calculatePath(lVar2, 1.0f, rectF2, path);
        C0495c.setOutlineToPath(outline, path);
    }

    public final boolean getPadding(Rect rect) {
        C0765l lVar = this.f6298o;
        RectF rectF = this.f6290f;
        rectF.set(getBounds());
        if (!lVar.e(rectF)) {
            return true;
        }
        int round = Math.round(this.h);
        rect.set(round, round, round, round);
        return true;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList = this.f6299p;
        if ((colorStateList == null || !colorStateList.isStateful()) && !super.isStateful()) {
            return false;
        }
        return true;
    }

    public final void onBoundsChange(Rect rect) {
        this.f6297n = true;
    }

    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f6299p;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f6296m)) == this.f6296m)) {
            this.f6297n = true;
            this.f6296m = colorForState;
        }
        if (this.f6297n) {
            invalidateSelf();
        }
        return this.f6297n;
    }

    public void setAlpha(int i2) {
        this.f6286b.setAlpha(i2);
        invalidateSelf();
    }

    public void setBorderWidth(float f2) {
        if (this.h != f2) {
            this.h = f2;
            this.f6286b.setStrokeWidth(f2 * 1.3333f);
            this.f6297n = true;
            invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f6286b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        this.f6298o = lVar;
        invalidateSelf();
    }
}
