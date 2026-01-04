package c1;

import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;

public final class c extends InsetDrawable {
    public final int getMinimumHeight() {
        return -1;
    }

    public final int getMinimumWidth() {
        return -1;
    }

    public final boolean getPadding(Rect rect) {
        return false;
    }
}
