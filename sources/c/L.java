package C;

import android.view.MotionEvent;
import android.view.View;

public final class L implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f449a;

    public /* synthetic */ L(int i2) {
        this.f449a = i2;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f449a) {
            case 0:
                return false;
            case 1:
                return true;
            default:
                return true;
        }
    }
}
