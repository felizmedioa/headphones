package D1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.ExpandableTransformationBehavior;

public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExpandableTransformationBehavior f795a;

    public b(ExpandableTransformationBehavior expandableTransformationBehavior) {
        this.f795a = expandableTransformationBehavior;
    }

    public void onAnimationEnd(Animator animator) {
        this.f795a.f4931b = null;
    }
}
