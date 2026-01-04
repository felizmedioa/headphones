package n;

import android.view.ViewParent;

public final class K0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M0 f5986a;

    public K0(M0 m02) {
        this.f5986a = m02;
    }

    public void run() {
        ViewParent parent = this.f5986a.f5994d.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }
}
