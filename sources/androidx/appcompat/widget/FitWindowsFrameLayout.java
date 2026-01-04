package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import n.I0;
import n.J0;

public class FitWindowsFrameLayout extends FrameLayout implements J0 {
    public FitWindowsFrameLayout(Context context) {
        super(context);
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setOnFitSystemWindowsListener(I0 i02) {
    }
}
