package z0;

import P0.h;
import java.util.concurrent.Executor;

public final class w {

    /* renamed from: a  reason: collision with root package name */
    public final h f8025a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f8026b;

    public w(h hVar, Executor executor) {
        this.f8025a = hVar;
        this.f8026b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f8025a.equals(((w) obj).f8025a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8025a.hashCode();
    }
}
