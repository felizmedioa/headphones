package n1;

import android.util.Property;
import android.view.View;

public final class f extends Property {
    public final Object get(Object obj) {
        return Float.valueOf((float) ((View) obj).getLayoutParams().width);
    }

    public void set(View view, Float f2) {
        view.getLayoutParams().width = f2.intValue();
        view.requestLayout();
    }
}
