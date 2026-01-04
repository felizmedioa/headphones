package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* renamed from: androidx.fragment.app.k  reason: case insensitive filesystem */
public final class C0268k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f3287a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Rect f3288b;

    public C0268k(E0 e02, View view, Rect rect) {
        this.f3287a = view;
        this.f3288b = rect;
    }

    public void run() {
        E0.d(this.f3287a, this.f3288b);
    }
}
