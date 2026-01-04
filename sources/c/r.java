package C;

import B.C0031a;
import B.C0036f;
import B.D;
import B.F;
import B.q;
import D.b;
import I.c;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import x.C0775b;
import x.C0777d;
import x.C0779f;
import x.C0781h;
import x.u;

public final class r {

    /* renamed from: A  reason: collision with root package name */
    public C0052o[] f637A;

    /* renamed from: B  reason: collision with root package name */
    public int f638B = -1;

    /* renamed from: C  reason: collision with root package name */
    public int f639C = -1;

    /* renamed from: D  reason: collision with root package name */
    public View f640D = null;

    /* renamed from: E  reason: collision with root package name */
    public int f641E = -1;

    /* renamed from: F  reason: collision with root package name */
    public float f642F = Float.NaN;

    /* renamed from: G  reason: collision with root package name */
    public Interpolator f643G = null;

    /* renamed from: H  reason: collision with root package name */
    public boolean f644H = false;

    /* renamed from: a  reason: collision with root package name */
    public final Rect f645a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public View f646b;

    /* renamed from: c  reason: collision with root package name */
    public int f647c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f648d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f649e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final I f650f = new I();

    /* renamed from: g  reason: collision with root package name */
    public final I f651g = new I();
    public final C0053p h = new C0053p();

    /* renamed from: i  reason: collision with root package name */
    public final C0053p f652i = new C0053p();

    /* renamed from: j  reason: collision with root package name */
    public C0777d[] f653j;

    /* renamed from: k  reason: collision with root package name */
    public C0775b f654k;

    /* renamed from: l  reason: collision with root package name */
    public float f655l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f656m = 0.0f;

    /* renamed from: n  reason: collision with root package name */
    public float f657n = 1.0f;

    /* renamed from: o  reason: collision with root package name */
    public int[] f658o;

    /* renamed from: p  reason: collision with root package name */
    public double[] f659p;

    /* renamed from: q  reason: collision with root package name */
    public double[] f660q;

    /* renamed from: r  reason: collision with root package name */
    public String[] f661r;

    /* renamed from: s  reason: collision with root package name */
    public int[] f662s;

    /* renamed from: t  reason: collision with root package name */
    public final float[] f663t = new float[4];

    /* renamed from: u  reason: collision with root package name */
    public final ArrayList f664u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    public final float[] f665v = new float[1];

    /* renamed from: w  reason: collision with root package name */
    public final ArrayList f666w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    public HashMap f667x;

    /* renamed from: y  reason: collision with root package name */
    public HashMap f668y;

    /* renamed from: z  reason: collision with root package name */
    public HashMap f669z;

    public r(View view) {
        setView(view);
    }

    public static void f(Rect rect, Rect rect2, int i2, int i3, int i4) {
        if (i2 == 1) {
            int i5 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i4 - ((rect.height() + i5) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
        } else if (i2 == 2) {
            int i6 = rect.left + rect.right;
            rect2.left = i3 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i6 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
        } else if (i2 == 3) {
            int i7 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i7 / 2);
            rect2.top = i4 - ((rect.height() + i7) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
        } else if (i2 == 4) {
            int i8 = rect.left + rect.right;
            rect2.left = i3 - ((rect.width() + (rect.bottom + rect.top)) / 2);
            rect2.top = (i8 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
        }
    }

    public final float a(float f2, float[] fArr) {
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f5 = this.f657n;
            if (((double) f5) != 1.0d) {
                float f6 = this.f656m;
                if (f2 < f6) {
                    f2 = 0.0f;
                }
                if (f2 > f6 && ((double) f2) < 1.0d) {
                    f2 = Math.min((f2 - f6) * f5, 1.0f);
                }
            }
        }
        C0779f fVar = this.f650f.f392a;
        Iterator it = this.f664u.iterator();
        float f7 = Float.NaN;
        while (it.hasNext()) {
            I i2 = (I) it.next();
            C0779f fVar2 = i2.f392a;
            if (fVar2 != null) {
                float f8 = i2.f394c;
                if (f8 < f2) {
                    fVar = fVar2;
                    f3 = f8;
                } else if (Float.isNaN(f7)) {
                    f7 = i2.f394c;
                }
            }
        }
        if (fVar != null) {
            if (!Float.isNaN(f7)) {
                f4 = f7;
            }
            float f9 = f4 - f3;
            double d3 = (double) ((f2 - f3) / f9);
            f2 = (((float) fVar.a(d3)) * f9) + f3;
            if (fArr != null) {
                fArr[0] = (float) fVar.b(d3);
            }
        }
        return f2;
    }

    public void addKey(C0041d dVar) {
        this.f666w.add(dVar);
    }

    public final void b(float f2, float f3, float f4, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f665v;
        float a3 = a(f2, fArr2);
        C0777d[] dVarArr = this.f653j;
        int i2 = 0;
        if (dVarArr != null) {
            double d3 = (double) a3;
            dVarArr[0].getSlope(d3, this.f660q);
            this.f653j[0].getPos(d3, this.f659p);
            float f5 = fArr2[0];
            while (true) {
                dArr = this.f660q;
                if (i2 >= dArr.length) {
                    break;
                }
                dArr[i2] = dArr[i2] * ((double) f5);
                i2++;
            }
            C0775b bVar = this.f654k;
            if (bVar != null) {
                double[] dArr2 = this.f659p;
                if (dArr2.length > 0) {
                    bVar.getPos(d3, dArr2);
                    this.f654k.getSlope(d3, this.f660q);
                    int[] iArr = this.f658o;
                    double[] dArr3 = this.f660q;
                    double[] dArr4 = this.f659p;
                    this.f650f.getClass();
                    I.e(f3, f4, fArr, iArr, dArr3, dArr4);
                    return;
                }
                return;
            }
            int[] iArr2 = this.f658o;
            double[] dArr5 = this.f659p;
            this.f650f.getClass();
            I.e(f3, f4, fArr, iArr2, dArr, dArr5);
            return;
        }
        float f6 = f3;
        float f7 = f4;
        float[] fArr3 = fArr;
        I i3 = this.f651g;
        float f8 = i3.f396e;
        I i4 = this.f650f;
        float f9 = f8 - i4.f396e;
        float f10 = i3.f397f - i4.f397f;
        fArr3[0] = (((i3.f398g - i4.f398g) + f9) * f6) + ((1.0f - f6) * f9);
        fArr3[1] = (((i3.h - i4.h) + f10) * f7) + ((1.0f - f7) * f10);
    }

    public final float c() {
        float[] fArr = new float[2];
        float f2 = 1.0f / ((float) 99);
        double d3 = 0.0d;
        double d4 = 0.0d;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < 100) {
            float f4 = ((float) i2) * f2;
            double d5 = (double) f4;
            C0779f fVar = this.f650f.f392a;
            Iterator it = this.f664u.iterator();
            float f5 = Float.NaN;
            float f6 = 0.0f;
            while (it.hasNext()) {
                I i3 = (I) it.next();
                C0779f fVar2 = i3.f392a;
                if (fVar2 != null) {
                    float f7 = i3.f394c;
                    if (f7 < f4) {
                        fVar = fVar2;
                        f6 = f7;
                    } else if (Float.isNaN(f5)) {
                        f5 = i3.f394c;
                    }
                }
            }
            if (fVar != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                float f8 = f5 - f6;
                d5 = (double) ((((float) fVar.a((double) ((f4 - f6) / f8))) * f8) + f6);
            }
            double d6 = d5;
            this.f653j[0].getPos(d6, this.f659p);
            int i4 = i2;
            this.f650f.b(d6, this.f658o, this.f659p, fArr, 0);
            if (i4 > 0) {
                f3 += (float) Math.hypot(d4 - ((double) fArr[1]), d3 - ((double) fArr[0]));
            }
            d3 = (double) fArr[0];
            d4 = (double) fArr[1];
            i2 = i4 + 1;
        }
        return f3;
    }

    public final boolean d(float f2, long j2, View view, C0781h hVar) {
        boolean z2;
        F.b bVar;
        float f3;
        View view2;
        boolean z3;
        float f4;
        double d3;
        boolean z4;
        F.b bVar2;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        View view3 = view;
        float a3 = a(f2, (float[]) null);
        int i2 = this.f641E;
        if (i2 != -1) {
            float f12 = 1.0f / ((float) i2);
            float floor = ((float) Math.floor((double) (a3 / f12))) * f12;
            float f13 = (a3 % f12) / f12;
            if (!Float.isNaN(this.f642F)) {
                f13 = (f13 + this.f642F) % 1.0f;
            }
            Interpolator interpolator = this.f643G;
            if (interpolator != null) {
                f11 = interpolator.getInterpolation(f13);
            } else if (((double) f13) > 0.5d) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            a3 = (f11 * f12) + floor;
        }
        HashMap hashMap = this.f668y;
        if (hashMap != null) {
            for (q property : hashMap.values()) {
                property.setProperty(view3, a3);
            }
        }
        HashMap hashMap2 = this.f667x;
        if (hashMap2 != null) {
            bVar = null;
            z2 = false;
            for (F f14 : hashMap2.values()) {
                if (f14 instanceof F.b) {
                    bVar = (F.b) f14;
                } else {
                    View view4 = view3;
                    float f15 = a3;
                    boolean c3 = f14.c(f15, j2, view4, hVar);
                    a3 = f15;
                    view3 = view4;
                    z2 |= c3;
                }
            }
        } else {
            bVar = null;
            z2 = false;
        }
        C0777d[] dVarArr = this.f653j;
        I i3 = this.f650f;
        if (dVarArr != null) {
            double d4 = (double) f3;
            dVarArr[0].getPos(d4, this.f659p);
            this.f653j[0].getSlope(d4, this.f660q);
            C0775b bVar3 = this.f654k;
            if (bVar3 != null) {
                double[] dArr = this.f659p;
                f4 = 0.5f;
                if (dArr.length > 0) {
                    bVar3.getPos(d4, dArr);
                    this.f654k.getSlope(d4, this.f660q);
                }
            } else {
                f4 = 0.5f;
            }
            if (!this.f644H) {
                int[] iArr = this.f658o;
                double[] dArr2 = this.f659p;
                f7 = 2.0f;
                double[] dArr3 = this.f660q;
                f6 = 1.0f;
                boolean z5 = this.f648d;
                float f16 = i3.f396e;
                float f17 = i3.f397f;
                float f18 = i3.f398g;
                float f19 = i3.h;
                f5 = f3;
                if (iArr.length != 0) {
                    f9 = f18;
                    if (i3.f407q.length <= iArr[iArr.length - 1]) {
                        int i4 = iArr[iArr.length - 1] + 1;
                        i3.f407q = new double[i4];
                        i3.f408r = new double[i4];
                    }
                } else {
                    f9 = f18;
                }
                double[] dArr4 = dArr2;
                float f20 = f16;
                Arrays.fill(i3.f407q, Double.NaN);
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    double[] dArr5 = i3.f407q;
                    int i6 = iArr[i5];
                    dArr5[i6] = dArr4[i5];
                    i3.f408r[i6] = dArr3[i5];
                }
                float f21 = Float.NaN;
                bVar2 = bVar;
                float f22 = f20;
                int i7 = 0;
                float f23 = 0.0f;
                float f24 = 0.0f;
                float f25 = 0.0f;
                float f26 = 0.0f;
                while (true) {
                    double[] dArr6 = i3.f407q;
                    z4 = z2;
                    double[] dArr7 = dArr6;
                    if (i7 >= dArr6.length) {
                        break;
                    }
                    if (!Double.isNaN(dArr7[i7])) {
                        double d5 = 0.0d;
                        if (!Double.isNaN(i3.f407q[i7])) {
                            d5 = i3.f407q[i7] + 0.0d;
                        }
                        float f27 = (float) d5;
                        float f28 = (float) i3.f408r[i7];
                        if (i7 == 1) {
                            f24 = f28;
                            f22 = f27;
                        } else if (i7 == 2) {
                            f23 = f28;
                            f17 = f27;
                        } else if (i7 == 3) {
                            f25 = f28;
                            f9 = f27;
                        } else if (i7 == 4) {
                            f26 = f28;
                            f19 = f27;
                        } else if (i7 == 5) {
                            f21 = f27;
                        }
                    }
                    i7++;
                    z2 = z4;
                }
                r rVar = i3.f404n;
                if (rVar != null) {
                    float[] fArr = new float[2];
                    f10 = f19;
                    float[] fArr2 = new float[2];
                    rVar.getCenter(d4, fArr, fArr2);
                    float f29 = fArr[0];
                    float f30 = fArr[1];
                    float f31 = fArr2[0];
                    float f32 = fArr2[1];
                    d3 = d4;
                    double d6 = (double) f22;
                    double d7 = (double) f17;
                    double d8 = d6;
                    float sin = (float) (((Math.sin(d7) * d6) + ((double) f29)) - ((double) (f9 / 2.0f)));
                    float cos = (float) ((((double) f30) - (Math.cos(d7) * d8)) - ((double) (f10 / 2.0f)));
                    double d9 = (double) f24;
                    float f33 = sin;
                    double d10 = (double) f23;
                    float cos2 = (float) ((Math.cos(d7) * d8 * d10) + (Math.sin(d7) * d9) + ((double) f31));
                    float sin2 = (float) ((Math.sin(d7) * d8 * d10) + (((double) f32) - (Math.cos(d7) * d9)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = (double) cos2;
                        dArr3[1] = (double) sin2;
                    }
                    if (!Float.isNaN(f21)) {
                        view2.setRotation((float) (Math.toDegrees(Math.atan2((double) sin2, (double) cos2)) + ((double) f21)));
                    }
                    f17 = cos;
                    f22 = f33;
                } else {
                    d3 = d4;
                    f10 = f19;
                    if (!Float.isNaN(f21)) {
                        view2.setRotation(f21 + ((float) Math.toDegrees(Math.atan2((double) ((f26 / 2.0f) + f23), (double) ((f25 / 2.0f) + f24)))) + 0.0f);
                    }
                }
                float f34 = f22 + f4;
                int i8 = (int) f34;
                float f35 = f17 + f4;
                int i9 = (int) f35;
                int i10 = (int) (f34 + f9);
                int i11 = (int) (f35 + f10);
                int i12 = i10 - i8;
                int i13 = i11 - i9;
                if (!(i12 == view2.getMeasuredWidth() && i13 == view2.getMeasuredHeight() && !z5)) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
                }
                view2.layout(i8, i9, i10, i11);
                this.f648d = false;
            } else {
                f5 = f3;
                d3 = d4;
                bVar2 = bVar;
                z4 = z2;
                f7 = 2.0f;
                f6 = 1.0f;
            }
            if (this.f639C != -1) {
                if (this.f640D == null) {
                    this.f640D = ((View) view2.getParent()).findViewById(this.f639C);
                }
                View view5 = this.f640D;
                if (view5 != null) {
                    float bottom = ((float) (this.f640D.getBottom() + view5.getTop())) / f7;
                    float right = ((float) (this.f640D.getRight() + this.f640D.getLeft())) / f7;
                    if (view2.getRight() - view2.getLeft() > 0 && view2.getBottom() - view2.getTop() > 0) {
                        view2.setPivotX(right - ((float) view2.getLeft()));
                        view2.setPivotY(bottom - ((float) view2.getTop()));
                    }
                }
            }
            HashMap hashMap3 = this.f668y;
            if (hashMap3 != null) {
                for (u uVar : hashMap3.values()) {
                    if (uVar instanceof q.b) {
                        double[] dArr8 = this.f660q;
                        if (dArr8.length > 1) {
                            double d11 = dArr8[0];
                            double d12 = dArr8[1];
                            f8 = f5;
                            ((q.b) uVar).setPathRotate(view2, f8, d11, d12);
                            view2 = view;
                            f5 = f8;
                        } else {
                            f8 = f5;
                        }
                    } else {
                        f8 = f5;
                    }
                    view2 = view;
                    f5 = f8;
                }
            }
            f3 = f5;
            if (bVar2 != null) {
                double[] dArr9 = this.f660q;
                double d13 = dArr9[0];
                double d14 = dArr9[1];
                View view6 = view;
                float f36 = f3;
                F.b bVar4 = bVar2;
                float b3 = bVar4.b(f36, j2, view6, hVar);
                f3 = f36;
                view2 = view6;
                view2.setRotation(b3 + ((float) Math.toDegrees(Math.atan2(d14, d13))));
                z3 = z4 | bVar4.h;
            } else {
                view2 = view;
                z3 = z4;
            }
            int i14 = 1;
            while (true) {
                C0777d[] dVarArr2 = this.f653j;
                if (i14 >= dVarArr2.length) {
                    break;
                }
                C0777d dVar = dVarArr2[i14];
                float[] fArr3 = this.f663t;
                dVar.getPos(d3, fArr3);
                C0031a.setInterpolatedValue((b) i3.f405o.get(this.f661r[i14 - 1]), view2, fArr3);
                i14++;
            }
            C0053p pVar = this.h;
            if (pVar.f620b == 0) {
                if (f3 <= 0.0f) {
                    view2.setVisibility(pVar.f621c);
                } else {
                    C0053p pVar2 = this.f652i;
                    if (f3 >= f6) {
                        view2.setVisibility(pVar2.f621c);
                    } else if (pVar2.f621c != pVar.f621c) {
                        view2.setVisibility(0);
                    }
                }
            }
            if (this.f637A != null) {
                int i15 = 0;
                while (true) {
                    C0052o[] oVarArr = this.f637A;
                    if (i15 >= oVarArr.length) {
                        break;
                    }
                    oVarArr[i15].conditionallyFire(f3, view2);
                    i15++;
                }
            }
        } else {
            boolean z6 = z2;
            float f37 = i3.f396e;
            I i16 = this.f651g;
            float g2 = c.g(i16.f396e, f37, f3, f37);
            float f38 = i3.f397f;
            float g3 = c.g(i16.f397f, f38, f3, f38);
            float f39 = i3.f398g;
            float f40 = i16.f398g;
            float g4 = c.g(f40, f39, f3, f39);
            float f41 = i3.h;
            float f42 = i16.h;
            float f43 = g2 + 0.5f;
            int i17 = (int) f43;
            float f44 = g3 + 0.5f;
            int i18 = (int) f44;
            int i19 = (int) (f43 + g4);
            int g5 = (int) (f44 + c.g(f42, f41, f3, f41));
            int i20 = i19 - i17;
            int i21 = g5 - i18;
            if (!(f40 == f39 && f42 == f41 && !this.f648d)) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i20, 1073741824), View.MeasureSpec.makeMeasureSpec(i21, 1073741824));
                this.f648d = false;
            }
            view2.layout(i17, i18, i19, g5);
            z3 = z6;
        }
        HashMap hashMap4 = this.f669z;
        if (hashMap4 != null) {
            for (C0036f fVar : hashMap4.values()) {
                if (fVar instanceof C0036f.a) {
                    double[] dArr10 = this.f660q;
                    ((C0036f.a) fVar).setPathRotate(view2, f3, dArr10[0], dArr10[1]);
                } else {
                    fVar.setProperty(view2, f3);
                }
            }
        }
        return z3;
    }

    public final void e(I i2) {
        i2.d((float) ((int) this.f646b.getX()), (float) ((int) this.f646b.getY()), (float) this.f646b.getWidth(), (float) this.f646b.getHeight());
    }

    public void getCenter(double d3, float[] fArr, float[] fArr2) {
        float f2;
        double d4 = d3;
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f653j[0].getPos(d4, dArr);
        this.f653j[0].getSlope(d4, dArr2);
        float f3 = 0.0f;
        Arrays.fill(fArr2, 0.0f);
        int[] iArr = this.f658o;
        I i2 = this.f650f;
        float f4 = i2.f396e;
        float f5 = i2.f397f;
        float f6 = i2.f398g;
        float f7 = i2.h;
        float f8 = 0.0f;
        int i3 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        while (i3 < iArr.length) {
            float f11 = (float) dArr[i3];
            float f12 = (float) dArr2[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f4 = f11;
                f3 = f12;
            } else if (i4 == 2) {
                f5 = f11;
                f8 = f12;
            } else if (i4 == 3) {
                f6 = f11;
                f9 = f12;
            } else if (i4 == 4) {
                f7 = f11;
                f10 = f12;
            }
            i3++;
            double d5 = d3;
            float[] fArr3 = fArr2;
        }
        float f13 = (f9 / 2.0f) + f3;
        float f14 = (f10 / 2.0f) + f8;
        r rVar = i2.f404n;
        if (rVar != null) {
            float[] fArr4 = new float[2];
            float[] fArr5 = new float[2];
            rVar.getCenter(d3, fArr4, fArr5);
            float f15 = fArr4[0];
            float f16 = fArr4[1];
            float f17 = fArr5[0];
            float f18 = fArr5[1];
            double d6 = (double) f4;
            double d7 = (double) f5;
            float sin = (float) (((Math.sin(d7) * d6) + ((double) f15)) - ((double) (f6 / 2.0f)));
            float cos = (float) ((((double) f16) - (Math.cos(d7) * d6)) - ((double) (f7 / 2.0f)));
            double d8 = (double) f3;
            f2 = 2.0f;
            double d9 = (double) f8;
            f14 = (float) ((Math.sin(d7) * d9) + (((double) f18) - (Math.cos(d7) * d8)));
            f5 = cos;
            f4 = sin;
            f13 = (float) ((Math.cos(d7) * d9) + (Math.sin(d7) * d8) + ((double) f17));
        } else {
            f2 = 2.0f;
        }
        fArr[0] = (f6 / f2) + f4 + 0.0f;
        fArr[1] = (f7 / f2) + f5 + 0.0f;
        fArr2[0] = f13;
        fArr2[1] = f14;
    }

    public void remeasure() {
        this.f648d = true;
    }

    public void setDrawPath(int i2) {
        this.f650f.f393b = i2;
    }

    public void setPathMotionArc(int i2) {
        this.f638B = i2;
    }

    public void setStartState(D d3, View view, int i2, int i3, int i4) {
        I i5 = this.f650f;
        i5.f394c = 0.0f;
        i5.f395d = 0.0f;
        Rect rect = new Rect();
        if (i2 == 1) {
            int i6 = d3.f240b;
            int i7 = d3.f242d;
            int i8 = d3.f241c;
            int i9 = d3.f243e;
            int i10 = ((i8 + i9) - (i7 - i6)) / 2;
            rect.left = i10;
            int i11 = i3 - (((i9 - i8) + (i6 + i7)) / 2);
            rect.top = i11;
            rect.right = (i7 - i6) + i10;
            rect.bottom = (i9 - i8) + i11;
        } else if (i2 == 2) {
            int i12 = d3.f240b;
            int i13 = d3.f242d;
            int i14 = d3.f241c;
            int i15 = d3.f243e;
            int i16 = i4 - (((i13 - i12) + (i14 + i15)) / 2);
            rect.left = i16;
            int i17 = ((i12 + i13) - (i15 - i14)) / 2;
            rect.top = i17;
            rect.right = (i13 - i12) + i16;
            rect.bottom = (i15 - i14) + i17;
        }
        i5.d((float) rect.left, (float) rect.top, (float) rect.width(), (float) rect.height());
        this.h.setState(rect, view, i2, d3.f239a);
    }

    public void setTransformPivotTarget(int i2) {
        this.f639C = i2;
        this.f640D = null;
    }

    public void setView(View view) {
        this.f646b = view;
        this.f647c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.a) {
            ((ConstraintLayout.a) layoutParams).getClass();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v40, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v42, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v57, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v120, resolved type: B.q$a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v99, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v100, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v101, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v102, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v103, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v104, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v105, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v106, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v107, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v108, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v109, resolved type: B.F$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v110, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v111, resolved type: B.E} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v112, resolved type: B.F$a} */
    /* JADX WARNING: type inference failed for: r10v34, types: [B.F, B.G] */
    /* JADX WARNING: type inference failed for: r2v95, types: [B.q, B.u] */
    /* JADX WARNING: type inference failed for: r8v53, types: [java.lang.Object, C.I] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0742, code lost:
        r34 = r2;
        r28 = r4;
        r24 = r15;
        r2 = r31;
        r4 = r36;
        r15 = r37;
        r7 = r38;
        r5 = r39;
        r1 = r40;
        r0 = r41;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0756, code lost:
        r31 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x095d, code lost:
        r2 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0986, code lost:
        switch(r31) {
            case 0: goto L_0x0a0a;
            case 1: goto L_0x0a00;
            case 2: goto L_0x09f6;
            case 3: goto L_0x09ec;
            case 4: goto L_0x09e2;
            case 5: goto L_0x09d5;
            case 6: goto L_0x09cf;
            case 7: goto L_0x09c9;
            case 8: goto L_0x09c3;
            case 9: goto L_0x09bd;
            case 10: goto L_0x09b7;
            case 11: goto L_0x09b1;
            case 12: goto L_0x09ab;
            case 13: goto L_0x09a5;
            case 14: goto L_0x099f;
            case 15: goto L_0x0990;
            default: goto L_0x0989;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x0989, code lost:
        r31 = r2;
        r36 = r4;
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0990, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x0995, code lost:
        r36 = r31;
        r31 = r2;
        r2 = r36;
        r36 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x099f, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x09a5, code lost:
        r31 = new B.q.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x09ab, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x09b1, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x09b7, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x09bd, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x09c3, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x09c9, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x09cf, code lost:
        r31 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x09d5, code lost:
        r31 = r2;
        r2 = new B.q();
        r36 = r4;
        r2.f257f = false;
        r2 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x09e2, code lost:
        r31 = r2;
        r36 = r4;
        r2 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x09ec, code lost:
        r31 = r2;
        r36 = r4;
        r2 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x09f6, code lost:
        r31 = r2;
        r36 = r4;
        r2 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:0x0a00, code lost:
        r31 = r2;
        r36 = r4;
        r2 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x0a0a, code lost:
        r31 = r2;
        r36 = r4;
        r2 = new B.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:367:0x0b5f, code lost:
        r9 = r31;
        r8 = r35;
        r2 = r36;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:368:0x0b65, code lost:
        r10 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:407:0x0c34, code lost:
        switch(r10) {
            case 0: goto L_0x0cac;
            case 1: goto L_0x0ca2;
            case 2: goto L_0x0c97;
            case 3: goto L_0x0c8d;
            case 4: goto L_0x0c83;
            case 5: goto L_0x0c78;
            case 6: goto L_0x0c6f;
            case 7: goto L_0x0c66;
            case 8: goto L_0x0c5d;
            case 9: goto L_0x0c54;
            case 10: goto L_0x0c4c;
            case 11: goto L_0x0c3e;
            default: goto L_0x0c37;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:408:0x0c37, code lost:
        r41 = r0;
        r40 = r1;
        r10 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:409:0x0c3e, code lost:
        r41 = r0;
        r10 = new B.E(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:410:0x0c46, code lost:
        r40 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:411:0x0c4c, code lost:
        r41 = r0;
        r10 = new B.F.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:412:0x0c54, code lost:
        r41 = r0;
        r10 = new B.E(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:413:0x0c5d, code lost:
        r41 = r0;
        r10 = new B.E(2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:414:0x0c66, code lost:
        r41 = r0;
        r10 = new B.E(6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:415:0x0c6f, code lost:
        r41 = r0;
        r10 = new B.E(5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:416:0x0c78, code lost:
        r41 = r0;
        r10 = new B.F();
        r10.f249k = false;
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:417:0x0c83, code lost:
        r41 = r0;
        r10 = new B.E(9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:418:0x0c8d, code lost:
        r41 = r0;
        r10 = new B.E(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:419:0x0c97, code lost:
        r41 = r0;
        r10 = new B.E(7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:420:0x0ca2, code lost:
        r41 = r0;
        r10 = new B.E(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:421:0x0cac, code lost:
        r41 = r0;
        r10 = new B.E(3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:422:0x0cb5, code lost:
        r10.f7574i = r57;
        r10 = r10;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setup(int r54, int r55, float r56, long r57) {
        /*
            r53 = this;
            r0 = r53
            java.lang.String r3 = "translationZ"
            java.lang.String r4 = "translationY"
            java.lang.String r5 = "translationX"
            java.lang.String r6 = "scaleY"
            java.lang.String r7 = "scaleX"
            java.lang.String r8 = "rotationY"
            java.lang.String r9 = "rotationX"
            java.lang.String r10 = "progress"
            java.lang.String r11 = "transitionPathRotate"
            java.lang.String r12 = "rotation"
            java.lang.String r13 = "elevation"
            java.lang.String r14 = "alpha"
            java.util.HashSet r21 = new java.util.HashSet
            r21.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashSet r15 = new java.util.HashSet
            r15.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r24 = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r25 = r1
            int r1 = r0.f638B
            r26 = r2
            C.I r2 = r0.f650f
            r27 = r3
            r3 = -1
            if (r1 == r3) goto L_0x0044
            r2.f401k = r1
        L_0x0044:
            C.p r1 = r0.h
            float r3 = r1.f623e
            r28 = r2
            C.p r2 = r0.f652i
            float r0 = r2.f623e
            boolean r0 = C.C0053p.a(r3, r0)
            if (r0 == 0) goto L_0x0057
            r15.add(r14)
        L_0x0057:
            float r0 = r1.f624f
            float r3 = r2.f624f
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x0064
            r15.add(r13)
        L_0x0064:
            int r0 = r1.f621c
            int r3 = r2.f621c
            if (r0 == r3) goto L_0x0077
            r29 = r0
            int r0 = r1.f620b
            if (r0 != 0) goto L_0x0077
            if (r29 == 0) goto L_0x0074
            if (r3 != 0) goto L_0x0077
        L_0x0074:
            r15.add(r14)
        L_0x0077:
            float r0 = r1.f625g
            float r3 = r2.f625g
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x0084
            r15.add(r12)
        L_0x0084:
            float r0 = r1.f633p
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0094
            float r0 = r2.f633p
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L_0x0097
        L_0x0094:
            r15.add(r11)
        L_0x0097:
            float r0 = r1.f634q
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x00a7
            float r0 = r2.f634q
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L_0x00aa
        L_0x00a7:
            r15.add(r10)
        L_0x00aa:
            float r0 = r1.h
            float r3 = r2.h
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x00b7
            r15.add(r9)
        L_0x00b7:
            float r0 = r1.f619a
            float r3 = r2.f619a
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x00c4
            r15.add(r8)
        L_0x00c4:
            float r0 = r1.f628k
            float r3 = r2.f628k
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x00d3
            java.lang.String r0 = "transformPivotX"
            r15.add(r0)
        L_0x00d3:
            float r0 = r1.f629l
            float r3 = r2.f629l
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x00e2
            java.lang.String r0 = "transformPivotY"
            r15.add(r0)
        L_0x00e2:
            float r0 = r1.f626i
            float r3 = r2.f626i
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x00ef
            r15.add(r7)
        L_0x00ef:
            float r0 = r1.f627j
            float r3 = r2.f627j
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x00fc
            r15.add(r6)
        L_0x00fc:
            float r0 = r1.f630m
            float r3 = r2.f630m
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x0109
            r15.add(r5)
        L_0x0109:
            float r0 = r1.f631n
            float r3 = r2.f631n
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x0116
            r15.add(r4)
        L_0x0116:
            float r0 = r1.f632o
            float r3 = r2.f632o
            boolean r0 = C.C0053p.a(r0, r3)
            if (r0 == 0) goto L_0x012a
            r0 = r27
            r15.add(r0)
        L_0x0125:
            r3 = r53
            r27 = r2
            goto L_0x012d
        L_0x012a:
            r0 = r27
            goto L_0x0125
        L_0x012d:
            java.util.ArrayList r2 = r3.f666w
            r29 = r2
            C.I r2 = r3.f651g
            r30 = r1
            java.util.ArrayList r1 = r3.f664u
            r31 = r9
            if (r29 == 0) goto L_0x06a1
            java.util.Iterator r33 = r29.iterator()
            r34 = 0
        L_0x0141:
            boolean r35 = r33.hasNext()
            if (r35 == 0) goto L_0x0688
            java.lang.Object r35 = r33.next()
            r9 = r35
            C.d r9 = (C.C0041d) r9
            r35 = r8
            boolean r8 = r9 instanceof C.C0048k
            if (r8 == 0) goto L_0x0629
            C.k r9 = (C.C0048k) r9
            C.I r8 = new C.I
            r8.<init>()
            r36 = r5
            r5 = 0
            r8.f393b = r5
            r5 = 2143289344(0x7fc00000, float:NaN)
            r8.f399i = r5
            r8.f400j = r5
            r5 = -1
            r8.f401k = r5
            r8.f402l = r5
            r5 = 2143289344(0x7fc00000, float:NaN)
            r8.f403m = r5
            r5 = 0
            r8.f404n = r5
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            r8.f405o = r5
            r5 = 0
            r8.f406p = r5
            r37 = r4
            r5 = 18
            double[] r4 = new double[r5]
            r8.f407q = r4
            double[] r4 = new double[r5]
            r8.f408r = r4
            r4 = r28
            int r5 = r4.f402l
            r28 = 1120403456(0x42c80000, float:100.0)
            r38 = r0
            r0 = -1
            if (r5 == r0) goto L_0x025e
            int r0 = r9.f532a
            float r0 = (float) r0
            float r0 = r0 / r28
            r8.f394c = r0
            int r5 = r9.h
            r8.f393b = r5
            int r5 = r9.f582o
            r8.f406p = r5
            float r5 = r9.f576i
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x01af
            r5 = r0
        L_0x01ac:
            r39 = r10
            goto L_0x01b2
        L_0x01af:
            float r5 = r9.f576i
            goto L_0x01ac
        L_0x01b2:
            float r10 = r9.f577j
            boolean r10 = java.lang.Float.isNaN(r10)
            if (r10 == 0) goto L_0x01be
            r10 = r0
        L_0x01bb:
            r40 = r7
            goto L_0x01c1
        L_0x01be:
            float r10 = r9.f577j
            goto L_0x01bb
        L_0x01c1:
            float r7 = r2.f398g
            r28 = r7
            float r7 = r4.f398g
            float r28 = r28 - r7
            r41 = r7
            float r7 = r2.h
            r42 = r7
            float r7 = r4.h
            float r42 = r42 - r7
            r43 = r7
            float r7 = r8.f394c
            r8.f395d = r7
            float r28 = r28 * r5
            float r7 = r28 + r41
            int r7 = (int) r7
            float r7 = (float) r7
            r8.f398g = r7
            float r42 = r42 * r10
            float r7 = r42 + r43
            int r7 = (int) r7
            float r7 = (float) r7
            r8.h = r7
            int r7 = r9.f582o
            r41 = r6
            r6 = 2
            if (r7 == r6) goto L_0x021c
            float r5 = r9.f578k
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x01fa
            r5 = r0
            goto L_0x01fc
        L_0x01fa:
            float r5 = r9.f578k
        L_0x01fc:
            float r6 = r2.f396e
            float r7 = r4.f396e
            float r5 = I.c.g(r6, r7, r5, r7)
            r8.f396e = r5
            float r5 = r9.f579l
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x020f
            goto L_0x0211
        L_0x020f:
            float r0 = r9.f579l
        L_0x0211:
            float r5 = r2.f397f
            float r6 = r4.f397f
            float r0 = I.c.g(r5, r6, r0, r6)
            r8.f397f = r0
            goto L_0x024c
        L_0x021c:
            float r6 = r9.f578k
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L_0x022d
            float r5 = r2.f396e
            float r6 = r4.f396e
            float r5 = I.c.g(r5, r6, r0, r6)
            goto L_0x0235
        L_0x022d:
            float r6 = r9.f578k
            float r5 = java.lang.Math.min(r10, r5)
            float r5 = r5 * r6
        L_0x0235:
            r8.f396e = r5
            float r5 = r9.f579l
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x0248
            float r5 = r2.f397f
            float r6 = r4.f397f
            float r0 = I.c.g(r5, r6, r0, r6)
            goto L_0x024a
        L_0x0248:
            float r0 = r9.f579l
        L_0x024a:
            r8.f397f = r0
        L_0x024c:
            int r0 = r4.f402l
            r8.f402l = r0
            java.lang.String r0 = r9.f574f
            x.f r0 = x.C0779f.c(r0)
            r8.f392a = r0
            int r0 = r9.f575g
            r8.f401k = r0
            goto L_0x05f3
        L_0x025e:
            r41 = r6
            r40 = r7
            r39 = r10
            int r0 = r9.f582o
            r7 = 1
            if (r0 == r7) goto L_0x051c
            r7 = 2
            if (r0 == r7) goto L_0x045a
            r7 = 3
            if (r0 == r7) goto L_0x035a
            int r0 = r9.f532a
            float r0 = (float) r0
            float r0 = r0 / r28
            r8.f394c = r0
            int r7 = r9.h
            r8.f393b = r7
            float r7 = r9.f576i
            boolean r7 = java.lang.Float.isNaN(r7)
            if (r7 == 0) goto L_0x0284
            r7 = r0
            goto L_0x0286
        L_0x0284:
            float r7 = r9.f576i
        L_0x0286:
            float r10 = r9.f577j
            boolean r10 = java.lang.Float.isNaN(r10)
            if (r10 == 0) goto L_0x0290
            r10 = r0
            goto L_0x0292
        L_0x0290:
            float r10 = r9.f577j
        L_0x0292:
            float r5 = r2.f398g
            r43 = 1073741824(0x40000000, float:2.0)
            float r6 = r4.f398g
            float r28 = r5 - r6
            r44 = r0
            float r0 = r2.h
            r45 = r0
            float r0 = r4.h
            float r46 = r45 - r0
            r47 = r0
            float r0 = r8.f394c
            r8.f395d = r0
            float r0 = r4.f396e
            float r48 = r6 / r43
            float r48 = r48 + r0
            r49 = r0
            float r0 = r4.f397f
            float r50 = r47 / r43
            float r50 = r50 + r0
            r51 = r0
            float r0 = r2.f396e
            float r5 = r5 / r43
            float r5 = r5 + r0
            float r0 = r2.f397f
            float r45 = r45 / r43
            float r45 = r45 + r0
            float r5 = r5 - r48
            float r45 = r45 - r50
            float r0 = r5 * r44
            float r0 = r0 + r49
            float r28 = r28 * r7
            float r7 = r28 / r43
            float r0 = r0 - r7
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f396e = r0
            float r0 = r45 * r44
            float r0 = r0 + r51
            float r46 = r46 * r10
            float r10 = r46 / r43
            float r0 = r0 - r10
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f397f = r0
            float r6 = r6 + r28
            int r0 = (int) r6
            float r0 = (float) r0
            r8.f398g = r0
            float r0 = r47 + r46
            int r0 = (int) r0
            float r0 = (float) r0
            r8.h = r0
            float r0 = r9.f578k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x02fa
            r0 = r44
            goto L_0x02fc
        L_0x02fa:
            float r0 = r9.f578k
        L_0x02fc:
            float r6 = r9.f581n
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L_0x0308
            r6 = 0
        L_0x0305:
            r28 = r0
            goto L_0x030b
        L_0x0308:
            float r6 = r9.f581n
            goto L_0x0305
        L_0x030b:
            float r0 = r9.f579l
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0316
            r43 = r44
            goto L_0x031a
        L_0x0316:
            float r0 = r9.f579l
            r43 = r0
        L_0x031a:
            float r0 = r9.f580m
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0326
            r42 = 0
        L_0x0324:
            r0 = 0
            goto L_0x032b
        L_0x0326:
            float r0 = r9.f580m
            r42 = r0
            goto L_0x0324
        L_0x032b:
            r8.f406p = r0
            float r0 = r4.f396e
            float r28 = r28 * r5
            float r28 = r28 + r0
            float r42 = r42 * r45
            float r42 = r42 + r28
            float r0 = r42 - r7
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f396e = r0
            float r0 = r4.f397f
            float r5 = r5 * r6
            float r5 = r5 + r0
            float r45 = r45 * r43
            float r45 = r45 + r5
            float r0 = r45 - r10
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f397f = r0
            java.lang.String r0 = r9.f574f
            x.f r0 = x.C0779f.c(r0)
            r8.f392a = r0
            int r0 = r9.f575g
            r8.f401k = r0
            goto L_0x05f3
        L_0x035a:
            r43 = 1073741824(0x40000000, float:2.0)
            int r0 = r9.f532a
            float r0 = (float) r0
            float r0 = r0 / r28
            r8.f394c = r0
            int r5 = r9.h
            r8.f393b = r5
            float r5 = r9.f576i
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x0371
            r5 = r0
            goto L_0x0373
        L_0x0371:
            float r5 = r9.f576i
        L_0x0373:
            float r6 = r9.f577j
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L_0x037d
            r6 = r0
            goto L_0x037f
        L_0x037d:
            float r6 = r9.f577j
        L_0x037f:
            float r7 = r2.f398g
            float r10 = r4.f398g
            float r28 = r7 - r10
            r44 = r0
            float r0 = r2.h
            r45 = r0
            float r0 = r4.h
            float r46 = r45 - r0
            r47 = r0
            float r0 = r8.f394c
            r8.f395d = r0
            float r0 = r4.f396e
            float r48 = r10 / r43
            float r48 = r48 + r0
            r49 = r0
            float r0 = r4.f397f
            float r50 = r47 / r43
            float r50 = r50 + r0
            r51 = r0
            float r0 = r2.f396e
            float r7 = r7 / r43
            float r7 = r7 + r0
            float r0 = r2.f397f
            float r45 = r45 / r43
            float r45 = r45 + r0
            int r0 = (r48 > r7 ? 1 : (r48 == r7 ? 0 : -1))
            if (r0 <= 0) goto L_0x03ba
            r52 = r48
            r48 = r7
            r7 = r52
        L_0x03ba:
            int r0 = (r50 > r45 ? 1 : (r50 == r45 ? 0 : -1))
            if (r0 <= 0) goto L_0x03bf
            goto L_0x03c5
        L_0x03bf:
            r52 = r50
            r50 = r45
            r45 = r52
        L_0x03c5:
            float r7 = r7 - r48
            float r50 = r50 - r45
            float r0 = r7 * r44
            float r0 = r0 + r49
            float r28 = r28 * r5
            float r5 = r28 / r43
            float r0 = r0 - r5
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f396e = r0
            float r0 = r50 * r44
            float r0 = r0 + r51
            float r46 = r46 * r6
            float r6 = r46 / r43
            float r0 = r0 - r6
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f397f = r0
            float r10 = r10 + r28
            int r0 = (int) r10
            float r0 = (float) r0
            r8.f398g = r0
            float r0 = r47 + r46
            int r0 = (int) r0
            float r0 = (float) r0
            r8.h = r0
            float r0 = r9.f578k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x03fa
            r0 = r44
            goto L_0x03fc
        L_0x03fa:
            float r0 = r9.f578k
        L_0x03fc:
            float r10 = r9.f581n
            boolean r10 = java.lang.Float.isNaN(r10)
            if (r10 == 0) goto L_0x0408
            r10 = 0
        L_0x0405:
            r28 = r0
            goto L_0x040b
        L_0x0408:
            float r10 = r9.f581n
            goto L_0x0405
        L_0x040b:
            float r0 = r9.f579l
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0416
            r43 = r44
            goto L_0x041a
        L_0x0416:
            float r0 = r9.f579l
            r43 = r0
        L_0x041a:
            float r0 = r9.f580m
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x0426
            r42 = 0
        L_0x0424:
            r0 = 0
            goto L_0x042b
        L_0x0426:
            float r0 = r9.f580m
            r42 = r0
            goto L_0x0424
        L_0x042b:
            r8.f406p = r0
            float r0 = r4.f396e
            float r28 = r28 * r7
            float r28 = r28 + r0
            float r42 = r42 * r50
            float r42 = r42 + r28
            float r0 = r42 - r5
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f396e = r0
            float r0 = r4.f397f
            float r7 = r7 * r10
            float r7 = r7 + r0
            float r50 = r50 * r43
            float r50 = r50 + r7
            float r0 = r50 - r6
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f397f = r0
            java.lang.String r0 = r9.f574f
            x.f r0 = x.C0779f.c(r0)
            r8.f392a = r0
            int r0 = r9.f575g
            r8.f401k = r0
            goto L_0x05f3
        L_0x045a:
            r43 = 1073741824(0x40000000, float:2.0)
            int r0 = r9.f532a
            float r0 = (float) r0
            float r0 = r0 / r28
            r8.f394c = r0
            int r5 = r9.h
            r8.f393b = r5
            float r5 = r9.f576i
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x0471
            r5 = r0
            goto L_0x0473
        L_0x0471:
            float r5 = r9.f576i
        L_0x0473:
            float r6 = r9.f577j
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L_0x047d
            r6 = r0
            goto L_0x047f
        L_0x047d:
            float r6 = r9.f577j
        L_0x047f:
            float r7 = r2.f398g
            float r10 = r4.f398g
            float r28 = r7 - r10
            r42 = r0
            float r0 = r2.h
            r44 = r0
            float r0 = r4.h
            float r45 = r44 - r0
            r46 = r0
            float r0 = r8.f394c
            r8.f395d = r0
            float r0 = r4.f396e
            float r47 = r10 / r43
            float r47 = r47 + r0
            r48 = r0
            float r0 = r4.f397f
            float r49 = r46 / r43
            float r49 = r49 + r0
            r50 = r0
            float r0 = r2.f396e
            float r7 = r7 / r43
            float r7 = r7 + r0
            float r0 = r2.f397f
            float r44 = r44 / r43
            float r44 = r44 + r0
            float r7 = r7 - r47
            float r44 = r44 - r49
            float r7 = r7 * r42
            float r7 = r7 + r48
            float r28 = r28 * r5
            float r0 = r28 / r43
            float r7 = r7 - r0
            int r0 = (int) r7
            float r0 = (float) r0
            r8.f396e = r0
            float r44 = r44 * r42
            float r44 = r44 + r50
            float r45 = r45 * r6
            float r0 = r45 / r43
            float r0 = r44 - r0
            int r0 = (int) r0
            float r0 = (float) r0
            r8.f397f = r0
            float r10 = r10 + r28
            int r0 = (int) r10
            float r0 = (float) r0
            r8.f398g = r0
            float r0 = r46 + r45
            int r0 = (int) r0
            float r0 = (float) r0
            r8.h = r0
            r6 = 2
            r8.f406p = r6
            float r0 = r9.f578k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L_0x04f4
            float r0 = r8.f398g
            int r0 = (int) r0
            int r0 = r54 - r0
            float r5 = r9.f578k
            float r0 = (float) r0
            float r5 = r5 * r0
            int r0 = (int) r5
            float r0 = (float) r0
            r8.f396e = r0
        L_0x04f4:
            float r0 = r9.f579l
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L_0x050a
            float r0 = r8.h
            int r0 = (int) r0
            int r0 = r55 - r0
            float r5 = r9.f579l
            float r0 = (float) r0
            float r5 = r5 * r0
            int r0 = (int) r5
            float r0 = (float) r0
            r8.f397f = r0
        L_0x050a:
            int r0 = r8.f402l
            r8.f402l = r0
            java.lang.String r0 = r9.f574f
            x.f r0 = x.C0779f.c(r0)
            r8.f392a = r0
            int r0 = r9.f575g
            r8.f401k = r0
            goto L_0x05f3
        L_0x051c:
            r43 = 1073741824(0x40000000, float:2.0)
            int r0 = r9.f532a
            float r0 = (float) r0
            float r0 = r0 / r28
            r8.f394c = r0
            int r5 = r9.h
            r8.f393b = r5
            float r5 = r9.f576i
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x0533
            r5 = r0
            goto L_0x0535
        L_0x0533:
            float r5 = r9.f576i
        L_0x0535:
            float r6 = r9.f577j
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L_0x053f
            r6 = r0
            goto L_0x0541
        L_0x053f:
            float r6 = r9.f577j
        L_0x0541:
            float r7 = r2.f398g
            float r10 = r4.f398g
            float r7 = r7 - r10
            float r10 = r2.h
            r28 = r0
            float r0 = r4.h
            float r10 = r10 - r0
            float r0 = r8.f394c
            r8.f395d = r0
            float r0 = r9.f578k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x055a
            goto L_0x055e
        L_0x055a:
            float r0 = r9.f578k
            r28 = r0
        L_0x055e:
            float r0 = r4.f396e
            r44 = r0
            float r0 = r4.f398g
            float r45 = r0 / r43
            float r45 = r45 + r44
            r46 = r0
            float r0 = r4.f397f
            r47 = r0
            float r0 = r4.h
            float r48 = r0 / r43
            float r48 = r48 + r47
            r49 = r0
            float r0 = r2.f396e
            r50 = r0
            float r0 = r2.f398g
            float r0 = r0 / r43
            float r0 = r0 + r50
            r50 = r0
            float r0 = r2.f397f
            r51 = r0
            float r0 = r2.h
            float r0 = r0 / r43
            float r0 = r0 + r51
            float r45 = r50 - r45
            float r0 = r0 - r48
            float r48 = r45 * r28
            float r44 = r44 + r48
            float r7 = r7 * r5
            float r5 = r7 / r43
            r50 = r5
            float r5 = r44 - r50
            int r5 = (int) r5
            float r5 = (float) r5
            r8.f396e = r5
            float r28 = r28 * r0
            float r5 = r47 + r28
            float r10 = r10 * r6
            float r6 = r10 / r43
            float r5 = r5 - r6
            int r5 = (int) r5
            float r5 = (float) r5
            r8.f397f = r5
            float r5 = r46 + r7
            int r5 = (int) r5
            float r5 = (float) r5
            r8.f398g = r5
            float r5 = r49 + r10
            int r5 = (int) r5
            float r5 = (float) r5
            r8.h = r5
            float r5 = r9.f579l
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L_0x05c3
            r5 = 0
            goto L_0x05c5
        L_0x05c3:
            float r5 = r9.f579l
        L_0x05c5:
            float r0 = -r0
            float r0 = r0 * r5
            float r45 = r45 * r5
            r7 = 1
            r8.f406p = r7
            float r5 = r4.f396e
            float r5 = r5 + r48
            float r5 = r5 - r50
            int r5 = (int) r5
            float r5 = (float) r5
            float r7 = r4.f397f
            float r7 = r7 + r28
            float r7 = r7 - r6
            int r6 = (int) r7
            float r6 = (float) r6
            float r5 = r5 + r0
            r8.f396e = r5
            float r6 = r6 + r45
            r8.f397f = r6
            int r0 = r8.f402l
            r8.f402l = r0
            java.lang.String r0 = r9.f574f
            x.f r0 = x.C0779f.c(r0)
            r8.f392a = r0
            int r0 = r9.f575g
            r8.f401k = r0
        L_0x05f3:
            int r0 = java.util.Collections.binarySearch(r1, r8)
            if (r0 != 0) goto L_0x0613
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = " KeyPath position \""
            r5.<init>(r6)
            float r6 = r8.f395d
            r5.append(r6)
            java.lang.String r6 = "\" outside of range"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "MotionController"
            android.util.Log.e(r6, r5)
        L_0x0613:
            int r0 = -r0
            r21 = 1
            int r0 = r0 + -1
            r1.add(r0, r8)
            int r0 = r9.f573e
            r5 = -1
            if (r0 == r5) goto L_0x0622
            r3.f649e = r0
        L_0x0622:
            r5 = r24
            r6 = r25
            r0 = r26
            goto L_0x0670
        L_0x0629:
            r38 = r0
            r37 = r4
            r36 = r5
            r41 = r6
            r40 = r7
            r39 = r10
            r4 = r28
            boolean r0 = r9 instanceof C.C0045h
            if (r0 == 0) goto L_0x0643
            r0 = r26
            r9.getAttributeNames(r0)
            r5 = r24
            goto L_0x0665
        L_0x0643:
            r0 = r26
            boolean r5 = r9 instanceof C.C0050m
            if (r5 == 0) goto L_0x064f
            r5 = r24
            r9.getAttributeNames(r5)
            goto L_0x0665
        L_0x064f:
            r5 = r24
            boolean r6 = r9 instanceof C.C0052o
            if (r6 == 0) goto L_0x0668
            if (r34 != 0) goto L_0x065c
            java.util.ArrayList r34 = new java.util.ArrayList
            r34.<init>()
        L_0x065c:
            r6 = r34
            C.o r9 = (C.C0052o) r9
            r6.add(r9)
            r34 = r6
        L_0x0665:
            r6 = r25
            goto L_0x0670
        L_0x0668:
            r6 = r25
            r9.setInterpolation(r6)
            r9.getAttributeNames(r15)
        L_0x0670:
            r26 = r0
            r28 = r4
            r24 = r5
            r25 = r6
            r8 = r35
            r5 = r36
            r4 = r37
            r0 = r38
            r10 = r39
            r7 = r40
            r6 = r41
            goto L_0x0141
        L_0x0688:
            r40 = r7
            r7 = r34
        L_0x068c:
            r38 = r0
            r37 = r4
            r36 = r5
            r41 = r6
            r35 = r8
            r39 = r10
            r5 = r24
            r6 = r25
            r0 = r26
            r4 = r28
            goto L_0x06a5
        L_0x06a1:
            r40 = r7
            r7 = 0
            goto L_0x068c
        L_0x06a5:
            if (r7 == 0) goto L_0x06b2
            r8 = 0
            C.o[] r9 = new C.C0052o[r8]
            java.lang.Object[] r7 = r7.toArray(r9)
            C.o[] r7 = (C.C0052o[]) r7
            r3.f637A = r7
        L_0x06b2:
            boolean r7 = r15.isEmpty()
            java.lang.String r8 = ","
            java.lang.String r9 = "CUSTOM,"
            if (r7 != 0) goto L_0x0ab8
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r3.f668y = r7
            java.util.Iterator r7 = r15.iterator()
        L_0x06c7:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x0a38
            java.lang.Object r10 = r7.next()
            java.lang.String r10 = (java.lang.String) r10
            boolean r24 = r10.startsWith(r9)
            if (r24 == 0) goto L_0x0733
            r26 = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            java.lang.String[] r24 = r10.split(r8)
            r25 = r1
            r21 = 1
            r1 = r24[r21]
            java.util.Iterator r24 = r29.iterator()
        L_0x06ee:
            boolean r28 = r24.hasNext()
            if (r28 == 0) goto L_0x0717
            java.lang.Object r28 = r24.next()
            r33 = r5
            r5 = r28
            C.d r5 = (C.C0041d) r5
            r54 = r7
            java.util.HashMap r7 = r5.f535d
            if (r7 != 0) goto L_0x0709
        L_0x0704:
            r7 = r54
            r5 = r33
            goto L_0x06ee
        L_0x0709:
            java.lang.Object r7 = r7.get(r1)
            D.b r7 = (D.b) r7
            if (r7 == 0) goto L_0x0704
            int r5 = r5.f532a
            r0.append(r5, r7)
            goto L_0x0704
        L_0x0717:
            r33 = r5
            r54 = r7
            B.q$a r1 = new B.q$a
            r1.<init>(r10, r0)
            r34 = r2
            r28 = r4
            r24 = r15
            r15 = r37
            r7 = r38
            r5 = r39
            r0 = r41
            r2 = r1
            r1 = r40
            goto L_0x0a13
        L_0x0733:
            r26 = r0
            r25 = r1
            r33 = r5
            r54 = r7
            int r0 = r10.hashCode()
            switch(r0) {
                case -1249320806: goto L_0x0968;
                case -1249320805: goto L_0x0941;
                case -1225497657: goto L_0x0921;
                case -1225497656: goto L_0x08fb;
                case -1225497655: goto L_0x08d3;
                case -1001078227: goto L_0x08b1;
                case -908189618: goto L_0x088f;
                case -908189617: goto L_0x086d;
                case -797520672: goto L_0x084b;
                case -760884510: goto L_0x0827;
                case -760884509: goto L_0x0803;
                case -40300674: goto L_0x07e1;
                case -4379043: goto L_0x07bf;
                case 37232917: goto L_0x079e;
                case 92909918: goto L_0x077d;
                case 156108012: goto L_0x075a;
                default: goto L_0x0742;
            }
        L_0x0742:
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
        L_0x0756:
            r31 = -1
            goto L_0x0986
        L_0x075a:
            java.lang.String r0 = "waveOffset"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0763
            goto L_0x0742
        L_0x0763:
            r0 = 15
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 15
            goto L_0x0986
        L_0x077d:
            boolean r0 = r10.equals(r14)
            if (r0 != 0) goto L_0x0784
            goto L_0x0742
        L_0x0784:
            r0 = 14
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 14
            goto L_0x0986
        L_0x079e:
            boolean r0 = r10.equals(r11)
            if (r0 != 0) goto L_0x07a5
            goto L_0x0742
        L_0x07a5:
            r0 = 13
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 13
            goto L_0x0986
        L_0x07bf:
            boolean r0 = r10.equals(r13)
            if (r0 != 0) goto L_0x07c7
            goto L_0x0742
        L_0x07c7:
            r0 = 12
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 12
            goto L_0x0986
        L_0x07e1:
            boolean r0 = r10.equals(r12)
            if (r0 != 0) goto L_0x07e9
            goto L_0x0742
        L_0x07e9:
            r0 = 11
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 11
            goto L_0x0986
        L_0x0803:
            java.lang.String r0 = "transformPivotY"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x080d
            goto L_0x0742
        L_0x080d:
            r0 = 10
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 10
            goto L_0x0986
        L_0x0827:
            java.lang.String r0 = "transformPivotX"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0831
            goto L_0x0742
        L_0x0831:
            r0 = 9
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 9
            goto L_0x0986
        L_0x084b:
            java.lang.String r0 = "waveVariesBy"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x0855
            goto L_0x0742
        L_0x0855:
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            r31 = 8
            goto L_0x0986
        L_0x086d:
            r0 = r41
            boolean r1 = r10.equals(r0)
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            if (r1 != 0) goto L_0x0889
            r1 = r40
            goto L_0x0756
        L_0x0889:
            r1 = r40
            r31 = 7
            goto L_0x0986
        L_0x088f:
            r1 = r40
            r0 = r41
            boolean r5 = r10.equals(r1)
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            if (r5 != 0) goto L_0x08ab
            r5 = r39
            goto L_0x0756
        L_0x08ab:
            r5 = r39
            r31 = 6
            goto L_0x0986
        L_0x08b1:
            r5 = r39
            r1 = r40
            r0 = r41
            boolean r7 = r10.equals(r5)
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            if (r7 != 0) goto L_0x08cd
            r7 = r38
            goto L_0x0756
        L_0x08cd:
            r7 = r38
            r31 = 5
            goto L_0x0986
        L_0x08d3:
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            boolean r24 = r10.equals(r7)
            r34 = r2
            r28 = r4
            if (r24 != 0) goto L_0x08ef
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            goto L_0x0756
        L_0x08ef:
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r31 = 4
            goto L_0x0986
        L_0x08fb:
            r24 = r15
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            boolean r28 = r10.equals(r15)
            r34 = r2
            if (r28 != 0) goto L_0x0917
            r28 = r4
            r2 = r31
            r4 = r36
            goto L_0x0756
        L_0x0917:
            r28 = r4
            r2 = r31
            r4 = r36
            r31 = 3
            goto L_0x0986
        L_0x0921:
            r28 = r4
            r24 = r15
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            boolean r34 = r10.equals(r4)
            if (r34 != 0) goto L_0x093a
            r34 = r2
            goto L_0x095d
        L_0x093a:
            r34 = r2
            r2 = r31
            r31 = 2
            goto L_0x0986
        L_0x0941:
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r35
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            boolean r35 = r10.equals(r2)
            if (r35 != 0) goto L_0x0961
            r35 = r2
        L_0x095d:
            r2 = r31
            goto L_0x0756
        L_0x0961:
            r35 = r2
            r2 = r31
            r31 = 1
            goto L_0x0986
        L_0x0968:
            r34 = r2
            r28 = r4
            r24 = r15
            r2 = r31
            r4 = r36
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            boolean r31 = r10.equals(r2)
            if (r31 != 0) goto L_0x0984
            goto L_0x0756
        L_0x0984:
            r31 = 0
        L_0x0986:
            switch(r31) {
                case 0: goto L_0x0a0a;
                case 1: goto L_0x0a00;
                case 2: goto L_0x09f6;
                case 3: goto L_0x09ec;
                case 4: goto L_0x09e2;
                case 5: goto L_0x09d5;
                case 6: goto L_0x09cf;
                case 7: goto L_0x09c9;
                case 8: goto L_0x09c3;
                case 9: goto L_0x09bd;
                case 10: goto L_0x09b7;
                case 11: goto L_0x09b1;
                case 12: goto L_0x09ab;
                case 13: goto L_0x09a5;
                case 14: goto L_0x099f;
                case 15: goto L_0x0990;
                default: goto L_0x0989;
            }
        L_0x0989:
            r31 = r2
            r36 = r4
            r2 = 0
            goto L_0x0a13
        L_0x0990:
            B.p r31 = new B.p
            r31.<init>()
        L_0x0995:
            r36 = r31
            r31 = r2
            r2 = r36
            r36 = r4
            goto L_0x0a13
        L_0x099f:
            B.p r31 = new B.p
            r31.<init>()
            goto L_0x0995
        L_0x09a5:
            B.q$b r31 = new B.q$b
            r31.<init>()
            goto L_0x0995
        L_0x09ab:
            B.r r31 = new B.r
            r31.<init>()
            goto L_0x0995
        L_0x09b1:
            B.v r31 = new B.v
            r31.<init>()
            goto L_0x0995
        L_0x09b7:
            B.t r31 = new B.t
            r31.<init>()
            goto L_0x0995
        L_0x09bd:
            B.s r31 = new B.s
            r31.<init>()
            goto L_0x0995
        L_0x09c3:
            B.p r31 = new B.p
            r31.<init>()
            goto L_0x0995
        L_0x09c9:
            B.z r31 = new B.z
            r31.<init>()
            goto L_0x0995
        L_0x09cf:
            B.y r31 = new B.y
            r31.<init>()
            goto L_0x0995
        L_0x09d5:
            r31 = r2
            B.u r2 = new B.u
            r2.<init>()
            r36 = r4
            r4 = 0
            r2.f257f = r4
            goto L_0x0a13
        L_0x09e2:
            r31 = r2
            r36 = r4
            B.C r2 = new B.C
            r2.<init>()
            goto L_0x0a13
        L_0x09ec:
            r31 = r2
            r36 = r4
            B.B r2 = new B.B
            r2.<init>()
            goto L_0x0a13
        L_0x09f6:
            r31 = r2
            r36 = r4
            B.A r2 = new B.A
            r2.<init>()
            goto L_0x0a13
        L_0x0a00:
            r31 = r2
            r36 = r4
            B.x r2 = new B.x
            r2.<init>()
            goto L_0x0a13
        L_0x0a0a:
            r31 = r2
            r36 = r4
            B.w r2 = new B.w
            r2.<init>()
        L_0x0a13:
            if (r2 != 0) goto L_0x0a2f
        L_0x0a15:
            r41 = r0
            r40 = r1
            r39 = r5
            r38 = r7
            r37 = r15
            r15 = r24
            r1 = r25
            r0 = r26
            r4 = r28
            r5 = r33
            r2 = r34
            r7 = r54
            goto L_0x06c7
        L_0x0a2f:
            r2.setType(r10)
            java.util.HashMap r4 = r3.f668y
            r4.put(r10, r2)
            goto L_0x0a15
        L_0x0a38:
            r26 = r0
            r25 = r1
            r34 = r2
            r28 = r4
            r33 = r5
            r24 = r15
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
            if (r29 == 0) goto L_0x0a6a
            java.util.Iterator r2 = r29.iterator()
        L_0x0a54:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0a6a
            java.lang.Object r4 = r2.next()
            C.d r4 = (C.C0041d) r4
            boolean r10 = r4 instanceof C.C0043f
            if (r10 == 0) goto L_0x0a54
            java.util.HashMap r10 = r3.f668y
            r4.addValues(r10)
            goto L_0x0a54
        L_0x0a6a:
            java.util.HashMap r2 = r3.f668y
            r4 = r30
            r10 = 0
            r4.addValues(r2, r10)
            java.util.HashMap r2 = r3.f668y
            r4 = 100
            r10 = r27
            r10.addValues(r2, r4)
            java.util.HashMap r2 = r3.f668y
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0a85:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0ace
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r10 = r6.containsKey(r4)
            if (r10 == 0) goto L_0x0aa6
            java.lang.Object r10 = r6.get(r4)
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 == 0) goto L_0x0aa6
            int r10 = r10.intValue()
        L_0x0aa3:
            r54 = r2
            goto L_0x0aa8
        L_0x0aa6:
            r10 = 0
            goto L_0x0aa3
        L_0x0aa8:
            java.util.HashMap r2 = r3.f668y
            java.lang.Object r2 = r2.get(r4)
            x.u r2 = (x.u) r2
            if (r2 == 0) goto L_0x0ab5
            r2.setup(r10)
        L_0x0ab5:
            r2 = r54
            goto L_0x0a85
        L_0x0ab8:
            r26 = r0
            r25 = r1
            r34 = r2
            r28 = r4
            r33 = r5
            r24 = r15
            r15 = r37
            r7 = r38
            r5 = r39
            r1 = r40
            r0 = r41
        L_0x0ace:
            boolean r2 = r33.isEmpty()
            if (r2 != 0) goto L_0x0d28
            java.util.HashMap r2 = r3.f667x
            if (r2 != 0) goto L_0x0adf
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3.f667x = r2
        L_0x0adf:
            java.util.Iterator r2 = r33.iterator()
        L_0x0ae3:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0cd4
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            java.util.HashMap r10 = r3.f667x
            boolean r10 = r10.containsKey(r4)
            if (r10 == 0) goto L_0x0af8
            goto L_0x0ae3
        L_0x0af8:
            boolean r10 = r4.startsWith(r9)
            if (r10 == 0) goto L_0x0b52
            android.util.SparseArray r10 = new android.util.SparseArray
            r10.<init>()
            java.lang.String[] r27 = r4.split(r8)
            r54 = r2
            r21 = 1
            r2 = r27[r21]
            java.util.Iterator r27 = r29.iterator()
        L_0x0b11:
            boolean r30 = r27.hasNext()
            if (r30 == 0) goto L_0x0b3a
            java.lang.Object r30 = r27.next()
            r55 = r8
            r8 = r30
            C.d r8 = (C.C0041d) r8
            r30 = r9
            java.util.HashMap r9 = r8.f535d
            if (r9 != 0) goto L_0x0b2c
        L_0x0b27:
            r8 = r55
            r9 = r30
            goto L_0x0b11
        L_0x0b2c:
            java.lang.Object r9 = r9.get(r2)
            D.b r9 = (D.b) r9
            if (r9 == 0) goto L_0x0b27
            int r8 = r8.f532a
            r10.append(r8, r9)
            goto L_0x0b27
        L_0x0b3a:
            r55 = r8
            r30 = r9
            B.F$a r2 = new B.F$a
            r2.<init>(r4, r10)
            r41 = r0
            r40 = r1
            r10 = r2
            r9 = r31
            r8 = r35
            r2 = r36
        L_0x0b4e:
            r0 = r57
            goto L_0x0cb7
        L_0x0b52:
            r54 = r2
            r55 = r8
            r30 = r9
            int r2 = r4.hashCode()
            switch(r2) {
                case -1249320806: goto L_0x0c25;
                case -1249320805: goto L_0x0c13;
                case -1225497657: goto L_0x0c01;
                case -1225497656: goto L_0x0bf1;
                case -1225497655: goto L_0x0be1;
                case -1001078227: goto L_0x0bd2;
                case -908189618: goto L_0x0bc2;
                case -908189617: goto L_0x0bb2;
                case -40300674: goto L_0x0ba1;
                case -4379043: goto L_0x0b8e;
                case 37232917: goto L_0x0b7b;
                case 92909918: goto L_0x0b68;
                default: goto L_0x0b5f;
            }
        L_0x0b5f:
            r9 = r31
            r8 = r35
            r2 = r36
        L_0x0b65:
            r10 = -1
            goto L_0x0c34
        L_0x0b68:
            boolean r2 = r4.equals(r14)
            if (r2 != 0) goto L_0x0b6f
            goto L_0x0b5f
        L_0x0b6f:
            r2 = 11
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 11
            goto L_0x0c34
        L_0x0b7b:
            boolean r2 = r4.equals(r11)
            if (r2 != 0) goto L_0x0b82
            goto L_0x0b5f
        L_0x0b82:
            r2 = 10
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 10
            goto L_0x0c34
        L_0x0b8e:
            boolean r2 = r4.equals(r13)
            if (r2 != 0) goto L_0x0b95
            goto L_0x0b5f
        L_0x0b95:
            r2 = 9
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 9
            goto L_0x0c34
        L_0x0ba1:
            boolean r2 = r4.equals(r12)
            if (r2 != 0) goto L_0x0ba8
            goto L_0x0b5f
        L_0x0ba8:
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 8
            goto L_0x0c34
        L_0x0bb2:
            boolean r2 = r4.equals(r0)
            if (r2 != 0) goto L_0x0bb9
            goto L_0x0b5f
        L_0x0bb9:
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 7
            goto L_0x0c34
        L_0x0bc2:
            boolean r2 = r4.equals(r1)
            if (r2 != 0) goto L_0x0bc9
            goto L_0x0b5f
        L_0x0bc9:
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 6
            goto L_0x0c34
        L_0x0bd2:
            boolean r2 = r4.equals(r5)
            if (r2 != 0) goto L_0x0bd9
            goto L_0x0b5f
        L_0x0bd9:
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 5
            goto L_0x0c34
        L_0x0be1:
            boolean r2 = r4.equals(r7)
            if (r2 != 0) goto L_0x0be9
            goto L_0x0b5f
        L_0x0be9:
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 4
            goto L_0x0c34
        L_0x0bf1:
            boolean r2 = r4.equals(r15)
            if (r2 != 0) goto L_0x0bf9
            goto L_0x0b5f
        L_0x0bf9:
            r9 = r31
            r8 = r35
            r2 = r36
            r10 = 3
            goto L_0x0c34
        L_0x0c01:
            r2 = r36
            boolean r8 = r4.equals(r2)
            r9 = r31
            if (r8 != 0) goto L_0x0c0f
            r8 = r35
            goto L_0x0b65
        L_0x0c0f:
            r8 = r35
            r10 = 2
            goto L_0x0c34
        L_0x0c13:
            r8 = r35
            r2 = r36
            boolean r9 = r4.equals(r8)
            if (r9 != 0) goto L_0x0c21
            r9 = r31
            goto L_0x0b65
        L_0x0c21:
            r9 = r31
            r10 = 1
            goto L_0x0c34
        L_0x0c25:
            r9 = r31
            r8 = r35
            r2 = r36
            boolean r10 = r4.equals(r9)
            if (r10 != 0) goto L_0x0c33
            goto L_0x0b65
        L_0x0c33:
            r10 = 0
        L_0x0c34:
            switch(r10) {
                case 0: goto L_0x0cac;
                case 1: goto L_0x0ca2;
                case 2: goto L_0x0c97;
                case 3: goto L_0x0c8d;
                case 4: goto L_0x0c83;
                case 5: goto L_0x0c78;
                case 6: goto L_0x0c6f;
                case 7: goto L_0x0c66;
                case 8: goto L_0x0c5d;
                case 9: goto L_0x0c54;
                case 10: goto L_0x0c4c;
                case 11: goto L_0x0c3e;
                default: goto L_0x0c37;
            }
        L_0x0c37:
            r41 = r0
            r40 = r1
            r10 = 0
            goto L_0x0b4e
        L_0x0c3e:
            B.E r10 = new B.E
            r41 = r0
            r0 = 0
            r10.<init>(r0)
        L_0x0c46:
            r40 = r1
            r0 = r57
            goto L_0x0cb5
        L_0x0c4c:
            r41 = r0
            B.F$b r10 = new B.F$b
            r10.<init>()
            goto L_0x0c46
        L_0x0c54:
            r41 = r0
            B.E r10 = new B.E
            r0 = 1
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0c5d:
            r41 = r0
            B.E r10 = new B.E
            r0 = 2
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0c66:
            r41 = r0
            B.E r10 = new B.E
            r0 = 6
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0c6f:
            r41 = r0
            B.E r10 = new B.E
            r0 = 5
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0c78:
            r41 = r0
            B.G r10 = new B.G
            r10.<init>()
            r0 = 0
            r10.f249k = r0
            goto L_0x0c46
        L_0x0c83:
            r41 = r0
            B.E r10 = new B.E
            r0 = 9
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0c8d:
            r41 = r0
            B.E r10 = new B.E
            r0 = 8
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0c97:
            r41 = r0
            r0 = 8
            B.E r10 = new B.E
            r0 = 7
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0ca2:
            r41 = r0
            r0 = 7
            B.E r10 = new B.E
            r0 = 4
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0cac:
            r41 = r0
            B.E r10 = new B.E
            r0 = 3
            r10.<init>(r0)
            goto L_0x0c46
        L_0x0cb5:
            r10.f7574i = r0
        L_0x0cb7:
            if (r10 != 0) goto L_0x0ccb
        L_0x0cb9:
            r36 = r2
            r35 = r8
            r31 = r9
            r9 = r30
            r1 = r40
            r0 = r41
            r2 = r54
            r8 = r55
            goto L_0x0ae3
        L_0x0ccb:
            r10.setType(r4)
            java.util.HashMap r0 = r3.f667x
            r0.put(r4, r10)
            goto L_0x0cb9
        L_0x0cd4:
            r30 = r9
            if (r29 == 0) goto L_0x0cf4
            java.util.Iterator r0 = r29.iterator()
        L_0x0cdc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0cf4
            java.lang.Object r1 = r0.next()
            C.d r1 = (C.C0041d) r1
            boolean r2 = r1 instanceof C.C0050m
            if (r2 == 0) goto L_0x0cdc
            C.m r1 = (C.C0050m) r1
            java.util.HashMap r2 = r3.f667x
            r1.addTimeValues(r2)
            goto L_0x0cdc
        L_0x0cf4:
            java.util.HashMap r0 = r3.f667x
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0cfe:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0d2a
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r6.containsKey(r1)
            if (r2 == 0) goto L_0x0d1b
            java.lang.Object r2 = r6.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            goto L_0x0d1c
        L_0x0d1b:
            r2 = 0
        L_0x0d1c:
            java.util.HashMap r4 = r3.f667x
            java.lang.Object r1 = r4.get(r1)
            B.F r1 = (B.F) r1
            r1.setup(r2)
            goto L_0x0cfe
        L_0x0d28:
            r30 = r9
        L_0x0d2a:
            int r0 = r25.size()
            r22 = 2
            int r15 = r0 + 2
            C.I[] r1 = new C.I[r15]
            r5 = 0
            r1[r5] = r28
            r21 = 1
            int r0 = r0 + 1
            r1[r0] = r34
            int r0 = r25.size()
            if (r0 <= 0) goto L_0x0d4a
            int r0 = r3.f649e
            r2 = -1
            if (r0 != r2) goto L_0x0d4a
            r3.f649e = r5
        L_0x0d4a:
            java.util.Iterator r0 = r25.iterator()
            r2 = 1
        L_0x0d4f:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0d63
            java.lang.Object r4 = r0.next()
            C.I r4 = (C.I) r4
            r21 = 1
            int r5 = r2 + 1
            r1[r2] = r4
            r2 = r5
            goto L_0x0d4f
        L_0x0d63:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2 = r34
            java.util.LinkedHashMap r2 = r2.f405o
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0d74:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0daf
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            r5 = r28
            java.util.LinkedHashMap r6 = r5.f405o
            boolean r6 = r6.containsKey(r4)
            if (r6 == 0) goto L_0x0da4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r7 = r30
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            r8 = r24
            boolean r6 = r8.contains(r6)
            if (r6 != 0) goto L_0x0da8
            r0.add(r4)
            goto L_0x0da8
        L_0x0da4:
            r8 = r24
            r7 = r30
        L_0x0da8:
            r28 = r5
            r30 = r7
            r24 = r8
            goto L_0x0d74
        L_0x0daf:
            r10 = 0
            java.lang.String[] r2 = new java.lang.String[r10]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r3.f661r = r0
            int r0 = r0.length
            int[] r0 = new int[r0]
            r3.f662s = r0
            r0 = 0
        L_0x0dc0:
            java.lang.String[] r2 = r3.f661r
            int r4 = r2.length
            if (r0 >= r4) goto L_0x0dfc
            r2 = r2[r0]
            int[] r4 = r3.f662s
            r23 = 0
            r4[r0] = r23
            r4 = 0
        L_0x0dce:
            if (r4 >= r15) goto L_0x0df1
            r5 = r1[r4]
            java.util.LinkedHashMap r5 = r5.f405o
            boolean r5 = r5.containsKey(r2)
            if (r5 == 0) goto L_0x0df4
            r5 = r1[r4]
            java.util.LinkedHashMap r5 = r5.f405o
            java.lang.Object r5 = r5.get(r2)
            D.b r5 = (D.b) r5
            if (r5 == 0) goto L_0x0df4
            int[] r2 = r3.f662s
            r4 = r2[r0]
            int r5 = r5.b()
            int r5 = r5 + r4
            r2[r0] = r5
        L_0x0df1:
            r21 = 1
            goto L_0x0df9
        L_0x0df4:
            r21 = 1
            int r4 = r4 + 1
            goto L_0x0dce
        L_0x0df9:
            int r0 = r0 + 1
            goto L_0x0dc0
        L_0x0dfc:
            r23 = 0
            r0 = r1[r23]
            int r0 = r0.f401k
            r5 = -1
            if (r0 == r5) goto L_0x0e07
            r0 = 1
            goto L_0x0e08
        L_0x0e07:
            r0 = 0
        L_0x0e08:
            int r2 = r2.length
            r32 = 18
            int r9 = r32 + r2
            boolean[] r2 = new boolean[r9]
            r4 = 1
        L_0x0e10:
            if (r4 >= r15) goto L_0x0e6d
            r5 = r1[r4]
            r21 = 1
            int r6 = r4 + -1
            r6 = r1[r6]
            float r7 = r5.f396e
            float r8 = r6.f396e
            boolean r7 = C.I.a(r7, r8)
            float r8 = r5.f397f
            float r10 = r6.f397f
            boolean r8 = C.I.a(r8, r10)
            r23 = 0
            boolean r10 = r2[r23]
            float r11 = r5.f395d
            float r12 = r6.f395d
            boolean r11 = C.I.a(r11, r12)
            r10 = r10 | r11
            r2[r23] = r10
            r21 = 1
            boolean r10 = r2[r21]
            r7 = r7 | r8
            r7 = r7 | r0
            r8 = r10 | r7
            r2[r21] = r8
            r22 = 2
            boolean r8 = r2[r22]
            r7 = r7 | r8
            r2[r22] = r7
            r20 = 3
            boolean r7 = r2[r20]
            float r8 = r5.f398g
            float r10 = r6.f398g
            boolean r8 = C.I.a(r8, r10)
            r7 = r7 | r8
            r2[r20] = r7
            r17 = 4
            boolean r7 = r2[r17]
            float r5 = r5.h
            float r6 = r6.h
            boolean r5 = C.I.a(r5, r6)
            r5 = r5 | r7
            r2[r17] = r5
            r21 = 1
            int r4 = r4 + 1
            goto L_0x0e10
        L_0x0e6d:
            r0 = 1
            r4 = 0
        L_0x0e6f:
            r21 = 1
            if (r0 >= r9) goto L_0x0e7c
            boolean r5 = r2[r0]
            if (r5 == 0) goto L_0x0e79
            int r4 = r4 + 1
        L_0x0e79:
            int r0 = r0 + 1
            goto L_0x0e6f
        L_0x0e7c:
            int[] r0 = new int[r4]
            r3.f658o = r0
            r6 = 2
            int r0 = java.lang.Math.max(r6, r4)
            double[] r4 = new double[r0]
            r3.f659p = r4
            double[] r0 = new double[r0]
            r3.f660q = r0
            r0 = 1
            r4 = 0
        L_0x0e8f:
            if (r0 >= r9) goto L_0x0ea4
            boolean r5 = r2[r0]
            if (r5 == 0) goto L_0x0e9f
            int[] r5 = r3.f658o
            r21 = 1
            int r6 = r4 + 1
            r5[r4] = r0
            r4 = r6
            goto L_0x0ea1
        L_0x0e9f:
            r21 = 1
        L_0x0ea1:
            int r0 = r0 + 1
            goto L_0x0e8f
        L_0x0ea4:
            r21 = 1
            int[] r0 = r3.f658o
            int r0 = r0.length
            r6 = 2
            int[] r2 = new int[r6]
            r2[r21] = r0
            r23 = 0
            r2[r23] = r15
            java.lang.Class r0 = java.lang.Double.TYPE
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r0, r2)
            double[][] r2 = (double[][]) r2
            double[] r4 = new double[r15]
            r5 = 0
        L_0x0ebd:
            if (r5 >= r15) goto L_0x0f0f
            r6 = r1[r5]
            r7 = r2[r5]
            int[] r8 = r3.f658o
            float r9 = r6.f395d
            float r10 = r6.f396e
            float r11 = r6.f397f
            float r12 = r6.f398g
            float r13 = r6.h
            float r6 = r6.f399i
            r16 = r1
            r14 = 6
            float[] r1 = new float[r14]
            r23 = 0
            r1[r23] = r9
            r21 = 1
            r1[r21] = r10
            r22 = 2
            r1[r22] = r11
            r20 = 3
            r1[r20] = r12
            r17 = 4
            r1[r17] = r13
            r18 = 5
            r1[r18] = r6
            r6 = 0
            r9 = 0
        L_0x0ef0:
            int r10 = r8.length
            if (r6 >= r10) goto L_0x0f03
            r10 = r8[r6]
            if (r10 >= r14) goto L_0x0eff
            int r11 = r9 + 1
            r10 = r1[r10]
            double r12 = (double) r10
            r7[r9] = r12
            r9 = r11
        L_0x0eff:
            int r6 = r6 + 1
            r14 = 6
            goto L_0x0ef0
        L_0x0f03:
            r1 = r16[r5]
            float r1 = r1.f394c
            double r6 = (double) r1
            r4[r5] = r6
            int r5 = r5 + 1
            r1 = r16
            goto L_0x0ebd
        L_0x0f0f:
            r16 = r1
            r1 = 0
        L_0x0f12:
            int[] r5 = r3.f658o
            int r6 = r5.length
            if (r1 >= r6) goto L_0x0f4b
            r5 = r5[r1]
            r14 = 6
            if (r5 >= r14) goto L_0x0f46
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String[] r6 = C.I.f391s
            int[] r7 = r3.f658o
            r7 = r7[r1]
            r6 = r6[r7]
            java.lang.String r7 = " ["
            java.lang.String r5 = I.c.m(r5, r6, r7)
            r6 = 0
        L_0x0f30:
            if (r6 >= r15) goto L_0x0f46
            java.lang.StringBuilder r5 = I.c.n(r5)
            r7 = r2[r6]
            r8 = r7[r1]
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            r21 = 1
            int r6 = r6 + 1
            goto L_0x0f30
        L_0x0f46:
            r21 = 1
            int r1 = r1 + 1
            goto L_0x0f12
        L_0x0f4b:
            r21 = 1
            java.lang.String[] r1 = r3.f661r
            int r1 = r1.length
            int r1 = r1 + 1
            x.d[] r1 = new x.C0777d[r1]
            r3.f653j = r1
            r1 = 0
        L_0x0f57:
            java.lang.String[] r5 = r3.f661r
            int r6 = r5.length
            if (r1 >= r6) goto L_0x101c
            r5 = r5[r1]
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
        L_0x0f62:
            if (r6 >= r15) goto L_0x0fff
            r10 = r16[r6]
            java.util.LinkedHashMap r10 = r10.f405o
            boolean r10 = r10.containsKey(r5)
            if (r10 == 0) goto L_0x0fef
            if (r9 != 0) goto L_0x0f96
            double[] r8 = new double[r15]
            r9 = r16[r6]
            java.util.LinkedHashMap r9 = r9.f405o
            java.lang.Object r9 = r9.get(r5)
            D.b r9 = (D.b) r9
            if (r9 != 0) goto L_0x0f81
            r9 = 0
        L_0x0f7f:
            r10 = 2
            goto L_0x0f86
        L_0x0f81:
            int r9 = r9.b()
            goto L_0x0f7f
        L_0x0f86:
            int[] r11 = new int[r10]
            r21 = 1
            r11[r21] = r9
            r23 = 0
            r11[r23] = r15
            java.lang.Object r9 = java.lang.reflect.Array.newInstance(r0, r11)
            double[][] r9 = (double[][]) r9
        L_0x0f96:
            r10 = r16[r6]
            float r11 = r10.f394c
            double r11 = (double) r11
            r8[r7] = r11
            r11 = r9[r7]
            java.util.LinkedHashMap r10 = r10.f405o
            java.lang.Object r10 = r10.get(r5)
            D.b r10 = (D.b) r10
            if (r10 != 0) goto L_0x0fac
            r21 = 1
            goto L_0x0fbe
        L_0x0fac:
            int r12 = r10.b()
            r13 = 1
            if (r12 != r13) goto L_0x0fc5
            float r10 = r10.a()
            r21 = 1
            double r13 = (double) r10
            r23 = 0
            r11[r23] = r13
        L_0x0fbe:
            r18 = r1
            r54 = r5
            r19 = r6
            goto L_0x0fec
        L_0x0fc5:
            r21 = 1
            int r12 = r10.b()
            float[] r13 = new float[r12]
            r10.getValuesToInterpolate(r13)
            r10 = 0
            r14 = 0
        L_0x0fd2:
            if (r10 >= r12) goto L_0x0fbe
            int r17 = r14 + 1
            r18 = r1
            r1 = r13[r10]
            r54 = r5
            r19 = r6
            double r5 = (double) r1
            r11[r14] = r5
            int r10 = r10 + 1
            r5 = r54
            r14 = r17
            r1 = r18
            r6 = r19
            goto L_0x0fd2
        L_0x0fec:
            int r7 = r7 + 1
            goto L_0x0ff7
        L_0x0fef:
            r18 = r1
            r54 = r5
            r19 = r6
            r21 = 1
        L_0x0ff7:
            int r6 = r19 + 1
            r5 = r54
            r1 = r18
            goto L_0x0f62
        L_0x0fff:
            r18 = r1
            r21 = 1
            double[] r1 = java.util.Arrays.copyOf(r8, r7)
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r9, r7)
            double[][] r5 = (double[][]) r5
            x.d[] r6 = r3.f653j
            int r7 = r18 + 1
            int r8 = r3.f649e
            x.d r1 = x.C0777d.a(r8, r1, r5)
            r6[r7] = r1
            r1 = r7
            goto L_0x0f57
        L_0x101c:
            x.d[] r1 = r3.f653j
            int r5 = r3.f649e
            x.d r2 = x.C0777d.a(r5, r4, r2)
            r23 = 0
            r1[r23] = r2
            r1 = r16[r23]
            int r1 = r1.f401k
            r5 = -1
            if (r1 == r5) goto L_0x106a
            int[] r1 = new int[r15]
            double[] r2 = new double[r15]
            r6 = 2
            int[] r4 = new int[r6]
            r21 = 1
            r4[r21] = r6
            r4[r23] = r15
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r4)
            double[][] r0 = (double[][]) r0
            r5 = 0
        L_0x1043:
            if (r5 >= r15) goto L_0x1063
            r4 = r16[r5]
            int r6 = r4.f401k
            r1[r5] = r6
            float r6 = r4.f394c
            double r6 = (double) r6
            r2[r5] = r6
            r6 = r0[r5]
            float r7 = r4.f396e
            double r7 = (double) r7
            r23 = 0
            r6[r23] = r7
            float r4 = r4.f397f
            double r7 = (double) r4
            r21 = 1
            r6[r21] = r7
            int r5 = r5 + 1
            goto L_0x1043
        L_0x1063:
            x.b r4 = new x.b
            r4.<init>(r1, r2, r0)
            r3.f654k = r4
        L_0x106a:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.f669z = r0
            if (r29 == 0) goto L_0x10db
            java.util.Iterator r0 = r26.iterator()
            r9 = 2143289344(0x7fc00000, float:NaN)
        L_0x1079:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x10a5
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            B.f r2 = B.C0036f.d(r1)
            if (r2 != 0) goto L_0x108c
            goto L_0x1079
        L_0x108c:
            int r4 = r2.f7503e
            r7 = 1
            if (r4 != r7) goto L_0x109c
            boolean r4 = java.lang.Float.isNaN(r9)
            if (r4 == 0) goto L_0x109c
            float r4 = r3.c()
            r9 = r4
        L_0x109c:
            r2.setType(r1)
            java.util.HashMap r4 = r3.f669z
            r4.put(r1, r2)
            goto L_0x1079
        L_0x10a5:
            java.util.Iterator r0 = r29.iterator()
        L_0x10a9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x10c1
            java.lang.Object r1 = r0.next()
            C.d r1 = (C.C0041d) r1
            boolean r2 = r1 instanceof C.C0045h
            if (r2 == 0) goto L_0x10a9
            C.h r1 = (C.C0045h) r1
            java.util.HashMap r2 = r3.f669z
            r1.addCycleValues(r2)
            goto L_0x10a9
        L_0x10c1:
            java.util.HashMap r0 = r3.f669z
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L_0x10cb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x10db
            java.lang.Object r1 = r0.next()
            B.f r1 = (B.C0036f) r1
            r1.setup(r9)
            goto L_0x10cb
        L_0x10db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.r.setup(int, int, float, long):void");
    }

    public void setupRelative(r rVar) {
        this.f650f.setupRelative(rVar, rVar.f650f);
        this.f651g.setupRelative(rVar, rVar.f651g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        I i2 = this.f650f;
        sb.append(i2.f396e);
        sb.append(" y: ");
        sb.append(i2.f397f);
        sb.append(" end: x: ");
        I i3 = this.f651g;
        sb.append(i3.f396e);
        sb.append(" y: ");
        sb.append(i3.f397f);
        return sb.toString();
    }
}
