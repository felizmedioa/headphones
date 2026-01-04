package Y;

import S.C0167x0;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;

/* renamed from: Y.b  reason: case insensitive filesystem */
public final class C0173b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0174c f1887a;

    public C0173b(C0174c cVar) {
        this.f1887a = cVar;
    }

    public void run() {
        C0174c cVar = this.f1887a;
        if (cVar.f1902o) {
            boolean z2 = cVar.f1900m;
            C0172a aVar = cVar.f1889a;
            if (z2) {
                cVar.f1900m = false;
                aVar.start();
            }
            if ((aVar.f1884i <= 0 || AnimationUtils.currentAnimationTimeMillis() <= aVar.f1884i + ((long) aVar.f1886k)) && cVar.e()) {
                boolean z3 = cVar.f1901n;
                View view = cVar.f1891c;
                if (z3) {
                    cVar.f1901n = false;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                }
                aVar.computeScrollDelta();
                cVar.scrollTargetBy(aVar.f1883g, aVar.h);
                C0167x0.postOnAnimation(view, this);
                return;
            }
            cVar.f1902o = false;
        }
    }
}
