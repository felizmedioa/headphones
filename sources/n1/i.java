package n1;

import S.C0167x0;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Method;

public final class i extends Property {
    public final Object get(Object obj) {
        Method method = C0167x0.f1675a;
        return Float.valueOf((float) ((View) obj).getPaddingEnd());
    }

    public void set(View view, Float f2) {
        Method method = C0167x0.f1675a;
        C0167x0.setPaddingRelative(view, view.getPaddingStart(), view.getPaddingTop(), f2.intValue(), view.getPaddingBottom());
    }
}
