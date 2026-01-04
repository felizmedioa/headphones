package n;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

public final class U0 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ W0 f6054a;

    public U0(W0 w02) {
        this.f6054a = w02;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        G g2;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        W0 w02 = this.f6054a;
        V0 v02 = w02.f6089w;
        Handler handler = w02.f6063B;
        if (action == 0 && (g2 = w02.f6067F) != null && g2.isShowing() && x2 >= 0 && x2 < w02.f6067F.getWidth() && y2 >= 0 && y2 < w02.f6067F.getHeight()) {
            handler.postDelayed(v02, 250);
            return false;
        } else if (action != 1) {
            return false;
        } else {
            handler.removeCallbacks(v02);
            return false;
        }
    }
}
