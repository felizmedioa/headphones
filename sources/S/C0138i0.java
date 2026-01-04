package S;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: S.i0  reason: case insensitive filesystem */
public final class C0138i0 implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final WeakHashMap f1636a = new WeakHashMap();

    public void onGlobalLayout() {
        boolean z2;
        int i2;
        if (Build.VERSION.SDK_INT < 28) {
            for (Map.Entry entry : this.f1636a.entrySet()) {
                View view = (View) entry.getKey();
                boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
                if (!view.isShown() || view.getWindowVisibility() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (booleanValue != z2) {
                    if (z2) {
                        i2 = 16;
                    } else {
                        i2 = 32;
                    }
                    C0167x0.k(view, i2);
                    entry.setValue(Boolean.valueOf(z2));
                }
            }
        }
    }

    public void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public void onViewDetachedFromWindow(View view) {
    }
}
