package a1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* renamed from: a1.b  reason: case insensitive filesystem */
public final class C0215b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f2079a;

    public C0215b(BottomSheetBehavior bottomSheetBehavior) {
        this.f2079a = bottomSheetBehavior;
    }

    public void onAnimationEnd(Animator animator) {
        BottomSheetBehavior bottomSheetBehavior = this.f2079a;
        bottomSheetBehavior.v(5);
        WeakReference weakReference = bottomSheetBehavior.f4429V;
        if (weakReference != null && weakReference.get() != null) {
            ((View) bottomSheetBehavior.f4429V.get()).requestLayout();
        }
    }
}
