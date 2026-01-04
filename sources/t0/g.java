package T0;

import java.util.concurrent.Executor;

public final class g implements Executor {
    public void execute(Runnable runnable) {
        s.postOnUiThread(runnable);
    }
}
