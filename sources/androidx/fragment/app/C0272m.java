package androidx.fragment.app;

import android.util.Log;

/* renamed from: androidx.fragment.app.m  reason: case insensitive filesystem */
public final class C0272m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0276p f3297a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L0 f3298b;

    public C0272m(C0276p pVar, L0 l02) {
        this.f3297a = pVar;
        this.f3298b = l02;
    }

    public void run() {
        this.f3297a.d();
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Transition for operation " + this.f3298b + "has completed");
        }
    }
}
