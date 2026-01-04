package y1;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* renamed from: y1.b  reason: case insensitive filesystem */
public class C0810b {
    public C0810b(SwipeDismissBehavior<?> swipeDismissBehavior) {
        swipeDismissBehavior.setStartAlphaSwipeDistance(0.1f);
        swipeDismissBehavior.setEndAlphaSwipeDistance(0.6f);
        swipeDismissBehavior.setSwipeDirection(0);
    }

    public void onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (C0816h.f7662d == null) {
                    C0816h.f7662d = new C0816h();
                }
                C0816h.f7662d.restoreTimeoutIfPaused((C0814f) null);
            }
        } else if (coordinatorLayout.i(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (C0816h.f7662d == null) {
                C0816h.f7662d = new C0816h();
            }
            C0816h.f7662d.pauseTimeout((C0814f) null);
        }
    }

    public void setBaseTransientBottomBar(C0812d dVar) {
        throw null;
    }
}
