package com.google.android.material.behavior;

import W0.a;
import Y0.b;
import Y1.H;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.syrstore.buds3prosamsung.R;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.a {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f4360a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public int f4361b;

    /* renamed from: c  reason: collision with root package name */
    public int f4362c;

    /* renamed from: d  reason: collision with root package name */
    public TimeInterpolator f4363d;

    /* renamed from: e  reason: collision with root package name */
    public TimeInterpolator f4364e;

    /* renamed from: f  reason: collision with root package name */
    public int f4365f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f4366g = 2;
    public int h = 0;

    /* renamed from: i  reason: collision with root package name */
    public ViewPropertyAnimator f4367i;

    public HideBottomViewOnScrollBehavior() {
    }

    public void addOnScrollStateChangedListener(b bVar) {
        this.f4360a.add(bVar);
    }

    public void clearOnScrollStateChangedListeners() {
        this.f4360a.clear();
    }

    public boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
        this.f4365f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f4361b = H.H(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f4362c = H.H(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f4363d = H.I(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f1806d);
        this.f4364e = H.I(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f1805c);
        return false;
    }

    public boolean j(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
        return i2 == 2;
    }

    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v2, View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (i3 > 0) {
            slideDown(v2);
        } else if (i3 < 0) {
            slideUp(v2);
        }
    }

    public void removeOnScrollStateChangedListener(b bVar) {
        this.f4360a.remove(bVar);
    }

    public void setAdditionalHiddenOffsetY(V v2, int i2) {
        this.h = i2;
        if (this.f4366g == 1) {
            v2.setTranslationY((float) (this.f4365f + i2));
        }
    }

    public void slideDown(V v2, boolean z2) {
        if (this.f4366g != 1) {
            ViewPropertyAnimator viewPropertyAnimator = this.f4367i;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v2.clearAnimation();
            }
            this.f4366g = 1;
            Iterator it = this.f4360a.iterator();
            if (!it.hasNext()) {
                int i2 = this.f4365f + this.h;
                if (z2) {
                    this.f4367i = v2.animate().translationY((float) i2).setInterpolator(this.f4364e).setDuration((long) this.f4362c).setListener(new Y0.a(this));
                    return;
                }
                v2.setTranslationY((float) i2);
                return;
            }
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public void slideUp(V v2, boolean z2) {
        if (this.f4366g != 2) {
            ViewPropertyAnimator viewPropertyAnimator = this.f4367i;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v2.clearAnimation();
            }
            this.f4366g = 2;
            Iterator it = this.f4360a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            } else if (z2) {
                this.f4367i = v2.animate().translationY((float) 0).setInterpolator(this.f4363d).setDuration((long) this.f4361b).setListener(new Y0.a(this));
            } else {
                v2.setTranslationY((float) 0);
            }
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void slideUp(V v2) {
        slideUp(v2, true);
    }

    public void slideDown(V v2) {
        slideDown(v2, true);
    }
}
