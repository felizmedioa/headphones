package androidx.lifecycle;

import Q1.l;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* renamed from: androidx.lifecycle.h  reason: case insensitive filesystem */
public class C0293h implements Application.ActivityLifecycleCallbacks {
    public void onActivityCreated(Activity activity, Bundle bundle) {
        l.checkNotNullParameter(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        l.checkNotNullParameter(activity, "activity");
    }

    public void onActivityPaused(Activity activity) {
        l.checkNotNullParameter(activity, "activity");
    }

    public void onActivityResumed(Activity activity) {
        l.checkNotNullParameter(activity, "activity");
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        l.checkNotNullParameter(activity, "activity");
        l.checkNotNullParameter(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        l.checkNotNullParameter(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        l.checkNotNullParameter(activity, "activity");
    }
}
