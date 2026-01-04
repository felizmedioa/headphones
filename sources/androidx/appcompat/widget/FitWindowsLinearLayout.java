package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import n.I0;
import n.J0;

public class FitWindowsLinearLayout extends LinearLayout implements J0 {
    public FitWindowsLinearLayout(Context context) {
        super(context);
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setOnFitSystemWindowsListener(I0 i02) {
    }
}
