package androidx.lifecycle;

import Q1.g;
import Q1.l;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;

public class M extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public static final a f3428b = new a((g) null);

    /* renamed from: a  reason: collision with root package name */
    public L f3429a;

    public static final class a {
        public a(g gVar) {
        }

        public static /* synthetic */ void get$annotations(Activity activity) {
        }

        public final void dispatch$lifecycle_runtime_release(Activity activity, C0300o oVar) {
            l.checkNotNullParameter(activity, "activity");
            l.checkNotNullParameter(oVar, "event");
            if (activity instanceof C0308x) {
                C0302q lifecycle = ((C0308x) activity).getLifecycle();
                if (lifecycle instanceof C0309y) {
                    ((C0309y) lifecycle).handleLifecycleEvent(oVar);
                }
            }
        }

        public final void injectIfNeededIn(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT >= 29) {
                b.Companion.registerIn(activity);
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
                fragmentManager.beginTransaction().add(new M(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
                fragmentManager.executePendingTransactions();
            }
        }
    }

    public static final class b implements Application.ActivityLifecycleCallbacks {
        public static final a Companion = new a((g) null);

        public static final class a {
            public a(g gVar) {
            }

            public final void registerIn(Activity activity) {
                l.checkNotNullParameter(activity, "activity");
                activity.registerActivityLifecycleCallbacks(new b());
            }
        }

        public static final void registerIn(Activity activity) {
            Companion.registerIn(activity);
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            l.checkNotNullParameter(activity, "activity");
        }

        public void onActivityDestroyed(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
        }

        public void onActivityPaused(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
        }

        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            l.checkNotNullParameter(activity, "activity");
            M.f3428b.dispatch$lifecycle_runtime_release(activity, C0300o.ON_CREATE);
        }

        public void onActivityPostResumed(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            M.f3428b.dispatch$lifecycle_runtime_release(activity, C0300o.ON_RESUME);
        }

        public void onActivityPostStarted(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            M.f3428b.dispatch$lifecycle_runtime_release(activity, C0300o.ON_START);
        }

        public void onActivityPreDestroyed(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            M.f3428b.dispatch$lifecycle_runtime_release(activity, C0300o.ON_DESTROY);
        }

        public void onActivityPrePaused(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            M.f3428b.dispatch$lifecycle_runtime_release(activity, C0300o.ON_PAUSE);
        }

        public void onActivityPreStopped(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            M.f3428b.dispatch$lifecycle_runtime_release(activity, C0300o.ON_STOP);
        }

        public void onActivityResumed(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            l.checkNotNullParameter(activity, "activity");
            l.checkNotNullParameter(bundle, "bundle");
        }

        public void onActivityStarted(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
        }

        public void onActivityStopped(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
        }
    }

    public static final void dispatch$lifecycle_runtime_release(Activity activity, C0300o oVar) {
        f3428b.dispatch$lifecycle_runtime_release(activity, oVar);
    }

    public static final void injectIfNeededIn(Activity activity) {
        f3428b.injectIfNeededIn(activity);
    }

    public final void a(C0300o oVar) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            l.checkNotNullExpressionValue(activity, "activity");
            f3428b.dispatch$lifecycle_runtime_release(activity, oVar);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        L l2 = this.f3429a;
        if (l2 != null) {
            ((K) l2).onCreate();
        }
        a(C0300o.ON_CREATE);
    }

    public void onDestroy() {
        super.onDestroy();
        a(C0300o.ON_DESTROY);
        this.f3429a = null;
    }

    public void onPause() {
        super.onPause();
        a(C0300o.ON_PAUSE);
    }

    public void onResume() {
        super.onResume();
        L l2 = this.f3429a;
        if (l2 != null) {
            ((K) l2).onResume();
        }
        a(C0300o.ON_RESUME);
    }

    public void onStart() {
        super.onStart();
        L l2 = this.f3429a;
        if (l2 != null) {
            ((K) l2).onStart();
        }
        a(C0300o.ON_START);
    }

    public void onStop() {
        super.onStop();
        a(C0300o.ON_STOP);
    }

    public final void setProcessListener(L l2) {
        this.f3429a = l2;
    }
}
