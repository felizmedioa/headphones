package w1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import v1.C0745a;

public class q {

    /* renamed from: a  reason: collision with root package name */
    public float f7400a;

    /* renamed from: b  reason: collision with root package name */
    public float f7401b;

    /* renamed from: c  reason: collision with root package name */
    public float f7402c;

    /* renamed from: d  reason: collision with root package name */
    public float f7403d;

    /* renamed from: e  reason: collision with root package name */
    public float f7404e;

    /* renamed from: f  reason: collision with root package name */
    public float f7405f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f7406g = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public boolean f7407i;

    public static class a extends r {

        /* renamed from: c  reason: collision with root package name */
        public final d f7408c;

        public a(d dVar) {
            this.f7408c = dVar;
        }

        public void draw(Matrix matrix, C0745a aVar, int i2, Canvas canvas) {
            d dVar = this.f7408c;
            float f2 = dVar.f7420f;
            float f3 = dVar.f7421g;
            C0745a aVar2 = aVar;
            Canvas canvas2 = canvas;
            aVar2.drawCornerShadow(canvas2, matrix, new RectF(dVar.f7416b, dVar.f7417c, dVar.f7418d, dVar.f7419e), i2, f2, f3);
        }
    }

    public static class b extends r {

        /* renamed from: c  reason: collision with root package name */
        public final f f7409c;

        /* renamed from: d  reason: collision with root package name */
        public final f f7410d;

        /* renamed from: e  reason: collision with root package name */
        public final float f7411e;

        /* renamed from: f  reason: collision with root package name */
        public final float f7412f;

        public b(f fVar, f fVar2, float f2, float f3) {
            this.f7409c = fVar;
            this.f7410d = fVar2;
            this.f7411e = f2;
            this.f7412f = f3;
        }

        public final float a() {
            f fVar = this.f7410d;
            float f2 = fVar.f7429c;
            f fVar2 = this.f7409c;
            return (float) Math.toDegrees(Math.atan((double) ((f2 - fVar2.f7429c) / (fVar.f7428b - fVar2.f7428b))));
        }

        public final float b() {
            f fVar = this.f7409c;
            return (float) Math.toDegrees(Math.atan((double) ((fVar.f7429c - this.f7412f) / (fVar.f7428b - this.f7411e))));
        }

        public void draw(Matrix matrix, C0745a aVar, int i2, Canvas canvas) {
            float f2;
            Matrix matrix2 = matrix;
            int i3 = i2;
            float a3 = ((a() - b()) + 360.0f) % 360.0f;
            if (a3 > 180.0f) {
                a3 -= 360.0f;
            }
            float f3 = a3;
            if (f3 <= 0.0f) {
                f fVar = this.f7409c;
                float f4 = fVar.f7428b;
                float f5 = this.f7411e;
                double d3 = (double) (f4 - f5);
                float f6 = fVar.f7429c;
                float f7 = this.f7412f;
                double hypot = Math.hypot(d3, (double) (f6 - f7));
                f fVar2 = this.f7410d;
                f fVar3 = fVar;
                double hypot2 = Math.hypot((double) (fVar2.f7428b - fVar.f7428b), (double) (fVar2.f7429c - fVar.f7429c));
                float min = (float) Math.min((double) i3, Math.min(hypot, hypot2));
                double d4 = (double) min;
                double tan = Math.tan(Math.toRadians((double) ((-f3) / 2.0f))) * d4;
                double d5 = d4;
                Matrix matrix3 = this.f7436a;
                if (hypot > tan) {
                    f2 = 0.0f;
                    RectF rectF = new RectF(0.0f, 0.0f, (float) (hypot - tan), 0.0f);
                    matrix3.set(matrix2);
                    matrix3.preTranslate(f5, f7);
                    matrix3.preRotate(b());
                    aVar.drawEdgeShadow(canvas, matrix3, rectF, i3);
                } else {
                    C0745a aVar2 = aVar;
                    Canvas canvas2 = canvas;
                    f2 = 0.0f;
                }
                float f8 = min * 2.0f;
                RectF rectF2 = new RectF(f2, f2, f8, f8);
                matrix3.set(matrix2);
                f fVar4 = fVar3;
                matrix3.preTranslate(fVar4.f7428b, fVar4.f7429c);
                matrix3.preRotate(b());
                RectF rectF3 = rectF2;
                matrix3.preTranslate((float) ((-tan) - d5), -2.0f * min);
                int i4 = (int) min;
                float[] fArr = {(float) (d5 + tan), f8};
                C0745a aVar3 = aVar;
                RectF rectF4 = rectF3;
                f fVar5 = fVar4;
                float[] fArr2 = fArr;
                Canvas canvas3 = canvas;
                aVar3.drawInnerCornerShadow(canvas3, matrix3, rectF4, i4, 450.0f, f3, fArr2);
                if (hypot2 > tan) {
                    RectF rectF5 = new RectF(0.0f, 0.0f, (float) (hypot2 - tan), 0.0f);
                    matrix3.set(matrix2);
                    matrix3.preTranslate(fVar5.f7428b, fVar5.f7429c);
                    matrix3.preRotate(a());
                    matrix3.preTranslate((float) tan, 0.0f);
                    aVar3.drawEdgeShadow(canvas3, matrix3, rectF5, i3);
                }
            }
        }
    }

    public static class c extends r {

        /* renamed from: c  reason: collision with root package name */
        public final f f7413c;

        /* renamed from: d  reason: collision with root package name */
        public final float f7414d;

        /* renamed from: e  reason: collision with root package name */
        public final float f7415e;

        public c(f fVar, float f2, float f3) {
            this.f7413c = fVar;
            this.f7414d = f2;
            this.f7415e = f3;
        }

        public final float a() {
            f fVar = this.f7413c;
            return (float) Math.toDegrees(Math.atan((double) ((fVar.f7429c - this.f7415e) / (fVar.f7428b - this.f7414d))));
        }

        public void draw(Matrix matrix, C0745a aVar, int i2, Canvas canvas) {
            f fVar = this.f7413c;
            float f2 = fVar.f7429c;
            float f3 = this.f7415e;
            float f4 = fVar.f7428b;
            float f5 = this.f7414d;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot((double) (f2 - f3), (double) (f4 - f5)), 0.0f);
            Matrix matrix2 = this.f7436a;
            matrix2.set(matrix);
            matrix2.preTranslate(f5, f3);
            matrix2.preRotate(a());
            aVar.drawEdgeShadow(canvas, matrix2, rectF, i2);
        }
    }

    public static class d extends g {
        public static final RectF h = new RectF();

        /* renamed from: b  reason: collision with root package name */
        public final float f7416b;

        /* renamed from: c  reason: collision with root package name */
        public final float f7417c;

        /* renamed from: d  reason: collision with root package name */
        public final float f7418d;

        /* renamed from: e  reason: collision with root package name */
        public final float f7419e;

        /* renamed from: f  reason: collision with root package name */
        public float f7420f;

        /* renamed from: g  reason: collision with root package name */
        public float f7421g;

        public d(float f2, float f3, float f4, float f5) {
            this.f7416b = f2;
            this.f7417c = f3;
            this.f7418d = f4;
            this.f7419e = f5;
        }

        public void applyToPath(Matrix matrix, Path path) {
            Matrix matrix2 = this.f7430a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(this.f7416b, this.f7417c, this.f7418d, this.f7419e);
            path.arcTo(rectF, this.f7420f, this.f7421g, false);
            path.transform(matrix);
        }
    }

    public static class e extends g {

        /* renamed from: b  reason: collision with root package name */
        public final float f7422b;

        /* renamed from: c  reason: collision with root package name */
        public final float f7423c;

        /* renamed from: d  reason: collision with root package name */
        public final float f7424d;

        /* renamed from: e  reason: collision with root package name */
        public final float f7425e;

        /* renamed from: f  reason: collision with root package name */
        public final float f7426f;

        /* renamed from: g  reason: collision with root package name */
        public final float f7427g;

        public e(float f2, float f3, float f4, float f5, float f6, float f7) {
            this.f7422b = f2;
            this.f7423c = f3;
            this.f7424d = f4;
            this.f7425e = f5;
            this.f7426f = f6;
            this.f7427g = f7;
        }

        public void applyToPath(Matrix matrix, Path path) {
            Matrix matrix2 = this.f7430a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            Path path2 = path;
            path2.cubicTo(this.f7422b, this.f7423c, this.f7424d, this.f7425e, this.f7426f, this.f7427g);
            path2.transform(matrix);
        }
    }

    public static class f extends g {

        /* renamed from: b  reason: collision with root package name */
        public float f7428b;

        /* renamed from: c  reason: collision with root package name */
        public float f7429c;

        public void applyToPath(Matrix matrix, Path path) {
            Matrix matrix2 = this.f7430a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f7428b, this.f7429c);
            path.transform(matrix);
        }
    }

    public static abstract class g {

        /* renamed from: a  reason: collision with root package name */
        public final Matrix f7430a = new Matrix();

        public abstract void applyToPath(Matrix matrix, Path path);
    }

    public static class h extends g {

        /* renamed from: b  reason: collision with root package name */
        public float f7431b;

        /* renamed from: c  reason: collision with root package name */
        public float f7432c;

        /* renamed from: d  reason: collision with root package name */
        public float f7433d;

        /* renamed from: e  reason: collision with root package name */
        public float f7434e;

        public void applyToPath(Matrix matrix, Path path) {
            Matrix matrix2 = this.f7430a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(this.f7431b, this.f7432c, this.f7433d, this.f7434e);
            path.transform(matrix);
        }
    }

    public q() {
        reset(0.0f, 0.0f);
    }

    public final void a(float f2) {
        float f3 = this.f7404e;
        if (f3 != f2) {
            float f4 = ((f2 - f3) + 360.0f) % 360.0f;
            if (f4 <= 180.0f) {
                float f5 = this.f7402c;
                float f6 = this.f7403d;
                d dVar = new d(f5, f6, f5, f6);
                dVar.f7420f = this.f7404e;
                dVar.f7421g = f4;
                this.h.add(new a(dVar));
                this.f7404e = f2;
            }
        }
    }

    public void addArc(float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean z2;
        float f8;
        d dVar = new d(f2, f3, f4, f5);
        dVar.f7420f = f6;
        dVar.f7421g = f7;
        this.f7406g.add(dVar);
        a aVar = new a(dVar);
        float f9 = f6 + f7;
        if (f7 < 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        if (z2) {
            f8 = (180.0f + f9) % 360.0f;
        } else {
            f8 = f9;
        }
        a(f6);
        this.h.add(aVar);
        this.f7404e = f8;
        double d3 = (double) f9;
        this.f7402c = (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d3)))) + ((f2 + f4) * 0.5f);
        this.f7403d = (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d3)))) + ((f3 + f5) * 0.5f);
    }

    public void applyToPath(Matrix matrix, Path path) {
        ArrayList arrayList = this.f7406g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((g) arrayList.get(i2)).applyToPath(matrix, path);
        }
    }

    public void cubicToPoint(float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = f6;
        float f9 = f7;
        this.f7406g.add(new e(f2, f3, f4, f5, f8, f9));
        this.f7407i = true;
        this.f7402c = f8;
        this.f7403d = f9;
    }

    public void lineTo(float f2, float f3) {
        f fVar = new f();
        fVar.f7428b = f2;
        fVar.f7429c = f3;
        this.f7406g.add(fVar);
        c cVar = new c(fVar, this.f7402c, this.f7403d);
        a(cVar.a() + 270.0f);
        this.h.add(cVar);
        this.f7404e = cVar.a() + 270.0f;
        this.f7402c = f2;
        this.f7403d = f3;
    }

    public void quadToPoint(float f2, float f3, float f4, float f5) {
        h hVar = new h();
        hVar.f7431b = f2;
        hVar.f7432c = f3;
        hVar.f7433d = f4;
        hVar.f7434e = f5;
        this.f7406g.add(hVar);
        this.f7407i = true;
        this.f7402c = f4;
        this.f7403d = f5;
    }

    public void reset(float f2, float f3) {
        reset(f2, f3, 270.0f, 0.0f);
    }

    public void reset(float f2, float f3, float f4, float f5) {
        this.f7400a = f2;
        this.f7401b = f3;
        this.f7402c = f2;
        this.f7403d = f3;
        this.f7404e = f4;
        this.f7405f = (f4 + f5) % 360.0f;
        this.f7406g.clear();
        this.h.clear();
        this.f7407i = false;
    }

    public q(float f2, float f3) {
        reset(f2, f3);
    }

    public void lineTo(float f2, float f3, float f4, float f5) {
        if ((Math.abs(f2 - this.f7402c) >= 0.001f || Math.abs(f3 - this.f7403d) >= 0.001f) && (Math.abs(f2 - f4) >= 0.001f || Math.abs(f3 - f5) >= 0.001f)) {
            f fVar = new f();
            fVar.f7428b = f2;
            fVar.f7429c = f3;
            ArrayList arrayList = this.f7406g;
            arrayList.add(fVar);
            f fVar2 = new f();
            fVar2.f7428b = f4;
            fVar2.f7429c = f5;
            arrayList.add(fVar2);
            b bVar = new b(fVar, fVar2, this.f7402c, this.f7403d);
            float a3 = ((bVar.a() - bVar.b()) + 360.0f) % 360.0f;
            if (a3 > 180.0f) {
                a3 -= 360.0f;
            }
            if (a3 > 0.0f) {
                lineTo(f2, f3);
                lineTo(f4, f5);
                return;
            }
            a(bVar.b() + 270.0f);
            this.h.add(bVar);
            this.f7404e = bVar.a() + 270.0f;
            this.f7402c = f4;
            this.f7403d = f5;
            return;
        }
        lineTo(f4, f5);
    }
}
