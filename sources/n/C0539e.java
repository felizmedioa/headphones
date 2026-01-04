package n;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: n.e  reason: case insensitive filesystem */
public class C0539e extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final ActionBarContainer f6130a;

    public C0539e(ActionBarContainer actionBarContainer) {
        this.f6130a = actionBarContainer;
    }

    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f6130a;
        if (actionBarContainer.h) {
            Drawable drawable = actionBarContainer.f2317g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f2315e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = actionBarContainer.f2316f;
        if (drawable3 != null && actionBarContainer.f2318i) {
            drawable3.draw(canvas);
        }
    }

    public final int getOpacity() {
        return 0;
    }

    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f6130a;
        if (!actionBarContainer.h) {
            Drawable drawable = actionBarContainer.f2315e;
            if (drawable != null) {
                C0536d.getOutline(drawable, outline);
            }
        } else if (actionBarContainer.f2317g != null) {
            C0536d.getOutline(actionBarContainer.f2315e, outline);
        }
    }

    public void setAlpha(int i2) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}
