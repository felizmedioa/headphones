package M1;

import Q1.l;

public class b extends L1.b {
    public void addSuppressed(Throwable th, Throwable th2) {
        l.checkNotNullParameter(th, "cause");
        l.checkNotNullParameter(th2, "exception");
        Integer num = a.f1311a;
        if (num == null || num.intValue() >= 19) {
            th.addSuppressed(th2);
        } else {
            super.addSuppressed(th, th2);
        }
    }
}
