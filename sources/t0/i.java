package T0;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final g f1731a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final h f1732b = new Object();

    public static void shutdownAndAwaitTermination(ExecutorService executorService) {
        executorService.shutdownNow();
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (!executorService.awaitTermination(5, timeUnit)) {
                executorService.shutdownNow();
                if (!executorService.awaitTermination(5, timeUnit)) {
                    throw new RuntimeException("Failed to shutdown");
                }
            }
        } catch (InterruptedException e2) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
            throw new RuntimeException(e2);
        }
    }
}
