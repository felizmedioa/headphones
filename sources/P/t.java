package P;

import android.os.Handler;

public final class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public i f1381a;

    /* renamed from: b  reason: collision with root package name */
    public k f1382b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f1383c;

    public void run() {
        Object obj;
        try {
            obj = this.f1381a.call();
        } catch (Exception unused) {
            obj = null;
        }
        this.f1383c.post(new s(this.f1382b, obj));
    }
}
