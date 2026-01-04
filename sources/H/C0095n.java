package H;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* renamed from: H.n  reason: case insensitive filesystem */
public final class C0095n implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public Object f1009a;

    /* renamed from: b  reason: collision with root package name */
    public Activity f1010b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1011c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1012d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1013e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1014f = false;

    public C0095n(Activity activity) {
        this.f1010b = activity;
        this.f1011c = activity.hashCode();
    }

    public void onActivityDestroyed(Activity activity) {
        if (this.f1010b == activity) {
            this.f1010b = null;
            this.f1013e = true;
        }
    }

    public void onActivityPaused(Activity activity) {
        if (this.f1013e && !this.f1014f && !this.f1012d) {
            Object obj = this.f1009a;
            try {
                Object obj2 = C0096o.f1017c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f1011c) {
                    C0096o.f1021g.postAtFrontOfQueue(new C0094m(C0096o.f1016b.get(activity), obj2));
                    this.f1014f = true;
                    this.f1009a = null;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
        }
    }

    public void onActivityStarted(Activity activity) {
        if (this.f1010b == activity) {
            this.f1012d = true;
        }
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivityStopped(Activity activity) {
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
