package n;

import android.widget.AbsListView;
import java.lang.reflect.Field;

public abstract class E0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Field f5954a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
        f5954a = field;
    }
}
