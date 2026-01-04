package n1;

import android.util.Property;
import android.view.View;

public final class g extends Property {
    public final Object get(Object obj) {
        return Float.valueOf((float) ((View) obj).getLayoutParams().height);
    }

    public void set(View view, Float f2) {
        view.getLayoutParams().height = f2.intValue();
        view.requestLayout();
    }
}
