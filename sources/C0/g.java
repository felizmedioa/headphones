package C0;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class g implements ExecutorService {

    /* renamed from: b  reason: collision with root package name */
    public static final long f691b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c  reason: collision with root package name */
    public static volatile int f692c;

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPoolExecutor f693a;

    public g(ThreadPoolExecutor threadPoolExecutor) {
        this.f693a = threadPoolExecutor;
    }

    public final boolean awaitTermination(long j2, TimeUnit timeUnit) {
        return this.f693a.awaitTermination(j2, timeUnit);
    }

    public void execute(Runnable runnable) {
        this.f693a.execute(runnable);
    }

    public final List invokeAll(Collection collection) {
        return this.f693a.invokeAll(collection);
    }

    public final Object invokeAny(Collection collection) {
        return this.f693a.invokeAny(collection);
    }

    public final boolean isShutdown() {
        return this.f693a.isShutdown();
    }

    public final boolean isTerminated() {
        return this.f693a.isTerminated();
    }

    public void shutdown() {
        this.f693a.shutdown();
    }

    public final List shutdownNow() {
        return this.f693a.shutdownNow();
    }

    public final Future submit(Runnable runnable) {
        return this.f693a.submit(runnable);
    }

    public final String toString() {
        return this.f693a.toString();
    }

    public final List invokeAll(Collection collection, long j2, TimeUnit timeUnit) {
        return this.f693a.invokeAll(collection, j2, timeUnit);
    }

    public final Object invokeAny(Collection collection, long j2, TimeUnit timeUnit) {
        return this.f693a.invokeAny(collection, j2, timeUnit);
    }

    public final Future submit(Runnable runnable, Object obj) {
        return this.f693a.submit(runnable, obj);
    }

    public final Future submit(Callable callable) {
        return this.f693a.submit(callable);
    }
}
