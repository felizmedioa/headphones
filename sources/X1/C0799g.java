package x1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;

/* renamed from: x1.g  reason: case insensitive filesystem */
public final class C0799g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f7608a;

    public C0799g(SideSheetBehavior sideSheetBehavior) {
        this.f7608a = sideSheetBehavior;
    }

    public void onAnimationEnd(Animator animator) {
        SideSheetBehavior sideSheetBehavior = this.f7608a;
        sideSheetBehavior.l(5);
        WeakReference weakReference = sideSheetBehavior.f4784p;
        if (weakReference != null && weakReference.get() != null) {
            ((View) sideSheetBehavior.f4784p.get()).requestLayout();
        }
    }
}
