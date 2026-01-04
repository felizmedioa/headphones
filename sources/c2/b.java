package c2;

import I1.l;
import Y1.C0207y;
import Y1.Y;
import a2.A;
import a2.j;
import a2.k;
import com.bumptech.glide.d;
import java.util.concurrent.Executor;

public final class b extends Y implements Executor {

    /* renamed from: c  reason: collision with root package name */
    public static final b f4121c = new Y();

    /* renamed from: d  reason: collision with root package name */
    public static final C0207y f4122d;

    /* JADX WARNING: type inference failed for: r0v0, types: [Y1.Y, c2.b] */
    static {
        C0207y yVar = m.f4140c;
        int i2 = A.f2096a;
        if (64 >= i2) {
            i2 = 64;
        }
        int Y2 = d.Y("kotlinx.coroutines.io.parallelism", i2, 12);
        yVar.getClass();
        k.checkParallelism(Y2);
        if (Y2 < l.f4136d) {
            k.checkParallelism(Y2);
            yVar = new j(yVar, Y2);
        }
        f4122d = yVar;
    }

    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    public void dispatch(I1.k kVar, Runnable runnable) {
        f4122d.dispatch(kVar, runnable);
    }

    public void dispatchYield(I1.k kVar, Runnable runnable) {
        f4122d.dispatchYield(kVar, runnable);
    }

    public void execute(Runnable runnable) {
        dispatch(l.f1126a, runnable);
    }

    public final String toString() {
        return "Dispatchers.IO";
    }
}
