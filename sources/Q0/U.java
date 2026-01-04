package q0;

import android.util.Property;
import android.view.View;

public final class U extends Property {
    public final Object get(Object obj) {
        return Float.valueOf(W.f6604a.a((View) obj));
    }

    public void set(View view, Float f2) {
        W.f6604a.setTransitionAlpha(view, f2.floatValue());
    }
}
