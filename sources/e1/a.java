package E1;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

public interface a extends Future {
    void addListener(Runnable runnable, Executor executor);
}
