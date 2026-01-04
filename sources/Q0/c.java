package Q0;

import P0.d;
import P0.h;
import T0.s;
import android.graphics.drawable.Drawable;

public abstract class c implements k {

    /* renamed from: a  reason: collision with root package name */
    public final int f1472a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1473b;

    /* renamed from: c  reason: collision with root package name */
    public d f1474c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final d a() {
        return this.f1474c;
    }

    public final void getSize(j jVar) {
        ((h) jVar).onSizeReady(this.f1472a, this.f1473b);
    }

    public abstract /* synthetic */ void onLoadCleared(Drawable drawable);

    public abstract /* synthetic */ void onResourceReady(Object obj, R0.c cVar);

    public final void setRequest(d dVar) {
        this.f1474c = dVar;
    }

    public c(int i2, int i3) {
        if (s.h(i2, i3)) {
            this.f1472a = i2;
            this.f1473b = i3;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i2 + " and height: " + i3);
    }

    public void onLoadFailed(Drawable drawable) {
    }

    public void onLoadStarted(Drawable drawable) {
    }

    public final void removeCallback(j jVar) {
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}
