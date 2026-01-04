package n1;

import F.b;
import L.c;
import R.g;
import W0.a;
import W0.f;
import W0.h;
import Y1.H;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.syrstore.buds3prosamsung.R;
import h0.C0466a;
import java.util.ArrayList;
import java.util.Iterator;
import w1.C0761h;
import w1.C0765l;
import w1.t;

public abstract class w {

    /* renamed from: C  reason: collision with root package name */
    public static final C0466a f6329C = a.f1805c;

    /* renamed from: D  reason: collision with root package name */
    public static final int f6330D = R.attr.motionDurationLong2;

    /* renamed from: E  reason: collision with root package name */
    public static final int f6331E = R.attr.motionEasingEmphasizedInterpolator;

    /* renamed from: F  reason: collision with root package name */
    public static final int f6332F = R.attr.motionDurationMedium1;

    /* renamed from: G  reason: collision with root package name */
    public static final int f6333G = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* renamed from: H  reason: collision with root package name */
    public static final int[] f6334H = {16842919, 16842910};

    /* renamed from: I  reason: collision with root package name */
    public static final int[] f6335I = {16843623, 16842908, 16842910};

    /* renamed from: J  reason: collision with root package name */
    public static final int[] f6336J = {16842908, 16842910};

    /* renamed from: K  reason: collision with root package name */
    public static final int[] f6337K = {16843623, 16842910};

    /* renamed from: L  reason: collision with root package name */
    public static final int[] f6338L = {16842910};

    /* renamed from: M  reason: collision with root package name */
    public static final int[] f6339M = new int[0];

    /* renamed from: A  reason: collision with root package name */
    public final Matrix f6340A = new Matrix();

    /* renamed from: B  reason: collision with root package name */
    public b f6341B;

    /* renamed from: a  reason: collision with root package name */
    public C0765l f6342a;

    /* renamed from: b  reason: collision with root package name */
    public C0761h f6343b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f6344c;

    /* renamed from: d  reason: collision with root package name */
    public d f6345d;

    /* renamed from: e  reason: collision with root package name */
    public LayerDrawable f6346e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6347f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6348g = true;
    public float h;

    /* renamed from: i  reason: collision with root package name */
    public float f6349i;

    /* renamed from: j  reason: collision with root package name */
    public float f6350j;

    /* renamed from: k  reason: collision with root package name */
    public int f6351k;

    /* renamed from: l  reason: collision with root package name */
    public Animator f6352l;

    /* renamed from: m  reason: collision with root package name */
    public h f6353m;

    /* renamed from: n  reason: collision with root package name */
    public h f6354n;

    /* renamed from: o  reason: collision with root package name */
    public float f6355o;

    /* renamed from: p  reason: collision with root package name */
    public float f6356p = 1.0f;

    /* renamed from: q  reason: collision with root package name */
    public int f6357q;

    /* renamed from: r  reason: collision with root package name */
    public int f6358r = 0;

    /* renamed from: s  reason: collision with root package name */
    public ArrayList f6359s;

    /* renamed from: t  reason: collision with root package name */
    public ArrayList f6360t;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList f6361u;

    /* renamed from: v  reason: collision with root package name */
    public final FloatingActionButton f6362v;

    /* renamed from: w  reason: collision with root package name */
    public final k f6363w;

    /* renamed from: x  reason: collision with root package name */
    public final Rect f6364x = new Rect();

    /* renamed from: y  reason: collision with root package name */
    public final RectF f6365y = new RectF();

    /* renamed from: z  reason: collision with root package name */
    public final RectF f6366z = new RectF();

    public w(FloatingActionButton floatingActionButton, k kVar) {
        this.f6362v = floatingActionButton;
        this.f6363w = kVar;
        o1.w wVar = new o1.w();
        y yVar = (y) this;
        wVar.addState(f6334H, d(new s(yVar, 1)));
        wVar.addState(f6335I, d(new s(yVar, 0)));
        wVar.addState(f6336J, d(new s(yVar, 0)));
        wVar.addState(f6337K, d(new s(yVar, 0)));
        wVar.addState(f6338L, d(new s(yVar, 2)));
        wVar.addState(f6339M, d(new v(yVar)));
        this.f6355o = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(v vVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f6329C);
        valueAnimator.setDuration(100);
        valueAnimator.addListener(vVar);
        valueAnimator.addUpdateListener(vVar);
        valueAnimator.setFloatValues(new float[]{0.0f, 1.0f});
        return valueAnimator;
    }

    public final void a(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f6362v.getDrawable();
        if (drawable != null && this.f6357q != 0) {
            RectF rectF = this.f6365y;
            RectF rectF2 = this.f6366z;
            rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
            float f3 = (float) this.f6357q;
            rectF2.set(0.0f, 0.0f, f3, f3);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            float f4 = ((float) this.f6357q) / 2.0f;
            matrix.postScale(f2, f2, f4, f4);
        }
    }

    public void addOnHideAnimationListener(Animator.AnimatorListener animatorListener) {
        if (this.f6360t == null) {
            this.f6360t = new ArrayList();
        }
        this.f6360t.add(animatorListener);
    }

    public final AnimatorSet b(h hVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f2};
        FloatingActionButton floatingActionButton = this.f6362v;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(floatingActionButton, property, fArr);
        hVar.f("opacity").apply(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(floatingActionButton, View.SCALE_X, new float[]{f3});
        hVar.f("scale").apply(ofFloat2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 26) {
            q qVar = new q(0);
            qVar.f6322b = new FloatEvaluator();
            ofFloat2.setEvaluator(qVar);
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, View.SCALE_Y, new float[]{f3});
        hVar.f("scale").apply(ofFloat3);
        if (i2 == 26) {
            q qVar2 = new q(0);
            qVar2.f6322b = new FloatEvaluator();
            ofFloat3.setEvaluator(qVar2);
        }
        arrayList.add(ofFloat3);
        Matrix matrix = this.f6340A;
        a(f4, matrix);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(floatingActionButton, new f(), new o(this), new Matrix[]{new Matrix(matrix)});
        hVar.f("iconScale").apply(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        W0.b.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(int i2, float f2, float f3, int i3, float f4) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        FloatingActionButton floatingActionButton = this.f6362v;
        ofFloat.addUpdateListener(new p(this, floatingActionButton.getAlpha(), f2, floatingActionButton.getScaleX(), f3, floatingActionButton.getScaleY(), this.f6356p, f4, new Matrix(this.f6340A)));
        arrayList.add(ofFloat);
        W0.b.playTogether(animatorSet, arrayList);
        animatorSet.setDuration((long) H.H(floatingActionButton.getContext(), i2, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(H.I(floatingActionButton.getContext(), i3, a.f1804b));
        return animatorSet;
    }

    public abstract float e();

    public void f(Rect rect) {
        float f2;
        int i2 = 0;
        if (this.f6347f) {
            i2 = Math.max((this.f6351k - this.f6362v.getSizeDimension()) / 2, 0);
        }
        if (this.f6348g) {
            f2 = e() + this.f6350j;
        } else {
            f2 = 0.0f;
        }
        int max = Math.max(i2, (int) Math.ceil((double) f2));
        int max2 = Math.max(i2, (int) Math.ceil((double) (f2 * 1.5f)));
        rect.set(max, max2, max, max2);
    }

    public abstract void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i2);

    public abstract void h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f2, float f3, float f4);

    public final void l() {
        ArrayList arrayList = this.f6361u;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l) ((t) it.next())).onTranslationChanged();
            }
        }
    }

    public void m(ColorStateList colorStateList) {
        Drawable drawable = this.f6344c;
        if (drawable != null) {
            c.setTintList(drawable, t1.c.a(colorStateList));
        }
    }

    public final void n(C0765l lVar) {
        this.f6342a = lVar;
        C0761h hVar = this.f6343b;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(lVar);
        }
        Drawable drawable = this.f6344c;
        if (drawable instanceof t) {
            ((t) drawable).setShapeAppearanceModel(lVar);
        }
        d dVar = this.f6345d;
        if (dVar != null) {
            dVar.setShapeAppearanceModel(lVar);
        }
    }

    public abstract boolean o();

    public abstract void p();

    public final void q() {
        Rect rect = this.f6364x;
        f(rect);
        g.b(this.f6346e, "Didn't initialize content background");
        boolean o2 = o();
        k kVar = this.f6363w;
        if (o2) {
            kVar.setBackgroundDrawable(new InsetDrawable(this.f6346e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            kVar.setBackgroundDrawable(this.f6346e);
        }
        kVar.setShadowPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void removeOnHideAnimationListener(Animator.AnimatorListener animatorListener) {
        ArrayList arrayList = this.f6360t;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }
}
