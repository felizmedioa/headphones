package o1;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

public class N extends ImageButton {

    /* renamed from: a  reason: collision with root package name */
    public int f6399a;

    public N(Context context) {
        this(context, (AttributeSet) null);
    }

    public final int getUserSetVisibility() {
        return this.f6399a;
    }

    public final void internalSetVisibility(int i2, boolean z2) {
        super.setVisibility(i2);
        if (z2) {
            this.f6399a = i2;
        }
    }

    public void setVisibility(int i2) {
        internalSetVisibility(i2, true);
    }

    public N(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public N(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f6399a = getVisibility();
    }
}
