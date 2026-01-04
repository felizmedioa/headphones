package S;

import android.view.ViewGroup;

public abstract class C0 {
    public static int a(ViewGroup viewGroup) {
        return viewGroup.getNestedScrollAxes();
    }

    public static boolean b(ViewGroup viewGroup) {
        return viewGroup.isTransitionGroup();
    }

    public static void c(ViewGroup viewGroup, boolean z2) {
        viewGroup.setTransitionGroup(z2);
    }
}
