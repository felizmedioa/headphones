package T0;

import java.util.concurrent.Executor;

public final class h implements Executor {
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
