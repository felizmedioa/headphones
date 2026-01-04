package androidx.activity;

import Q1.l;
import android.app.Activity;
import android.window.OnBackInvokedDispatcher;

public abstract class h {
    public static OnBackInvokedDispatcher a(Activity activity) {
        l.checkNotNullParameter(activity, "activity");
        OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        l.checkNotNullExpressionValue(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
        return onBackInvokedDispatcher;
    }
}
