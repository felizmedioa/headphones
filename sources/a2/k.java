package a2;

import I.c;

public abstract class k {
    public static final void checkParallelism(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException(c.h(i2, "Expected positive parallelism level, but got ").toString());
        }
    }
}
