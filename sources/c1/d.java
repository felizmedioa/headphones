package c1;

import A1.C0027l;
import S.C0167x0;
import V0.a;
import Y1.H;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import t1.c;
import w1.C0757d;
import w1.C0758e;
import w1.C0761h;
import w1.C0764k;
import w1.C0765l;

public class d {

    /* renamed from: y  reason: collision with root package name */
    public static final double f4078y = Math.cos(Math.toRadians(45.0d));

    /* renamed from: z  reason: collision with root package name */
    public static final ColorDrawable f4079z;

    /* renamed from: a  reason: collision with root package name */
    public final b f4080a;

    /* renamed from: b  reason: collision with root package name */
    public final Rect f4081b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final C0761h f4082c;

    /* renamed from: d  reason: collision with root package name */
    public final C0761h f4083d;

    /* renamed from: e  reason: collision with root package name */
    public int f4084e;

    /* renamed from: f  reason: collision with root package name */
    public int f4085f;

    /* renamed from: g  reason: collision with root package name */
    public int f4086g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public Drawable f4087i;

    /* renamed from: j  reason: collision with root package name */
    public Drawable f4088j;

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f4089k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f4090l;

    /* renamed from: m  reason: collision with root package name */
    public C0765l f4091m;

    /* renamed from: n  reason: collision with root package name */
    public ColorStateList f4092n;

    /* renamed from: o  reason: collision with root package name */
    public RippleDrawable f4093o;

    /* renamed from: p  reason: collision with root package name */
    public LayerDrawable f4094p;

    /* renamed from: q  reason: collision with root package name */
    public C0761h f4095q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f4096r = false;

    /* renamed from: s  reason: collision with root package name */
    public boolean f4097s;

    /* renamed from: t  reason: collision with root package name */
    public ValueAnimator f4098t;

    /* renamed from: u  reason: collision with root package name */
    public final TimeInterpolator f4099u;

    /* renamed from: v  reason: collision with root package name */
    public final int f4100v;

    /* renamed from: w  reason: collision with root package name */
    public final int f4101w;

    /* renamed from: x  reason: collision with root package name */
    public float f4102x = 0.0f;

    static {
        ColorDrawable colorDrawable;
        if (Build.VERSION.SDK_INT <= 28) {
            colorDrawable = new ColorDrawable();
        } else {
            colorDrawable = null;
        }
        f4079z = colorDrawable;
    }

    public d(b bVar, AttributeSet attributeSet, int i2, int i3) {
        this.f4080a = bVar;
        C0761h hVar = new C0761h(bVar.getContext(), attributeSet, i2, i3);
        this.f4082c = hVar;
        hVar.initializeElevationOverlay(bVar.getContext());
        hVar.setShadowColor(-12303292);
        C0765l lVar = hVar.f7319a.f7341a;
        lVar.getClass();
        C0765l.a aVar = new C0765l.a(lVar);
        TypedArray obtainStyledAttributes = bVar.getContext().obtainStyledAttributes(attributeSet, a.f1781e, i2, R.style.CardView);
        if (obtainStyledAttributes.hasValue(3)) {
            float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
            aVar.e(dimension);
            aVar.f(dimension);
            aVar.d(dimension);
            aVar.c(dimension);
        }
        this.f4083d = new C0761h();
        g(aVar.a());
        this.f4099u = H.I(bVar.getContext(), R.attr.motionEasingLinearInterpolator, W0.a.f1803a);
        this.f4100v = H.H(bVar.getContext(), R.attr.motionDurationShort2, 300);
        this.f4101w = H.H(bVar.getContext(), R.attr.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    public static float b(C0757d dVar, float f2) {
        if (dVar instanceof C0764k) {
            return (float) ((1.0d - f4078y) * ((double) f2));
        }
        if (dVar instanceof C0758e) {
            return f2 / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        C0757d dVar = this.f4091m.f7364a;
        C0761h hVar = this.f4082c;
        return Math.max(Math.max(b(dVar, hVar.i()), b(this.f4091m.f7365b, hVar.f7319a.f7341a.f7369f.a(hVar.g()))), Math.max(b(this.f4091m.f7366c, hVar.f7319a.f7341a.f7370g.a(hVar.g())), b(this.f4091m.f7367d, hVar.f7319a.f7341a.h.a(hVar.g()))));
    }

    public void animateCheckedIcon(boolean z2) {
        float f2;
        float f3;
        int i2;
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (z2) {
            f3 = 1.0f - this.f4102x;
        } else {
            f3 = this.f4102x;
        }
        ValueAnimator valueAnimator = this.f4098t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f4098t = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f4102x, f2});
        this.f4098t = ofFloat;
        ofFloat.addUpdateListener(new C0027l(1, this));
        this.f4098t.setInterpolator(this.f4099u);
        ValueAnimator valueAnimator2 = this.f4098t;
        if (z2) {
            i2 = this.f4100v;
        } else {
            i2 = this.f4101w;
        }
        valueAnimator2.setDuration((long) (((float) i2) * f3));
        this.f4098t.start();
    }

    public final LayerDrawable c() {
        if (this.f4093o == null) {
            int[] iArr = c.f6926a;
            this.f4095q = new C0761h(this.f4091m);
            this.f4093o = new RippleDrawable(this.f4089k, (Drawable) null, this.f4095q);
        }
        if (this.f4094p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f4093o, this.f4083d, this.f4088j});
            this.f4094p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f4094p;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.graphics.drawable.InsetDrawable, c1.c] */
    public final c d(Drawable drawable) {
        int i2;
        int i3;
        float f2;
        b bVar = this.f4080a;
        if (bVar.getUseCompatPadding()) {
            float maxCardElevation = bVar.getMaxCardElevation() * 1.5f;
            float f3 = 0.0f;
            if (h()) {
                f2 = a();
            } else {
                f2 = 0.0f;
            }
            int ceil = (int) Math.ceil((double) (maxCardElevation + f2));
            float maxCardElevation2 = bVar.getMaxCardElevation();
            if (h()) {
                f3 = a();
            }
            i3 = (int) Math.ceil((double) (maxCardElevation2 + f3));
            i2 = ceil;
        } else {
            i3 = 0;
            i2 = 0;
        }
        return new InsetDrawable(drawable, i3, i2, i3, i2);
    }

    public final void e(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f2;
        if (this.f4094p != null) {
            b bVar = this.f4080a;
            if (bVar.getUseCompatPadding()) {
                float maxCardElevation = bVar.getMaxCardElevation() * 1.5f;
                float f3 = 0.0f;
                if (h()) {
                    f2 = a();
                } else {
                    f2 = 0.0f;
                }
                i5 = (int) Math.ceil((double) ((maxCardElevation + f2) * 2.0f));
                float maxCardElevation2 = bVar.getMaxCardElevation();
                if (h()) {
                    f3 = a();
                }
                i4 = (int) Math.ceil((double) ((maxCardElevation2 + f3) * 2.0f));
            } else {
                i5 = 0;
                i4 = 0;
            }
            int i12 = this.f4086g;
            if ((i12 & 8388613) == 8388613) {
                i6 = ((i2 - this.f4084e) - this.f4085f) - i4;
            } else {
                i6 = this.f4084e;
            }
            if ((i12 & 80) == 80) {
                i7 = this.f4084e;
            } else {
                i7 = ((i3 - this.f4084e) - this.f4085f) - i5;
            }
            int i13 = i7;
            if ((i12 & 8388613) == 8388613) {
                i8 = this.f4084e;
            } else {
                i8 = ((i2 - this.f4084e) - this.f4085f) - i4;
            }
            if ((i12 & 80) == 80) {
                i9 = ((i3 - this.f4084e) - this.f4085f) - i5;
            } else {
                i9 = this.f4084e;
            }
            int i14 = i9;
            Method method = C0167x0.f1675a;
            if (bVar.getLayoutDirection() == 1) {
                i11 = i8;
                i10 = i6;
            } else {
                i10 = i8;
                i11 = i6;
            }
            this.f4094p.setLayerInset(2, i11, i14, i10, i13);
        }
    }

    public final void f(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = L.c.d(drawable).mutate();
            this.f4088j = mutate;
            L.c.setTintList(mutate, this.f4090l);
            setChecked(this.f4080a.f4076l);
        } else {
            this.f4088j = f4079z;
        }
        LayerDrawable layerDrawable = this.f4094p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f4088j);
        }
    }

    public final void g(C0765l lVar) {
        this.f4091m = lVar;
        C0761h hVar = this.f4082c;
        hVar.setShapeAppearanceModel(lVar);
        hVar.setShadowBitmapDrawingEnable(!hVar.f7319a.f7341a.e(hVar.g()));
        C0761h hVar2 = this.f4083d;
        if (hVar2 != null) {
            hVar2.setShapeAppearanceModel(lVar);
        }
        C0761h hVar3 = this.f4095q;
        if (hVar3 != null) {
            hVar3.setShapeAppearanceModel(lVar);
        }
    }

    public final boolean h() {
        b bVar = this.f4080a;
        if (!bVar.getPreventCornerOverlap()) {
            return false;
        }
        C0761h hVar = this.f4082c;
        if (!hVar.f7319a.f7341a.e(hVar.g()) || !bVar.getUseCompatPadding()) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        View view = this.f4080a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void j() {
        Drawable drawable;
        Drawable drawable2 = this.f4087i;
        if (i()) {
            drawable = c();
        } else {
            drawable = this.f4083d;
        }
        this.f4087i = drawable;
        if (drawable2 != drawable) {
            int i2 = Build.VERSION.SDK_INT;
            b bVar = this.f4080a;
            if (i2 < 23 || !(bVar.getForeground() instanceof InsetDrawable)) {
                bVar.setForeground(d(drawable));
            } else {
                ((InsetDrawable) bVar.getForeground()).setDrawable(drawable);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k() {
        /*
            r6 = this;
            c1.b r0 = r6.f4080a
            boolean r1 = r0.getPreventCornerOverlap()
            if (r1 == 0) goto L_0x001a
            w1.h r1 = r6.f4082c
            w1.h$a r2 = r1.f7319a
            w1.l r2 = r2.f7341a
            android.graphics.RectF r1 = r1.g()
            boolean r1 = r2.e(r1)
            if (r1 != 0) goto L_0x001a
            r1 = 1
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            r2 = 0
            if (r1 != 0) goto L_0x0027
            boolean r1 = r6.h()
            if (r1 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r1 = 0
            goto L_0x002b
        L_0x0027:
            float r1 = r6.a()
        L_0x002b:
            boolean r3 = r0.getPreventCornerOverlap()
            if (r3 == 0) goto L_0x0044
            boolean r3 = r0.getUseCompatPadding()
            if (r3 == 0) goto L_0x0044
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = f4078y
            double r2 = r2 - r4
            float r4 = r0.getCardViewRadius()
            double r4 = (double) r4
            double r2 = r2 * r4
            float r2 = (float) r2
        L_0x0044:
            float r1 = r1 - r2
            int r1 = (int) r1
            android.graphics.Rect r2 = r6.f4081b
            int r3 = r2.left
            int r3 = r3 + r1
            int r4 = r2.top
            int r4 = r4 + r1
            int r5 = r2.right
            int r5 = r5 + r1
            int r2 = r2.bottom
            int r2 = r2 + r1
            r0.f(r3, r4, r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.d.k():void");
    }

    public final void l() {
        boolean z2 = this.f4096r;
        b bVar = this.f4080a;
        if (!z2) {
            bVar.setBackgroundInternal(d(this.f4082c));
        }
        bVar.setForeground(d(this.f4087i));
    }

    public void setChecked(boolean z2) {
        setChecked(z2, false);
    }

    public void setChecked(boolean z2, boolean z3) {
        Drawable drawable = this.f4088j;
        if (drawable == null) {
            return;
        }
        if (z3) {
            animateCheckedIcon(z2);
            return;
        }
        drawable.setAlpha(z2 ? 255 : 0);
        this.f4102x = z2 ? 1.0f : 0.0f;
    }
}
