package n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;

public final class L0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M0 f5987a;

    public L0(M0 m02) {
        this.f5987a = m02;
    }

    public void run() {
        M0 m02 = this.f5987a;
        m02.a();
        View view = m02.f5994d;
        if (view.isEnabled() && !view.isLongClickable() && m02.c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            m02.f5997g = true;
        }
    }
}
