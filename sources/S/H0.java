package S;

import android.animation.Animator;
import android.view.View;
import java.lang.ref.WeakReference;

public final class H0 {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f1541a;

    public H0(View view) {
        this.f1541a = new WeakReference(view);
    }

    public final void a(float f2) {
        View view = (View) this.f1541a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
    }

    public final void b(long j2) {
        View view = (View) this.f1541a.get();
        if (view != null) {
            view.animate().setDuration(j2);
        }
    }

    public final void c(I0 i02) {
        View view = (View) this.f1541a.get();
        if (view == null) {
            return;
        }
        if (i02 != null) {
            view.animate().setListener(new G0(i02, view));
        } else {
            view.animate().setListener((Animator.AnimatorListener) null);
        }
    }

    public void cancel() {
        View view = (View) this.f1541a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void d(float f2) {
        View view = (View) this.f1541a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
    }

    public void start() {
        View view = (View) this.f1541a.get();
        if (view != null) {
            view.animate().start();
        }
    }
}
