package C0;

import P.q;
import java.util.concurrent.ThreadFactory;
import z0.C0833a;

public final class b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f682a;

    public /* synthetic */ b(int i2) {
        this.f682a = i2;
    }

    public final Thread newThread(Runnable runnable) {
        switch (this.f682a) {
            case 0:
                return new Thread(runnable);
            case 1:
                return new q(runnable);
            default:
                return new Thread(new C0833a(runnable), "glide-active-resources");
        }
    }
}
