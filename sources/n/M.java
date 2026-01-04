package n;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.syrstore.buds3prosamsung.R;

public class M extends SeekBar {

    /* renamed from: a  reason: collision with root package name */
    public final N f5990a;

    public M(Context context) {
        this(context, (AttributeSet) null);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        N n2 = this.f5990a;
        Drawable drawable = n2.f6011f;
        if (drawable != null && drawable.isStateful()) {
            M m2 = n2.f6010e;
            if (drawable.setState(m2.getDrawableState())) {
                m2.invalidateDrawable(drawable);
            }
        }
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5990a.f6011f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f5990a.f(canvas);
    }

    public M(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
    }

    public M(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        w1.checkAppCompatTheme(this, getContext());
        N n2 = new N(this);
        this.f5990a = n2;
        n2.b(attributeSet, i2);
    }
}
