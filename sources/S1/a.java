package S1;

import java.util.Random;

public abstract class a extends d {
    public final int a(int i2) {
        return ((-i2) >> 31) & (e().nextInt() >>> (32 - i2));
    }

    public final int b() {
        return e().nextInt();
    }

    public final int c(int i2) {
        return e().nextInt(i2);
    }

    public abstract Random e();
}
