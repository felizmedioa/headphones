package x1;

import W0.a;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: x1.e  reason: case insensitive filesystem */
public final /* synthetic */ class C0797e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f7603a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f7604b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f7605c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f7606d;

    public /* synthetic */ C0797e(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i2, View view) {
        this.f7603a = sideSheetBehavior;
        this.f7604b = marginLayoutParams;
        this.f7605c = i2;
        this.f7606d = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f7603a.f4770a.Z(this.f7604b, a.c(this.f7605c, 0, valueAnimator.getAnimatedFraction()));
        this.f7606d.requestLayout();
    }
}
