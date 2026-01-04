package com.google.android.material.floatingactionbutton;

import F.b;
import S.C0126c0;
import S.C0167x0;
import W0.h;
import Y.H;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import m1.C0525a;
import m1.c;
import n.C0592y;
import n.D;
import n1.d;
import n1.k;
import n1.l;
import n1.m;
import n1.n;
import n1.w;
import n1.y;
import o1.C0620h;
import o1.F;
import o1.M;
import o1.N;
import s.C0709l;
import w1.C0761h;
import w1.C0762i;
import w1.C0765l;
import w1.t;
import z1.C0846a;

public class FloatingActionButton extends N implements C0126c0, H, C0525a, t, androidx.coordinatorlayout.widget.a {

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f4669b;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuff.Mode f4670c;

    /* renamed from: d  reason: collision with root package name */
    public ColorStateList f4671d;

    /* renamed from: e  reason: collision with root package name */
    public PorterDuff.Mode f4672e;

    /* renamed from: f  reason: collision with root package name */
    public ColorStateList f4673f;

    /* renamed from: g  reason: collision with root package name */
    public int f4674g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public int f4675i;

    /* renamed from: j  reason: collision with root package name */
    public int f4676j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4677k;

    /* renamed from: l  reason: collision with root package name */
    public final Rect f4678l;

    /* renamed from: m  reason: collision with root package name */
    public final Rect f4679m;

    /* renamed from: n  reason: collision with root package name */
    public final D f4680n;

    /* renamed from: o  reason: collision with root package name */
    public final c f4681o;

    /* renamed from: p  reason: collision with root package name */
    public y f4682p;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public /* bridge */ /* synthetic */ void onAttachedToLayoutParams(CoordinatorLayout.b bVar) {
            super.onAttachedToLayoutParams(bVar);
        }

        public /* bridge */ /* synthetic */ void setAutoHideEnabled(boolean z2) {
            super.setAutoHideEnabled(z2);
        }

        public /* bridge */ /* synthetic */ void setInternalAutoHideListener(a aVar) {
            super.setInternalAutoHideListener(aVar);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static abstract class a {
        public void onHidden(FloatingActionButton floatingActionButton) {
        }

        public void onShown(FloatingActionButton floatingActionButton) {
        }
    }

    public FloatingActionButton(Context context) {
        this(context, (AttributeSet) null);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [n1.y, n1.w] */
    private w getImpl() {
        if (this.f4682p == null) {
            this.f4682p = new w(this, new k(this));
        }
        return this.f4682p;
    }

    public void addOnHideAnimationListener(Animator.AnimatorListener animatorListener) {
        getImpl().addOnHideAnimationListener(animatorListener);
    }

    public void addOnShowAnimationListener(Animator.AnimatorListener animatorListener) {
        w impl = getImpl();
        if (impl.f6359s == null) {
            impl.f6359s = new ArrayList();
        }
        impl.f6359s.add(animatorListener);
    }

    public void addTransformationCallback(W0.k kVar) {
        w impl = getImpl();
        l lVar = new l(this, kVar);
        if (impl.f6361u == null) {
            impl.f6361u = new ArrayList();
        }
        impl.f6361u.add(lVar);
    }

    public final int b(int i2) {
        int i3 = this.h;
        if (i3 != 0) {
            return i3;
        }
        Resources resources = getResources();
        if (i2 != -1) {
            if (i2 != 1) {
                return resources.getDimensionPixelSize(R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return b(1);
        } else {
            return b(0);
        }
    }

    public final void c(a aVar, boolean z2) {
        c cVar;
        int i2;
        AnimatorSet animatorSet;
        w impl = getImpl();
        if (aVar == null) {
            cVar = null;
        } else {
            cVar = new c(this, aVar);
        }
        if (impl.f6362v.getVisibility() == 0) {
            if (impl.f6358r == 1) {
                return;
            }
        } else if (impl.f6358r != 2) {
            return;
        }
        Animator animator = impl.f6352l;
        if (animator != null) {
            animator.cancel();
        }
        Method method = C0167x0.f1675a;
        FloatingActionButton floatingActionButton = impl.f6362v;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            if (z2) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            floatingActionButton.internalSetVisibility(i2, z2);
            if (cVar != null) {
                cVar.onHidden();
                return;
            }
            return;
        }
        h hVar = impl.f6354n;
        if (hVar != null) {
            animatorSet = impl.b(hVar, 0.0f, 0.0f, 0.0f);
        } else {
            animatorSet = impl.c(w.f6332F, 0.0f, 0.4f, w.f6333G, 0.4f);
        }
        animatorSet.addListener(new m(impl, z2, cVar));
        ArrayList arrayList = impl.f6360t;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSet.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSet.start();
    }

    public void clearCustomSize() {
        setCustomSize(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0017 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d() {
        /*
            r3 = this;
            n1.w r0 = r3.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f6362v
            int r1 = r1.getVisibility()
            r2 = 1
            if (r1 != 0) goto L_0x0012
            int r0 = r0.f6358r
            if (r0 != r2) goto L_0x0018
            goto L_0x0017
        L_0x0012:
            int r0 = r0.f6358r
            r1 = 2
            if (r0 == r1) goto L_0x0018
        L_0x0017:
            return r2
        L_0x0018:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.d():boolean");
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0017 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e() {
        /*
            r3 = this;
            n1.w r0 = r3.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f6362v
            int r1 = r1.getVisibility()
            r2 = 1
            if (r1 == 0) goto L_0x0013
            int r0 = r0.f6358r
            r1 = 2
            if (r0 != r1) goto L_0x0018
            goto L_0x0017
        L_0x0013:
            int r0 = r0.f6358r
            if (r0 == r2) goto L_0x0018
        L_0x0017:
            return r2
        L_0x0018:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.e():boolean");
    }

    public final void f(Rect rect) {
        int i2 = rect.left;
        Rect rect2 = this.f4678l;
        rect.left = i2 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void g() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f4671d;
            if (colorStateList == null) {
                L.c.clearColorFilter(drawable);
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f4672e;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(C0592y.c(colorForState, mode));
        }
    }

    public ColorStateList getBackgroundTintList() {
        return this.f4669b;
    }

    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f4670c;
    }

    public CoordinatorLayout.a getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f6349i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f6350j;
    }

    public Drawable getContentBackground() {
        return getImpl().f6346e;
    }

    public int getCustomSize() {
        return this.h;
    }

    public int getExpandedComponentIdHint() {
        return this.f4681o.f5923c;
    }

    public h getHideMotionSpec() {
        return getImpl().f6354n;
    }

    public void getMeasuredContentRect(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        f(rect);
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f4673f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f4673f;
    }

    public C0765l getShapeAppearanceModel() {
        C0765l lVar = getImpl().f6342a;
        lVar.getClass();
        return lVar;
    }

    public h getShowMotionSpec() {
        return getImpl().f6353m;
    }

    public int getSize() {
        return this.f4674g;
    }

    public int getSizeDimension() {
        return b(this.f4674g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f4671d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f4672e;
    }

    public boolean getUseCompatPadding() {
        return this.f4677k;
    }

    public final void h(a aVar, boolean z2) {
        c cVar;
        boolean z3;
        AnimatorSet animatorSet;
        float f2;
        float f3;
        w impl = getImpl();
        if (aVar == null) {
            cVar = null;
        } else {
            cVar = new c(this, aVar);
        }
        boolean z4 = true;
        if (impl.f6362v.getVisibility() != 0) {
            if (impl.f6358r == 2) {
                return;
            }
        } else if (impl.f6358r != 1) {
            return;
        }
        Animator animator = impl.f6352l;
        if (animator != null) {
            animator.cancel();
        }
        if (impl.f6353m == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        Method method = C0167x0.f1675a;
        FloatingActionButton floatingActionButton = impl.f6362v;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            z4 = false;
        }
        Matrix matrix = impl.f6340A;
        if (z4) {
            if (floatingActionButton.getVisibility() != 0) {
                float f4 = 0.0f;
                floatingActionButton.setAlpha(0.0f);
                if (z3) {
                    f2 = 0.4f;
                } else {
                    f2 = 0.0f;
                }
                floatingActionButton.setScaleY(f2);
                if (z3) {
                    f3 = 0.4f;
                } else {
                    f3 = 0.0f;
                }
                floatingActionButton.setScaleX(f3);
                if (z3) {
                    f4 = 0.4f;
                }
                impl.f6356p = f4;
                impl.a(f4, matrix);
                floatingActionButton.setImageMatrix(matrix);
            }
            h hVar = impl.f6353m;
            if (hVar != null) {
                animatorSet = impl.b(hVar, 1.0f, 1.0f, 1.0f);
            } else {
                animatorSet = impl.c(w.f6330D, 1.0f, 1.0f, w.f6331E, 1.0f);
            }
            animatorSet.addListener(new n(impl, z2, cVar));
            ArrayList arrayList = impl.f6359s;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    animatorSet.addListener((Animator.AnimatorListener) it.next());
                }
            }
            animatorSet.start();
            return;
        }
        floatingActionButton.internalSetVisibility(0, z2);
        floatingActionButton.setAlpha(1.0f);
        floatingActionButton.setScaleY(1.0f);
        floatingActionButton.setScaleX(1.0f);
        impl.f6356p = 1.0f;
        impl.a(1.0f, matrix);
        floatingActionButton.setImageMatrix(matrix);
        if (cVar != null) {
            cVar.onShown();
        }
    }

    public void hide() {
        hide((a) null);
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w impl = getImpl();
        C0761h hVar = impl.f6343b;
        FloatingActionButton floatingActionButton = impl.f6362v;
        if (hVar != null) {
            C0762i.setParentAbsoluteElevation(floatingActionButton, hVar);
        }
        if (!(impl instanceof y)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (impl.f6341B == null) {
                impl.f6341B = new b(1, impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.f6341B);
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f6362v.getViewTreeObserver();
        b bVar = impl.f6341B;
        if (bVar != null) {
            viewTreeObserver.removeOnPreDrawListener(bVar);
            impl.f6341B = null;
        }
    }

    public final void onMeasure(int i2, int i3) {
        int sizeDimension = getSizeDimension();
        this.f4675i = (sizeDimension - this.f4676j) / 2;
        getImpl().q();
        int min = Math.min(View.resolveSize(sizeDimension, i2), View.resolveSize(sizeDimension, i3));
        Rect rect = this.f4678l;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0846a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0846a aVar = (C0846a) parcelable;
        super.onRestoreInstanceState(aVar.f2075a);
        Bundle bundle = (Bundle) aVar.f8050c.getOrDefault("expandableWidgetHelper", (Object) null);
        bundle.getClass();
        this.f4681o.onRestoreInstanceState(bundle);
    }

    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        C0846a aVar = new C0846a(onSaveInstanceState);
        C0709l lVar = aVar.f8050c;
        c cVar = this.f4681o;
        cVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", cVar.f5922b);
        bundle.putInt("expandedComponentIdHint", cVar.f5923c);
        lVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i2;
        if (motionEvent.getAction() == 0) {
            Rect rect = this.f4679m;
            getMeasuredContentRect(rect);
            y yVar = this.f4682p;
            if (yVar.f6347f) {
                i2 = Math.max((yVar.f6351k - yVar.f6362v.getSizeDimension()) / 2, 0);
            } else {
                i2 = 0;
            }
            int i3 = -i2;
            rect.inset(i3, i3);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeOnHideAnimationListener(Animator.AnimatorListener animatorListener) {
        getImpl().removeOnHideAnimationListener(animatorListener);
    }

    public void removeOnShowAnimationListener(Animator.AnimatorListener animatorListener) {
        ArrayList arrayList = getImpl().f6359s;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    public void removeTransformationCallback(W0.k kVar) {
        w impl = getImpl();
        l lVar = new l(this, kVar);
        ArrayList arrayList = impl.f6361u;
        if (arrayList != null) {
            arrayList.remove(lVar);
        }
    }

    public void setBackgroundColor(int i2) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    public void setBackgroundResource(int i2) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f4669b != colorStateList) {
            this.f4669b = colorStateList;
            w impl = getImpl();
            C0761h hVar = impl.f6343b;
            if (hVar != null) {
                hVar.setTintList(colorStateList);
            }
            d dVar = impl.f6345d;
            if (dVar != null) {
                if (colorStateList != null) {
                    dVar.f6296m = colorStateList.getColorForState(dVar.getState(), dVar.f6296m);
                }
                dVar.f6299p = colorStateList;
                dVar.f6297n = true;
                dVar.invalidateSelf();
            }
        }
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f4670c != mode) {
            this.f4670c = mode;
            C0761h hVar = getImpl().f6343b;
            if (hVar != null) {
                hVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f2) {
        w impl = getImpl();
        if (impl.h != f2) {
            impl.h = f2;
            impl.k(f2, impl.f6349i, impl.f6350j);
        }
    }

    public void setCompatElevationResource(int i2) {
        setCompatElevation(getResources().getDimension(i2));
    }

    public void setCompatHoveredFocusedTranslationZ(float f2) {
        w impl = getImpl();
        if (impl.f6349i != f2) {
            impl.f6349i = f2;
            impl.k(impl.h, f2, impl.f6350j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i2) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i2));
    }

    public void setCompatPressedTranslationZ(float f2) {
        w impl = getImpl();
        if (impl.f6350j != f2) {
            impl.f6350j = f2;
            impl.k(impl.h, impl.f6349i, f2);
        }
    }

    public void setCompatPressedTranslationZResource(int i2) {
        setCompatPressedTranslationZ(getResources().getDimension(i2));
    }

    public void setCustomSize(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        } else if (i2 != this.h) {
            this.h = i2;
            requestLayout();
        }
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        C0761h hVar = getImpl().f6343b;
        if (hVar != null) {
            hVar.setElevation(f2);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        if (z2 != getImpl().f6347f) {
            getImpl().f6347f = z2;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i2) {
        this.f4681o.setExpandedComponentIdHint(i2);
    }

    public void setHideMotionSpec(h hVar) {
        getImpl().f6354n = hVar;
    }

    public void setHideMotionSpecResource(int i2) {
        setHideMotionSpec(h.b(getContext(), i2));
    }

    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            w impl = getImpl();
            float f2 = impl.f6356p;
            impl.f6356p = f2;
            Matrix matrix = impl.f6340A;
            impl.a(f2, matrix);
            impl.f6362v.setImageMatrix(matrix);
            if (this.f4671d != null) {
                g();
            }
        }
    }

    public void setImageResource(int i2) {
        this.f4680n.setImageResource(i2);
        g();
    }

    public void setMaxImageSize(int i2) {
        this.f4676j = i2;
        w impl = getImpl();
        if (impl.f6357q != i2) {
            impl.f6357q = i2;
            float f2 = impl.f6356p;
            impl.f6356p = f2;
            Matrix matrix = impl.f6340A;
            impl.a(f2, matrix);
            impl.f6362v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i2) {
        setRippleColor(ColorStateList.valueOf(i2));
    }

    public void setScaleX(float f2) {
        super.setScaleX(f2);
        ArrayList arrayList = getImpl().f6361u;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l) ((n1.t) it.next())).onScaleChanged();
            }
        }
    }

    public void setScaleY(float f2) {
        super.setScaleY(f2);
        ArrayList arrayList = getImpl().f6361u;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l) ((n1.t) it.next())).onScaleChanged();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z2) {
        w impl = getImpl();
        impl.f6348g = z2;
        impl.q();
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        getImpl().n(lVar);
    }

    public void setShowMotionSpec(h hVar) {
        getImpl().f6353m = hVar;
    }

    public void setShowMotionSpecResource(int i2) {
        setShowMotionSpec(h.b(getContext(), i2));
    }

    public void setSize(int i2) {
        this.h = 0;
        if (i2 != this.f4674g) {
            this.f4674g = i2;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f4671d != colorStateList) {
            this.f4671d = colorStateList;
            g();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f4672e != mode) {
            this.f4672e = mode;
            g();
        }
    }

    public void setTranslationX(float f2) {
        super.setTranslationX(f2);
        getImpl().l();
    }

    public void setTranslationY(float f2) {
        super.setTranslationY(f2);
        getImpl().l();
    }

    public void setTranslationZ(float f2) {
        super.setTranslationZ(f2);
        getImpl().l();
    }

    public void setUseCompatPadding(boolean z2) {
        if (this.f4677k != z2) {
            this.f4677k = z2;
            getImpl().i();
        }
    }

    public void setVisibility(int i2) {
        super.setVisibility(i2);
    }

    public void show() {
        show((a) null);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.a {

        /* renamed from: a  reason: collision with root package name */
        public Rect f4683a;

        /* renamed from: b  reason: collision with root package name */
        public a f4684b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f4685c;

        public BaseBehavior() {
            this.f4685c = true;
        }

        public final boolean a(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f4678l;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public final boolean c(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean z2;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                l(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.b) {
                    z2 = ((CoordinatorLayout.b) layoutParams).f2905a instanceof BottomSheetBehavior;
                } else {
                    z2 = false;
                }
                if (z2) {
                    m(view2, floatingActionButton);
                }
            }
            return false;
        }

        public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
            int i3;
            boolean z2;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList e2 = coordinatorLayout.e(floatingActionButton);
            int size = e2.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                View view2 = (View) e2.get(i5);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams instanceof CoordinatorLayout.b) {
                        z2 = ((CoordinatorLayout.b) layoutParams).f2905a instanceof BottomSheetBehavior;
                    } else {
                        z2 = false;
                    }
                    if (z2 && m(view2, floatingActionButton)) {
                        break;
                    }
                } else if (l(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.onLayoutChild(floatingActionButton, i2);
            Rect rect = floatingActionButton.f4678l;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            CoordinatorLayout.b bVar = (CoordinatorLayout.b) floatingActionButton.getLayoutParams();
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - bVar.rightMargin) {
                i3 = rect.right;
            } else if (floatingActionButton.getLeft() <= bVar.leftMargin) {
                i3 = -rect.left;
            } else {
                i3 = 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - bVar.bottomMargin) {
                i4 = rect.bottom;
            } else if (floatingActionButton.getTop() <= bVar.topMargin) {
                i4 = -rect.top;
            }
            if (i4 != 0) {
                C0167x0.offsetTopAndBottom(floatingActionButton, i4);
            }
            if (i3 == 0) {
                return true;
            }
            C0167x0.offsetLeftAndRight(floatingActionButton, i3);
            return true;
        }

        public final boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            boolean z2;
            CoordinatorLayout.b bVar = (CoordinatorLayout.b) floatingActionButton.getLayoutParams();
            if (this.f4685c && bVar.f2910f == appBarLayout.getId() && floatingActionButton.getUserSetVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
            if (this.f4683a == null) {
                this.f4683a = new Rect();
            }
            Rect rect = this.f4683a;
            C0620h.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.c(this.f4684b, false);
            } else {
                floatingActionButton.h(this.f4684b, false);
            }
            return true;
        }

        public final boolean m(View view, FloatingActionButton floatingActionButton) {
            boolean z2;
            CoordinatorLayout.b bVar = (CoordinatorLayout.b) floatingActionButton.getLayoutParams();
            if (this.f4685c && bVar.f2910f == view.getId() && floatingActionButton.getUserSetVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((CoordinatorLayout.b) floatingActionButton.getLayoutParams()).topMargin) {
                floatingActionButton.c(this.f4684b, false);
            } else {
                floatingActionButton.h(this.f4684b, false);
            }
            return true;
        }

        public void onAttachedToLayoutParams(CoordinatorLayout.b bVar) {
            if (bVar.h == 0) {
                bVar.h = 80;
            }
        }

        public void setAutoHideEnabled(boolean z2) {
            this.f4685c = z2;
        }

        public void setInternalAutoHideListener(a aVar) {
            this.f4684b = aVar;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1789n);
            this.f4685c = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public void hide(a aVar) {
        c(aVar, true);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f4673f != colorStateList) {
            this.f4673f = colorStateList;
            getImpl().m(this.f4673f);
        }
    }

    public void show(a aVar) {
        h(aVar, true);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i2) {
        super(C1.a.a(context, attributeSet, i2, 2131821371), attributeSet, i2);
        this.f4678l = new Rect();
        this.f4679m = new Rect();
        Context context2 = getContext();
        AttributeSet attributeSet2 = attributeSet;
        int i3 = i2;
        TypedArray d3 = F.d(context2, attributeSet2, V0.a.f1788m, i3, 2131821371, new int[0]);
        this.f4669b = com.bumptech.glide.d.s(context2, d3, 1);
        this.f4670c = M.d(d3.getInt(2, -1), (PorterDuff.Mode) null);
        this.f4673f = com.bumptech.glide.d.s(context2, d3, 12);
        this.f4674g = d3.getInt(7, -1);
        this.h = d3.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = d3.getDimensionPixelSize(3, 0);
        float dimension = d3.getDimension(4, 0.0f);
        float dimension2 = d3.getDimension(9, 0.0f);
        float dimension3 = d3.getDimension(11, 0.0f);
        this.f4677k = d3.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(d3.getDimensionPixelSize(10, 0));
        h a3 = h.a(context2, d3, 15);
        h a4 = h.a(context2, d3, 8);
        C0765l a5 = C0765l.c(context2, attributeSet2, i3, 2131821371, C0765l.f7363m).a();
        boolean z2 = d3.getBoolean(5, false);
        setEnabled(d3.getBoolean(0, true));
        d3.recycle();
        D d4 = new D(this);
        this.f4680n = d4;
        d4.loadFromAttributes(attributeSet2, i3);
        this.f4681o = new c(this);
        getImpl().n(a5);
        getImpl().g(this.f4669b, this.f4670c, this.f4673f, dimensionPixelSize);
        getImpl().f6351k = dimensionPixelSize2;
        w impl = getImpl();
        if (impl.h != dimension) {
            impl.h = dimension;
            impl.k(dimension, impl.f6349i, impl.f6350j);
        }
        w impl2 = getImpl();
        if (impl2.f6349i != dimension2) {
            impl2.f6349i = dimension2;
            impl2.k(impl2.h, dimension2, impl2.f6350j);
        }
        w impl3 = getImpl();
        if (impl3.f6350j != dimension3) {
            impl3.f6350j = dimension3;
            impl3.k(impl3.h, impl3.f6349i, dimension3);
        }
        getImpl().f6353m = a3;
        getImpl().f6354n = a4;
        getImpl().f6347f = z2;
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
