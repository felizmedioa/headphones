package androidx.lifecycle;

public final class K implements L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ J f3411a;

    public K(J j2) {
        this.f3411a = j2;
    }

    public void onCreate() {
    }

    public void onResume() {
        this.f3411a.activityResumed$lifecycle_process_release();
    }

    public void onStart() {
        this.f3411a.activityStarted$lifecycle_process_release();
    }
}
