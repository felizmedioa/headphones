package com.google.android.material.floatingactionbutton;

import S.C0167x0;
import W0.h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import n1.C0601a;
import n1.c;
import n1.j;

public final class b extends c {

    /* renamed from: g  reason: collision with root package name */
    public final j f4689g;
    public final boolean h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f4690i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(ExtendedFloatingActionButton extendedFloatingActionButton, C0601a aVar, j jVar, boolean z2) {
        super(extendedFloatingActionButton, aVar);
        this.f4690i = extendedFloatingActionButton;
        this.f4689g = jVar;
        this.h = z2;
    }

    public final AnimatorSet a() {
        float f2;
        h hVar = this.f6284f;
        if (hVar == null) {
            if (this.f6283e == null) {
                this.f6283e = h.b(this.f6279a, c());
            }
            hVar = this.f6283e;
            hVar.getClass();
        }
        boolean g2 = hVar.g("width");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4690i;
        j jVar = this.f4689g;
        if (g2) {
            PropertyValuesHolder[] e2 = hVar.e("width");
            e2[0].setFloatValues(new float[]{(float) extendedFloatingActionButton.getWidth(), (float) jVar.b()});
            hVar.setPropertyValues("width", e2);
        }
        if (hVar.g("height")) {
            PropertyValuesHolder[] e3 = hVar.e("height");
            e3[0].setFloatValues(new float[]{(float) extendedFloatingActionButton.getHeight(), (float) jVar.c()});
            hVar.setPropertyValues("height", e3);
        }
        if (hVar.g("paddingStart")) {
            PropertyValuesHolder[] e4 = hVar.e("paddingStart");
            PropertyValuesHolder propertyValuesHolder = e4[0];
            Method method = C0167x0.f1675a;
            propertyValuesHolder.setFloatValues(new float[]{(float) extendedFloatingActionButton.getPaddingStart(), (float) jVar.f()});
            hVar.setPropertyValues("paddingStart", e4);
        }
        if (hVar.g("paddingEnd")) {
            PropertyValuesHolder[] e5 = hVar.e("paddingEnd");
            PropertyValuesHolder propertyValuesHolder2 = e5[0];
            Method method2 = C0167x0.f1675a;
            propertyValuesHolder2.setFloatValues(new float[]{(float) extendedFloatingActionButton.getPaddingEnd(), (float) jVar.d()});
            hVar.setPropertyValues("paddingEnd", e5);
        }
        if (hVar.g("labelOpacity")) {
            PropertyValuesHolder[] e6 = hVar.e("labelOpacity");
            float f3 = 1.0f;
            boolean z2 = this.h;
            if (z2) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (!z2) {
                f3 = 0.0f;
            }
            e6[0].setFloatValues(new float[]{f2, f3});
            hVar.setPropertyValues("labelOpacity", e6);
        }
        return d(hVar);
    }

    public final boolean b() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4690i;
        if (this.h == extendedFloatingActionButton.f4651C || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText())) {
            return true;
        }
        return false;
    }

    public final int c() {
        if (this.h) {
            return R.animator.mtrl_extended_fab_change_size_expand_motion_spec;
        }
        return R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    public void onAnimationEnd() {
        super.onAnimationEnd();
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4690i;
        extendedFloatingActionButton.f4652D = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams != null) {
            j jVar = this.f4689g;
            layoutParams.width = jVar.g().width;
            layoutParams.height = jVar.g().height;
        }
    }

    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4690i;
        extendedFloatingActionButton.f4651C = this.h;
        extendedFloatingActionButton.f4652D = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    public void onChange(ExtendedFloatingActionButton.b bVar) {
        if (bVar != null) {
            ExtendedFloatingActionButton extendedFloatingActionButton = this.f4690i;
            if (this.h) {
                bVar.onExtended(extendedFloatingActionButton);
            } else {
                bVar.onShrunken(extendedFloatingActionButton);
            }
        }
    }

    public void performNow() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4690i;
        boolean z2 = this.h;
        extendedFloatingActionButton.f4651C = z2;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams != null) {
            if (!z2) {
                extendedFloatingActionButton.f4655G = layoutParams.width;
                extendedFloatingActionButton.f4656H = layoutParams.height;
            }
            j jVar = this.f4689g;
            layoutParams.width = jVar.g().width;
            layoutParams.height = jVar.g().height;
            C0167x0.setPaddingRelative(extendedFloatingActionButton, jVar.f(), extendedFloatingActionButton.getPaddingTop(), jVar.d(), extendedFloatingActionButton.getPaddingBottom());
            extendedFloatingActionButton.requestLayout();
        }
    }
}
