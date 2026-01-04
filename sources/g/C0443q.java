package g;

import C.O;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: g.q  reason: case insensitive filesystem */
public final class C0443q implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5431a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayDeque f5432b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    public final r f5433c;

    /* renamed from: d  reason: collision with root package name */
    public Runnable f5434d;

    public C0443q(r rVar) {
        this.f5433c = rVar;
    }

    public final void a() {
        synchronized (this.f5431a) {
            try {
                Runnable runnable = (Runnable) this.f5432b.poll();
                this.f5434d = runnable;
                if (runnable != null) {
                    this.f5433c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void execute(Runnable runnable) {
        synchronized (this.f5431a) {
            try {
                this.f5432b.add(new O(3, this, runnable));
                if (this.f5434d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
