package w1;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

public class o {

    /* renamed from: a  reason: collision with root package name */
    public final q[] f7387a = new q[4];

    /* renamed from: b  reason: collision with root package name */
    public final Matrix[] f7388b = new Matrix[4];

    /* renamed from: c  reason: collision with root package name */
    public final Matrix[] f7389c = new Matrix[4];

    /* renamed from: d  reason: collision with root package name */
    public final PointF f7390d = new PointF();

    /* renamed from: e  reason: collision with root package name */
    public final Path f7391e = new Path();

    /* renamed from: f  reason: collision with root package name */
    public final Path f7392f = new Path();

    /* renamed from: g  reason: collision with root package name */
    public final q f7393g = new q();
    public final float[] h = new float[2];

    /* renamed from: i  reason: collision with root package name */
    public final float[] f7394i = new float[2];

    /* renamed from: j  reason: collision with root package name */
    public final Path f7395j = new Path();

    /* renamed from: k  reason: collision with root package name */
    public final Path f7396k = new Path();

    /* renamed from: l  reason: collision with root package name */
    public boolean f7397l = true;

    public o() {
        for (int i2 = 0; i2 < 4; i2++) {
            this.f7387a[i2] = new q();
            this.f7388b[i2] = new Matrix();
            this.f7389c[i2] = new Matrix();
        }
    }

    public final boolean a(Path path, int i2) {
        Path path2 = this.f7396k;
        path2.reset();
        this.f7387a[i2].applyToPath(this.f7388b[i2], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (!rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f)) {
            return true;
        }
        return false;
    }

    public void calculatePath(C0765l lVar, float f2, RectF rectF, Path path) {
        calculatePath(lVar, f2, rectF, (C0767n) null, path);
    }

    public void calculatePath(C0765l lVar, float f2, RectF rectF, C0767n nVar, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        q[] qVarArr;
        int i2;
        float[] fArr;
        float f3;
        C0759f fVar;
        C0756c cVar;
        C0757d dVar;
        C0765l lVar2 = lVar;
        RectF rectF2 = rectF;
        Path path2 = path;
        path2.rewind();
        Path path3 = this.f7391e;
        path3.rewind();
        Path path4 = this.f7392f;
        path4.rewind();
        path4.addRect(rectF2, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = this.f7389c;
            matrixArr2 = this.f7388b;
            qVarArr = this.f7387a;
            fArr = this.h;
            if (i3 >= 4) {
                break;
            }
            if (i3 == 1) {
                cVar = lVar2.f7370g;
            } else if (i3 == 2) {
                cVar = lVar2.h;
            } else if (i3 != 3) {
                cVar = lVar2.f7369f;
            } else {
                cVar = lVar2.f7368e;
            }
            if (i3 == 1) {
                dVar = lVar2.f7366c;
            } else if (i3 == 2) {
                dVar = lVar2.f7367d;
            } else if (i3 != 3) {
                dVar = lVar2.f7365b;
            } else {
                dVar = lVar2.f7364a;
            }
            float[] fArr2 = fArr;
            float[] fArr3 = fArr2;
            dVar.getCornerPath(qVarArr[i3], 90.0f, f2, rectF2, cVar);
            int i4 = i3 + 1;
            float f4 = (float) ((i4 % 4) * 90);
            matrixArr2[i3].reset();
            PointF pointF = this.f7390d;
            if (i3 == 1) {
                pointF.set(rectF2.right, rectF2.bottom);
            } else if (i3 == 2) {
                pointF.set(rectF2.left, rectF2.bottom);
            } else if (i3 != 3) {
                pointF.set(rectF2.right, rectF2.top);
            } else {
                pointF.set(rectF2.left, rectF2.top);
            }
            matrixArr2[i3].setTranslate(pointF.x, pointF.y);
            matrixArr2[i3].preRotate(f4);
            q qVar = qVarArr[i3];
            float[] fArr4 = fArr3;
            fArr4[0] = qVar.f7402c;
            fArr4[1] = qVar.f7403d;
            matrixArr2[i3].mapPoints(fArr4);
            matrixArr[i3].reset();
            matrixArr[i3].setTranslate(fArr4[0], fArr4[1]);
            matrixArr[i3].preRotate(f4);
            i3 = i4;
        }
        float[] fArr5 = fArr;
        int i5 = 0;
        for (i2 = 4; i5 < i2; i2 = 4) {
            q qVar2 = qVarArr[i5];
            fArr5[0] = qVar2.f7400a;
            fArr5[1] = qVar2.f7401b;
            matrixArr2[i5].mapPoints(fArr5);
            if (i5 == 0) {
                path2.moveTo(fArr5[0], fArr5[1]);
            } else {
                path2.lineTo(fArr5[0], fArr5[1]);
            }
            qVarArr[i5].applyToPath(matrixArr2[i5], path2);
            if (nVar != null) {
                ((C0760g) nVar).onCornerPathCreated(qVarArr[i5], matrixArr2[i5], i5);
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            q qVar3 = qVarArr[i5];
            fArr5[0] = qVar3.f7402c;
            fArr5[1] = qVar3.f7403d;
            matrixArr2[i5].mapPoints(fArr5);
            q qVar4 = qVarArr[i7];
            float f5 = qVar4.f7400a;
            float[] fArr6 = this.f7394i;
            fArr6[0] = f5;
            fArr6[1] = qVar4.f7401b;
            matrixArr2[i7].mapPoints(fArr6);
            float max = Math.max(((float) Math.hypot((double) (fArr5[0] - fArr6[0]), (double) (fArr5[1] - fArr6[1]))) - 0.001f, 0.0f);
            q qVar5 = qVarArr[i5];
            fArr5[0] = qVar5.f7402c;
            fArr5[1] = qVar5.f7403d;
            matrixArr2[i5].mapPoints(fArr5);
            if (i5 == 1 || i5 == 3) {
                f3 = Math.abs(rectF.centerX() - fArr5[0]);
            } else {
                f3 = Math.abs(rectF.centerY() - fArr5[1]);
            }
            q qVar6 = this.f7393g;
            qVar6.reset(0.0f, 0.0f);
            if (i5 == 1) {
                fVar = lVar2.f7373k;
            } else if (i5 == 2) {
                fVar = lVar2.f7374l;
            } else if (i5 != 3) {
                fVar = lVar2.f7372j;
            } else {
                fVar = lVar2.f7371i;
            }
            fVar.getEdgePath(max, f3, f2, qVar6);
            Path path5 = this.f7395j;
            path5.reset();
            qVar6.applyToPath(matrixArr[i5], path5);
            if (!this.f7397l || (!a(path5, i5) && !a(path5, i7))) {
                qVar6.applyToPath(matrixArr[i5], path2);
            } else {
                path5.op(path5, path4, Path.Op.DIFFERENCE);
                fArr5[0] = qVar6.f7400a;
                fArr5[1] = qVar6.f7401b;
                matrixArr[i5].mapPoints(fArr5);
                path3.moveTo(fArr5[0], fArr5[1]);
                qVar6.applyToPath(matrixArr[i5], path3);
            }
            if (nVar != null) {
                ((C0760g) nVar).onEdgePathCreated(qVar6, matrixArr[i5], i5);
            }
            lVar2 = lVar;
            RectF rectF3 = rectF;
            i5 = i6;
        }
        path2.close();
        path3.close();
        if (!path3.isEmpty()) {
            path2.op(path3, Path.Op.UNION);
        }
    }
}
