package P;

import android.os.Process;

public final class q extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final int f1378a = 10;

    public q(Runnable runnable) {
        super(runnable, "fonts-androidx");
    }

    public void run() {
        Process.setThreadPriority(this.f1378a);
        super.run();
    }
}
