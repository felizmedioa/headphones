package z0;

import android.os.Process;

/* renamed from: z0.a  reason: case insensitive filesystem */
public final class C0833a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f7923a;

    public C0833a(Runnable runnable) {
        this.f7923a = runnable;
    }

    public void run() {
        Process.setThreadPriority(10);
        this.f7923a.run();
    }
}
