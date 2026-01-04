package C0;

import android.os.Process;

public final class a extends Thread {
    public void run() {
        Process.setThreadPriority(9);
        super.run();
    }
}
