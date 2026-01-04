package i;

import I.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;

public class n extends Drawable {

    /* renamed from: m  reason: collision with root package name */
    public static final float f5545m = ((float) Math.toRadians(45.0d));

    /* renamed from: a  reason: collision with root package name */
    public final Paint f5546a;

    /* renamed from: b  reason: collision with root package name */
    public float f5547b;

    /* renamed from: c  reason: collision with root package name */
    public float f5548c;

    /* renamed from: d  reason: collision with root package name */
    public float f5549d;

    /* renamed from: e  reason: collision with root package name */
    public float f5550e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5551f;

    /* renamed from: g  reason: collision with root package name */
    public final Path f5552g = new Path();
    public final int h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5553i = false;

    /* renamed from: j  reason: collision with root package name */
    public float f5554j;

    /* renamed from: k  reason: collision with root package name */
    public float f5555k;

    /* renamed from: l  reason: collision with root package name */
    public int f5556l = 2;

    public n(Context context) {
        Paint paint = new Paint();
        this.f5546a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, C0412a.f5167n, R.attr.drawerArrowStyle, 2131820760);
        setColor(obtainStyledAttributes.getColor(3, 0));
        setBarThickness(obtainStyledAttributes.getDimension(7, 0.0f));
        setSpinEnabled(obtainStyledAttributes.getBoolean(6, true));
        setGapSize((float) Math.round(obtainStyledAttributes.getDimension(5, 0.0f)));
        this.h = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f5548c = (float) Math.round(obtainStyledAttributes.getDimension(2, 0.0f));
        this.f5547b = (float) Math.round(obtainStyledAttributes.getDimension(0, 0.0f));
        this.f5549d = obtainStyledAttributes.getDimension(1, 0.0f);
        obtainStyledAttributes.recycle();
    }

    public static float a(float f2, float f3, float f4) {
        return c.g(f3, f2, f4, f2);
    }

    public void draw(Canvas canvas) {
        float f2;
        float f3;
        int i2;
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        int i3 = this.f5556l;
        boolean z2 = false;
        if (i3 != 0 && (i3 == 1 || (i3 == 3 ? L.c.a(this) == 0 : L.c.a(this) == 1))) {
            z2 = true;
        }
        float f4 = this.f5547b;
        float a3 = a(this.f5548c, (float) Math.sqrt((double) (f4 * f4 * 2.0f)), this.f5554j);
        float a4 = a(this.f5548c, this.f5549d, this.f5554j);
        float round = (float) Math.round(a(0.0f, this.f5555k, this.f5554j));
        float a5 = a(0.0f, f5545m, this.f5554j);
        if (z2) {
            f2 = 0.0f;
        } else {
            f2 = -180.0f;
        }
        if (z2) {
            f3 = 180.0f;
        } else {
            f3 = 0.0f;
        }
        float a6 = a(f2, f3, this.f5554j);
        double d3 = (double) a3;
        double d4 = (double) a5;
        boolean z3 = z2;
        float round2 = (float) Math.round(Math.cos(d4) * d3);
        float round3 = (float) Math.round(Math.sin(d4) * d3);
        Path path = this.f5552g;
        path.rewind();
        float f5 = this.f5550e;
        Paint paint = this.f5546a;
        float a7 = a(paint.getStrokeWidth() + f5, -this.f5555k, this.f5554j);
        float f6 = (-a4) / 2.0f;
        path.moveTo(f6 + round, 0.0f);
        path.rLineTo(a4 - (round * 2.0f), 0.0f);
        path.moveTo(f6, a7);
        path.rLineTo(round2, round3);
        path.moveTo(f6, -a7);
        path.rLineTo(round2, -round3);
        path.close();
        canvas2.save();
        float strokeWidth = paint.getStrokeWidth();
        float height = ((float) bounds.height()) - (3.0f * strokeWidth);
        float f7 = this.f5550e;
        float centerX = (float) bounds.centerX();
        canvas2.translate(centerX, (strokeWidth * 1.5f) + f7 + ((float) ((((int) (height - (f7 * 2.0f))) / 4) * 2)));
        if (this.f5551f) {
            if (this.f5553i ^ z3) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas2.rotate(a6 * ((float) i2));
        } else if (z3) {
            canvas2.rotate(180.0f);
        }
        canvas2.drawPath(path, paint);
        canvas2.restore();
    }

    public final int getIntrinsicHeight() {
        return this.h;
    }

    public final int getIntrinsicWidth() {
        return this.h;
    }

    public final int getOpacity() {
        return -3;
    }

    public void setAlpha(int i2) {
        Paint paint = this.f5546a;
        if (i2 != paint.getAlpha()) {
            paint.setAlpha(i2);
            invalidateSelf();
        }
    }

    public void setArrowHeadLength(float f2) {
        if (this.f5547b != f2) {
            this.f5547b = f2;
            invalidateSelf();
        }
    }

    public void setArrowShaftLength(float f2) {
        if (this.f5549d != f2) {
            this.f5549d = f2;
            invalidateSelf();
        }
    }

    public void setBarLength(float f2) {
        if (this.f5548c != f2) {
            this.f5548c = f2;
            invalidateSelf();
        }
    }

    public void setBarThickness(float f2) {
        Paint paint = this.f5546a;
        if (paint.getStrokeWidth() != f2) {
            paint.setStrokeWidth(f2);
            this.f5555k = (float) (Math.cos((double) f5545m) * ((double) (f2 / 2.0f)));
            invalidateSelf();
        }
    }

    public void setColor(int i2) {
        Paint paint = this.f5546a;
        if (i2 != paint.getColor()) {
            paint.setColor(i2);
            invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f5546a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setDirection(int i2) {
        if (i2 != this.f5556l) {
            this.f5556l = i2;
            invalidateSelf();
        }
    }

    public void setGapSize(float f2) {
        if (f2 != this.f5550e) {
            this.f5550e = f2;
            invalidateSelf();
        }
    }

    public void setProgress(float f2) {
        if (this.f5554j != f2) {
            this.f5554j = f2;
            invalidateSelf();
        }
    }

    public void setSpinEnabled(boolean z2) {
        if (this.f5551f != z2) {
            this.f5551f = z2;
            invalidateSelf();
        }
    }

    public void setVerticalMirror(boolean z2) {
        if (this.f5553i != z2) {
            this.f5553i = z2;
            invalidateSelf();
        }
    }
}
