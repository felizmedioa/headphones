package c2;

import Y1.H;

public final class k extends h {

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f4132c;

    public k(Runnable runnable, long j2, i iVar) {
        super(j2, iVar);
        this.f4132c = runnable;
    }

    public void run() {
        try {
            this.f4132c.run();
        } finally {
            this.f4130b.afterTask();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f4132c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(H.t(runnable));
        sb.append(", ");
        sb.append(this.f4129a);
        sb.append(", ");
        sb.append(this.f4130b);
        sb.append(']');
        return sb.toString();
    }
}
