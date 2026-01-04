package C;

import android.view.MotionEvent;

public interface C {
    void addMovement(MotionEvent motionEvent);

    void clear();

    void computeCurrentVelocity(int i2);

    void computeCurrentVelocity(int i2, float f2);

    void recycle();
}
