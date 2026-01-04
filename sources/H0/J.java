package H0;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class J implements Lock {
    public final Condition newCondition() {
        throw new UnsupportedOperationException("Should not be called");
    }

    public final boolean tryLock() {
        return true;
    }

    public final boolean tryLock(long j2, TimeUnit timeUnit) {
        return true;
    }

    public void lock() {
    }

    public void lockInterruptibly() {
    }

    public void unlock() {
    }
}
