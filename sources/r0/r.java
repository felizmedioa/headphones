package r0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

public class r extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public int f6793a;

    /* renamed from: b  reason: collision with root package name */
    public q f6794b;

    /* renamed from: c  reason: collision with root package name */
    public ColorStateList f6795c;

    /* renamed from: d  reason: collision with root package name */
    public PorterDuff.Mode f6796d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6797e;

    /* renamed from: f  reason: collision with root package name */
    public Bitmap f6798f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f6799g;
    public PorterDuff.Mode h;

    /* renamed from: i  reason: collision with root package name */
    public int f6800i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6801j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6802k;

    /* renamed from: l  reason: collision with root package name */
    public Paint f6803l;

    public r(r rVar) {
        this.f6795c = null;
        this.f6796d = t.f6805j;
        if (rVar != null) {
            this.f6793a = rVar.f6793a;
            q qVar = new q(rVar.f6794b);
            this.f6794b = qVar;
            if (rVar.f6794b.f6783e != null) {
                qVar.f6783e = new Paint(rVar.f6794b.f6783e);
            }
            if (rVar.f6794b.f6782d != null) {
                this.f6794b.f6782d = new Paint(rVar.f6794b.f6782d);
            }
            this.f6795c = rVar.f6795c;
            this.f6796d = rVar.f6796d;
            this.f6797e = rVar.f6797e;
        }
    }

    public void createCachedBitmapIfNeeded(int i2, int i3) {
        Bitmap bitmap = this.f6798f;
        if (bitmap == null || i2 != bitmap.getWidth() || i3 != this.f6798f.getHeight()) {
            this.f6798f = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            this.f6802k = true;
        }
    }

    public void drawCachedBitmapWithRootAlpha(Canvas canvas, ColorFilter colorFilter, Rect rect) {
        Paint paint;
        if (this.f6794b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (this.f6803l == null) {
                Paint paint2 = new Paint();
                this.f6803l = paint2;
                paint2.setFilterBitmap(true);
            }
            this.f6803l.setAlpha(this.f6794b.getRootAlpha());
            this.f6803l.setColorFilter(colorFilter);
            paint = this.f6803l;
        }
        canvas.drawBitmap(this.f6798f, (Rect) null, rect, paint);
    }

    public int getChangingConfigurations() {
        return this.f6793a;
    }

    public final Drawable newDrawable() {
        return new t(this);
    }

    public void updateCacheStates() {
        this.f6799g = this.f6795c;
        this.h = this.f6796d;
        this.f6800i = this.f6794b.getRootAlpha();
        this.f6801j = this.f6797e;
        this.f6802k = false;
    }

    public void updateCachedBitmap(int i2, int i3) {
        this.f6798f.eraseColor(0);
        this.f6794b.draw(new Canvas(this.f6798f), i2, i3, (ColorFilter) null);
    }

    public final Drawable newDrawable(Resources resources) {
        return new t(this);
    }

    public r() {
        this.f6795c = null;
        this.f6796d = t.f6805j;
        this.f6794b = new q();
    }
}
