package g;

import T.g;
import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.y;
import java.util.Objects;

public abstract class E {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, M m2) {
        Objects.requireNonNull(m2);
        y yVar = new y(1, m2);
        g.f(obj).registerOnBackInvokedCallback(1000000, yVar);
        return yVar;
    }

    public static void c(Object obj, Object obj2) {
        g.f(obj).unregisterOnBackInvokedCallback(g.b(obj2));
    }
}
