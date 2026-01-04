package S1;

import Q1.l;
import java.util.Random;

public final class c extends a {

    /* renamed from: c  reason: collision with root package name */
    public final b f1690c = new ThreadLocal();

    public final Random e() {
        Object obj = this.f1690c.get();
        l.checkNotNullExpressionValue(obj, "implStorage.get()");
        return (Random) obj;
    }
}
