package L0;

import Q0.c;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

public final class h extends c {

    /* renamed from: d  reason: collision with root package name */
    public final Handler f1270d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1271e;

    /* renamed from: f  reason: collision with root package name */
    public final long f1272f;

    /* renamed from: g  reason: collision with root package name */
    public Bitmap f1273g;

    public h(Handler handler, int i2, long j2) {
        this.f1270d = handler;
        this.f1271e = i2;
        this.f1272f = j2;
    }

    public void onLoadCleared(Drawable drawable) {
        this.f1273g = null;
    }

    public void onResourceReady(Bitmap bitmap, R0.c cVar) {
        this.f1273g = bitmap;
        Handler handler = this.f1270d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f1272f);
    }
}
