package C;

import android.view.MotionEvent;
import android.view.VelocityTracker;

public final class D implements C {

    /* renamed from: b  reason: collision with root package name */
    public static final D f308b = new Object();

    /* renamed from: a  reason: collision with root package name */
    public VelocityTracker f309a;

    public void addMovement(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f309a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
    }

    public void clear() {
        VelocityTracker velocityTracker = this.f309a;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
    }

    public void computeCurrentVelocity(int i2) {
        VelocityTracker velocityTracker = this.f309a;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(i2);
        }
    }

    public void recycle() {
        VelocityTracker velocityTracker = this.f309a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f309a = null;
        }
    }

    public void computeCurrentVelocity(int i2, float f2) {
        VelocityTracker velocityTracker = this.f309a;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(i2, f2);
        }
    }
}
