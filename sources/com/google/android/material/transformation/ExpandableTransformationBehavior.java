package com.google.android.material.transformation;

import D1.b;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: b  reason: collision with root package name */
    public AnimatorSet f4931b;

    public ExpandableTransformationBehavior() {
    }

    public void l(View view, View view2, boolean z2, boolean z3) {
        boolean z4;
        AnimatorSet animatorSet = this.f4931b;
        if (animatorSet != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            animatorSet.cancel();
        }
        AnimatorSet m2 = m(view, view2, z2, z4);
        this.f4931b = m2;
        m2.addListener(new b(this));
        this.f4931b.start();
        if (!z3) {
            this.f4931b.end();
        }
    }

    public abstract AnimatorSet m(View view, View view2, boolean z2, boolean z3);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
