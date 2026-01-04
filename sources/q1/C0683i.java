package q1;

import W0.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.C0231b;
import com.syrstore.buds3prosamsung.R;
import h0.C0467b;

/* renamed from: q1.i  reason: case insensitive filesystem */
public class C0683i extends C0675a {

    /* renamed from: g  reason: collision with root package name */
    public final float f6703g;
    public final float h;

    public C0683i(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f6703g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final AnimatorSet b() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f6691b;
        animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view, View.SCALE_Y, new float[]{1.0f})});
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(viewGroup.getChildAt(i2), View.SCALE_Y, new float[]{1.0f})});
            }
        }
        animatorSet.setInterpolator(new C0467b());
        return animatorSet;
    }

    public void cancelBackProgress() {
        if (a() != null) {
            AnimatorSet b3 = b();
            b3.setDuration((long) this.f6694e);
            b3.start();
        }
    }

    public void finishBackProgressNotPersistent(C0231b bVar, Animator.AnimatorListener animatorListener) {
        View view = this.f6691b;
        float scaleY = view.getScaleY() * ((float) view.getHeight());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, new float[]{scaleY});
        ofFloat.setInterpolator(new C0467b());
        ofFloat.setDuration((long) a.c(this.f6692c, this.f6693d, bVar.f2186c));
        ofFloat.addListener(new C0682h(this));
        if (animatorListener != null) {
            ofFloat.addListener(animatorListener);
        }
        ofFloat.start();
    }

    public void finishBackProgressPersistent(C0231b bVar, Animator.AnimatorListener animatorListener) {
        AnimatorSet b3 = b();
        b3.setDuration((long) a.c(this.f6692c, this.f6693d, bVar.f2186c));
        if (animatorListener != null) {
            b3.addListener(animatorListener);
        }
        b3.start();
    }

    public void startBackProgress(C0231b bVar) {
        this.f6695f = bVar;
    }

    public void updateBackProgress(float f2) {
        float interpolation = this.f6690a.getInterpolation(f2);
        View view = this.f6691b;
        float width = (float) view.getWidth();
        float height = (float) view.getHeight();
        if (width > 0.0f && height > 0.0f) {
            float a3 = 1.0f - a.a(0.0f, this.f6703g / width, interpolation);
            float a4 = 1.0f - a.a(0.0f, this.h / height, interpolation);
            view.setScaleX(a3);
            view.setPivotY(height);
            view.setScaleY(a4);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    childAt.setPivotY((float) (-childAt.getTop()));
                    childAt.setScaleY(a4 != 0.0f ? a3 / a4 : 1.0f);
                }
            }
        }
    }

    public void updateBackProgress(C0231b bVar) {
        if (this.f6695f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C0231b bVar2 = this.f6695f;
        this.f6695f = bVar;
        if (bVar2 != null) {
            updateBackProgress(bVar.f2186c);
        }
    }
}
