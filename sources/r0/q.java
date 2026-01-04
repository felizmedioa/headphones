package r0;

import J.d;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
import s.C0699b;

public class q {

    /* renamed from: p  reason: collision with root package name */
    public static final Matrix f6778p = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    public final Path f6779a;

    /* renamed from: b  reason: collision with root package name */
    public final Path f6780b;

    /* renamed from: c  reason: collision with root package name */
    public final Matrix f6781c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f6782d;

    /* renamed from: e  reason: collision with root package name */
    public Paint f6783e;

    /* renamed from: f  reason: collision with root package name */
    public PathMeasure f6784f;

    /* renamed from: g  reason: collision with root package name */
    public final n f6785g;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public float f6786i;

    /* renamed from: j  reason: collision with root package name */
    public float f6787j;

    /* renamed from: k  reason: collision with root package name */
    public float f6788k;

    /* renamed from: l  reason: collision with root package name */
    public int f6789l;

    /* renamed from: m  reason: collision with root package name */
    public String f6790m;

    /* renamed from: n  reason: collision with root package name */
    public Boolean f6791n;

    /* renamed from: o  reason: collision with root package name */
    public final C0699b f6792o;

    public q() {
        this.f6781c = new Matrix();
        this.h = 0.0f;
        this.f6786i = 0.0f;
        this.f6787j = 0.0f;
        this.f6788k = 0.0f;
        this.f6789l = 255;
        this.f6790m = null;
        this.f6791n = null;
        this.f6792o = new C0699b();
        this.f6785g = new n();
        this.f6779a = new Path();
        this.f6780b = new Path();
    }

    public final void a(n nVar, Matrix matrix, Canvas canvas, int i2, int i3, ColorFilter colorFilter) {
        Matrix matrix2;
        float f2;
        boolean z2;
        int i4;
        float f3;
        ColorFilter colorFilter2;
        Path.FillType fillType;
        float f4;
        Path.FillType fillType2;
        n nVar2 = nVar;
        char c3 = 1;
        nVar2.f6765a.set(matrix);
        Matrix matrix3 = nVar2.f6773j;
        Matrix matrix4 = nVar2.f6765a;
        matrix4.preConcat(matrix3);
        canvas.save();
        char c4 = 0;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = nVar2.f6766b;
            if (i5 < arrayList.size()) {
                o oVar = (o) arrayList.get(i5);
                if (oVar instanceof n) {
                    a((n) oVar, matrix4, canvas, i2, i3, colorFilter);
                    int i6 = i3;
                    matrix2 = matrix4;
                    ColorFilter colorFilter3 = colorFilter;
                } else {
                    Canvas canvas2 = canvas;
                    if (oVar instanceof p) {
                        p pVar = (p) oVar;
                        float f5 = ((float) i2) / this.f6787j;
                        float f6 = ((float) i3) / this.f6788k;
                        float min = Math.min(f5, f6);
                        Matrix matrix5 = this.f6781c;
                        matrix5.set(matrix4);
                        matrix5.postScale(f5, f6);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix4.mapVectors(fArr);
                        float f7 = min;
                        float hypot = (float) Math.hypot((double) fArr[2], (double) fArr[3]);
                        float f8 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                        float max = Math.max((float) Math.hypot((double) fArr[c4], (double) fArr[c3]), hypot);
                        if (max > 0.0f) {
                            f2 = Math.abs(f8) / max;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != 0.0f) {
                            Path path = this.f6779a;
                            pVar.toPath(path);
                            Path path2 = this.f6780b;
                            path2.reset();
                            if (pVar instanceof l) {
                                if (pVar.f6777c == 0) {
                                    fillType2 = Path.FillType.WINDING;
                                } else {
                                    fillType2 = Path.FillType.EVEN_ODD;
                                }
                                path2.setFillType(fillType2);
                                path2.addPath(path, matrix5);
                                canvas2.clipPath(path2);
                            } else {
                                m mVar = (m) pVar;
                                float f9 = mVar.f6759i;
                                if (f9 == 0.0f && mVar.f6760j == 1.0f) {
                                    matrix2 = matrix4;
                                } else {
                                    float f10 = mVar.f6761k;
                                    float f11 = (f9 + f10) % 1.0f;
                                    float f12 = (mVar.f6760j + f10) % 1.0f;
                                    if (this.f6784f == null) {
                                        this.f6784f = new PathMeasure();
                                    }
                                    this.f6784f.setPath(path, false);
                                    float length = this.f6784f.getLength();
                                    float f13 = f11 * length;
                                    float f14 = f12 * length;
                                    path.reset();
                                    if (f13 > f14) {
                                        matrix2 = matrix4;
                                        this.f6784f.getSegment(f13, length, path, true);
                                        f4 = 0.0f;
                                        this.f6784f.getSegment(0.0f, f14, path, true);
                                    } else {
                                        matrix2 = matrix4;
                                        f4 = 0.0f;
                                        this.f6784f.getSegment(f13, f14, path, true);
                                    }
                                    path.rLineTo(f4, f4);
                                }
                                path2.addPath(path, matrix5);
                                d dVar = mVar.f6757f;
                                if (dVar.f1141a == null && dVar.f1143c == 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    if (this.f6783e == null) {
                                        i4 = 16777215;
                                        Paint paint = new Paint(1);
                                        this.f6783e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    } else {
                                        i4 = 16777215;
                                    }
                                    Paint paint2 = this.f6783e;
                                    Shader shader = dVar.f1141a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix5);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(mVar.h * 255.0f));
                                        f3 = 255.0f;
                                    } else {
                                        paint2.setShader((Shader) null);
                                        paint2.setAlpha(255);
                                        int i7 = dVar.f1143c;
                                        float f15 = mVar.h;
                                        PorterDuff.Mode mode = t.f6805j;
                                        f3 = 255.0f;
                                        paint2.setColor((i7 & i4) | (((int) (((float) Color.alpha(i7)) * f15)) << 24));
                                    }
                                    colorFilter2 = colorFilter;
                                    paint2.setColorFilter(colorFilter2);
                                    if (mVar.f6777c == 0) {
                                        fillType = Path.FillType.WINDING;
                                    } else {
                                        fillType = Path.FillType.EVEN_ODD;
                                    }
                                    path2.setFillType(fillType);
                                    canvas2.drawPath(path2, paint2);
                                } else {
                                    colorFilter2 = colorFilter;
                                    i4 = 16777215;
                                    f3 = 255.0f;
                                }
                                d dVar2 = mVar.f6755d;
                                if (!(dVar2.f1141a == null && dVar2.f1143c == 0)) {
                                    if (this.f6782d == null) {
                                        Paint paint3 = new Paint(1);
                                        this.f6782d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    }
                                    Paint paint4 = this.f6782d;
                                    Paint.Join join = mVar.f6763m;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = mVar.f6762l;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(mVar.f6764n);
                                    Shader shader2 = dVar2.f1141a;
                                    if (shader2 != null) {
                                        shader2.setLocalMatrix(matrix5);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(mVar.f6758g * f3));
                                    } else {
                                        paint4.setShader((Shader) null);
                                        paint4.setAlpha(255);
                                        int i8 = dVar2.f1143c;
                                        float f16 = mVar.f6758g;
                                        PorterDuff.Mode mode2 = t.f6805j;
                                        paint4.setColor((i8 & i4) | (((int) (((float) Color.alpha(i8)) * f16)) << 24));
                                    }
                                    paint4.setColorFilter(colorFilter2);
                                    paint4.setStrokeWidth(mVar.f6756e * f7 * f2);
                                    canvas2.drawPath(path2, paint4);
                                }
                            }
                        }
                        matrix2 = matrix4;
                        ColorFilter colorFilter4 = colorFilter;
                    } else {
                        int i9 = i2;
                        int i10 = i3;
                        matrix2 = matrix4;
                        ColorFilter colorFilter42 = colorFilter;
                    }
                }
                i5++;
                matrix4 = matrix2;
                c3 = 1;
                c4 = 0;
            } else {
                canvas.restore();
                return;
            }
        }
    }

    public void draw(Canvas canvas, int i2, int i3, ColorFilter colorFilter) {
        a(this.f6785g, f6778p, canvas, i2, i3, colorFilter);
    }

    public float getAlpha() {
        return ((float) getRootAlpha()) / 255.0f;
    }

    public int getRootAlpha() {
        return this.f6789l;
    }

    public void setAlpha(float f2) {
        setRootAlpha((int) (f2 * 255.0f));
    }

    public void setRootAlpha(int i2) {
        this.f6789l = i2;
    }

    public q(q qVar) {
        this.f6781c = new Matrix();
        this.h = 0.0f;
        this.f6786i = 0.0f;
        this.f6787j = 0.0f;
        this.f6788k = 0.0f;
        this.f6789l = 255;
        this.f6790m = null;
        this.f6791n = null;
        C0699b bVar = new C0699b();
        this.f6792o = bVar;
        this.f6785g = new n(qVar.f6785g, bVar);
        this.f6779a = new Path(qVar.f6779a);
        this.f6780b = new Path(qVar.f6780b);
        this.h = qVar.h;
        this.f6786i = qVar.f6786i;
        this.f6787j = qVar.f6787j;
        this.f6788k = qVar.f6788k;
        this.f6789l = qVar.f6789l;
        this.f6790m = qVar.f6790m;
        String str = qVar.f6790m;
        if (str != null) {
            bVar.put(str, this);
        }
        this.f6791n = qVar.f6791n;
    }
}
