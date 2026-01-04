package androidx.lifecycle;

import A1.C0019d;
import Q1.g;
import Q1.l;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

public final class J implements C0308x {

    /* renamed from: i  reason: collision with root package name */
    public static final I f3402i = new I((g) null);

    /* renamed from: j  reason: collision with root package name */
    public static final J f3403j = new J();

    /* renamed from: a  reason: collision with root package name */
    public int f3404a;

    /* renamed from: b  reason: collision with root package name */
    public int f3405b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3406c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3407d = true;

    /* renamed from: e  reason: collision with root package name */
    public Handler f3408e;

    /* renamed from: f  reason: collision with root package name */
    public final C0309y f3409f = new C0309y(this);

    /* renamed from: g  reason: collision with root package name */
    public final C0019d f3410g = new C0019d(7, this);
    public final K h = new K(this);

    public static final class a extends C0293h {
        final /* synthetic */ J this$0;

        /* renamed from: androidx.lifecycle.J$a$a  reason: collision with other inner class name */
        public static final class C0007a extends C0293h {
            final /* synthetic */ J this$0;

            public C0007a(J j2) {
                this.this$0 = j2;
            }

            public void onActivityPostResumed(Activity activity) {
                l.checkNotNullParameter(activity, "activity");
                this.this$0.activityResumed$lifecycle_process_release();
            }

            public void onActivityPostStarted(Activity activity) {
                l.checkNotNullParameter(activity, "activity");
                this.this$0.activityStarted$lifecycle_process_release();
            }
        }

        public a(J j2) {
            this.this$0 = j2;
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            l.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                M.f3428b.getClass();
                l.checkNotNullParameter(activity, "<this>");
                Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
                l.checkNotNull(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
                ((M) findFragmentByTag).setProcessListener(this.this$0.h);
            }
        }

        public void onActivityPaused(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            this.this$0.activityPaused$lifecycle_process_release();
        }

        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            l.checkNotNullParameter(activity, "activity");
            H.registerActivityLifecycleCallbacks(activity, new C0007a(this.this$0));
        }

        public void onActivityStopped(Activity activity) {
            l.checkNotNullParameter(activity, "activity");
            this.this$0.activityStopped$lifecycle_process_release();
        }
    }

    public static final void init$lifecycle_process_release(Context context) {
        f3402i.init$lifecycle_process_release(context);
    }

    public final void activityPaused$lifecycle_process_release() {
        int i2 = this.f3405b - 1;
        this.f3405b = i2;
        if (i2 == 0) {
            Handler handler = this.f3408e;
            l.checkNotNull(handler);
            handler.postDelayed(this.f3410g, 700);
        }
    }

    public final void activityResumed$lifecycle_process_release() {
        int i2 = this.f3405b + 1;
        this.f3405b = i2;
        if (i2 != 1) {
            return;
        }
        if (this.f3406c) {
            this.f3409f.handleLifecycleEvent(C0300o.ON_RESUME);
            this.f3406c = false;
            return;
        }
        Handler handler = this.f3408e;
        l.checkNotNull(handler);
        handler.removeCallbacks(this.f3410g);
    }

    public final void activityStarted$lifecycle_process_release() {
        int i2 = this.f3404a + 1;
        this.f3404a = i2;
        if (i2 == 1 && this.f3407d) {
            this.f3409f.handleLifecycleEvent(C0300o.ON_START);
            this.f3407d = false;
        }
    }

    public final void activityStopped$lifecycle_process_release() {
        this.f3404a--;
        dispatchStopIfNeeded$lifecycle_process_release();
    }

    public final void attach$lifecycle_process_release(Context context) {
        l.checkNotNullParameter(context, "context");
        this.f3408e = new Handler();
        this.f3409f.handleLifecycleEvent(C0300o.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        l.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a(this));
    }

    public final void dispatchPauseIfNeeded$lifecycle_process_release() {
        if (this.f3405b == 0) {
            this.f3406c = true;
            this.f3409f.handleLifecycleEvent(C0300o.ON_PAUSE);
        }
    }

    public final void dispatchStopIfNeeded$lifecycle_process_release() {
        if (this.f3404a == 0 && this.f3406c) {
            this.f3409f.handleLifecycleEvent(C0300o.ON_STOP);
            this.f3407d = true;
        }
    }

    public final C0302q getLifecycle() {
        return this.f3409f;
    }
}
