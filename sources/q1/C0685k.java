package q1;

import A1.C0027l;
import W0.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.activity.C0231b;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.syrstore.buds3prosamsung.R;
import o1.M;

/* renamed from: q1.k  reason: case insensitive filesystem */
public class C0685k extends C0675a {

    /* renamed from: g  reason: collision with root package name */
    public final float f6705g;
    public final float h;

    /* renamed from: i  reason: collision with root package name */
    public float f6706i;

    /* renamed from: j  reason: collision with root package name */
    public Rect f6707j;

    /* renamed from: k  reason: collision with root package name */
    public Rect f6708k;

    /* renamed from: l  reason: collision with root package name */
    public Integer f6709l;

    public C0685k(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f6705g = resources.getDimension(R.dimen.m3_back_progress_main_container_min_edge_gap);
        this.h = resources.getDimension(R.dimen.m3_back_progress_main_container_max_translation_y);
    }

    public final AnimatorSet b(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        View view2 = this.f6691b;
        animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view2, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view2, View.SCALE_Y, new float[]{1.0f}), ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, new float[]{0.0f}), ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, new float[]{0.0f})});
        animatorSet.addListener(new C0684j(view));
        return animatorSet;
    }

    public final int c() {
        WindowInsets f2;
        int i2;
        int i3;
        int i4;
        if (this.f6709l == null) {
            int[] iArr = new int[2];
            View view = this.f6691b;
            view.getLocationOnScreen(iArr);
            int i5 = 0;
            if (iArr[1] == 0 && Build.VERSION.SDK_INT >= 31 && (f2 = view.getRootWindowInsets()) != null) {
                RoundedCorner l2 = f2.getRoundedCorner(0);
                if (l2 != null) {
                    i2 = l2.getRadius();
                } else {
                    i2 = 0;
                }
                RoundedCorner l3 = f2.getRoundedCorner(1);
                if (l3 != null) {
                    i3 = l3.getRadius();
                } else {
                    i3 = 0;
                }
                int max = Math.max(i2, i3);
                RoundedCorner l4 = f2.getRoundedCorner(3);
                if (l4 != null) {
                    i4 = l4.getRadius();
                } else {
                    i4 = 0;
                }
                RoundedCorner l5 = f2.getRoundedCorner(2);
                if (l5 != null) {
                    i5 = l5.getRadius();
                }
                i5 = Math.max(max, Math.max(i4, i5));
            }
            this.f6709l = Integer.valueOf(i5);
        }
        return this.f6709l.intValue();
    }

    public void cancelBackProgress(View view) {
        if (a() != null) {
            AnimatorSet b3 = b(view);
            View view2 = this.f6691b;
            if (view2 instanceof ClippableRoundedCornerLayout) {
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) view2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{clippableRoundedCornerLayout.getCornerRadius(), (float) c()});
                ofFloat.addUpdateListener(new C0027l(2, clippableRoundedCornerLayout));
                b3.playTogether(new Animator[]{ofFloat});
            }
            b3.setDuration((long) this.f6694e);
            b3.start();
            this.f6706i = 0.0f;
            this.f6707j = null;
            this.f6708k = null;
        }
    }

    public void finishBackProgress(long j2, View view) {
        AnimatorSet b3 = b(view);
        b3.setDuration(j2);
        b3.start();
        this.f6706i = 0.0f;
        this.f6707j = null;
        this.f6708k = null;
    }

    public void startBackProgress(C0231b bVar, View view) {
        this.f6695f = bVar;
        startBackProgress(bVar.f2185b, view);
    }

    public void updateBackProgress(float f2, boolean z2, float f3, float f4) {
        float interpolation = this.f6690a.getInterpolation(f2);
        View view = this.f6691b;
        float width = (float) view.getWidth();
        float height = (float) view.getHeight();
        if (width > 0.0f && height > 0.0f) {
            float a3 = a.a(1.0f, 0.9f, interpolation);
            float f5 = this.f6705g;
            float a4 = a.a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f5), interpolation) * ((float) (z2 ? 1 : -1));
            float min = Math.min(Math.max(0.0f, ((height - (a3 * height)) / 2.0f) - f5), this.h);
            float f6 = f3 - this.f6706i;
            float signum = Math.signum(f6);
            view.setScaleX(a3);
            view.setScaleY(a3);
            view.setTranslationX(a4);
            view.setTranslationY(a.a(0.0f, min, Math.abs(f6) / height) * signum);
            if (view instanceof ClippableRoundedCornerLayout) {
                ((ClippableRoundedCornerLayout) view).updateCornerRadius(a.a((float) c(), f4, interpolation));
            }
        }
    }

    public void startBackProgress(float f2, View view) {
        View view2 = this.f6691b;
        this.f6707j = new Rect(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
        if (view != null) {
            this.f6708k = M.a(view2, view);
        }
        this.f6706i = f2;
    }

    public void updateBackProgress(C0231b bVar, View view, float f2) {
        if (this.f6695f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C0231b bVar2 = this.f6695f;
        this.f6695f = bVar;
        if (bVar2 != null) {
            if (!(view == null || view.getVisibility() == 4)) {
                view.setVisibility(4);
            }
            updateBackProgress(bVar.f2186c, bVar.f2187d == 0, bVar.f2185b, f2);
        }
    }
}
