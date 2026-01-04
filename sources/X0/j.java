package X0;

import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import com.google.android.material.appbar.AppBarLayout;
import com.syrstore.buds3prosamsung.R;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f1870a = {16843848};

    public static void a(AppBarLayout appBarLayout, float f2) {
        int integer = appBarLayout.getResources().getInteger(R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j2 = (long) integer;
        stateListAnimator.addState(new int[]{16842910, R.attr.state_liftable, -2130904061}, ObjectAnimator.ofFloat(appBarLayout, "elevation", new float[]{0.0f}).setDuration(j2));
        stateListAnimator.addState(new int[]{16842910}, ObjectAnimator.ofFloat(appBarLayout, "elevation", new float[]{f2}).setDuration(j2));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, "elevation", new float[]{0.0f}).setDuration(0));
        appBarLayout.setStateListAnimator(stateListAnimator);
    }
}
