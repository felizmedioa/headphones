package C;

import B.C0032b;
import B.C0036f;
import B.D;
import C.J;
import D.e;
import D.l;
import D.m;
import I.c;
import S.O;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import x.C0772E;
import x.C0775b;
import x.C0781h;
import x.k;
import x.u;
import z.g;
import z.h;

public class H extends ConstraintLayout implements O {

    /* renamed from: O0  reason: collision with root package name */
    public static boolean f320O0;

    /* renamed from: A  reason: collision with root package name */
    public int f321A = 0;

    /* renamed from: A0  reason: collision with root package name */
    public int f322A0 = 0;

    /* renamed from: B  reason: collision with root package name */
    public boolean f323B = true;

    /* renamed from: B0  reason: collision with root package name */
    public final HashMap f324B0 = new HashMap();

    /* renamed from: C  reason: collision with root package name */
    public final HashMap f325C = new HashMap();

    /* renamed from: C0  reason: collision with root package name */
    public int f326C0;

    /* renamed from: D  reason: collision with root package name */
    public long f327D = 0;

    /* renamed from: D0  reason: collision with root package name */
    public int f328D0;

    /* renamed from: E  reason: collision with root package name */
    public float f329E = 1.0f;

    /* renamed from: E0  reason: collision with root package name */
    public int f330E0;

    /* renamed from: F  reason: collision with root package name */
    public float f331F = 0.0f;

    /* renamed from: F0  reason: collision with root package name */
    public final Rect f332F0 = new Rect();

    /* renamed from: G  reason: collision with root package name */
    public float f333G = 0.0f;

    /* renamed from: G0  reason: collision with root package name */
    public boolean f334G0 = false;

    /* renamed from: H  reason: collision with root package name */
    public long f335H;

    /* renamed from: H0  reason: collision with root package name */
    public G f336H0 = G.f315a;

    /* renamed from: I  reason: collision with root package name */
    public float f337I = 0.0f;

    /* renamed from: I0  reason: collision with root package name */
    public final B f338I0 = new B(this);

    /* renamed from: J  reason: collision with root package name */
    public boolean f339J;

    /* renamed from: J0  reason: collision with root package name */
    public boolean f340J0 = false;

    /* renamed from: K  reason: collision with root package name */
    public boolean f341K = false;

    /* renamed from: K0  reason: collision with root package name */
    public final RectF f342K0 = new RectF();

    /* renamed from: L  reason: collision with root package name */
    public F f343L;

    /* renamed from: L0  reason: collision with root package name */
    public View f344L0 = null;

    /* renamed from: M  reason: collision with root package name */
    public int f345M = 0;

    /* renamed from: M0  reason: collision with root package name */
    public Matrix f346M0 = null;
    public A N;

    /* renamed from: N0  reason: collision with root package name */
    public final ArrayList f347N0 = new ArrayList();

    /* renamed from: O  reason: collision with root package name */
    public boolean f348O = false;

    /* renamed from: P  reason: collision with root package name */
    public final C0032b f349P = new C0032b();

    /* renamed from: Q  reason: collision with root package name */
    public final z f350Q = new z(this);

    /* renamed from: R  reason: collision with root package name */
    public C0040c f351R;

    /* renamed from: S  reason: collision with root package name */
    public int f352S;

    /* renamed from: T  reason: collision with root package name */
    public int f353T;

    /* renamed from: U  reason: collision with root package name */
    public boolean f354U = false;

    /* renamed from: V  reason: collision with root package name */
    public float f355V;

    /* renamed from: W  reason: collision with root package name */
    public float f356W;

    /* renamed from: a0  reason: collision with root package name */
    public long f357a0;

    /* renamed from: b0  reason: collision with root package name */
    public float f358b0;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f359c0 = false;

    /* renamed from: d0  reason: collision with root package name */
    public ArrayList f360d0 = null;

    /* renamed from: e0  reason: collision with root package name */
    public ArrayList f361e0 = null;

    /* renamed from: f0  reason: collision with root package name */
    public CopyOnWriteArrayList f362f0 = null;

    /* renamed from: g0  reason: collision with root package name */
    public int f363g0 = 0;

    /* renamed from: h0  reason: collision with root package name */
    public long f364h0 = -1;

    /* renamed from: i0  reason: collision with root package name */
    public float f365i0 = 0.0f;

    /* renamed from: j0  reason: collision with root package name */
    public int f366j0 = 0;

    /* renamed from: k0  reason: collision with root package name */
    public float f367k0 = 0.0f;

    /* renamed from: l0  reason: collision with root package name */
    public boolean f368l0 = false;

    /* renamed from: m0  reason: collision with root package name */
    public int f369m0;

    /* renamed from: n0  reason: collision with root package name */
    public int f370n0;

    /* renamed from: o0  reason: collision with root package name */
    public int f371o0;

    /* renamed from: p0  reason: collision with root package name */
    public int f372p0;

    /* renamed from: q0  reason: collision with root package name */
    public int f373q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f374r0;

    /* renamed from: s  reason: collision with root package name */
    public J f375s;

    /* renamed from: s0  reason: collision with root package name */
    public float f376s0;

    /* renamed from: t  reason: collision with root package name */
    public u f377t;

    /* renamed from: t0  reason: collision with root package name */
    public final C0781h f378t0 = new C0781h();

    /* renamed from: u  reason: collision with root package name */
    public Interpolator f379u = null;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f380u0 = false;

    /* renamed from: v  reason: collision with root package name */
    public float f381v = 0.0f;

    /* renamed from: v0  reason: collision with root package name */
    public E f382v0;

    /* renamed from: w  reason: collision with root package name */
    public int f383w = -1;

    /* renamed from: w0  reason: collision with root package name */
    public Runnable f384w0 = null;

    /* renamed from: x  reason: collision with root package name */
    public int f385x = -1;

    /* renamed from: x0  reason: collision with root package name */
    public int[] f386x0 = null;

    /* renamed from: y  reason: collision with root package name */
    public int f387y = -1;

    /* renamed from: y0  reason: collision with root package name */
    public int f388y0 = 0;

    /* renamed from: z  reason: collision with root package name */
    public int f389z = 0;

    /* renamed from: z0  reason: collision with root package name */
    public boolean f390z0 = false;

    public H(Context context) {
        super(context);
        t((AttributeSet) null);
    }

    public static Rect k(H h, g gVar) {
        int m2 = gVar.m();
        Rect rect = h.f332F0;
        rect.top = m2;
        rect.left = gVar.l();
        rect.right = gVar.k() + rect.left;
        rect.bottom = gVar.f() + rect.top;
        return rect;
    }

    public void addTransitionListener(F f2) {
        if (this.f362f0 == null) {
            this.f362f0 = new CopyOnWriteArrayList();
        }
        this.f362f0.add(f2);
    }

    public final boolean b(View view, View view2, int i2, int i3) {
        J.a aVar;
        N n2;
        J j2 = this.f375s;
        if (j2 == null || (aVar = j2.f411c) == null || (n2 = aVar.f438l) == null || (n2.f477w & 2) != 0) {
            return false;
        }
        return true;
    }

    public final void dispatchDraw(Canvas canvas) {
        String str;
        String str2;
        String str3;
        T t2;
        ArrayList arrayList;
        n(false);
        J j2 = this.f375s;
        if (!(j2 == null || (t2 = j2.f425r) == null || (arrayList = t2.f526e) == null)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((P) it.next()).a();
            }
            ArrayList arrayList2 = t2.f526e;
            ArrayList arrayList3 = t2.f527f;
            arrayList2.removeAll(arrayList3);
            arrayList3.clear();
            if (t2.f526e.isEmpty()) {
                t2.f526e = null;
            }
        }
        super.dispatchDraw(canvas);
        if (this.f375s != null) {
            if ((this.f345M & 1) == 1 && !isInEditMode()) {
                this.f363g0++;
                long nanoTime = getNanoTime();
                long j3 = this.f364h0;
                if (j3 != -1) {
                    long j4 = nanoTime - j3;
                    if (j4 > 200000000) {
                        this.f365i0 = ((float) ((int) ((((float) this.f363g0) / (((float) j4) * 1.0E-9f)) * 100.0f))) / 100.0f;
                        this.f363g0 = 0;
                        this.f364h0 = nanoTime;
                    }
                } else {
                    this.f364h0 = nanoTime;
                }
                Paint paint = new Paint();
                paint.setTextSize(42.0f);
                float progress = ((float) ((int) (getProgress() * 1000.0f))) / 10.0f;
                StringBuilder sb = new StringBuilder();
                sb.append(this.f365i0);
                sb.append(" fps ");
                int i2 = this.f383w;
                String str4 = "UNDEFINED";
                if (i2 == -1) {
                    str = str4;
                } else {
                    str = getContext().getResources().getResourceEntryName(i2);
                }
                StringBuilder n2 = c.n(c.m(sb, str, " -> "));
                int i3 = this.f387y;
                if (i3 == -1) {
                    str2 = str4;
                } else {
                    str2 = getContext().getResources().getResourceEntryName(i3);
                }
                n2.append(str2);
                n2.append(" (progress: ");
                n2.append(progress);
                n2.append(" ) state=");
                int i4 = this.f385x;
                if (i4 == -1) {
                    str3 = "undefined";
                } else {
                    if (i4 != -1) {
                        str4 = getContext().getResources().getResourceEntryName(i4);
                    }
                    str3 = str4;
                }
                n2.append(str3);
                String sb2 = n2.toString();
                paint.setColor(-16777216);
                canvas.drawText(sb2, 11.0f, (float) (getHeight() - 29), paint);
                paint.setColor(-7864184);
                canvas.drawText(sb2, 10.0f, (float) (getHeight() - 30), paint);
            }
            if (this.f345M > 1) {
                if (this.N == null) {
                    this.N = new A(this);
                }
                this.N.draw(canvas, this.f325C, this.f375s.c(), this.f345M);
            }
        }
    }

    public void enableTransition(int i2, boolean z2) {
        J.a aVar;
        Iterator it = this.f375s.f413e.iterator();
        while (true) {
            if (!it.hasNext()) {
                aVar = null;
                break;
            }
            aVar = (J.a) it.next();
            if (aVar.f428a == i2) {
                break;
            }
        }
        if (z2) {
            aVar.setEnabled(true);
            return;
        }
        J j2 = this.f375s;
        if (aVar == j2.f411c) {
            Iterator it2 = j2.i(this.f385x).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                J.a aVar2 = (J.a) it2.next();
                if (!aVar2.f441o) {
                    this.f375s.f411c = aVar2;
                    break;
                }
            }
        }
        aVar.setEnabled(false);
    }

    public void enableViewTransition(int i2, boolean z2) {
        J j2 = this.f375s;
        if (j2 != null) {
            j2.enableViewTransition(i2, z2);
        }
    }

    public void fireTrigger(int i2, boolean z2, float f2) {
        F f3 = this.f343L;
        if (f3 != null) {
            f3.onTransitionTrigger(this, i2, z2, f2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f362f0;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((F) it.next()).onTransitionTrigger(this, i2, z2, f2);
            }
        }
    }

    public final void g(int i2) {
        this.f2638k = null;
    }

    public int[] getConstraintSetIds() {
        J j2 = this.f375s;
        if (j2 == null) {
            return null;
        }
        SparseArray sparseArray = j2.h;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = sparseArray.keyAt(i2);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f385x;
    }

    public ArrayList<J.a> getDefinedTransitions() {
        J j2 = this.f375s;
        if (j2 == null) {
            return null;
        }
        return j2.f413e;
    }

    public C0040c getDesignTool() {
        if (this.f351R == null) {
            this.f351R = new C0040c(this);
        }
        return this.f351R;
    }

    public int getEndState() {
        return this.f387y;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f333G;
    }

    public J getScene() {
        return this.f375s;
    }

    public int getStartState() {
        return this.f383w;
    }

    public float getTargetPosition() {
        return this.f337I;
    }

    public Bundle getTransitionState() {
        if (this.f382v0 == null) {
            this.f382v0 = new E(this);
        }
        this.f382v0.recordState();
        E e2 = this.f382v0;
        e2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", e2.f310a);
        bundle.putFloat("motion.velocity", e2.f311b);
        bundle.putInt("motion.StartState", e2.f312c);
        bundle.putInt("motion.EndState", e2.f313d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        J j2 = this.f375s;
        if (j2 != null) {
            this.f329E = ((float) j2.c()) / 1000.0f;
        }
        return (long) (this.f329E * 1000.0f);
    }

    public float getVelocity() {
        return this.f381v;
    }

    public void getViewVelocity(View view, float f2, float f3, float[] fArr, int i2) {
        float f4;
        char c3;
        char c4;
        float[] fArr2;
        u uVar;
        u uVar2;
        u uVar3;
        u uVar4;
        u uVar5;
        C0036f fVar;
        C0036f fVar2;
        C0036f fVar3;
        C0036f fVar4;
        C0036f fVar5;
        double[] dArr;
        int i3 = i2;
        float f5 = this.f381v;
        float f6 = this.f333G;
        if (this.f377t != null) {
            float signum = Math.signum(this.f337I - f6);
            float interpolation = this.f377t.getInterpolation(this.f333G + 1.0E-5f);
            float interpolation2 = this.f377t.getInterpolation(this.f333G);
            f5 = (((interpolation - interpolation2) / 1.0E-5f) * signum) / this.f329E;
            f6 = interpolation2;
        }
        u uVar6 = this.f377t;
        if (uVar6 instanceof u) {
            f5 = uVar6.a();
        }
        float f7 = f5;
        View view2 = view;
        r rVar = (r) this.f325C.get(view2);
        if ((i3 & 1) == 0) {
            int width = view2.getWidth();
            int height = view2.getHeight();
            float[] fArr3 = rVar.f665v;
            float a3 = rVar.a(f6, fArr3);
            HashMap hashMap = rVar.f668y;
            if (hashMap == null) {
                uVar = null;
            } else {
                uVar = (u) hashMap.get("translationX");
            }
            HashMap hashMap2 = rVar.f668y;
            if (hashMap2 == null) {
                uVar2 = null;
            } else {
                uVar2 = (u) hashMap2.get("translationY");
            }
            HashMap hashMap3 = rVar.f668y;
            if (hashMap3 == null) {
                uVar3 = null;
            } else {
                uVar3 = (u) hashMap3.get("rotation");
            }
            c4 = 1;
            HashMap hashMap4 = rVar.f668y;
            c3 = 0;
            if (hashMap4 == null) {
                uVar4 = null;
            } else {
                uVar4 = (u) hashMap4.get("scaleX");
            }
            HashMap hashMap5 = rVar.f668y;
            f4 = f7;
            if (hashMap5 == null) {
                uVar5 = null;
            } else {
                uVar5 = (u) hashMap5.get("scaleY");
            }
            int i4 = width;
            HashMap hashMap6 = rVar.f669z;
            if (hashMap6 == null) {
                fVar = null;
            } else {
                fVar = (C0036f) hashMap6.get("translationX");
            }
            HashMap hashMap7 = rVar.f669z;
            if (hashMap7 == null) {
                fVar2 = null;
            } else {
                fVar2 = (C0036f) hashMap7.get("translationY");
            }
            HashMap hashMap8 = rVar.f669z;
            if (hashMap8 == null) {
                fVar3 = null;
            } else {
                fVar3 = (C0036f) hashMap8.get("rotation");
            }
            HashMap hashMap9 = rVar.f669z;
            if (hashMap9 == null) {
                fVar4 = null;
            } else {
                fVar4 = (C0036f) hashMap9.get("scaleX");
            }
            HashMap hashMap10 = rVar.f669z;
            if (hashMap10 == null) {
                fVar5 = null;
            } else {
                fVar5 = (C0036f) hashMap10.get("scaleY");
            }
            C0772E e2 = new C0772E();
            e2.clear();
            e2.setRotationVelocity(uVar3, a3);
            e2.setTranslationVelocity(uVar, uVar2, a3);
            e2.setScaleVelocity(uVar4, uVar5, a3);
            e2.setRotationVelocity((k) fVar3, a3);
            e2.setTranslationVelocity((k) fVar, (k) fVar2, a3);
            e2.setScaleVelocity((k) fVar4, (k) fVar5, a3);
            int i5 = height;
            C0775b bVar = rVar.f654k;
            if (bVar != null) {
                double[] dArr2 = rVar.f659p;
                if (dArr2.length > 0) {
                    double d3 = (double) a3;
                    bVar.getPos(d3, dArr2);
                    rVar.f654k.getSlope(d3, rVar.f660q);
                    int[] iArr = rVar.f658o;
                    double[] dArr3 = rVar.f660q;
                    double[] dArr4 = rVar.f659p;
                    rVar.f650f.getClass();
                    I.e(f2, f3, fArr, iArr, dArr3, dArr4);
                }
                C0772E e3 = e2;
                e3.applyTransform(f2, f3, i4, i5, fArr);
            } else if (rVar.f653j != null) {
                double a4 = (double) rVar.a(a3, fArr3);
                rVar.f653j[0].getSlope(a4, rVar.f660q);
                rVar.f653j[0].getPos(a4, rVar.f659p);
                float f8 = fArr3[0];
                int i6 = 0;
                while (true) {
                    dArr = rVar.f660q;
                    if (i6 >= dArr.length) {
                        break;
                    }
                    dArr[i6] = dArr[i6] * ((double) f8);
                    i6++;
                }
                int[] iArr2 = rVar.f658o;
                double[] dArr5 = rVar.f659p;
                rVar.f650f.getClass();
                float f9 = f2;
                float f10 = f3;
                float[] fArr4 = fArr;
                I.e(f9, f10, fArr4, iArr2, dArr, dArr5);
                float[] fArr5 = fArr4;
                float f11 = f10;
                float f12 = f9;
                C0772E e4 = e2;
                e4.applyTransform(f12, f11, i4, i5, fArr5);
            } else {
                int i7 = i5;
                I i8 = rVar.f651g;
                float f13 = i8.f396e;
                I i9 = rVar.f650f;
                float f14 = f13 - i9.f396e;
                float f15 = i8.f397f - i9.f397f;
                float f16 = f15 + (i8.h - i9.h);
                fArr[0] = ((f14 + (i8.f398g - i9.f398g)) * f2) + ((1.0f - f2) * f14);
                fArr[1] = (f16 * f3) + ((1.0f - f3) * f15);
                e2.clear();
                e2.setRotationVelocity(uVar3, a3);
                e2.setTranslationVelocity(uVar, uVar2, a3);
                e2.setScaleVelocity(uVar4, uVar5, a3);
                e2.setRotationVelocity((k) fVar3, a3);
                e2.setTranslationVelocity((k) fVar, (k) fVar2, a3);
                e2.setScaleVelocity((k) fVar4, (k) fVar5, a3);
                fArr2 = fArr;
                C0772E e5 = e2;
                e5.applyTransform(f2, f3, i4, i5, fArr2);
            }
            fArr2 = fArr;
        } else {
            fArr2 = fArr;
            f4 = f7;
            c4 = 1;
            c3 = 0;
            rVar.b(f6, f2, f3, fArr2);
        }
        if (i3 < 2) {
            fArr2[c3] = fArr2[c3] * f4;
            fArr2[c4] = fArr2[c4] * f4;
        }
    }

    public void jumpToState(int i2) {
        if (!isAttachedToWindow()) {
            this.f385x = i2;
        }
        if (this.f383w == i2) {
            setProgress(0.0f);
        } else if (this.f387y == i2) {
            setProgress(1.0f);
        } else {
            setTransition(i2, i2);
        }
    }

    public final void l(float f2) {
        J j2 = this.f375s;
        if (j2 != null) {
            float f3 = this.f333G;
            float f4 = this.f331F;
            if (f3 != f4 && this.f339J) {
                this.f333G = f4;
            }
            float f5 = this.f333G;
            if (f5 != f2) {
                this.f348O = false;
                this.f337I = f2;
                this.f329E = ((float) j2.c()) / 1000.0f;
                setProgress(this.f337I);
                this.f377t = null;
                this.f379u = this.f375s.f();
                this.f339J = false;
                this.f327D = getNanoTime();
                this.f341K = true;
                this.f331F = f5;
                this.f333G = f5;
                invalidate();
            }
        }
    }

    public void loadLayoutDescription(int i2) {
        int i3;
        J.a aVar;
        if (i2 != 0) {
            try {
                J j2 = new J(getContext(), this, i2);
                this.f375s = j2;
                int i4 = -1;
                if (this.f385x == -1) {
                    this.f385x = j2.h();
                    this.f383w = this.f375s.h();
                    J.a aVar2 = this.f375s.f411c;
                    if (aVar2 != null) {
                        i4 = aVar2.f430c;
                    }
                    this.f387y = i4;
                }
                if (isAttachedToWindow()) {
                    Display display = getDisplay();
                    if (display == null) {
                        i3 = 0;
                    } else {
                        i3 = display.getRotation();
                    }
                    this.f330E0 = i3;
                    J j3 = this.f375s;
                    if (j3 != null) {
                        androidx.constraintlayout.widget.g b3 = j3.b(this.f385x);
                        this.f375s.o(this);
                        if (b3 != null) {
                            b3.applyTo(this);
                        }
                        this.f383w = this.f385x;
                    }
                    v();
                    E e2 = this.f382v0;
                    if (e2 == null) {
                        J j4 = this.f375s;
                        if (j4 != null && (aVar = j4.f411c) != null && aVar.f440n == 4) {
                            transitionToEnd();
                            setState(G.f316b);
                            setState(G.f317c);
                        }
                    } else if (this.f334G0) {
                        post(new v(this));
                    } else {
                        e2.a();
                    }
                } else {
                    this.f375s = null;
                }
            } catch (Exception e3) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e3);
            } catch (Exception e4) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e4);
            }
        } else {
            this.f375s = null;
        }
    }

    public final void m(boolean z2) {
        float f2;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            r rVar = (r) this.f325C.get(getChildAt(i2));
            if (rVar != null && "button".equals(C0039b.d(rVar.f646b)) && rVar.f637A != null) {
                int i3 = 0;
                while (true) {
                    C0052o[] oVarArr = rVar.f637A;
                    if (i3 >= oVarArr.length) {
                        break;
                    }
                    C0052o oVar = oVarArr[i3];
                    if (z2) {
                        f2 = -100.0f;
                    } else {
                        f2 = 100.0f;
                    }
                    oVar.conditionallyFire(f2, rVar.f646b);
                    i3++;
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:109:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0223  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0123 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0178  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(boolean r22) {
        /*
            r21 = this;
            r0 = r21
            long r1 = r0.f335H
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0010
            long r1 = r0.getNanoTime()
            r0.f335H = r1
        L_0x0010:
            float r1 = r0.f333G
            r2 = -1
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            int r5 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x0020
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x0020
            r0.f385x = r2
        L_0x0020:
            boolean r5 = r0.f359c0
            r6 = 1
            r7 = 0
            if (r5 != 0) goto L_0x0037
            boolean r5 = r0.f341K
            if (r5 == 0) goto L_0x0033
            if (r22 != 0) goto L_0x0037
            float r5 = r0.f337I
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x0033
            goto L_0x0037
        L_0x0033:
            r20 = 1065353216(0x3f800000, float:1.0)
            goto L_0x023f
        L_0x0037:
            float r5 = r0.f337I
            float r5 = r5 - r1
            float r1 = java.lang.Math.signum(r5)
            long r8 = r0.getNanoTime()
            C.u r5 = r0.f377t
            boolean r10 = r5 instanceof C.u
            r11 = 814313567(0x3089705f, float:1.0E-9)
            if (r10 != 0) goto L_0x0058
            long r12 = r0.f335H
            long r12 = r8 - r12
            float r10 = (float) r12
            float r10 = r10 * r1
            float r10 = r10 * r11
            float r12 = r0.f329E
            float r10 = r10 / r12
            goto L_0x0059
        L_0x0058:
            r10 = 0
        L_0x0059:
            float r12 = r0.f333G
            float r12 = r12 + r10
            boolean r13 = r0.f339J
            if (r13 == 0) goto L_0x0062
            float r12 = r0.f337I
        L_0x0062:
            int r13 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r13 <= 0) goto L_0x006c
            float r14 = r0.f337I
            int r14 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r14 >= 0) goto L_0x0076
        L_0x006c:
            int r14 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r14 > 0) goto L_0x007c
            float r14 = r0.f337I
            int r14 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r14 > 0) goto L_0x007c
        L_0x0076:
            float r12 = r0.f337I
            r0.f341K = r7
            r14 = 1
            goto L_0x007d
        L_0x007c:
            r14 = 0
        L_0x007d:
            r0.f333G = r12
            r0.f331F = r12
            r0.f335H = r8
            r15 = 925353388(0x3727c5ac, float:1.0E-5)
            if (r5 == 0) goto L_0x010d
            if (r14 != 0) goto L_0x010d
            boolean r14 = r0.f348O
            if (r14 == 0) goto L_0x00ee
            r22 = 814313567(0x3089705f, float:1.0E-9)
            long r11 = r0.f327D
            long r11 = r8 - r11
            float r10 = (float) r11
            float r10 = r10 * r22
            float r5 = r5.getInterpolation(r10)
            C.u r10 = r0.f377t
            B.b r11 = r0.f349P
            r12 = 2
            if (r10 != r11) goto L_0x00af
            x.x r10 = r11.f252c
            boolean r10 = r10.a()
            if (r10 == 0) goto L_0x00ad
            r10 = 2
            goto L_0x00b0
        L_0x00ad:
            r10 = 1
            goto L_0x00b0
        L_0x00af:
            r10 = 0
        L_0x00b0:
            r0.f333G = r5
            r0.f335H = r8
            C.u r8 = r0.f377t
            boolean r9 = r8 instanceof C.u
            if (r9 == 0) goto L_0x00ec
            float r8 = r8.a()
            r0.f381v = r8
            float r9 = java.lang.Math.abs(r8)
            float r11 = r0.f329E
            float r9 = r9 * r11
            int r9 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r9 > 0) goto L_0x00d0
            if (r10 != r12) goto L_0x00d0
            r0.f341K = r7
        L_0x00d0:
            int r9 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r9 <= 0) goto L_0x00de
            int r9 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r9 < 0) goto L_0x00de
            r0.f333G = r3
            r0.f341K = r7
            r5 = 1065353216(0x3f800000, float:1.0)
        L_0x00de:
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x00ec
            int r8 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r8 > 0) goto L_0x00ec
            r0.f333G = r4
            r0.f341K = r7
            r12 = 0
            goto L_0x0110
        L_0x00ec:
            r12 = r5
            goto L_0x0110
        L_0x00ee:
            float r5 = r5.getInterpolation(r12)
            C.u r8 = r0.f377t
            boolean r9 = r8 instanceof C.u
            if (r9 == 0) goto L_0x00ff
            float r8 = r8.a()
            r0.f381v = r8
            goto L_0x010a
        L_0x00ff:
            float r12 = r12 + r10
            float r8 = r8.getInterpolation(r12)
            float r8 = r8 - r5
            float r8 = r8 * r1
            float r8 = r8 / r10
            r0.f381v = r8
        L_0x010a:
            r12 = r5
        L_0x010b:
            r10 = 0
            goto L_0x0110
        L_0x010d:
            r0.f381v = r10
            goto L_0x010b
        L_0x0110:
            float r5 = r0.f381v
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r5 <= 0) goto L_0x011f
            C.G r5 = C.G.f317c
            r0.setState(r5)
        L_0x011f:
            C.G r5 = C.G.f318d
            if (r10 == r6) goto L_0x0146
            if (r13 <= 0) goto L_0x012b
            float r8 = r0.f337I
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0135
        L_0x012b:
            int r8 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r8 > 0) goto L_0x0139
            float r8 = r0.f337I
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 > 0) goto L_0x0139
        L_0x0135:
            float r12 = r0.f337I
            r0.f341K = r7
        L_0x0139:
            int r8 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r8 >= 0) goto L_0x0141
            int r8 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r8 > 0) goto L_0x0146
        L_0x0141:
            r0.f341K = r7
            r0.setState(r5)
        L_0x0146:
            int r8 = r0.getChildCount()
            r0.f359c0 = r7
            long r16 = r0.getNanoTime()
            r0.f376s0 = r12
            android.view.animation.Interpolator r9 = r0.f379u
            if (r9 != 0) goto L_0x0158
            r15 = r12
            goto L_0x015d
        L_0x0158:
            float r9 = r9.getInterpolation(r12)
            r15 = r9
        L_0x015d:
            android.view.animation.Interpolator r9 = r0.f379u
            if (r9 == 0) goto L_0x0175
            float r10 = r0.f329E
            float r10 = r1 / r10
            float r10 = r10 + r12
            float r9 = r9.getInterpolation(r10)
            r0.f381v = r9
            android.view.animation.Interpolator r10 = r0.f379u
            float r10 = r10.getInterpolation(r12)
            float r9 = r9 - r10
            r0.f381v = r9
        L_0x0175:
            r9 = 0
        L_0x0176:
            if (r9 >= r8) goto L_0x01a0
            android.view.View r10 = r0.getChildAt(r9)
            java.util.HashMap r11 = r0.f325C
            java.lang.Object r11 = r11.get(r10)
            r14 = r11
            C.r r14 = (C.r) r14
            if (r14 == 0) goto L_0x0199
            boolean r11 = r0.f359c0
            r20 = 1065353216(0x3f800000, float:1.0)
            x.h r3 = r0.f378t0
            r19 = r3
            r18 = r10
            boolean r3 = r14.d(r15, r16, r18, r19)
            r3 = r3 | r11
            r0.f359c0 = r3
            goto L_0x019b
        L_0x0199:
            r20 = 1065353216(0x3f800000, float:1.0)
        L_0x019b:
            int r9 = r9 + 1
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0176
        L_0x01a0:
            r20 = 1065353216(0x3f800000, float:1.0)
            if (r13 <= 0) goto L_0x01aa
            float r3 = r0.f337I
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x01b4
        L_0x01aa:
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x01b6
            float r3 = r0.f337I
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x01b6
        L_0x01b4:
            r3 = 1
            goto L_0x01b7
        L_0x01b6:
            r3 = 0
        L_0x01b7:
            boolean r8 = r0.f359c0
            if (r8 != 0) goto L_0x01c4
            boolean r8 = r0.f341K
            if (r8 != 0) goto L_0x01c4
            if (r3 == 0) goto L_0x01c4
            r0.setState(r5)
        L_0x01c4:
            boolean r8 = r0.f368l0
            if (r8 == 0) goto L_0x01cb
            r0.requestLayout()
        L_0x01cb:
            boolean r8 = r0.f359c0
            r3 = r3 ^ r6
            r3 = r3 | r8
            r0.f359c0 = r3
            int r3 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x01ec
            int r3 = r0.f383w
            if (r3 == r2) goto L_0x01ec
            int r2 = r0.f385x
            if (r2 == r3) goto L_0x01ec
            r0.f385x = r3
            C.J r2 = r0.f375s
            androidx.constraintlayout.widget.g r2 = r2.b(r3)
            r2.applyCustomAttributes(r0)
            r0.setState(r5)
            r7 = 1
        L_0x01ec:
            double r2 = (double) r12
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0208
            int r2 = r0.f385x
            int r3 = r0.f387y
            if (r2 == r3) goto L_0x0208
            r0.f385x = r3
            C.J r2 = r0.f375s
            androidx.constraintlayout.widget.g r2 = r2.b(r3)
            r2.applyCustomAttributes(r0)
            r0.setState(r5)
            r7 = 1
        L_0x0208:
            boolean r2 = r0.f359c0
            if (r2 != 0) goto L_0x0223
            boolean r2 = r0.f341K
            if (r2 == 0) goto L_0x0211
            goto L_0x0223
        L_0x0211:
            if (r13 <= 0) goto L_0x0217
            int r2 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r2 == 0) goto L_0x021f
        L_0x0217:
            int r2 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x0226
            int r2 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x0226
        L_0x021f:
            r0.setState(r5)
            goto L_0x0226
        L_0x0223:
            r0.invalidate()
        L_0x0226:
            boolean r2 = r0.f359c0
            if (r2 != 0) goto L_0x023f
            boolean r2 = r0.f341K
            if (r2 != 0) goto L_0x023f
            if (r13 <= 0) goto L_0x0234
            int r2 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r2 == 0) goto L_0x023c
        L_0x0234:
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x023f
            int r1 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r1 != 0) goto L_0x023f
        L_0x023c:
            r0.v()
        L_0x023f:
            float r1 = r0.f333G
            int r2 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r2 < 0) goto L_0x0251
            int r1 = r0.f385x
            int r2 = r0.f387y
            if (r1 == r2) goto L_0x024c
            goto L_0x024d
        L_0x024c:
            r6 = r7
        L_0x024d:
            r0.f385x = r2
        L_0x024f:
            r7 = r6
            goto L_0x0260
        L_0x0251:
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 > 0) goto L_0x0260
            int r1 = r0.f385x
            int r2 = r0.f383w
            if (r1 == r2) goto L_0x025c
            goto L_0x025d
        L_0x025c:
            r6 = r7
        L_0x025d:
            r0.f385x = r2
            goto L_0x024f
        L_0x0260:
            boolean r1 = r0.f340J0
            r1 = r1 | r7
            r0.f340J0 = r1
            if (r7 == 0) goto L_0x026e
            boolean r1 = r0.f380u0
            if (r1 != 0) goto L_0x026e
            r0.requestLayout()
        L_0x026e:
            float r1 = r0.f333G
            r0.f331F = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.H.n(boolean):void");
    }

    public final void o() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f343L != null || ((copyOnWriteArrayList = this.f362f0) != null && !copyOnWriteArrayList.isEmpty())) && this.f367k0 != this.f331F) {
            if (this.f366j0 != -1) {
                F f2 = this.f343L;
                if (f2 != null) {
                    f2.onTransitionStarted(this, this.f383w, this.f387y);
                }
                CopyOnWriteArrayList copyOnWriteArrayList2 = this.f362f0;
                if (copyOnWriteArrayList2 != null) {
                    Iterator it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        ((F) it.next()).onTransitionStarted(this, this.f383w, this.f387y);
                    }
                }
            }
            this.f366j0 = -1;
            float f3 = this.f331F;
            this.f367k0 = f3;
            F f4 = this.f343L;
            if (f4 != null) {
                f4.onTransitionChange(this, this.f383w, this.f387y, f3);
            }
            CopyOnWriteArrayList copyOnWriteArrayList3 = this.f362f0;
            if (copyOnWriteArrayList3 != null) {
                Iterator it2 = copyOnWriteArrayList3.iterator();
                while (it2.hasNext()) {
                    ((F) it2.next()).onTransitionChange(this, this.f383w, this.f387y, this.f331F);
                }
            }
        }
    }

    public final void onAttachedToWindow() {
        J.a aVar;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f330E0 = display.getRotation();
        }
        J j2 = this.f375s;
        if (!(j2 == null || (i2 = this.f385x) == -1)) {
            androidx.constraintlayout.widget.g b3 = j2.b(i2);
            this.f375s.o(this);
            if (b3 != null) {
                b3.applyTo(this);
            }
            this.f383w = this.f385x;
        }
        v();
        E e2 = this.f382v0;
        if (e2 == null) {
            J j3 = this.f375s;
            if (j3 != null && (aVar = j3.f411c) != null && aVar.f440n == 4) {
                transitionToEnd();
                setState(G.f316b);
                setState(G.f317c);
            }
        } else if (this.f334G0) {
            post(new y(this));
        } else {
            e2.a();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0014, code lost:
        r4 = r6.f522a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = 1
            C.J r2 = r0.f375s
            if (r2 == 0) goto L_0x000b
            boolean r4 = r0.f323B
            if (r4 != 0) goto L_0x000f
        L_0x000b:
            r16 = 0
            goto L_0x0178
        L_0x000f:
            C.T r6 = r2.f425r
            r2 = -1
            if (r6 == 0) goto L_0x00e6
            C.H r4 = r6.f522a
            int r8 = r4.getCurrentState()
            if (r8 != r2) goto L_0x001e
            goto L_0x00e6
        L_0x001e:
            java.util.HashSet r5 = r6.f524c
            java.util.ArrayList r7 = r6.f523b
            if (r5 != 0) goto L_0x0056
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r6.f524c = r5
            java.util.Iterator r5 = r7.iterator()
        L_0x002f:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x0056
            java.lang.Object r9 = r5.next()
            C.Q r9 = (C.Q) r9
            int r10 = r4.getChildCount()
            r11 = 0
        L_0x0040:
            if (r11 >= r10) goto L_0x002f
            android.view.View r12 = r4.getChildAt(r11)
            boolean r13 = r9.c(r12)
            if (r13 == 0) goto L_0x0054
            r12.getId()
            java.util.HashSet r13 = r6.f524c
            r13.add(r12)
        L_0x0054:
            int r11 = r11 + r1
            goto L_0x0040
        L_0x0056:
            float r11 = r18.getX()
            float r12 = r18.getY()
            android.graphics.Rect r13 = new android.graphics.Rect
            r13.<init>()
            int r14 = r18.getAction()
            java.util.ArrayList r5 = r6.f526e
            if (r5 == 0) goto L_0x0087
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0087
            java.util.ArrayList r5 = r6.f526e
            java.util.Iterator r5 = r5.iterator()
        L_0x0077:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x0087
            java.lang.Object r9 = r5.next()
            C.P r9 = (C.P) r9
            r9.reactTo(r14, r11, r12)
            goto L_0x0077
        L_0x0087:
            if (r14 == 0) goto L_0x008c
            if (r14 == r1) goto L_0x008c
            goto L_0x00e6
        L_0x008c:
            androidx.constraintlayout.widget.g r9 = r4.r(r8)
            java.util.Iterator r4 = r7.iterator()
        L_0x0094:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00e6
            java.lang.Object r5 = r4.next()
            C.Q r5 = (C.Q) r5
            int r7 = r5.f497b
            if (r7 != r1) goto L_0x00aa
            if (r14 != 0) goto L_0x00a7
            goto L_0x00b5
        L_0x00a7:
            r16 = 0
            goto L_0x0094
        L_0x00aa:
            r10 = 2
            if (r7 != r10) goto L_0x00b0
            if (r14 != r1) goto L_0x00a7
            goto L_0x00b5
        L_0x00b0:
            r10 = 3
            if (r7 != r10) goto L_0x00a7
            if (r14 != 0) goto L_0x00a7
        L_0x00b5:
            java.util.HashSet r7 = r6.f524c
            java.util.Iterator r15 = r7.iterator()
        L_0x00bb:
            boolean r7 = r15.hasNext()
            if (r7 == 0) goto L_0x00a7
            java.lang.Object r7 = r15.next()
            android.view.View r7 = (android.view.View) r7
            boolean r10 = r5.c(r7)
            if (r10 != 0) goto L_0x00ce
            goto L_0x00bb
        L_0x00ce:
            r7.getHitRect(r13)
            int r10 = (int) r11
            r16 = 0
            int r3 = (int) r12
            boolean r3 = r13.contains(r10, r3)
            if (r3 == 0) goto L_0x00bb
            r3 = r7
            C.H r7 = r6.f522a
            android.view.View[] r10 = new android.view.View[r1]
            r10[r16] = r3
            r5.a(r6, r7, r8, r9, r10)
            goto L_0x00bb
        L_0x00e6:
            r16 = 0
            C.J r1 = r0.f375s
            C.J$a r1 = r1.f411c
            if (r1 == 0) goto L_0x0178
            boolean r3 = r1.f441o
            if (r3 != 0) goto L_0x0178
            C.N r1 = r1.f438l
            if (r1 == 0) goto L_0x0178
            int r3 = r18.getAction()
            if (r3 != 0) goto L_0x0116
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            android.graphics.RectF r3 = r1.b(r0, r3)
            if (r3 == 0) goto L_0x0116
            float r4 = r18.getX()
            float r5 = r18.getY()
            boolean r3 = r3.contains(r4, r5)
            if (r3 != 0) goto L_0x0116
            goto L_0x0178
        L_0x0116:
            int r1 = r1.f460e
            if (r1 == r2) goto L_0x0178
            android.view.View r2 = r0.f344L0
            if (r2 == 0) goto L_0x0124
            int r2 = r2.getId()
            if (r2 == r1) goto L_0x012a
        L_0x0124:
            android.view.View r1 = r0.findViewById(r1)
            r0.f344L0 = r1
        L_0x012a:
            android.view.View r1 = r0.f344L0
            if (r1 == 0) goto L_0x0178
            android.graphics.RectF r2 = r0.f342K0
            int r1 = r1.getLeft()
            float r1 = (float) r1
            android.view.View r3 = r0.f344L0
            int r3 = r3.getTop()
            float r3 = (float) r3
            android.view.View r4 = r0.f344L0
            int r4 = r4.getRight()
            float r4 = (float) r4
            android.view.View r5 = r0.f344L0
            int r5 = r5.getBottom()
            float r5 = (float) r5
            r2.set(r1, r3, r4, r5)
            float r1 = r18.getX()
            float r3 = r18.getY()
            boolean r1 = r2.contains(r1, r3)
            if (r1 == 0) goto L_0x0178
            android.view.View r1 = r0.f344L0
            int r1 = r1.getLeft()
            float r1 = (float) r1
            android.view.View r2 = r0.f344L0
            int r2 = r2.getTop()
            float r2 = (float) r2
            android.view.View r3 = r0.f344L0
            r4 = r18
            boolean r1 = r0.s(r1, r2, r3, r4)
            if (r1 != 0) goto L_0x0178
            boolean r1 = r17.onTouchEvent(r18)
            return r1
        L_0x0178:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: C.H.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        H h;
        this.f380u0 = true;
        try {
            if (this.f375s == null) {
                super.onLayout(z2, i2, i3, i4, i5);
                this.f380u0 = false;
                return;
            }
            h = this;
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            try {
                if (h.f352S == i6) {
                    if (h.f353T != i7) {
                    }
                    h.f352S = i6;
                    h.f353T = i7;
                    h.f380u0 = false;
                }
                rebuildScene();
                n(true);
                h.f352S = i6;
                h.f353T = i7;
                h.f380u0 = false;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                h.f380u0 = false;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            h = this;
            Throwable th22 = th;
            h.f380u0 = false;
            throw th22;
        }
    }

    public final void onMeasure(int i2, int i3) {
        boolean z2;
        int i4;
        boolean z3;
        float f2;
        int i5 = i2;
        int i6 = i3;
        if (this.f375s == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z4 = true;
        if (this.f389z == i5 && this.f321A == i6) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.f340J0) {
            this.f340J0 = false;
            v();
            w();
            z2 = true;
        }
        if (this.h) {
            z2 = true;
        }
        this.f389z = i5;
        this.f321A = i6;
        int h = this.f375s.h();
        J.a aVar = this.f375s.f411c;
        if (aVar == null) {
            i4 = -1;
        } else {
            i4 = aVar.f430c;
        }
        h hVar = this.f2631c;
        B b3 = this.f338I0;
        if ((!z2 && h == b3.f305e && i4 == b3.f306f) || this.f383w == -1) {
            if (z2) {
                super.onMeasure(i2, i3);
            }
            z3 = true;
        } else {
            super.onMeasure(i2, i3);
            b3.d(this.f375s.b(h), this.f375s.b(i4));
            b3.reEvaluateState();
            b3.setMeasuredId(h, i4);
            z3 = false;
        }
        if (this.f368l0 || z3) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int k2 = hVar.k() + getPaddingRight() + getPaddingLeft();
            int f3 = hVar.f() + paddingBottom;
            int i7 = this.f373q0;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                int i8 = this.f369m0;
                k2 = (int) ((this.f376s0 * ((float) (this.f371o0 - i8))) + ((float) i8));
                requestLayout();
            }
            int i9 = this.f374r0;
            if (i9 == Integer.MIN_VALUE || i9 == 0) {
                int i10 = this.f370n0;
                f3 = (int) ((this.f376s0 * ((float) (this.f372p0 - i10))) + ((float) i10));
                requestLayout();
            }
            setMeasuredDimension(k2, f3);
        }
        float signum = Math.signum(this.f337I - this.f333G);
        long nanoTime = getNanoTime();
        u uVar = this.f377t;
        if (!(uVar instanceof C0032b)) {
            f2 = ((((float) (nanoTime - this.f335H)) * signum) * 1.0E-9f) / this.f329E;
        } else {
            f2 = 0.0f;
        }
        float f4 = this.f333G + f2;
        if (this.f339J) {
            f4 = this.f337I;
        }
        int i11 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i11 <= 0 || f4 < this.f337I) && (signum > 0.0f || f4 > this.f337I)) {
            z4 = false;
        } else {
            f4 = this.f337I;
        }
        if (uVar != null && !z4) {
            if (this.f348O) {
                f4 = uVar.getInterpolation(((float) (nanoTime - this.f327D)) * 1.0E-9f);
            } else {
                f4 = uVar.getInterpolation(f4);
            }
        }
        if ((i11 > 0 && f4 >= this.f337I) || (signum <= 0.0f && f4 <= this.f337I)) {
            f4 = this.f337I;
        }
        this.f376s0 = f4;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.f379u;
        if (interpolator != null) {
            f4 = interpolator.getInterpolation(f4);
        }
        float f5 = f4;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            r rVar = (r) this.f325C.get(childAt);
            if (rVar != null) {
                rVar.d(f5, nanoTime2, childAt, this.f378t0);
            }
        }
        if (this.f368l0) {
            requestLayout();
        }
    }

    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        return false;
    }

    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        J.a aVar;
        boolean z2;
        boolean z3;
        float f2;
        N n2;
        float f3;
        float f4;
        N n3;
        N n4;
        N n5;
        int i5;
        View view2 = view;
        int i6 = i2;
        int i7 = i3;
        J j2 = this.f375s;
        if (j2 != null && (aVar = j2.f411c) != null && !(z2 = aVar.f441o)) {
            int i8 = -1;
            if (z2 || (n5 = aVar.f438l) == null || (i5 = n5.f460e) == -1 || view2.getId() == i5) {
                J.a aVar2 = j2.f411c;
                if (aVar2 == null || (n4 = aVar2.f438l) == null) {
                    z3 = false;
                } else {
                    z3 = n4.f475u;
                }
                if (z3) {
                    N n6 = aVar.f438l;
                    if (!(n6 == null || (n6.f477w & 4) == 0)) {
                        i8 = i7;
                    }
                    float f5 = this.f331F;
                    if ((f5 == 1.0f || f5 == 0.0f) && view2.canScrollVertically(i8)) {
                        return;
                    }
                }
                N n7 = aVar.f438l;
                if (n7 == null || (n7.f477w & 1) == 0) {
                    f2 = 0.0f;
                } else {
                    float f6 = (float) i6;
                    float f7 = (float) i7;
                    J.a aVar3 = j2.f411c;
                    if (aVar3 == null || (n3 = aVar3.f438l) == null) {
                        f2 = 0.0f;
                        f4 = 0.0f;
                    } else {
                        float progress = n3.f472r.getProgress();
                        int i9 = n3.f459d;
                        float f8 = n3.h;
                        float f9 = n3.f462g;
                        f2 = 0.0f;
                        float f10 = f9;
                        float f11 = f8;
                        n3.f472r.q(i9, progress, f11, f10, n3.f468n);
                        float f12 = n3.f465k;
                        float[] fArr = n3.f468n;
                        if (f12 != 0.0f) {
                            if (fArr[0] == 0.0f) {
                                fArr[0] = 1.0E-7f;
                            }
                            f4 = (f6 * f12) / fArr[0];
                        } else {
                            if (fArr[1] == 0.0f) {
                                fArr[1] = 1.0E-7f;
                            }
                            f4 = (f7 * n3.f466l) / fArr[1];
                        }
                    }
                    float f13 = this.f333G;
                    if ((f13 <= f2 && f4 < f2) || (f13 >= 1.0f && f4 > f2)) {
                        view2.setNestedScrollingEnabled(false);
                        view2.post(new x(view2));
                        return;
                    }
                }
                float f14 = this.f331F;
                long nanoTime = getNanoTime();
                float f15 = (float) i6;
                this.f355V = f15;
                float f16 = (float) i7;
                this.f356W = f16;
                this.f358b0 = (float) (((double) (nanoTime - this.f357a0)) * 1.0E-9d);
                this.f357a0 = nanoTime;
                J.a aVar4 = j2.f411c;
                if (!(aVar4 == null || (n2 = aVar4.f438l) == null)) {
                    H h = n2.f472r;
                    float progress2 = h.getProgress();
                    if (!n2.f467m) {
                        n2.f467m = true;
                        h.setProgress(progress2);
                    }
                    n2.f472r.q(n2.f459d, progress2, n2.h, n2.f462g, n2.f468n);
                    float f17 = n2.f465k;
                    float[] fArr2 = n2.f468n;
                    if (((double) Math.abs((n2.f466l * fArr2[1]) + (f17 * fArr2[0]))) < 0.01d) {
                        fArr2[0] = 0.01f;
                        fArr2[1] = 0.01f;
                    }
                    float f18 = n2.f465k;
                    if (f18 != f2) {
                        f3 = (f15 * f18) / fArr2[0];
                    } else {
                        f3 = (f16 * n2.f466l) / fArr2[1];
                    }
                    float max = Math.max(Math.min(progress2 + f3, 1.0f), 0.0f);
                    if (max != h.getProgress()) {
                        h.setProgress(max);
                    }
                }
                if (f14 != this.f331F) {
                    iArr[0] = i6;
                    iArr[1] = i7;
                }
                n(false);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.f354U = true;
                }
            }
        }
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (!(!this.f354U && i2 == 0 && i3 == 0)) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.f354U = false;
    }

    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        this.f357a0 = getNanoTime();
        this.f358b0 = 0.0f;
        this.f355V = 0.0f;
        this.f356W = 0.0f;
    }

    public void onRtlPropertiesChanged(int i2) {
        J j2 = this.f375s;
        if (j2 != null) {
            j2.setRtl(f());
        }
    }

    public void onStopNestedScroll(View view, int i2) {
        N n2;
        float f2;
        int i3;
        J j2 = this.f375s;
        if (j2 != null) {
            float f3 = this.f358b0;
            float f4 = 0.0f;
            if (f3 != 0.0f) {
                float f5 = this.f355V / f3;
                float f6 = this.f356W / f3;
                J.a aVar = j2.f411c;
                if (aVar != null && (n2 = aVar.f438l) != null) {
                    n2.f467m = false;
                    H h = n2.f472r;
                    float progress = h.getProgress();
                    n2.f472r.q(n2.f459d, progress, n2.h, n2.f462g, n2.f468n);
                    float f7 = n2.f465k;
                    float[] fArr = n2.f468n;
                    float f8 = fArr[0];
                    float f9 = n2.f466l;
                    float f10 = fArr[1];
                    if (f7 != 0.0f) {
                        f2 = (f5 * f7) / f8;
                    } else {
                        f2 = (f6 * f9) / f10;
                    }
                    if (!Float.isNaN(f2)) {
                        progress += f2 / 3.0f;
                    }
                    if (progress != 0.0f && progress != 1.0f && (i3 = n2.f458c) != 3) {
                        if (((double) progress) >= 0.5d) {
                            f4 = 1.0f;
                        }
                        h.touchAnimateTo(i3, f4, f2);
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v48, resolved type: C.J$a} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0484  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x04a8  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x04c7  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x04d7  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x04e9  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x053a  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x079b  */
    /* JADX WARNING: Removed duplicated region for block: B:324:0x07a0 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r36) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            C.J r2 = r0.f375s
            if (r2 == 0) goto L_0x07a3
            boolean r3 = r0.f323B
            if (r3 == 0) goto L_0x07a3
            boolean r2 = r2.q()
            if (r2 == 0) goto L_0x07a3
            C.J r2 = r0.f375s
            C.J$a r3 = r2.f411c
            if (r3 == 0) goto L_0x0021
            boolean r3 = r3.f441o
            if (r3 == 0) goto L_0x0021
            boolean r1 = super.onTouchEvent(r36)
            return r1
        L_0x0021:
            int r3 = r0.getCurrentState()
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>()
            C.D r5 = r2.f423p
            C.H r6 = r2.f409a
            if (r5 != 0) goto L_0x003d
            r6.getClass()
            C.D r5 = C.D.f308b
            android.view.VelocityTracker r7 = android.view.VelocityTracker.obtain()
            r5.f309a = r7
            r2.f423p = r5
        L_0x003d:
            C.D r5 = r2.f423p
            r5.addMovement(r1)
            r8 = 2
            r10 = -1
            if (r3 == r10) goto L_0x01e6
            int r12 = r1.getAction()
            if (r12 == 0) goto L_0x017e
            if (r12 == r8) goto L_0x0050
            goto L_0x01e6
        L_0x0050:
            boolean r12 = r2.f421n
            if (r12 == 0) goto L_0x0056
            goto L_0x01e6
        L_0x0056:
            float r12 = r1.getRawY()
            float r13 = r2.f427t
            float r12 = r12 - r13
            float r13 = r1.getRawX()
            float r14 = r2.f426s
            float r13 = r13 - r14
            double r14 = (double) r13
            r16 = 0
            int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r18 != 0) goto L_0x0070
            double r14 = (double) r12
            int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r18 == 0) goto L_0x0791
        L_0x0070:
            android.view.MotionEvent r14 = r2.f420m
            if (r14 != 0) goto L_0x0076
            goto L_0x0791
        L_0x0076:
            if (r3 == r10) goto L_0x0146
            java.util.ArrayList r15 = r2.i(r3)
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>()
            java.util.Iterator r15 = r15.iterator()
            r17 = 0
            r18 = 0
        L_0x0089:
            boolean r19 = r15.hasNext()
            if (r19 == 0) goto L_0x0143
            java.lang.Object r19 = r15.next()
            r10 = r19
            C.J$a r10 = (C.J.a) r10
            boolean r8 = r10.f441o
            if (r8 == 0) goto L_0x009c
            goto L_0x00d2
        L_0x009c:
            C.N r8 = r10.f438l
            if (r8 == 0) goto L_0x0136
            boolean r7 = r2.f424q
            r8.setRTL(r7)
            C.N r7 = r10.f438l
            android.graphics.RectF r7 = r7.b(r6, r5)
            if (r7 == 0) goto L_0x00bc
            float r8 = r14.getX()
            float r9 = r14.getY()
            boolean r7 = r7.contains(r8, r9)
            if (r7 != 0) goto L_0x00bc
            goto L_0x00d2
        L_0x00bc:
            C.N r7 = r10.f438l
            android.graphics.RectF r7 = r7.a(r6, r5)
            if (r7 == 0) goto L_0x00d5
            float r8 = r14.getX()
            float r9 = r14.getY()
            boolean r7 = r7.contains(r8, r9)
            if (r7 != 0) goto L_0x00d5
        L_0x00d2:
            r8 = 2
            r10 = -1
            goto L_0x0089
        L_0x00d5:
            C.N r7 = r10.f438l
            float r8 = r7.f465k
            float r8 = r8 * r13
            float r9 = r7.f466l
            float r9 = r9 * r12
            float r9 = r9 + r8
            boolean r7 = r7.f464j
            if (r7 == 0) goto L_0x011a
            float r7 = r14.getX()
            C.N r8 = r10.f438l
            r8.getClass()
            r8 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 - r8
            float r9 = r14.getY()
            r21 = 1056964608(0x3f000000, float:0.5)
            C.N r8 = r10.f438l
            r8.getClass()
            float r9 = r9 - r21
            float r8 = r13 + r7
            float r11 = r12 + r9
            r22 = r12
            double r11 = (double) r11
            r23 = r13
            r24 = r14
            double r13 = (double) r8
            double r11 = java.lang.Math.atan2(r11, r13)
            double r7 = (double) r7
            double r13 = (double) r9
            double r7 = java.lang.Math.atan2(r7, r13)
            double r11 = r11 - r7
            float r7 = (float) r11
            r8 = 1092616192(0x41200000, float:10.0)
            float r9 = r7 * r8
            goto L_0x0120
        L_0x011a:
            r22 = r12
            r23 = r13
            r24 = r14
        L_0x0120:
            int r7 = r10.f430c
            if (r7 != r3) goto L_0x0129
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x0126:
            float r9 = r9 * r7
            goto L_0x012d
        L_0x0129:
            r7 = 1066192077(0x3f8ccccd, float:1.1)
            goto L_0x0126
        L_0x012d:
            int r7 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r7 <= 0) goto L_0x013c
            r17 = r9
            r18 = r10
            goto L_0x013c
        L_0x0136:
            r22 = r12
            r23 = r13
            r24 = r14
        L_0x013c:
            r12 = r22
            r13 = r23
            r14 = r24
            goto L_0x00d2
        L_0x0143:
            r3 = r18
            goto L_0x0148
        L_0x0146:
            C.J$a r3 = r2.f411c
        L_0x0148:
            if (r3 == 0) goto L_0x01e6
            r0.setTransition((C.J.a) r3)
            C.J$a r3 = r2.f411c
            C.N r3 = r3.f438l
            android.graphics.RectF r3 = r3.b(r6, r4)
            if (r3 == 0) goto L_0x016b
            android.view.MotionEvent r4 = r2.f420m
            float r4 = r4.getX()
            android.view.MotionEvent r5 = r2.f420m
            float r5 = r5.getY()
            boolean r3 = r3.contains(r4, r5)
            if (r3 != 0) goto L_0x016b
            r3 = 1
            goto L_0x016c
        L_0x016b:
            r3 = 0
        L_0x016c:
            r2.f422o = r3
            C.J$a r3 = r2.f411c
            C.N r3 = r3.f438l
            float r4 = r2.f426s
            float r5 = r2.f427t
            r3.f470p = r4
            r3.f471q = r5
            r5 = 0
            r3.f467m = r5
            goto L_0x01e6
        L_0x017e:
            r5 = 0
            float r3 = r1.getRawX()
            r2.f426s = r3
            float r3 = r1.getRawY()
            r2.f427t = r3
            r2.f420m = r1
            r2.f421n = r5
            C.J$a r1 = r2.f411c
            C.N r1 = r1.f438l
            if (r1 == 0) goto L_0x0791
            android.graphics.RectF r1 = r1.a(r6, r4)
            if (r1 == 0) goto L_0x01b5
            android.view.MotionEvent r3 = r2.f420m
            float r3 = r3.getX()
            android.view.MotionEvent r5 = r2.f420m
            float r5 = r5.getY()
            boolean r1 = r1.contains(r3, r5)
            if (r1 != 0) goto L_0x01b5
            r1 = 0
            r2.f420m = r1
            r1 = 1
            r2.f421n = r1
            goto L_0x0791
        L_0x01b5:
            C.J$a r1 = r2.f411c
            C.N r1 = r1.f438l
            android.graphics.RectF r1 = r1.b(r6, r4)
            if (r1 == 0) goto L_0x01d5
            android.view.MotionEvent r3 = r2.f420m
            float r3 = r3.getX()
            android.view.MotionEvent r4 = r2.f420m
            float r4 = r4.getY()
            boolean r1 = r1.contains(r3, r4)
            if (r1 != 0) goto L_0x01d5
            r1 = 1
            r2.f422o = r1
            goto L_0x01d8
        L_0x01d5:
            r5 = 0
            r2.f422o = r5
        L_0x01d8:
            C.J$a r1 = r2.f411c
            C.N r1 = r1.f438l
            float r3 = r2.f426s
            float r2 = r2.f427t
            r1.f470p = r3
            r1.f471q = r2
            goto L_0x0791
        L_0x01e6:
            boolean r3 = r2.f421n
            if (r3 == 0) goto L_0x01ec
            goto L_0x0791
        L_0x01ec:
            C.J$a r3 = r2.f411c
            if (r3 == 0) goto L_0x076c
            C.N r3 = r3.f438l
            if (r3 == 0) goto L_0x076c
            boolean r4 = r2.f422o
            if (r4 != 0) goto L_0x076c
            C.D r4 = r2.f423p
            boolean r5 = r3.f464j
            C.G r6 = C.G.f318d
            float[] r7 = r3.f468n
            r17 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r22 = 1077936128(0x40400000, float:3.0)
            C.H r11 = r3.f472r
            if (r5 == 0) goto L_0x055e
            r4.addMovement(r1)
            int r5 = r1.getAction()
            if (r5 == 0) goto L_0x054d
            r23 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            int[] r12 = r3.f469o
            r25 = 1073741824(0x40000000, float:2.0)
            r13 = 1
            r26 = 1135869952(0x43b40000, float:360.0)
            if (r5 == r13) goto L_0x03c9
            r13 = 2
            if (r5 == r13) goto L_0x0224
            goto L_0x076c
        L_0x0224:
            r1.getRawY()
            r1.getRawX()
            int r5 = r11.getWidth()
            float r5 = (float) r5
            float r5 = r5 / r25
            int r6 = r11.getHeight()
            float r6 = (float) r6
            float r6 = r6 / r25
            int r10 = r3.f463i
            r13 = -1
            if (r10 == r13) goto L_0x026e
            android.view.View r5 = r11.findViewById(r10)
            r11.getLocationOnScreen(r12)
            r21 = 0
            r6 = r12[r21]
            float r6 = (float) r6
            int r10 = r5.getLeft()
            int r13 = r5.getRight()
            int r13 = r13 + r10
            float r10 = (float) r13
            float r10 = r10 / r25
            float r6 = r6 + r10
            r20 = 1
            r10 = r12[r20]
            float r10 = (float) r10
            int r12 = r5.getTop()
            int r5 = r5.getBottom()
            int r5 = r5 + r12
            float r5 = (float) r5
            float r5 = r5 / r25
            float r5 = r5 + r10
            r34 = r6
            r6 = r5
            r5 = r34
            goto L_0x02b8
        L_0x026e:
            int r10 = r3.f459d
            r13 = -1
            if (r10 == r13) goto L_0x02b8
            java.util.HashMap r13 = r11.f325C
            android.view.View r10 = r11.findViewById(r10)
            java.lang.Object r10 = r13.get(r10)
            C.r r10 = (C.r) r10
            C.I r10 = r10.f650f
            int r10 = r10.f402l
            android.view.View r10 = r11.findViewById(r10)
            if (r10 != 0) goto L_0x0291
            java.lang.String r10 = "TouchResponse"
            java.lang.String r12 = "could not find view to animate to"
            android.util.Log.e(r10, r12)
            goto L_0x02b8
        L_0x0291:
            r11.getLocationOnScreen(r12)
            r21 = 0
            r5 = r12[r21]
            float r5 = (float) r5
            int r6 = r10.getLeft()
            int r13 = r10.getRight()
            int r13 = r13 + r6
            float r6 = (float) r13
            float r6 = r6 / r25
            float r5 = r5 + r6
            r20 = 1
            r6 = r12[r20]
            float r6 = (float) r6
            int r12 = r10.getTop()
            int r10 = r10.getBottom()
            int r10 = r10 + r12
            float r10 = (float) r10
            float r10 = r10 / r25
            float r6 = r6 + r10
        L_0x02b8:
            float r10 = r1.getRawX()
            float r10 = r10 - r5
            float r12 = r1.getRawY()
            float r12 = r12 - r6
            float r13 = r1.getRawY()
            float r13 = r13 - r6
            double r13 = (double) r13
            float r15 = r1.getRawX()
            float r15 = r15 - r5
            double r8 = (double) r15
            double r8 = java.lang.Math.atan2(r13, r8)
            float r13 = r3.f471q
            float r13 = r13 - r6
            double r13 = (double) r13
            float r6 = r3.f470p
            float r6 = r6 - r5
            double r5 = (double) r6
            double r5 = java.lang.Math.atan2(r13, r5)
            double r5 = r8 - r5
            r13 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r5 = r5 * r13
            r13 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r5 = r5 / r13
            float r5 = (float) r5
            r6 = 1134886912(0x43a50000, float:330.0)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x02f7
            float r5 = r5 - r26
            goto L_0x02ff
        L_0x02f7:
            r6 = -1012596736(0xffffffffc3a50000, float:-330.0)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x02ff
            float r5 = r5 + r26
        L_0x02ff:
            float r6 = java.lang.Math.abs(r5)
            double r13 = (double) r6
            int r6 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
            if (r6 > 0) goto L_0x030c
            boolean r6 = r3.f467m
            if (r6 == 0) goto L_0x076c
        L_0x030c:
            float r6 = r11.getProgress()
            boolean r13 = r3.f467m
            if (r13 != 0) goto L_0x031b
            r13 = 1
            r3.f467m = r13
            r11.setProgress(r6)
            goto L_0x031c
        L_0x031b:
            r13 = 1
        L_0x031c:
            int r14 = r3.f459d
            r15 = -1
            if (r14 == r15) goto L_0x0347
            float r15 = r3.h
            r20 = 1
            float r13 = r3.f462g
            r17 = r5
            float[] r5 = r3.f468n
            r33 = r5
            C.H r5 = r3.f472r
            r28 = r5
            r30 = r6
            r32 = r13
            r29 = r14
            r31 = r15
            r28.q(r29, r30, r31, r32, r33)
            r5 = r7[r20]
            double r5 = (double) r5
            double r5 = java.lang.Math.toDegrees(r5)
            float r5 = (float) r5
            r7[r20] = r5
            goto L_0x034f
        L_0x0347:
            r17 = r5
            r30 = r6
            r20 = 1
            r7[r20] = r26
        L_0x034f:
            float r5 = r3.f476v
            float r5 = r5 * r17
            r6 = r7[r20]
            float r5 = r5 / r6
            float r5 = r5 + r30
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = java.lang.Math.min(r5, r6)
            r7 = 0
            float r5 = java.lang.Math.max(r5, r7)
            float r13 = r11.getProgress()
            int r14 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r14 == 0) goto L_0x03b9
            int r14 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r14 == 0) goto L_0x0373
            int r6 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r6 != 0) goto L_0x037b
        L_0x0373:
            if (r14 != 0) goto L_0x0377
            r6 = 1
            goto L_0x0378
        L_0x0377:
            r6 = 0
        L_0x0378:
            r11.m(r6)
        L_0x037b:
            r11.setProgress(r5)
            r5 = 1000(0x3e8, float:1.401E-42)
            r4.computeCurrentVelocity(r5)
            android.view.VelocityTracker r5 = r4.f309a
            if (r5 == 0) goto L_0x038c
            float r5 = r5.getXVelocity()
            goto L_0x038d
        L_0x038c:
            r5 = 0
        L_0x038d:
            android.view.VelocityTracker r4 = r4.f309a
            if (r4 == 0) goto L_0x0396
            float r4 = r4.getYVelocity()
            goto L_0x0397
        L_0x0396:
            r4 = 0
        L_0x0397:
            double r6 = (double) r4
            double r4 = (double) r5
            double r13 = java.lang.Math.hypot(r6, r4)
            double r4 = java.lang.Math.atan2(r6, r4)
            double r4 = r4 - r8
            double r4 = java.lang.Math.sin(r4)
            double r4 = r4 * r13
            double r6 = (double) r10
            double r8 = (double) r12
            double r6 = java.lang.Math.hypot(r6, r8)
            double r4 = r4 / r6
            float r4 = (float) r4
            double r4 = (double) r4
            double r4 = java.lang.Math.toDegrees(r4)
            float r4 = (float) r4
            r11.f381v = r4
            goto L_0x03bb
        L_0x03b9:
            r11.f381v = r7
        L_0x03bb:
            float r4 = r1.getRawX()
            r3.f470p = r4
            float r4 = r1.getRawY()
            r3.f471q = r4
            goto L_0x076c
        L_0x03c9:
            r5 = 0
            r3.f467m = r5
            r5 = 16
            r4.computeCurrentVelocity(r5)
            android.view.VelocityTracker r5 = r4.f309a
            if (r5 == 0) goto L_0x03da
            float r5 = r5.getXVelocity()
            goto L_0x03db
        L_0x03da:
            r5 = 0
        L_0x03db:
            android.view.VelocityTracker r4 = r4.f309a
            if (r4 == 0) goto L_0x03e4
            float r4 = r4.getYVelocity()
            goto L_0x03e5
        L_0x03e4:
            r4 = 0
        L_0x03e5:
            float r30 = r11.getProgress()
            int r8 = r11.getWidth()
            float r8 = (float) r8
            float r8 = r8 / r25
            int r9 = r11.getHeight()
            float r9 = (float) r9
            float r9 = r9 / r25
            int r13 = r3.f463i
            r14 = -1
            if (r13 == r14) goto L_0x042d
            android.view.View r8 = r11.findViewById(r13)
            r11.getLocationOnScreen(r12)
            r21 = 0
            r9 = r12[r21]
            float r9 = (float) r9
            int r13 = r8.getLeft()
            int r14 = r8.getRight()
            int r14 = r14 + r13
            float r13 = (float) r14
            float r13 = r13 / r25
            float r9 = r9 + r13
            r20 = 1
            r12 = r12[r20]
            float r12 = (float) r12
            int r13 = r8.getTop()
            int r8 = r8.getBottom()
        L_0x0422:
            int r8 = r8 + r13
            float r8 = (float) r8
            float r8 = r8 / r25
            float r8 = r8 + r12
            r34 = r9
            r9 = r8
            r8 = r34
            goto L_0x0469
        L_0x042d:
            int r13 = r3.f459d
            r14 = -1
            if (r13 == r14) goto L_0x0469
            java.util.HashMap r8 = r11.f325C
            android.view.View r9 = r11.findViewById(r13)
            java.lang.Object r8 = r8.get(r9)
            C.r r8 = (C.r) r8
            C.I r8 = r8.f650f
            int r8 = r8.f402l
            android.view.View r8 = r11.findViewById(r8)
            r11.getLocationOnScreen(r12)
            r21 = 0
            r9 = r12[r21]
            float r9 = (float) r9
            int r13 = r8.getLeft()
            int r14 = r8.getRight()
            int r14 = r14 + r13
            float r13 = (float) r14
            float r13 = r13 / r25
            float r9 = r9 + r13
            r20 = 1
            r12 = r12[r20]
            float r12 = (float) r12
            int r13 = r8.getTop()
            int r8 = r8.getBottom()
            goto L_0x0422
        L_0x0469:
            float r12 = r1.getRawX()
            float r12 = r12 - r8
            float r8 = r1.getRawY()
            float r8 = r8 - r9
            double r13 = (double) r8
            r25 = r11
            double r10 = (double) r12
            double r10 = java.lang.Math.atan2(r13, r10)
            double r10 = java.lang.Math.toDegrees(r10)
            int r13 = r3.f459d
            r14 = -1
            if (r13 == r14) goto L_0x04a8
            float r14 = r3.h
            float r9 = r3.f462g
            float[] r15 = r3.f468n
            r21 = r4
            C.H r4 = r3.f472r
            r28 = r4
            r32 = r9
            r29 = r13
            r31 = r14
            r33 = r15
            r28.q(r29, r30, r31, r32, r33)
            r20 = 1
            r4 = r7[r20]
            double r13 = (double) r4
            double r13 = java.lang.Math.toDegrees(r13)
            float r4 = (float) r13
            r7[r20] = r4
            goto L_0x04ae
        L_0x04a8:
            r21 = r4
            r20 = 1
            r7[r20] = r26
        L_0x04ae:
            float r4 = r21 + r8
            double r8 = (double) r4
            float r5 = r5 + r12
            double r4 = (double) r5
            double r4 = java.lang.Math.atan2(r8, r4)
            double r4 = java.lang.Math.toDegrees(r4)
            double r4 = r4 - r10
            float r4 = (float) r4
            r5 = 1115291648(0x427a0000, float:62.5)
            float r4 = r4 * r5
            boolean r5 = java.lang.Float.isNaN(r4)
            if (r5 != 0) goto L_0x04d7
            float r11 = r4 * r22
            float r5 = r3.f476v
            float r11 = r11 * r5
            r20 = 1
            r5 = r7[r20]
            float r11 = r11 / r5
            float r5 = r11 + r30
        L_0x04d4:
            r16 = 0
            goto L_0x04da
        L_0x04d7:
            r5 = r30
            goto L_0x04d4
        L_0x04da:
            int r8 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r8 == 0) goto L_0x053a
            r27 = 1065353216(0x3f800000, float:1.0)
            int r8 = (r5 > r27 ? 1 : (r5 == r27 ? 0 : -1))
            if (r8 == 0) goto L_0x053a
            int r8 = r3.f458c
            r9 = 3
            if (r8 == r9) goto L_0x053a
            float r9 = r3.f476v
            float r4 = r4 * r9
            r20 = 1
            r7 = r7[r20]
            float r4 = r4 / r7
            double r9 = (double) r5
            int r5 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r5 >= 0) goto L_0x04fa
            r5 = 0
        L_0x04f8:
            r7 = 6
            goto L_0x04fd
        L_0x04fa:
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L_0x04f8
        L_0x04fd:
            if (r8 != r7) goto L_0x050d
            float r5 = r30 + r4
            r16 = 0
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 >= 0) goto L_0x050b
            float r4 = java.lang.Math.abs(r4)
        L_0x050b:
            r5 = 1065353216(0x3f800000, float:1.0)
        L_0x050d:
            int r7 = r3.f458c
            r8 = 7
            if (r7 != r8) goto L_0x0520
            float r5 = r30 + r4
            r27 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r5 > r27 ? 1 : (r5 == r27 ? 0 : -1))
            if (r5 <= 0) goto L_0x051f
            float r4 = java.lang.Math.abs(r4)
            float r4 = -r4
        L_0x051f:
            r5 = 0
        L_0x0520:
            int r3 = r3.f458c
            float r4 = r4 * r22
            r8 = r25
            r8.touchAnimateTo(r3, r5, r4)
            r16 = 0
            int r3 = (r16 > r30 ? 1 : (r16 == r30 ? 0 : -1))
            if (r3 >= 0) goto L_0x0535
            r27 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r27 > r30 ? 1 : (r27 == r30 ? 0 : -1))
            if (r3 > 0) goto L_0x076c
        L_0x0535:
            r8.setState(r6)
            goto L_0x076c
        L_0x053a:
            r8 = r25
            r16 = 0
            int r3 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0548
            r27 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r27 > r5 ? 1 : (r27 == r5 ? 0 : -1))
            if (r3 > 0) goto L_0x076c
        L_0x0548:
            r8.setState(r6)
            goto L_0x076c
        L_0x054d:
            float r4 = r1.getRawX()
            r3.f470p = r4
            float r4 = r1.getRawY()
            r3.f471q = r4
            r5 = 0
            r3.f467m = r5
            goto L_0x076c
        L_0x055e:
            r8 = r11
            r23 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            r4.addMovement(r1)
            int r5 = r1.getAction()
            if (r5 == 0) goto L_0x075d
            r13 = 1
            if (r5 == r13) goto L_0x068b
            r13 = 2
            if (r5 == r13) goto L_0x0575
            goto L_0x076c
        L_0x0575:
            float r5 = r1.getRawY()
            float r6 = r3.f471q
            float r5 = r5 - r6
            float r6 = r1.getRawX()
            float r9 = r3.f470p
            float r6 = r6 - r9
            float r9 = r3.f465k
            float r9 = r9 * r6
            float r10 = r3.f466l
            float r10 = r10 * r5
            float r10 = r10 + r9
            float r9 = java.lang.Math.abs(r10)
            float r10 = r3.f478x
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 > 0) goto L_0x059a
            boolean r9 = r3.f467m
            if (r9 == 0) goto L_0x076c
        L_0x059a:
            float r12 = r8.getProgress()
            boolean r9 = r3.f467m
            if (r9 != 0) goto L_0x05a8
            r13 = 1
            r3.f467m = r13
            r8.setProgress(r12)
        L_0x05a8:
            int r11 = r3.f459d
            r14 = -1
            if (r11 == r14) goto L_0x05bd
            float r13 = r3.h
            float r14 = r3.f462g
            float[] r15 = r3.f468n
            C.H r10 = r3.f472r
            r10.q(r11, r12, r13, r14, r15)
            r20 = 1
            r21 = 0
            goto L_0x05da
        L_0x05bd:
            int r9 = r8.getWidth()
            int r10 = r8.getHeight()
            int r9 = java.lang.Math.min(r9, r10)
            float r9 = (float) r9
            float r10 = r3.f466l
            float r10 = r10 * r9
            r20 = 1
            r7[r20] = r10
            float r10 = r3.f465k
            float r9 = r9 * r10
            r21 = 0
            r7[r21] = r9
        L_0x05da:
            float r9 = r3.f465k
            r10 = r7[r21]
            float r9 = r9 * r10
            float r10 = r3.f466l
            r11 = r7[r20]
            float r10 = r10 * r11
            float r10 = r10 + r9
            float r9 = r3.f476v
            float r10 = r10 * r9
            float r9 = java.lang.Math.abs(r10)
            double r9 = (double) r9
            r11 = 1008981770(0x3c23d70a, float:0.01)
            int r13 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
            r21 = 0
            if (r13 >= 0) goto L_0x05fd
            r7[r21] = r11
            r7[r20] = r11
        L_0x05fd:
            float r9 = r3.f465k
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 == 0) goto L_0x0608
            r5 = r7[r21]
            float r6 = r6 / r5
            goto L_0x060c
        L_0x0608:
            r6 = r7[r20]
            float r6 = r5 / r6
        L_0x060c:
            float r12 = r12 + r6
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = java.lang.Math.min(r12, r6)
            float r5 = java.lang.Math.max(r5, r10)
            int r6 = r3.f458c
            r9 = 6
            if (r6 != r9) goto L_0x0620
            float r5 = java.lang.Math.max(r5, r11)
        L_0x0620:
            int r6 = r3.f458c
            r9 = 7
            if (r6 != r9) goto L_0x062c
            r6 = 1065185444(0x3f7d70a4, float:0.99)
            float r5 = java.lang.Math.min(r5, r6)
        L_0x062c:
            float r6 = r8.getProgress()
            int r9 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r9 == 0) goto L_0x067a
            r16 = 0
            int r9 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r9 == 0) goto L_0x0640
            r27 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r6 > r27 ? 1 : (r6 == r27 ? 0 : -1))
            if (r6 != 0) goto L_0x0648
        L_0x0640:
            if (r9 != 0) goto L_0x0644
            r6 = 1
            goto L_0x0645
        L_0x0644:
            r6 = 0
        L_0x0645:
            r8.m(r6)
        L_0x0648:
            r8.setProgress(r5)
            r5 = 1000(0x3e8, float:1.401E-42)
            r4.computeCurrentVelocity(r5)
            android.view.VelocityTracker r5 = r4.f309a
            if (r5 == 0) goto L_0x0659
            float r5 = r5.getXVelocity()
            goto L_0x065a
        L_0x0659:
            r5 = 0
        L_0x065a:
            android.view.VelocityTracker r4 = r4.f309a
            if (r4 == 0) goto L_0x0663
            float r4 = r4.getYVelocity()
            goto L_0x0664
        L_0x0663:
            r4 = 0
        L_0x0664:
            float r6 = r3.f465k
            r10 = 0
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 == 0) goto L_0x0671
            r21 = 0
            r4 = r7[r21]
            float r5 = r5 / r4
            goto L_0x0677
        L_0x0671:
            r20 = 1
            r5 = r7[r20]
            float r5 = r4 / r5
        L_0x0677:
            r8.f381v = r5
            goto L_0x067d
        L_0x067a:
            r10 = 0
            r8.f381v = r10
        L_0x067d:
            float r4 = r1.getRawX()
            r3.f470p = r4
            float r4 = r1.getRawY()
            r3.f471q = r4
            goto L_0x076c
        L_0x068b:
            r5 = 0
            r3.f467m = r5
            r5 = 1000(0x3e8, float:1.401E-42)
            r4.computeCurrentVelocity(r5)
            android.view.VelocityTracker r5 = r4.f309a
            if (r5 == 0) goto L_0x069c
            float r5 = r5.getXVelocity()
            goto L_0x069d
        L_0x069c:
            r5 = 0
        L_0x069d:
            android.view.VelocityTracker r4 = r4.f309a
            if (r4 == 0) goto L_0x06a6
            float r4 = r4.getYVelocity()
            goto L_0x06a7
        L_0x06a6:
            r4 = 0
        L_0x06a7:
            float r12 = r8.getProgress()
            int r11 = r3.f459d
            r14 = -1
            if (r11 == r14) goto L_0x06c0
            float r13 = r3.h
            float r14 = r3.f462g
            float[] r15 = r3.f468n
            C.H r10 = r3.f472r
            r10.q(r11, r12, r13, r14, r15)
            r20 = 1
            r21 = 0
            goto L_0x06dd
        L_0x06c0:
            int r10 = r8.getWidth()
            int r11 = r8.getHeight()
            int r10 = java.lang.Math.min(r10, r11)
            float r10 = (float) r10
            float r11 = r3.f466l
            float r11 = r11 * r10
            r20 = 1
            r7[r20] = r11
            float r11 = r3.f465k
            float r10 = r10 * r11
            r21 = 0
            r7[r21] = r10
        L_0x06dd:
            float r10 = r3.f465k
            r11 = r7[r21]
            r7 = r7[r20]
            r16 = 0
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 == 0) goto L_0x06eb
            float r5 = r5 / r11
            goto L_0x06ed
        L_0x06eb:
            float r5 = r4 / r7
        L_0x06ed:
            boolean r4 = java.lang.Float.isNaN(r5)
            if (r4 != 0) goto L_0x06f9
            float r4 = r5 / r22
            float r4 = r4 + r12
        L_0x06f6:
            r16 = 0
            goto L_0x06fb
        L_0x06f9:
            r4 = r12
            goto L_0x06f6
        L_0x06fb:
            int r7 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r7 == 0) goto L_0x074d
            r27 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r4 > r27 ? 1 : (r4 == r27 ? 0 : -1))
            if (r7 == 0) goto L_0x074d
            int r7 = r3.f458c
            r9 = 3
            if (r7 == r9) goto L_0x074d
            double r9 = (double) r4
            int r4 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r4 >= 0) goto L_0x0712
            r4 = 0
        L_0x0710:
            r9 = 6
            goto L_0x0715
        L_0x0712:
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0710
        L_0x0715:
            if (r7 != r9) goto L_0x0725
            float r4 = r12 + r5
            r16 = 0
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 >= 0) goto L_0x0723
            float r5 = java.lang.Math.abs(r5)
        L_0x0723:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x0725:
            int r7 = r3.f458c
            r9 = 7
            if (r7 != r9) goto L_0x0738
            float r4 = r12 + r5
            r27 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r4 > r27 ? 1 : (r4 == r27 ? 0 : -1))
            if (r4 <= 0) goto L_0x0737
            float r4 = java.lang.Math.abs(r5)
            float r5 = -r4
        L_0x0737:
            r4 = 0
        L_0x0738:
            int r3 = r3.f458c
            r8.touchAnimateTo(r3, r4, r5)
            r16 = 0
            int r3 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r3 >= 0) goto L_0x0749
            r27 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r27 > r12 ? 1 : (r27 == r12 ? 0 : -1))
            if (r3 > 0) goto L_0x076c
        L_0x0749:
            r8.setState(r6)
            goto L_0x076c
        L_0x074d:
            r16 = 0
            int r3 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x0759
            r27 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x076c
        L_0x0759:
            r8.setState(r6)
            goto L_0x076c
        L_0x075d:
            float r4 = r1.getRawX()
            r3.f470p = r4
            float r4 = r1.getRawY()
            r3.f471q = r4
            r5 = 0
            r3.f467m = r5
        L_0x076c:
            float r3 = r1.getRawX()
            r2.f426s = r3
            float r3 = r1.getRawY()
            r2.f427t = r3
            int r1 = r1.getAction()
            r13 = 1
            if (r1 != r13) goto L_0x0791
            C.D r1 = r2.f423p
            if (r1 == 0) goto L_0x0791
            r1.recycle()
            r1 = 0
            r2.f423p = r1
            int r1 = r0.f385x
            r14 = -1
            if (r1 == r14) goto L_0x0791
            r2.a(r0, r1)
        L_0x0791:
            C.J r1 = r0.f375s
            C.J$a r1 = r1.f411c
            int r2 = r1.f444r
            r2 = r2 & 4
            if (r2 == 0) goto L_0x07a0
            C.N r1 = r1.f438l
            boolean r1 = r1.f467m
            return r1
        L_0x07a0:
            r20 = 1
            return r20
        L_0x07a3:
            boolean r1 = super.onTouchEvent(r36)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: C.H.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof C0055s) {
            C0055s sVar = (C0055s) view;
            if (this.f362f0 == null) {
                this.f362f0 = new CopyOnWriteArrayList();
            }
            this.f362f0.add(sVar);
            if (sVar.f670i) {
                if (this.f360d0 == null) {
                    this.f360d0 = new ArrayList();
                }
                this.f360d0.add(sVar);
            }
            if (sVar.f671j) {
                if (this.f361e0 == null) {
                    this.f361e0 = new ArrayList();
                }
                this.f361e0.add(sVar);
            }
        }
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.f360d0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.f361e0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public final void p() {
        int i2;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f343L != null || ((copyOnWriteArrayList = this.f362f0) != null && !copyOnWriteArrayList.isEmpty())) && this.f366j0 == -1) {
            this.f366j0 = this.f385x;
            ArrayList arrayList = this.f347N0;
            if (!arrayList.isEmpty()) {
                i2 = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            } else {
                i2 = -1;
            }
            int i3 = this.f385x;
            if (!(i2 == i3 || i3 == -1)) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        w();
        Runnable runnable = this.f384w0;
        if (runnable != null) {
            runnable.run();
            this.f384w0 = null;
        }
        int[] iArr = this.f386x0;
        if (iArr != null && this.f388y0 > 0) {
            transitionToState(iArr[0]);
            int[] iArr2 = this.f386x0;
            System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
            this.f388y0--;
        }
    }

    public final void q(int i2, float f2, float f3, float f4, float[] fArr) {
        String str;
        View c3 = c(i2);
        r rVar = (r) this.f325C.get(c3);
        if (rVar != null) {
            rVar.b(f2, f3, f4, fArr);
            c3.getY();
            return;
        }
        if (c3 == null) {
            str = c.h(i2, "");
        } else {
            str = c3.getContext().getResources().getResourceName(i2);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + str);
    }

    public final androidx.constraintlayout.widget.g r(int i2) {
        J j2 = this.f375s;
        if (j2 == null) {
            return null;
        }
        return j2.b(i2);
    }

    @Deprecated
    public void rebuildMotion() {
        Log.e("MotionLayout", "This method is deprecated. Please call rebuildScene() instead.");
        rebuildScene();
    }

    public void rebuildScene() {
        this.f338I0.reEvaluateState();
        invalidate();
    }

    public void requestLayout() {
        J j2;
        J.a aVar;
        if (!this.f368l0 && this.f385x == -1 && (j2 = this.f375s) != null && (aVar = j2.f411c) != null) {
            int i2 = aVar.f443q;
            if (i2 != 0) {
                if (i2 == 2) {
                    int childCount = getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        ((r) this.f325C.get(getChildAt(i3))).remeasure();
                    }
                    return;
                }
            } else {
                return;
            }
        }
        super.requestLayout();
    }

    public void rotateTo(int i2, int i3) {
        int i4 = 1;
        this.f390z0 = true;
        this.f326C0 = getWidth();
        this.f328D0 = getHeight();
        int rotation = getDisplay().getRotation();
        if ((rotation + 1) % 4 <= (this.f330E0 + 1) % 4) {
            i4 = 2;
        }
        this.f322A0 = i4;
        this.f330E0 = rotation;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            HashMap hashMap = this.f324B0;
            D d3 = (D) hashMap.get(childAt);
            if (d3 == null) {
                d3 = new D();
                hashMap.put(childAt, d3);
            }
            d3.getState(childAt);
        }
        this.f383w = -1;
        this.f387y = i2;
        this.f375s.p(-1, i2);
        this.f338I0.d((androidx.constraintlayout.widget.g) null, this.f375s.b(this.f387y));
        this.f331F = 0.0f;
        this.f333G = 0.0f;
        invalidate();
        transitionToEnd(new w(this));
        if (i3 > 0) {
            this.f329E = ((float) i3) / 1000.0f;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean s(float r8, float r9, android.view.View r10, android.view.MotionEvent r11) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof android.view.ViewGroup
            r1 = 1
            if (r0 == 0) goto L_0x0036
            r0 = r10
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r2 = r0.getChildCount()
            int r2 = r2 - r1
        L_0x000d:
            if (r2 < 0) goto L_0x0036
            android.view.View r3 = r0.getChildAt(r2)
            int r4 = r3.getLeft()
            float r4 = (float) r4
            float r4 = r4 + r8
            int r5 = r10.getScrollX()
            float r5 = (float) r5
            float r4 = r4 - r5
            int r5 = r3.getTop()
            float r5 = (float) r5
            float r5 = r5 + r9
            int r6 = r10.getScrollY()
            float r6 = (float) r6
            float r5 = r5 - r6
            boolean r3 = r7.s(r4, r5, r3, r11)
            if (r3 == 0) goto L_0x0033
            r0 = 1
            goto L_0x0037
        L_0x0033:
            int r2 = r2 + -1
            goto L_0x000d
        L_0x0036:
            r0 = 0
        L_0x0037:
            if (r0 != 0) goto L_0x00a9
            int r2 = r10.getRight()
            float r2 = (float) r2
            float r2 = r2 + r8
            int r3 = r10.getLeft()
            float r3 = (float) r3
            float r2 = r2 - r3
            int r3 = r10.getBottom()
            float r3 = (float) r3
            float r3 = r3 + r9
            int r4 = r10.getTop()
            float r4 = (float) r4
            float r3 = r3 - r4
            android.graphics.RectF r4 = r7.f342K0
            r4.set(r8, r9, r2, r3)
            int r2 = r11.getAction()
            if (r2 != 0) goto L_0x006a
            float r2 = r11.getX()
            float r3 = r11.getY()
            boolean r2 = r4.contains(r2, r3)
            if (r2 == 0) goto L_0x00a9
        L_0x006a:
            float r8 = -r8
            float r9 = -r9
            android.graphics.Matrix r2 = r10.getMatrix()
            boolean r3 = r2.isIdentity()
            if (r3 == 0) goto L_0x0083
            r11.offsetLocation(r8, r9)
            boolean r10 = r10.onTouchEvent(r11)
            float r8 = -r8
            float r9 = -r9
            r11.offsetLocation(r8, r9)
            goto L_0x00a6
        L_0x0083:
            android.view.MotionEvent r11 = android.view.MotionEvent.obtain(r11)
            r11.offsetLocation(r8, r9)
            android.graphics.Matrix r8 = r7.f346M0
            if (r8 != 0) goto L_0x0095
            android.graphics.Matrix r8 = new android.graphics.Matrix
            r8.<init>()
            r7.f346M0 = r8
        L_0x0095:
            android.graphics.Matrix r8 = r7.f346M0
            r2.invert(r8)
            android.graphics.Matrix r8 = r7.f346M0
            r11.transform(r8)
            boolean r10 = r10.onTouchEvent(r11)
            r11.recycle()
        L_0x00a6:
            if (r10 == 0) goto L_0x00a9
            return r1
        L_0x00a9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C.H.s(float, float, android.view.View, android.view.MotionEvent):boolean");
    }

    public void scheduleTransitionTo(int i2) {
        if (getCurrentState() == -1) {
            transitionToState(i2);
            return;
        }
        int[] iArr = this.f386x0;
        if (iArr == null) {
            this.f386x0 = new int[4];
        } else if (iArr.length <= this.f388y0) {
            this.f386x0 = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f386x0;
        int i3 = this.f388y0;
        this.f388y0 = i3 + 1;
        iArr2[i3] = i2;
    }

    public void setDebugMode(int i2) {
        this.f345M = i2;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z2) {
        this.f334G0 = z2;
    }

    public void setInteractionEnabled(boolean z2) {
        this.f323B = z2;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.f375s != null) {
            setState(G.f317c);
            Interpolator f3 = this.f375s.f();
            if (f3 != null) {
                setProgress(f3.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
        ArrayList arrayList = this.f361e0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C0055s) this.f361e0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setOnShow(float f2) {
        ArrayList arrayList = this.f360d0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C0055s) this.f360d0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setProgress(float f2, float f3) {
        if (!isAttachedToWindow()) {
            if (this.f382v0 == null) {
                this.f382v0 = new E(this);
            }
            this.f382v0.setProgress(f2);
            this.f382v0.setVelocity(f3);
            return;
        }
        setProgress(f2);
        setState(G.f317c);
        this.f381v = f3;
        float f4 = 1.0f;
        int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            if (i2 <= 0) {
                f4 = 0.0f;
            }
            l(f4);
        } else if (f2 != 0.0f && f2 != 1.0f) {
            if (f2 <= 0.5f) {
                f4 = 0.0f;
            }
            l(f4);
        }
    }

    public void setScene(J j2) {
        this.f375s = j2;
        j2.setRtl(f());
        rebuildScene();
    }

    public void setStartState(int i2) {
        if (!isAttachedToWindow()) {
            if (this.f382v0 == null) {
                this.f382v0 = new E(this);
            }
            this.f382v0.setStartState(i2);
            this.f382v0.setEndState(i2);
            return;
        }
        this.f385x = i2;
    }

    public void setState(G g2) {
        G g3 = G.f318d;
        if (g2 != g3 || this.f385x != -1) {
            G g4 = this.f336H0;
            this.f336H0 = g2;
            G g5 = G.f317c;
            if (g4 == g5 && g2 == g5) {
                o();
            }
            int ordinal = g4.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                if (g2 == g5) {
                    o();
                }
                if (g2 == g3) {
                    p();
                }
            } else if (ordinal == 2 && g2 == g3) {
                p();
            }
        }
    }

    public void setTransition(int i2, int i3) {
        if (!isAttachedToWindow()) {
            if (this.f382v0 == null) {
                this.f382v0 = new E(this);
            }
            this.f382v0.setStartState(i2);
            this.f382v0.setEndState(i3);
            return;
        }
        J j2 = this.f375s;
        if (j2 != null) {
            this.f383w = i2;
            this.f387y = i3;
            j2.p(i2, i3);
            this.f338I0.d(this.f375s.b(i2), this.f375s.b(i3));
            rebuildScene();
            this.f333G = 0.0f;
            transitionToStart();
        }
    }

    public void setTransitionDuration(int i2) {
        J j2 = this.f375s;
        if (j2 == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            j2.setDuration(i2);
        }
    }

    public void setTransitionListener(F f2) {
        this.f343L = f2;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f382v0 == null) {
            this.f382v0 = new E(this);
        }
        this.f382v0.setTransitionState(bundle);
        if (isAttachedToWindow()) {
            this.f382v0.a();
        }
    }

    public final void t(AttributeSet attributeSet) {
        J j2;
        f320O0 = isInEditMode();
        int i2 = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, D.h.f740o);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z2 = true;
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                int i4 = 2;
                if (index == 2) {
                    this.f375s = new J(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f385x = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.f337I = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f341K = true;
                } else if (index == 0) {
                    z2 = obtainStyledAttributes.getBoolean(index, z2);
                } else if (index == 5) {
                    if (this.f345M == 0) {
                        if (!obtainStyledAttributes.getBoolean(index, false)) {
                            i4 = 0;
                        }
                        this.f345M = i4;
                    }
                } else if (index == 3) {
                    this.f345M = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.f375s == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z2) {
                this.f375s = null;
            }
        }
        if (this.f345M != 0) {
            J j3 = this.f375s;
            if (j3 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int h = j3.h();
                J j4 = this.f375s;
                androidx.constraintlayout.widget.g b3 = j4.b(j4.h());
                String c3 = C0039b.c(getContext(), h);
                int childCount = getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    int id = childAt.getId();
                    if (id == -1) {
                        Log.w("MotionLayout", "CHECK: " + c3 + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
                    }
                    if (b3.h(id) == null) {
                        Log.w("MotionLayout", "CHECK: " + c3 + " NO CONSTRAINTS for " + C0039b.d(childAt));
                    }
                }
                Integer[] numArr = (Integer[]) b3.f2749g.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i6 = 0; i6 < length; i6++) {
                    iArr[i6] = numArr[i6].intValue();
                }
                for (int i7 = 0; i7 < length; i7++) {
                    int i8 = iArr[i7];
                    String c4 = C0039b.c(getContext(), i8);
                    if (findViewById(iArr[i7]) == null) {
                        Log.w("MotionLayout", "CHECK: " + c3 + " NO View matches id " + c4);
                    }
                    if (b3.g(i8).f2754e.f2789d == -1) {
                        Log.w("MotionLayout", "CHECK: " + c3 + "(" + c4 + ") no LAYOUT_HEIGHT");
                    }
                    if (b3.g(i8).f2754e.f2787c == -1) {
                        Log.w("MotionLayout", "CHECK: " + c3 + "(" + c4 + ") no LAYOUT_HEIGHT");
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                Iterator it = this.f375s.f413e.iterator();
                while (it.hasNext()) {
                    J.a aVar = (J.a) it.next();
                    if (aVar == this.f375s.f411c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    if (aVar.f431d == aVar.f430c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i9 = aVar.f431d;
                    int i10 = aVar.f430c;
                    String c5 = C0039b.c(getContext(), i9);
                    String c6 = C0039b.c(getContext(), i10);
                    if (sparseIntArray.get(i9) == i10) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + c5 + "->" + c6);
                    }
                    if (sparseIntArray2.get(i10) == i9) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + c5 + "->" + c6);
                    }
                    sparseIntArray.put(i9, i10);
                    sparseIntArray2.put(i10, i9);
                    if (this.f375s.b(i9) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + c5);
                    }
                    if (this.f375s.b(i10) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + c5);
                    }
                }
            }
        }
        if (this.f385x == -1 && (j2 = this.f375s) != null) {
            this.f385x = j2.h();
            this.f383w = this.f375s.h();
            J.a aVar2 = this.f375s.f411c;
            if (aVar2 != null) {
                i2 = aVar2.f430c;
            }
            this.f387y = i2;
        }
    }

    public final String toString() {
        Context context = getContext();
        return C0039b.c(context, this.f383w) + "->" + C0039b.c(context, this.f387y) + " (pos:" + this.f333G + " Dpos/Dt:" + this.f381v;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0041, code lost:
        if (r14 != 7) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0060, code lost:
        if ((((r3 * r5) - (((r0 * r5) * r5) / 2.0f)) + r14) > 1.0f) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0070, code lost:
        if ((((((r0 * r1) * r1) / 2.0f) + (r3 * r1)) + r14) < 0.0f) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0081, code lost:
        r1 = r13.f333G;
        r4 = r13.f329E;
        r5 = r13.f375s.g();
        r14 = r13.f375s.f411c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008f, code lost:
        if (r14 == null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0091, code lost:
        r14 = r14.f438l;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0093, code lost:
        if (r14 == null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0095, code lost:
        r6 = r14.f473s;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0099, code lost:
        r6 = 0.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009a, code lost:
        r13.f349P.config(r1, r15, r3, r4, r5, r6);
        r13.f381v = 0.0f;
        r14 = r13.f385x;
        r13.f337I = r15;
        r13.f385x = r14;
        r13.f377t = r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void touchAnimateTo(int r14, float r15, float r16) {
        /*
            r13 = this;
            r3 = r16
            C.J r0 = r13.f375s
            if (r0 != 0) goto L_0x0007
            goto L_0x000d
        L_0x0007:
            float r0 = r13.f333G
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 != 0) goto L_0x000e
        L_0x000d:
            return
        L_0x000e:
            r0 = 1
            r13.f348O = r0
            long r4 = r13.getNanoTime()
            r13.f327D = r4
            C.J r1 = r13.f375s
            int r1 = r1.c()
            float r1 = (float) r1
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r1 / r4
            r13.f329E = r4
            r13.f337I = r15
            r13.f341K = r0
            B.b r7 = r13.f349P
            r9 = 0
            r8 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            r5 = 7
            r6 = 6
            r10 = 2
            if (r14 == 0) goto L_0x00bb
            if (r14 == r0) goto L_0x00bb
            if (r14 == r10) goto L_0x00bb
            C.z r11 = r13.f350Q
            r12 = 4
            if (r14 == r12) goto L_0x00ac
            r12 = 5
            if (r14 == r12) goto L_0x0045
            if (r14 == r6) goto L_0x00bb
            if (r14 == r5) goto L_0x00bb
            goto L_0x013f
        L_0x0045:
            float r14 = r13.f333G
            C.J r0 = r13.f375s
            float r0 = r0.g()
            r4 = 1073741824(0x40000000, float:2.0)
            int r5 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r5 <= 0) goto L_0x0063
            float r5 = r3 / r0
            float r6 = r3 * r5
            float r0 = r0 * r5
            float r0 = r0 * r5
            float r0 = r0 / r4
            float r6 = r6 - r0
            float r6 = r6 + r14
            int r14 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r14 <= 0) goto L_0x0081
            goto L_0x0072
        L_0x0063:
            float r1 = -r3
            float r1 = r1 / r0
            float r5 = r3 * r1
            float r0 = r0 * r1
            float r0 = r0 * r1
            float r0 = r0 / r4
            float r0 = r0 + r5
            float r0 = r0 + r14
            int r14 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r14 >= 0) goto L_0x0081
        L_0x0072:
            float r14 = r13.f333G
            C.J r0 = r13.f375s
            float r0 = r0.g()
            r11.config(r3, r14, r0)
            r13.f377t = r11
            goto L_0x013f
        L_0x0081:
            float r1 = r13.f333G
            float r4 = r13.f329E
            C.J r14 = r13.f375s
            float r5 = r14.g()
            C.J r14 = r13.f375s
            C.J$a r14 = r14.f411c
            if (r14 == 0) goto L_0x0099
            C.N r14 = r14.f438l
            if (r14 == 0) goto L_0x0099
            float r14 = r14.f473s
            r6 = r14
            goto L_0x009a
        L_0x0099:
            r6 = 0
        L_0x009a:
            B.b r0 = r13.f349P
            r2 = r15
            r0.config(r1, r2, r3, r4, r5, r6)
            r13.f381v = r8
            int r14 = r13.f385x
            r13.f337I = r15
            r13.f385x = r14
            r13.f377t = r7
            goto L_0x013f
        L_0x00ac:
            float r14 = r13.f333G
            C.J r0 = r13.f375s
            float r0 = r0.g()
            r11.config(r3, r14, r0)
            r13.f377t = r11
            goto L_0x013f
        L_0x00bb:
            if (r14 == r0) goto L_0x00ca
            if (r14 != r5) goto L_0x00c0
            goto L_0x00ca
        L_0x00c0:
            if (r14 == r10) goto L_0x00c7
            if (r14 != r6) goto L_0x00c5
            goto L_0x00c7
        L_0x00c5:
            r2 = r15
            goto L_0x00cb
        L_0x00c7:
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L_0x00cb
        L_0x00ca:
            r2 = 0
        L_0x00cb:
            C.J r14 = r13.f375s
            C.J$a r0 = r14.f411c
            if (r0 == 0) goto L_0x00d8
            C.N r1 = r0.f438l
            if (r1 == 0) goto L_0x00d8
            int r1 = r1.f455D
            goto L_0x00d9
        L_0x00d8:
            r1 = 0
        L_0x00d9:
            if (r1 != 0) goto L_0x00f7
            float r1 = r13.f333G
            float r5 = r14.g()
            C.J r14 = r13.f375s
            C.J$a r14 = r14.f411c
            if (r14 == 0) goto L_0x00ef
            C.N r14 = r14.f438l
            if (r14 == 0) goto L_0x00ef
            float r8 = r14.f473s
            r6 = r8
            goto L_0x00f0
        L_0x00ef:
            r6 = 0
        L_0x00f0:
            B.b r0 = r13.f349P
            r0.config(r1, r2, r3, r4, r5, r6)
            r0 = r7
            goto L_0x0137
        L_0x00f7:
            float r1 = r13.f333G
            if (r0 == 0) goto L_0x0103
            C.N r14 = r0.f438l
            if (r14 == 0) goto L_0x0103
            float r14 = r14.f480z
            r4 = r14
            goto L_0x0104
        L_0x0103:
            r4 = 0
        L_0x0104:
            if (r0 == 0) goto L_0x010e
            C.N r14 = r0.f438l
            if (r14 == 0) goto L_0x010e
            float r14 = r14.f452A
            r5 = r14
            goto L_0x010f
        L_0x010e:
            r5 = 0
        L_0x010f:
            if (r0 == 0) goto L_0x0119
            C.N r14 = r0.f438l
            if (r14 == 0) goto L_0x0119
            float r14 = r14.f479y
            r6 = r14
            goto L_0x011a
        L_0x0119:
            r6 = 0
        L_0x011a:
            if (r0 == 0) goto L_0x0122
            C.N r14 = r0.f438l
            if (r14 == 0) goto L_0x0122
            float r8 = r14.f453B
        L_0x0122:
            if (r0 == 0) goto L_0x0130
            C.N r14 = r0.f438l
            if (r14 == 0) goto L_0x0130
            int r14 = r14.f454C
            r0 = r7
            r7 = r8
            r8 = r14
        L_0x012d:
            r3 = r16
            goto L_0x0134
        L_0x0130:
            r0 = r7
            r7 = r8
            r8 = 0
            goto L_0x012d
        L_0x0134:
            r0.springConfig(r1, r2, r3, r4, r5, r6, r7, r8)
        L_0x0137:
            int r14 = r13.f385x
            r13.f337I = r2
            r13.f385x = r14
            r13.f377t = r0
        L_0x013f:
            r13.f339J = r9
            long r0 = r13.getNanoTime()
            r13.f327D = r0
            r13.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.H.touchAnimateTo(int, float, float):void");
    }

    public void touchSpringTo(float f2, float f3) {
        float f4;
        float f5;
        float f6;
        float f7;
        int i2;
        N n2;
        N n3;
        N n4;
        N n5;
        N n6;
        if (this.f375s != null && this.f333G != f2) {
            this.f348O = true;
            this.f327D = getNanoTime();
            this.f329E = ((float) this.f375s.c()) / 1000.0f;
            this.f337I = f2;
            this.f341K = true;
            float f8 = this.f333G;
            J.a aVar = this.f375s.f411c;
            if (aVar == null || (n6 = aVar.f438l) == null) {
                f4 = 0.0f;
            } else {
                f4 = n6.f480z;
            }
            if (aVar == null || (n5 = aVar.f438l) == null) {
                f5 = 0.0f;
            } else {
                f5 = n5.f452A;
            }
            if (aVar == null || (n4 = aVar.f438l) == null) {
                f6 = 0.0f;
            } else {
                f6 = n4.f479y;
            }
            if (aVar == null || (n3 = aVar.f438l) == null) {
                f7 = 0.0f;
            } else {
                f7 = n3.f453B;
            }
            if (aVar == null || (n2 = aVar.f438l) == null) {
                i2 = 0;
            } else {
                i2 = n2.f454C;
            }
            float f9 = f2;
            this.f349P.springConfig(f8, f9, f3, f4, f5, f6, f7, i2);
            int i3 = this.f385x;
            this.f337I = f9;
            this.f385x = i3;
            this.f377t = this.f349P;
            this.f339J = false;
            this.f327D = getNanoTime();
            invalidate();
        }
    }

    public void transitionToEnd() {
        l(1.0f);
        this.f384w0 = null;
    }

    public void transitionToStart() {
        l(0.0f);
    }

    public void transitionToState(int i2) {
        if (!isAttachedToWindow()) {
            if (this.f382v0 == null) {
                this.f382v0 = new E(this);
            }
            this.f382v0.setEndState(i2);
            return;
        }
        transitionToState(i2, -1, -1);
    }

    public final int u(String str) {
        Integer num;
        J j2 = this.f375s;
        if (j2 == null || (num = (Integer) j2.f416i.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public void updateState(int i2, androidx.constraintlayout.widget.g gVar) {
        J j2 = this.f375s;
        if (j2 != null) {
            j2.setConstraintSet(i2, gVar);
        }
        updateState();
        if (this.f385x == i2) {
            gVar.applyTo(this);
        }
    }

    public void updateStateAnimate(int i2, androidx.constraintlayout.widget.g gVar, int i3) {
        if (this.f375s != null && this.f385x == i2) {
            updateState(R.id.view_transition, r(i2));
            setState(R.id.view_transition, -1, -1);
            updateState(i2, gVar);
            J.a aVar = new J.a(-1, this.f375s, R.id.view_transition, i2);
            aVar.setDuration(i3);
            setTransition(aVar);
            transitionToEnd();
        }
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [java.lang.Object, Y.r] */
    public final void v() {
        J.a aVar;
        N n2;
        View view;
        J j2 = this.f375s;
        if (j2 != null) {
            if (j2.a(this, this.f385x)) {
                requestLayout();
                return;
            }
            int i2 = this.f385x;
            if (i2 != -1) {
                this.f375s.addOnClickListeners(this, i2);
            }
            if (this.f375s.q() && (aVar = this.f375s.f411c) != null && (n2 = aVar.f438l) != null) {
                int i3 = n2.f459d;
                if (i3 != -1) {
                    H h = n2.f472r;
                    view = h.findViewById(i3);
                    if (view == null) {
                        Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + C0039b.c(h.getContext(), n2.f459d));
                    }
                } else {
                    view = null;
                }
                if (view instanceof NestedScrollView) {
                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                    nestedScrollView.setOnTouchListener(new L(0));
                    nestedScrollView.setOnScrollChangeListener(new Object());
                }
            }
        }
    }

    public void viewTransition(int i2, View... viewArr) {
        J j2 = this.f375s;
        if (j2 != null) {
            j2.viewTransition(i2, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    public final void w() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f343L != null || ((copyOnWriteArrayList = this.f362f0) != null && !copyOnWriteArrayList.isEmpty())) {
            ArrayList arrayList = this.f347N0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                F f2 = this.f343L;
                if (f2 != null) {
                    f2.onTransitionCompleted(this, num.intValue());
                }
                CopyOnWriteArrayList copyOnWriteArrayList2 = this.f362f0;
                if (copyOnWriteArrayList2 != null) {
                    Iterator it2 = copyOnWriteArrayList2.iterator();
                    while (it2.hasNext()) {
                        ((F) it2.next()).onTransitionCompleted(this, num.intValue());
                    }
                }
            }
            arrayList.clear();
        }
    }

    public void transitionToStart(Runnable runnable) {
        l(0.0f);
        this.f384w0 = runnable;
    }

    public void transitionToEnd(Runnable runnable) {
        l(1.0f);
        this.f384w0 = runnable;
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
    }

    public void transitionToState(int i2, int i3) {
        if (!isAttachedToWindow()) {
            if (this.f382v0 == null) {
                this.f382v0 = new E(this);
            }
            this.f382v0.setEndState(i2);
            return;
        }
        transitionToState(i2, -1, -1, i3);
    }

    public void updateState() {
        this.f338I0.d(this.f375s.b(this.f383w), this.f375s.b(this.f387y));
        rebuildScene();
    }

    public void setState(int i2, int i3, int i4) {
        setState(G.f316b);
        this.f385x = i2;
        this.f383w = -1;
        this.f387y = -1;
        e eVar = this.f2638k;
        if (eVar != null) {
            eVar.updateConstraints(i2, (float) i3, (float) i4);
            return;
        }
        J j2 = this.f375s;
        if (j2 != null) {
            j2.b(i2).applyTo(this);
        }
    }

    public void setProgress(float f2) {
        int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i2 < 0 || f2 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f382v0 == null) {
                this.f382v0 = new E(this);
            }
            this.f382v0.setProgress(f2);
            return;
        }
        G g2 = G.f318d;
        G g3 = G.f317c;
        if (i2 <= 0) {
            if (this.f333G == 1.0f && this.f385x == this.f387y) {
                setState(g3);
            }
            this.f385x = this.f383w;
            if (this.f333G == 0.0f) {
                setState(g2);
            }
        } else if (f2 >= 1.0f) {
            if (this.f333G == 0.0f && this.f385x == this.f383w) {
                setState(g3);
            }
            this.f385x = this.f387y;
            if (this.f333G == 1.0f) {
                setState(g2);
            }
        } else {
            this.f385x = -1;
            setState(g3);
        }
        if (this.f375s != null) {
            this.f339J = true;
            this.f337I = f2;
            this.f331F = f2;
            this.f335H = -1;
            this.f327D = -1;
            this.f377t = null;
            this.f341K = true;
            invalidate();
        }
    }

    public void transitionToState(int i2, int i3, int i4) {
        transitionToState(i2, i3, i4, -1);
    }

    public void transitionToState(int i2, int i3, int i4, int i5) {
        m mVar;
        J j2 = this.f375s;
        if (!(j2 == null || (mVar = j2.f410b) == null)) {
            int i6 = this.f385x;
            float f2 = (float) i3;
            float f3 = (float) i4;
            D.k kVar = (D.k) mVar.f763b.get(i2);
            if (kVar == null) {
                i6 = i2;
            } else {
                ArrayList arrayList = kVar.f755b;
                int i7 = kVar.f756c;
                if (f2 != -1.0f && f3 != -1.0f) {
                    Iterator it = arrayList.iterator();
                    l lVar = null;
                    while (true) {
                        if (it.hasNext()) {
                            l lVar2 = (l) it.next();
                            if (lVar2.a(f2, f3)) {
                                if (i6 == lVar2.f761e) {
                                    break;
                                }
                                lVar = lVar2;
                            }
                        } else if (lVar != null) {
                            i6 = lVar.f761e;
                        }
                    }
                } else if (i7 != i6) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (i6 == ((l) it2.next()).f761e) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                i6 = i7;
            }
            if (i6 != -1) {
                i2 = i6;
            }
        }
        int i8 = this.f385x;
        if (i8 != i2) {
            if (this.f383w == i2) {
                l(0.0f);
                if (i5 > 0) {
                    this.f329E = ((float) i5) / 1000.0f;
                }
            } else if (this.f387y == i2) {
                l(1.0f);
                if (i5 > 0) {
                    this.f329E = ((float) i5) / 1000.0f;
                }
            } else {
                this.f387y = i2;
                if (i8 != -1) {
                    setTransition(i8, i2);
                    l(1.0f);
                    this.f333G = 0.0f;
                    transitionToEnd();
                    if (i5 > 0) {
                        this.f329E = ((float) i5) / 1000.0f;
                        return;
                    }
                    return;
                }
                this.f348O = false;
                this.f337I = 1.0f;
                this.f331F = 0.0f;
                this.f333G = 0.0f;
                this.f335H = getNanoTime();
                this.f327D = getNanoTime();
                this.f339J = false;
                this.f377t = null;
                if (i5 == -1) {
                    this.f329E = ((float) this.f375s.c()) / 1000.0f;
                }
                this.f383w = -1;
                this.f375s.p(-1, this.f387y);
                SparseArray sparseArray = new SparseArray();
                if (i5 == 0) {
                    this.f329E = ((float) this.f375s.c()) / 1000.0f;
                } else if (i5 > 0) {
                    this.f329E = ((float) i5) / 1000.0f;
                }
                int childCount = getChildCount();
                HashMap hashMap = this.f325C;
                hashMap.clear();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = getChildAt(i9);
                    hashMap.put(childAt, new r(childAt));
                    sparseArray.put(childAt.getId(), (r) hashMap.get(childAt));
                }
                this.f341K = true;
                androidx.constraintlayout.widget.g b3 = this.f375s.b(i2);
                B b4 = this.f338I0;
                b4.d((androidx.constraintlayout.widget.g) null, b3);
                rebuildScene();
                b4.build();
                int childCount2 = getChildCount();
                for (int i10 = 0; i10 < childCount2; i10++) {
                    View childAt2 = getChildAt(i10);
                    r rVar = (r) hashMap.get(childAt2);
                    if (rVar != null) {
                        I i11 = rVar.f650f;
                        i11.f394c = 0.0f;
                        i11.f395d = 0.0f;
                        i11.d(childAt2.getX(), childAt2.getY(), (float) childAt2.getWidth(), (float) childAt2.getHeight());
                        rVar.h.setState(childAt2);
                    }
                }
                int width = getWidth();
                int height = getHeight();
                for (int i12 = 0; i12 < childCount; i12++) {
                    r rVar2 = (r) hashMap.get(getChildAt(i12));
                    if (rVar2 != null) {
                        this.f375s.getKeyFrames(rVar2);
                        rVar2.setup(width, height, this.f329E, getNanoTime());
                    }
                }
                J.a aVar = this.f375s.f411c;
                float f4 = aVar != null ? aVar.f435i : 0.0f;
                if (f4 != 0.0f) {
                    float f5 = Float.MAX_VALUE;
                    float f6 = -3.4028235E38f;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        I i14 = ((r) hashMap.get(getChildAt(i13))).f651g;
                        float f7 = i14.f397f + i14.f396e;
                        f5 = Math.min(f5, f7);
                        f6 = Math.max(f6, f7);
                    }
                    for (int i15 = 0; i15 < childCount; i15++) {
                        r rVar3 = (r) hashMap.get(getChildAt(i15));
                        I i16 = rVar3.f651g;
                        float f8 = i16.f396e;
                        float f9 = i16.f397f;
                        rVar3.f657n = 1.0f / (1.0f - f4);
                        rVar3.f656m = f4 - ((((f8 + f9) - f5) * f4) / (f6 - f5));
                    }
                }
                this.f331F = 0.0f;
                this.f333G = 0.0f;
                this.f341K = true;
                invalidate();
            }
        }
    }

    public void setTransition(int i2) {
        J.a aVar;
        float f2;
        J j2 = this.f375s;
        if (j2 != null) {
            Iterator it = j2.f413e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    aVar = null;
                    break;
                }
                aVar = (J.a) it.next();
                if (aVar.f428a == i2) {
                    break;
                }
            }
            this.f383w = aVar.f431d;
            this.f387y = aVar.f430c;
            if (!isAttachedToWindow()) {
                if (this.f382v0 == null) {
                    this.f382v0 = new E(this);
                }
                this.f382v0.setStartState(this.f383w);
                this.f382v0.setEndState(this.f387y);
                return;
            }
            int i3 = this.f385x;
            float f3 = 0.0f;
            if (i3 == this.f383w) {
                f2 = 0.0f;
            } else {
                f2 = i3 == this.f387y ? 1.0f : Float.NaN;
            }
            this.f375s.setTransition(aVar);
            this.f338I0.d(this.f375s.b(this.f383w), this.f375s.b(this.f387y));
            rebuildScene();
            if (this.f333G != f2) {
                if (f2 == 0.0f) {
                    m(true);
                    this.f375s.b(this.f383w).applyTo(this);
                } else if (f2 == 1.0f) {
                    m(false);
                    this.f375s.b(this.f387y).applyTo(this);
                }
            }
            if (!Float.isNaN(f2)) {
                f3 = f2;
            }
            this.f333G = f3;
            if (Float.isNaN(f2)) {
                Log.v("MotionLayout", C0039b.b() + " transitionToStart ");
                transitionToStart();
                return;
            }
            setProgress(f2);
        }
    }

    public void setTransition(J.a aVar) {
        int i2;
        long j2;
        this.f375s.setTransition(aVar);
        setState(G.f316b);
        int i3 = this.f385x;
        J.a aVar2 = this.f375s.f411c;
        int i4 = -1;
        if (aVar2 == null) {
            i2 = -1;
        } else {
            i2 = aVar2.f430c;
        }
        if (i3 == i2) {
            this.f333G = 1.0f;
            this.f331F = 1.0f;
            this.f337I = 1.0f;
        } else {
            this.f333G = 0.0f;
            this.f331F = 0.0f;
            this.f337I = 0.0f;
        }
        if ((aVar.f444r & 1) != 0) {
            j2 = -1;
        } else {
            j2 = getNanoTime();
        }
        this.f335H = j2;
        int h = this.f375s.h();
        J j3 = this.f375s;
        J.a aVar3 = j3.f411c;
        if (aVar3 != null) {
            i4 = aVar3.f430c;
        }
        if (h != this.f383w || i4 != this.f387y) {
            this.f383w = h;
            this.f387y = i4;
            j3.p(h, i4);
            androidx.constraintlayout.widget.g b3 = this.f375s.b(this.f383w);
            androidx.constraintlayout.widget.g b4 = this.f375s.b(this.f387y);
            B b5 = this.f338I0;
            b5.d(b3, b4);
            b5.setMeasuredId(this.f383w, this.f387y);
            b5.reEvaluateState();
            rebuildScene();
        }
    }

    public H(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        t(attributeSet);
    }

    public H(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        t(attributeSet);
    }
}
