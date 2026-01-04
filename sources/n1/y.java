package n1;

import I.g;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import t1.c;
import w1.C0761h;
import w1.C0765l;

public final class y extends w {
    public StateListAnimator N;

    public final float e() {
        return this.f6362v.getElevation();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        r0 = r3.f6362v;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.graphics.Rect r4) {
        /*
            r3 = this;
            n1.k r0 = r3.f6363w
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r0.f6302a
            boolean r0 = r0.f4677k
            if (r0 == 0) goto L_0x000c
            super.f(r4)
            return
        L_0x000c:
            boolean r0 = r3.f6347f
            if (r0 == 0) goto L_0x0026
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r3.f6362v
            int r1 = r0.getSizeDimension()
            int r2 = r3.f6351k
            if (r1 < r2) goto L_0x001b
            goto L_0x0026
        L_0x001b:
            int r0 = r0.getSizeDimension()
            int r2 = r2 - r0
            int r2 = r2 / 2
            r4.set(r2, r2, r2, r2)
            return
        L_0x0026:
            r0 = 0
            r4.set(r0, r0, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.y.f(android.graphics.Rect):void");
    }

    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i2) {
        Drawable drawable;
        C0765l lVar = this.f6342a;
        lVar.getClass();
        C0761h hVar = new C0761h(lVar);
        this.f6343b = hVar;
        hVar.setTintList(colorStateList);
        if (mode != null) {
            this.f6343b.setTintMode(mode);
        }
        C0761h hVar2 = this.f6343b;
        FloatingActionButton floatingActionButton = this.f6362v;
        hVar2.initializeElevationOverlay(floatingActionButton.getContext());
        if (i2 > 0) {
            Context context = floatingActionButton.getContext();
            C0765l lVar2 = this.f6342a;
            lVar2.getClass();
            d dVar = new d(lVar2);
            int b3 = g.b(context, R.color.design_fab_stroke_top_outer_color);
            int b4 = g.b(context, R.color.design_fab_stroke_top_inner_color);
            int b5 = g.b(context, R.color.design_fab_stroke_end_inner_color);
            int b6 = g.b(context, R.color.design_fab_stroke_end_outer_color);
            dVar.f6292i = b3;
            dVar.f6293j = b4;
            dVar.f6294k = b5;
            dVar.f6295l = b6;
            dVar.setBorderWidth((float) i2);
            if (colorStateList != null) {
                dVar.f6296m = colorStateList.getColorForState(dVar.getState(), dVar.f6296m);
            }
            dVar.f6299p = colorStateList;
            dVar.f6297n = true;
            dVar.invalidateSelf();
            this.f6345d = dVar;
            d dVar2 = this.f6345d;
            dVar2.getClass();
            C0761h hVar3 = this.f6343b;
            hVar3.getClass();
            drawable = new LayerDrawable(new Drawable[]{dVar2, hVar3});
        } else {
            this.f6345d = null;
            drawable = this.f6343b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(c.a(colorStateList2), drawable, (Drawable) null);
        this.f6344c = rippleDrawable;
        this.f6346e = rippleDrawable;
    }

    public final void i() {
        q();
    }

    public final void j(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            FloatingActionButton floatingActionButton = this.f6362v;
            if (floatingActionButton.isEnabled()) {
                floatingActionButton.setElevation(this.h);
                if (floatingActionButton.isPressed()) {
                    floatingActionButton.setTranslationZ(this.f6350j);
                } else if (floatingActionButton.isFocused() || floatingActionButton.isHovered()) {
                    floatingActionButton.setTranslationZ(this.f6349i);
                } else {
                    floatingActionButton.setTranslationZ(0.0f);
                }
            } else {
                floatingActionButton.setElevation(0.0f);
                floatingActionButton.setTranslationZ(0.0f);
            }
        }
    }

    public final void k(float f2, float f3, float f4) {
        int i2 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f6362v;
        if (i2 == 21) {
            floatingActionButton.refreshDrawableState();
        } else if (floatingActionButton.getStateListAnimator() == this.N) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(w.f6334H, r(f2, f4));
            stateListAnimator.addState(w.f6335I, r(f2, f3));
            stateListAnimator.addState(w.f6336J, r(f2, f3));
            stateListAnimator.addState(w.f6337K, r(f2, f3));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", new float[]{f2}).setDuration(0));
            if (i2 >= 22 && i2 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{floatingActionButton.getTranslationZ()}).setDuration(100));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{0.0f}).setDuration(100));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(w.f6329C);
            stateListAnimator.addState(w.f6338L, animatorSet);
            stateListAnimator.addState(w.f6339M, r(0.0f, 0.0f));
            this.N = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (o()) {
            q();
        }
    }

    public final void m(ColorStateList colorStateList) {
        Drawable drawable = this.f6344c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(c.a(colorStateList));
        } else {
            super.m(colorStateList);
        }
    }

    public final boolean o() {
        if (this.f6363w.f6302a.f4677k) {
            return true;
        }
        if (!this.f6347f || this.f6362v.getSizeDimension() >= this.f6351k) {
            return false;
        }
        return true;
    }

    public final AnimatorSet r(float f2, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f2};
        FloatingActionButton floatingActionButton = this.f6362v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0)).with(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{f3}).setDuration(100));
        animatorSet.setInterpolator(w.f6329C);
        return animatorSet;
    }

    public final void h() {
    }

    public final void p() {
    }
}
