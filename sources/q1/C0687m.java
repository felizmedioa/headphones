package q1;

import S.C0167x0;
import W0.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Log;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.C0231b;
import com.syrstore.buds3prosamsung.R;
import h0.C0467b;
import java.lang.reflect.Method;

/* renamed from: q1.m  reason: case insensitive filesystem */
public class C0687m extends C0675a {

    /* renamed from: g  reason: collision with root package name */
    public final float f6713g;
    public final float h;

    /* renamed from: i  reason: collision with root package name */
    public final float f6714i;

    public C0687m(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f6713g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f6714i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public void cancelBackProgress() {
        if (a() != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            View view = this.f6691b;
            animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view, View.SCALE_Y, new float[]{1.0f})});
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(viewGroup.getChildAt(i2), View.SCALE_Y, new float[]{1.0f})});
                }
            }
            animatorSet.setDuration((long) this.f6694e);
            animatorSet.start();
        }
    }

    public void finishBackProgress(C0231b bVar, int i2, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z2;
        boolean z3;
        int i3;
        if (bVar.f2187d == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Method method = C0167x0.f1675a;
        View view = this.f6691b;
        if ((Gravity.getAbsoluteGravity(i2, view.getLayoutDirection()) & 3) == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        float scaleX = view.getScaleX() * ((float) view.getWidth());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z3) {
                i3 = marginLayoutParams.leftMargin;
            } else {
                i3 = marginLayoutParams.rightMargin;
            }
        } else {
            i3 = 0;
        }
        float f2 = scaleX + ((float) i3);
        Property property = View.TRANSLATION_X;
        if (z3) {
            f2 = -f2;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, new float[]{f2});
        if (animatorUpdateListener != null) {
            ofFloat.addUpdateListener(animatorUpdateListener);
        }
        ofFloat.setInterpolator(new C0467b());
        ofFloat.setDuration((long) a.c(this.f6692c, this.f6693d, bVar.f2186c));
        ofFloat.addListener(new C0686l(this, z2, i2));
        if (animatorListener != null) {
            ofFloat.addListener(animatorListener);
        }
        ofFloat.start();
    }

    public void startBackProgress(C0231b bVar) {
        this.f6695f = bVar;
    }

    public void updateBackProgress(float f2, boolean z2, int i2) {
        float f3;
        float interpolation = this.f6690a.getInterpolation(f2);
        Method method = C0167x0.f1675a;
        View view = this.f6691b;
        boolean z3 = (Gravity.getAbsoluteGravity(i2, view.getLayoutDirection()) & 3) == 3;
        boolean z4 = z2 == z3;
        int width = view.getWidth();
        int height = view.getHeight();
        float f4 = (float) width;
        if (f4 > 0.0f) {
            float f5 = (float) height;
            if (f5 > 0.0f) {
                float f6 = this.f6713g / f4;
                float f7 = this.h / f4;
                float f8 = this.f6714i / f5;
                if (z3) {
                    f4 = 0.0f;
                }
                view.setPivotX(f4);
                if (!z4) {
                    f7 = -f6;
                }
                float a3 = a.a(0.0f, f7, interpolation);
                float f9 = a3 + 1.0f;
                view.setScaleX(f9);
                float a4 = 1.0f - a.a(0.0f, f8, interpolation);
                view.setScaleY(a4);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                        View childAt = viewGroup.getChildAt(i3);
                        if (z3) {
                            f3 = (float) (childAt.getWidth() + (width - childAt.getRight()));
                        } else {
                            f3 = (float) (-childAt.getLeft());
                        }
                        childAt.setPivotX(f3);
                        childAt.setPivotY((float) (-childAt.getTop()));
                        float f10 = z4 ? 1.0f - a3 : 1.0f;
                        float f11 = a4 != 0.0f ? (f9 / a4) * f10 : 1.0f;
                        childAt.setScaleX(f10);
                        childAt.setScaleY(f11);
                    }
                }
            }
        }
    }

    public void updateBackProgress(C0231b bVar, int i2) {
        if (this.f6695f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C0231b bVar2 = this.f6695f;
        this.f6695f = bVar;
        if (bVar2 != null) {
            updateBackProgress(bVar.f2186c, bVar.f2187d == 0, i2);
        }
    }
}
