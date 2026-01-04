package T1;

import Q1.l;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public final class a extends S1.a {
    public final int d(int i2) {
        return ThreadLocalRandom.current().nextInt(0, i2);
    }

    public final Random e() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        l.checkNotNullExpressionValue(current, "current()");
        return current;
    }
}
