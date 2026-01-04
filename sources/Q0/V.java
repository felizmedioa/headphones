package q0;

import android.graphics.Rect;
import android.util.Property;
import android.view.View;

public final class V extends Property {
    public final Object get(Object obj) {
        return ((View) obj).getClipBounds();
    }

    public void set(View view, Rect rect) {
        view.setClipBounds(rect);
    }
}
