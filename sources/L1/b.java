package L1;

import Q1.l;
import S1.c;
import S1.d;
import java.lang.reflect.Method;

public class b {
    public d a() {
        return new c();
    }

    public void addSuppressed(Throwable th, Throwable th2) {
        l.checkNotNullParameter(th, "cause");
        l.checkNotNullParameter(th2, "exception");
        Method method = a.f1298a;
        if (method != null) {
            method.invoke(th, new Object[]{th2});
        }
    }
}
