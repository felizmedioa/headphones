package j1;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: j1.a  reason: case insensitive filesystem */
public class C0489a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final Dialog f5576a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5577b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5578c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5579d;

    public C0489a(Dialog dialog, Rect rect) {
        this.f5576a = dialog;
        this.f5577b = rect.left;
        this.f5578c = rect.top;
        this.f5579d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = findViewById.getLeft() + this.f5577b;
        int width = findViewById.getWidth() + left;
        int top = findViewById.getTop() + this.f5578c;
        if (new RectF((float) left, (float) top, (float) width, (float) (findViewById.getHeight() + top)).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i2 = this.f5579d;
            obtain.setLocation((float) ((-i2) - 1), (float) ((-i2) - 1));
        }
        view.performClick();
        return this.f5576a.onTouchEvent(obtain);
    }
}
