package n;

import android.util.Property;
import androidx.appcompat.widget.SwitchCompat;

public final class u1 extends Property {
    public final Object get(Object obj) {
        return Float.valueOf(((SwitchCompat) obj).f2486z);
    }

    public void set(SwitchCompat switchCompat, Float f2) {
        switchCompat.setThumbPosition(f2.floatValue());
    }
}
