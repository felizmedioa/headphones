package v1;

import K.a;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* renamed from: v1.a  reason: case insensitive filesystem */
public class C0745a {

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f7203i = new int[3];

    /* renamed from: j  reason: collision with root package name */
    public static final float[] f7204j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f7205k = new int[4];

    /* renamed from: l  reason: collision with root package name */
    public static final float[] f7206l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    public final Paint f7207a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f7208b;

    /* renamed from: c  reason: collision with root package name */
    public final Paint f7209c;

    /* renamed from: d  reason: collision with root package name */
    public int f7210d;

    /* renamed from: e  reason: collision with root package name */
    public int f7211e;

    /* renamed from: f  reason: collision with root package name */
    public int f7212f;

    /* renamed from: g  reason: collision with root package name */
    public final Path f7213g;
    public final Paint h;

    public C0745a() {
        this(-16777216);
    }

    public void drawCornerShadow(Canvas canvas, Matrix matrix, RectF rectF, int i2, float f2, float f3) {
        boolean z2;
        Canvas canvas2 = canvas;
        RectF rectF2 = rectF;
        int i3 = i2;
        float f4 = f3;
        if (f4 < 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Path path = this.f7213g;
        int[] iArr = f7205k;
        if (z2) {
            iArr[0] = 0;
            iArr[1] = this.f7212f;
            iArr[2] = this.f7211e;
            iArr[3] = this.f7210d;
            float f5 = f2;
        } else {
            path.rewind();
            path.moveTo(rectF2.centerX(), rectF2.centerY());
            path.arcTo(rectF2, f2, f4);
            path.close();
            float f6 = (float) (-i3);
            rectF2.inset(f6, f6);
            iArr[0] = 0;
            iArr[1] = this.f7210d;
            iArr[2] = this.f7211e;
            iArr[3] = this.f7212f;
        }
        float width = rectF2.width() / 2.0f;
        if (width > 0.0f) {
            float f7 = 1.0f - (((float) i3) / width);
            float[] fArr = f7206l;
            fArr[1] = f7;
            fArr[2] = ((1.0f - f7) / 2.0f) + f7;
            RadialGradient radialGradient = new RadialGradient(rectF2.centerX(), rectF2.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint = this.f7208b;
            paint.setShader(radialGradient);
            canvas2.save();
            canvas.concat(matrix);
            canvas2.scale(1.0f, rectF2.height() / rectF2.width());
            if (!z2) {
                canvas2.clipPath(path, Region.Op.DIFFERENCE);
                canvas2.drawPath(path, this.h);
            }
            canvas2.drawArc(rectF2, f2, f4, true, paint);
            canvas.restore();
        }
    }

    public void drawEdgeShadow(Canvas canvas, Matrix matrix, RectF rectF, int i2) {
        rectF.bottom += (float) i2;
        rectF.offset(0.0f, (float) (-i2));
        int[] iArr = f7203i;
        iArr[0] = this.f7212f;
        iArr[1] = this.f7211e;
        iArr[2] = this.f7210d;
        Paint paint = this.f7209c;
        float f2 = rectF.left;
        paint.setShader(new LinearGradient(f2, rectF.top, f2, rectF.bottom, iArr, f7204j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public void drawInnerCornerShadow(Canvas canvas, Matrix matrix, RectF rectF, int i2, float f2, float f3, float[] fArr) {
        if (f3 > 0.0f) {
            f2 += f3;
            f3 = -f3;
        }
        Canvas canvas2 = canvas;
        Matrix matrix2 = matrix;
        RectF rectF2 = rectF;
        float f4 = f2;
        float f5 = f3;
        drawCornerShadow(canvas2, matrix2, rectF2, i2, f4, f5);
        Path path = this.f7213g;
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        path.arcTo(rectF2, f4, f5);
        path.close();
        canvas2.save();
        canvas2.concat(matrix2);
        canvas2.scale(1.0f, rectF2.height() / rectF2.width());
        canvas2.drawPath(path, this.h);
        canvas2.drawPath(path, this.f7207a);
        canvas2.restore();
    }

    public void setShadowColor(int i2) {
        this.f7210d = a.e(i2, 68);
        this.f7211e = a.e(i2, 20);
        this.f7212f = a.e(i2, 0);
        this.f7207a.setColor(this.f7210d);
    }

    public C0745a(int i2) {
        this.f7213g = new Path();
        Paint paint = new Paint();
        this.h = paint;
        this.f7207a = new Paint();
        setShadowColor(i2);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f7208b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f7209c = new Paint(paint2);
    }
}
