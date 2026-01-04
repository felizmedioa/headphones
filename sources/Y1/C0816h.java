package y1;

import L0.j;
import android.os.Handler;
import android.os.Looper;

/* renamed from: y1.h  reason: case insensitive filesystem */
public final class C0816h {

    /* renamed from: d  reason: collision with root package name */
    public static C0816h f7662d;

    /* renamed from: a  reason: collision with root package name */
    public final Object f7663a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public C0815g f7664b;

    /* renamed from: c  reason: collision with root package name */
    public C0815g f7665c;

    public C0816h() {
        new Handler(Looper.getMainLooper(), new j(1, this));
    }

    public void dismiss(C0814f fVar, int i2) {
        synchronized (this.f7663a) {
        }
    }

    public void onDismissed(C0814f fVar) {
        synchronized (this.f7663a) {
        }
    }

    public void onShown(C0814f fVar) {
        synchronized (this.f7663a) {
        }
    }

    public void pauseTimeout(C0814f fVar) {
        synchronized (this.f7663a) {
        }
    }

    public void restoreTimeoutIfPaused(C0814f fVar) {
        synchronized (this.f7663a) {
        }
    }

    public void show(int i2, C0814f fVar) {
        synchronized (this.f7663a) {
            this.f7665c = new C0815g(i2);
            C0815g gVar = this.f7664b;
            if (gVar != null) {
                if (gVar.f7661a.get() != null) {
                    throw new ClassCastException();
                }
            }
            this.f7664b = null;
            C0815g gVar2 = this.f7665c;
            if (gVar2 != null) {
                this.f7664b = gVar2;
                this.f7665c = null;
                if (gVar2.f7661a.get() == null) {
                    this.f7664b = null;
                } else {
                    throw new ClassCastException();
                }
            }
        }
    }
}
