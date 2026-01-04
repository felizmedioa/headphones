package g;

import java.util.concurrent.Executor;

public final class r implements Executor {
    public void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}
