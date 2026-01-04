package S;

import android.view.View;
import android.view.ViewTreeObserver;

public final class V implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f1575a;

    /* renamed from: b  reason: collision with root package name */
    public ViewTreeObserver f1576b;

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f1577c;

    public V(View view, Runnable runnable) {
        this.f1575a = view;
        this.f1576b = view.getViewTreeObserver();
        this.f1577c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view != null) {
            V v2 = new V(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(v2);
            view.addOnAttachStateChangeListener(v2);
            return;
        }
        throw new NullPointerException("view == null");
    }

    public final boolean onPreDraw() {
        removeListener();
        this.f1577c.run();
        return true;
    }

    public void onViewAttachedToWindow(View view) {
        this.f1576b = view.getViewTreeObserver();
    }

    public void onViewDetachedFromWindow(View view) {
        removeListener();
    }

    public void removeListener() {
        boolean isAlive = this.f1576b.isAlive();
        View view = this.f1575a;
        if (isAlive) {
            this.f1576b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
