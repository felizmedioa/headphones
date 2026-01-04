package n1;

import S.C0167x0;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Method;

public final class h extends Property {
    public final Object get(Object obj) {
        Method method = C0167x0.f1675a;
        return Float.valueOf((float) ((View) obj).getPaddingStart());
    }

    public void set(View view, Float f2) {
        int intValue = f2.intValue();
        int paddingTop = view.getPaddingTop();
        Method method = C0167x0.f1675a;
        C0167x0.setPaddingRelative(view, intValue, paddingTop, view.getPaddingEnd(), view.getPaddingBottom());
    }
}
