package g;

import Y1.H;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

public class J extends ContentFrameLayout {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ M f5270i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public J(M m2, Context context) {
        super(context);
        this.f5270i = m2;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.f5270i.p(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (x2 < -5 || y2 < -5 || x2 > getWidth() + 5 || y2 > getHeight() + 5) {
                M m2 = this.f5270i;
                m2.n(m2.v(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setBackgroundResource(int i2) {
        setBackgroundDrawable(H.q(getContext(), i2));
    }
}
