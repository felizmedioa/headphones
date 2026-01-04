package androidx.lifecycle;

import Q1.l;
import android.app.Activity;
import android.app.Application;

public abstract class H {
    public static final void registerActivityLifecycleCallbacks(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        l.checkNotNullParameter(activity, "activity");
        l.checkNotNullParameter(activityLifecycleCallbacks, "callback");
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
