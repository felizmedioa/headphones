package Y1;

import G1.f;

public abstract class T extends C0207y {

    /* renamed from: c  reason: collision with root package name */
    public long f1950c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1951d;

    /* renamed from: e  reason: collision with root package name */
    public f f1952e;

    public static /* synthetic */ void decrementUseCount$default(T t2, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            t2.decrementUseCount(z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }

    public static /* synthetic */ void incrementUseCount$default(T t2, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            t2.incrementUseCount(z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    public final boolean d() {
        Object obj;
        f fVar = this.f1952e;
        if (fVar == null) {
            return false;
        }
        if (fVar.isEmpty()) {
            obj = null;
        } else {
            obj = fVar.removeFirst();
        }
        M m2 = (M) obj;
        if (m2 == null) {
            return false;
        }
        m2.run();
        return true;
    }

    public final void decrementUseCount(boolean z2) {
        long j2;
        long j3 = this.f1950c;
        if (z2) {
            j2 = 4294967296L;
        } else {
            j2 = 1;
        }
        long j4 = j3 - j2;
        this.f1950c = j4;
        if (j4 <= 0 && this.f1951d) {
            shutdown();
        }
    }

    public final void dispatchUnconfined(M m2) {
        f fVar = this.f1952e;
        if (fVar == null) {
            fVar = new f();
            this.f1952e = fVar;
        }
        fVar.addLast(m2);
    }

    public final void incrementUseCount(boolean z2) {
        long j2;
        long j3 = this.f1950c;
        if (z2) {
            j2 = 4294967296L;
        } else {
            j2 = 1;
        }
        this.f1950c = j2 + j3;
        if (!z2) {
            this.f1951d = true;
        }
    }

    public void shutdown() {
    }
}
