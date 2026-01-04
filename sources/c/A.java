package C;

import B.C0036f;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import x.C0775b;
import x.C0779f;
import x.u;

public final class A {

    /* renamed from: a  reason: collision with root package name */
    public float[] f288a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f289b;

    /* renamed from: c  reason: collision with root package name */
    public final float[] f290c;

    /* renamed from: d  reason: collision with root package name */
    public Path f291d;

    /* renamed from: e  reason: collision with root package name */
    public final Paint f292e;

    /* renamed from: f  reason: collision with root package name */
    public final Paint f293f;

    /* renamed from: g  reason: collision with root package name */
    public final Paint f294g;
    public final Paint h;

    /* renamed from: i  reason: collision with root package name */
    public final Paint f295i;

    /* renamed from: j  reason: collision with root package name */
    public final float[] f296j;

    /* renamed from: k  reason: collision with root package name */
    public int f297k;

    /* renamed from: l  reason: collision with root package name */
    public final Rect f298l = new Rect();

    /* renamed from: m  reason: collision with root package name */
    public final int f299m = 1;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ H f300n;

    public A(H h2) {
        this.f300n = h2;
        Paint paint = new Paint();
        this.f292e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f293f = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f294g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.h = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(h2.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.f296j = new float[8];
        Paint paint5 = new Paint();
        this.f295i = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.f290c = new float[100];
        this.f289b = new int[50];
    }

    public final void a(Canvas canvas) {
        float[] fArr = this.f288a;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[fArr.length - 2];
        float f5 = fArr[fArr.length - 1];
        float min = Math.min(f2, f4);
        float max = Math.max(f3, f5);
        float max2 = Math.max(f2, f4);
        float max3 = Math.max(f3, f5);
        Paint paint = this.f294g;
        canvas.drawLine(min, max, max2, max3, paint);
        Paint paint2 = paint;
        canvas.drawLine(Math.min(f2, f4), Math.min(f3, f5), Math.min(f2, f4), Math.max(f3, f5), paint2);
    }

    public final void b(Canvas canvas, float f2, float f3) {
        Canvas canvas2 = canvas;
        float[] fArr = this.f288a;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[fArr.length - 2];
        float f7 = fArr[fArr.length - 1];
        float min = Math.min(f4, f6);
        float max = Math.max(f5, f7);
        float min2 = f2 - Math.min(f4, f6);
        float max2 = Math.max(f5, f7) - f3;
        String str = "" + (((float) ((int) (((double) ((min2 * 100.0f) / Math.abs(f6 - f4))) + 0.5d))) / 100.0f);
        Paint paint = this.h;
        paint.getTextBounds(str, 0, str.length(), this.f298l);
        Rect rect = this.f298l;
        canvas2.drawText(str, ((min2 / 2.0f) - ((float) (rect.width() / 2))) + min, f3 - 20.0f, paint);
        float min3 = Math.min(f4, f6);
        Paint paint2 = this.f294g;
        canvas2.drawLine(f2, f3, min3, f3, paint2);
        String str2 = "" + (((float) ((int) (((double) ((max2 * 100.0f) / Math.abs(f7 - f5))) + 0.5d))) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), this.f298l);
        canvas2.drawText(str2, f2 + 5.0f, max - ((max2 / 2.0f) - ((float) (rect.height() / 2))), paint);
        canvas2.drawLine(f2, f3, f2, Math.max(f5, f7), paint2);
    }

    public final void c(Canvas canvas, float f2, float f3) {
        float f4 = f2;
        float f5 = f3;
        float[] fArr = this.f288a;
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = fArr[fArr.length - 2];
        float f9 = fArr[fArr.length - 1];
        float hypot = (float) Math.hypot((double) (f6 - f8), (double) (f7 - f9));
        float f10 = f8 - f6;
        float f11 = f9 - f7;
        float f12 = (((f5 - f7) * f11) + ((f4 - f6) * f10)) / (hypot * hypot);
        float f13 = (f10 * f12) + f6;
        float f14 = (f12 * f11) + f7;
        Path path = new Path();
        path.moveTo(f4, f5);
        path.lineTo(f13, f14);
        float hypot2 = (float) Math.hypot((double) (f13 - f4), (double) (f14 - f5));
        String str = "" + (((float) ((int) ((hypot2 * 100.0f) / hypot))) / 100.0f);
        Paint paint = this.h;
        paint.getTextBounds(str, 0, str.length(), this.f298l);
        canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - ((float) (this.f298l.width() / 2)), -20.0f, paint);
        canvas.drawLine(f4, f5, f13, f14, this.f294g);
    }

    public final void d(Canvas canvas, float f2, float f3, int i2, int i3) {
        Canvas canvas2 = canvas;
        StringBuilder sb = new StringBuilder("");
        H h2 = this.f300n;
        sb.append(((float) ((int) (((double) (((f2 - ((float) (i2 / 2))) * 100.0f) / ((float) (h2.getWidth() - i2)))) + 0.5d))) / 100.0f);
        String sb2 = sb.toString();
        Paint paint = this.h;
        paint.getTextBounds(sb2, 0, sb2.length(), this.f298l);
        Rect rect = this.f298l;
        canvas2.drawText(sb2, ((f2 / 2.0f) - ((float) (rect.width() / 2))) + 0.0f, f3 - 20.0f, paint);
        float min = Math.min(0.0f, 1.0f);
        Paint paint2 = this.f294g;
        canvas2.drawLine(f2, f3, min, f3, paint2);
        String str = "" + (((float) ((int) (((double) (((f3 - ((float) (i3 / 2))) * 100.0f) / ((float) (h2.getHeight() - i3)))) + 0.5d))) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), this.f298l);
        canvas2.drawText(str, f2 + 5.0f, 0.0f - ((f3 / 2.0f) - ((float) (rect.height() / 2))), paint);
        canvas2.drawLine(f2, f3, f2, Math.max(0.0f, 1.0f), paint2);
    }

    public void draw(Canvas canvas, HashMap<View, r> hashMap, int i2, int i3) {
        char c3;
        int i4;
        Iterator<r> it;
        u uVar;
        u uVar2;
        C0036f fVar;
        C0036f fVar2;
        I i5;
        int i6;
        int i7;
        float f2;
        double d3;
        Paint paint;
        float f3;
        Canvas canvas2 = canvas;
        if (hashMap != null && hashMap.size() != 0) {
            canvas2.save();
            H h2 = this.f300n;
            boolean isInEditMode = h2.isInEditMode();
            Paint paint2 = this.f292e;
            if (!isInEditMode && (i3 & 1) == 2) {
                String str = h2.getContext().getResources().getResourceName(h2.f387y) + ":" + h2.getProgress();
                canvas2.drawText(str, 10.0f, (float) (h2.getHeight() - 30), this.h);
                canvas2.drawText(str, 11.0f, (float) (h2.getHeight() - 29), paint2);
            }
            Iterator<r> it2 = hashMap.values().iterator();
            while (it2.hasNext()) {
                r next = it2.next();
                int i8 = next.f650f.f393b;
                ArrayList arrayList = next.f664u;
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    i8 = Math.max(i8, ((I) it3.next()).f393b);
                }
                int max = Math.max(i8, next.f651g.f393b);
                if (i3 > 0 && max == 0) {
                    max = 1;
                }
                if (max != 0) {
                    float[] fArr = this.f290c;
                    char c4 = 0;
                    if (fArr != null) {
                        double[] d4 = next.f653j[0].d();
                        int[] iArr = this.f289b;
                        if (iArr != null) {
                            Iterator it4 = arrayList.iterator();
                            int i9 = 0;
                            while (it4.hasNext()) {
                                iArr[i9] = ((I) it4.next()).f406p;
                                i9++;
                            }
                        }
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < d4.length) {
                            double[] dArr = d4;
                            next.f653j[c4].getPos(dArr[i10], next.f659p);
                            next.f650f.b(dArr[i10], next.f658o, next.f659p, fArr, i11);
                            i11 += 2;
                            i10++;
                            d4 = dArr;
                            c4 = 0;
                        }
                        c3 = 2;
                        i4 = i11 / 2;
                    } else {
                        c3 = 2;
                        i4 = 0;
                    }
                    this.f297k = i4;
                    if (max >= 1) {
                        int i12 = i2 / 16;
                        float[] fArr2 = this.f288a;
                        if (fArr2 == null || fArr2.length != i12 * 2) {
                            this.f288a = new float[(i12 * 2)];
                            this.f291d = new Path();
                        }
                        int i13 = this.f299m;
                        float f4 = (float) i13;
                        canvas2.translate(f4, f4);
                        paint2.setColor(1996488704);
                        Paint paint3 = this.f295i;
                        paint3.setColor(1996488704);
                        Paint paint4 = this.f293f;
                        paint4.setColor(1996488704);
                        Paint paint5 = this.f294g;
                        paint5.setColor(1996488704);
                        float[] fArr3 = this.f288a;
                        float f5 = 1.0f / ((float) (i12 - 1));
                        char c5 = 0;
                        HashMap hashMap2 = next.f668y;
                        float f6 = 1.0f;
                        if (hashMap2 == null) {
                            uVar = null;
                        } else {
                            uVar = (u) hashMap2.get("translationX");
                        }
                        it = it2;
                        HashMap hashMap3 = next.f668y;
                        ArrayList arrayList2 = arrayList;
                        if (hashMap3 == null) {
                            uVar2 = null;
                        } else {
                            uVar2 = (u) hashMap3.get("translationY");
                        }
                        float[] fArr4 = fArr3;
                        HashMap hashMap4 = next.f669z;
                        if (hashMap4 == null) {
                            fVar = null;
                        } else {
                            fVar = (C0036f) hashMap4.get("translationX");
                        }
                        HashMap hashMap5 = next.f669z;
                        if (hashMap5 == null) {
                            fVar2 = null;
                        } else {
                            fVar2 = (C0036f) hashMap5.get("translationY");
                        }
                        float f7 = f5;
                        int i14 = 0;
                        while (true) {
                            i5 = next.f650f;
                            if (i14 >= i12) {
                                break;
                            }
                            int i15 = i12;
                            float f8 = ((float) i14) * f7;
                            float f9 = next.f657n;
                            float f10 = 0.0f;
                            if (f9 != f6) {
                                float f11 = f9;
                                float f12 = next.f656m;
                                if (f8 < f12) {
                                    f3 = f12;
                                    f2 = 0.0f;
                                } else {
                                    f3 = f12;
                                    f2 = f8;
                                }
                                i7 = i13;
                                i6 = i14;
                                if (f2 > f3 && ((double) f2) < 1.0d) {
                                    f2 = Math.min((f2 - f3) * f11, 1.0f);
                                }
                            } else {
                                i7 = i13;
                                i6 = i14;
                                f2 = f8;
                            }
                            double d5 = (double) f2;
                            C0779f fVar3 = i5.f392a;
                            Iterator it5 = arrayList2.iterator();
                            float f13 = Float.NaN;
                            while (it5.hasNext()) {
                                double d6 = d5;
                                I i16 = (I) it5.next();
                                C0779f fVar4 = i16.f392a;
                                if (fVar4 != null) {
                                    C0779f fVar5 = fVar4;
                                    float f14 = i16.f394c;
                                    if (f14 < f2) {
                                        f10 = f14;
                                        fVar3 = fVar5;
                                    } else if (Float.isNaN(f13)) {
                                        f13 = i16.f394c;
                                    }
                                }
                                d5 = d6;
                            }
                            double d7 = d5;
                            if (fVar3 != null) {
                                if (Float.isNaN(f13)) {
                                    f13 = 1.0f;
                                }
                                float f15 = f13 - f10;
                                d3 = (double) ((((float) fVar3.a((double) ((f2 - f10) / f15))) * f15) + f10);
                            } else {
                                d3 = d7;
                            }
                            Paint paint6 = paint5;
                            next.f653j[0].getPos(d3, next.f659p);
                            C0775b bVar = next.f654k;
                            if (bVar != null) {
                                double[] dArr2 = next.f659p;
                                paint = paint3;
                                if (dArr2.length > 0) {
                                    bVar.getPos(d3, dArr2);
                                }
                            } else {
                                paint = paint3;
                            }
                            int i17 = i6 * 2;
                            next.f650f.b(d3, next.f658o, next.f659p, fArr4, i17);
                            if (fVar != null) {
                                fArr4[i17] = fVar.a(f2) + fArr4[i17];
                            } else if (uVar != null) {
                                fArr4[i17] = uVar.a(f2) + fArr4[i17];
                            }
                            if (fVar2 != null) {
                                int i18 = i17 + 1;
                                fArr4[i18] = fVar2.a(f2) + fArr4[i18];
                            } else if (uVar2 != null) {
                                int i19 = i17 + 1;
                                fArr4[i19] = uVar2.a(f2) + fArr4[i19];
                            }
                            i14 = i6 + 1;
                            i12 = i15;
                            i13 = i7;
                            paint5 = paint6;
                            paint3 = paint;
                            f6 = 1.0f;
                        }
                        drawAll(canvas2, max, this.f297k, next);
                        paint2.setColor(-21965);
                        paint4.setColor(-2067046);
                        paint3.setColor(-2067046);
                        paint5.setColor(-13391360);
                        float f16 = (float) (-i13);
                        canvas2.translate(f16, f16);
                        drawAll(canvas2, max, this.f297k, next);
                        if (max == 5) {
                            this.f291d.reset();
                            int i20 = 0;
                            while (i20 <= 50) {
                                next.f653j[c5].getPos((double) next.a(((float) i20) / ((float) 50), (float[]) null), next.f659p);
                                int[] iArr2 = next.f658o;
                                double[] dArr3 = next.f659p;
                                float[] fArr5 = this.f296j;
                                i5.c(iArr2, dArr3, fArr5, 0);
                                this.f291d.moveTo(fArr5[0], fArr5[1]);
                                this.f291d.lineTo(fArr5[c3], fArr5[3]);
                                this.f291d.lineTo(fArr5[4], fArr5[5]);
                                this.f291d.lineTo(fArr5[6], fArr5[7]);
                                this.f291d.close();
                                i20++;
                                c5 = 0;
                            }
                            paint2.setColor(1140850688);
                            canvas2.translate(2.0f, 2.0f);
                            canvas2.drawPath(this.f291d, paint2);
                            canvas2.translate(-2.0f, -2.0f);
                            paint2.setColor(-65536);
                            canvas2.drawPath(this.f291d, paint2);
                        }
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
            }
            canvas2.restore();
        }
    }

    public void drawAll(Canvas canvas, int i2, int i3, r rVar) {
        Canvas canvas2;
        int i4;
        int i5;
        float f2;
        int i6 = i2;
        r rVar2 = rVar;
        int[] iArr = this.f289b;
        int i7 = 4;
        if (i6 == 4) {
            boolean z2 = false;
            boolean z3 = false;
            for (int i8 = 0; i8 < this.f297k; i8++) {
                int i9 = iArr[i8];
                if (i9 == 1) {
                    z2 = true;
                }
                if (i9 == 0) {
                    z3 = true;
                }
            }
            if (z2) {
                float[] fArr = this.f288a;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f294g);
            }
            if (z3) {
                a(canvas);
            }
        }
        if (i6 == 2) {
            float[] fArr2 = this.f288a;
            canvas2 = canvas;
            canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.f294g);
        } else {
            canvas2 = canvas;
        }
        if (i6 == 3) {
            a(canvas);
        }
        canvas2.drawLines(this.f288a, this.f292e);
        View view = rVar2.f646b;
        if (view != null) {
            i5 = view.getWidth();
            i4 = rVar2.f646b.getHeight();
        } else {
            i5 = 0;
            i4 = 0;
        }
        int i10 = 1;
        while (i10 < i3 - 1) {
            if (i6 != i7 || iArr[i10 - 1] != 0) {
                int i11 = i10 * 2;
                float[] fArr3 = this.f290c;
                float f3 = fArr3[i11];
                float f4 = fArr3[i11 + 1];
                this.f291d.reset();
                this.f291d.moveTo(f3, f4 + 10.0f);
                this.f291d.lineTo(f3 + 10.0f, f4);
                this.f291d.lineTo(f3, f4 - 10.0f);
                this.f291d.lineTo(f3 - 10.0f, f4);
                this.f291d.close();
                int i12 = i10 - 1;
                I i13 = (I) rVar2.f664u.get(i12);
                Paint paint = this.f295i;
                if (i6 == i7) {
                    int i14 = iArr[i12];
                    if (i14 == 1) {
                        c(canvas2, f3 - 0.0f, f4 - 0.0f);
                    } else if (i14 == 0) {
                        b(canvas2, f3 - 0.0f, f4 - 0.0f);
                    } else if (i14 == 2) {
                        f2 = f4;
                        d(canvas2, f3 - 0.0f, f2 - 0.0f, i5, i4);
                        canvas2.drawPath(this.f291d, paint);
                    }
                    f2 = f4;
                    canvas2.drawPath(this.f291d, paint);
                } else {
                    f2 = f4;
                }
                if (i6 == 2) {
                    c(canvas2, f3 - 0.0f, f2 - 0.0f);
                }
                if (i6 == 3) {
                    b(canvas2, f3 - 0.0f, f2 - 0.0f);
                }
                if (i6 == 6) {
                    d(canvas2, f3 - 0.0f, f2 - 0.0f, i5, i4);
                }
                canvas2.drawPath(this.f291d, paint);
            }
            i10++;
            i7 = 4;
        }
        float[] fArr4 = this.f288a;
        if (fArr4.length > 1) {
            float f5 = fArr4[0];
            float f6 = fArr4[1];
            Paint paint2 = this.f293f;
            canvas2.drawCircle(f5, f6, 8.0f, paint2);
            float[] fArr5 = this.f288a;
            canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
        }
    }
}
