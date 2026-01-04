package F1;

import L1.c;
import Q1.l;

public class a {
    public static void addSuppressed(Throwable th, Throwable th2) {
        l.checkNotNullParameter(th, "<this>");
        l.checkNotNullParameter(th2, "exception");
        if (th != th2) {
            c.f1299a.addSuppressed(th, th2);
        }
    }

    public static /* synthetic */ void getStackTrace$annotations(Throwable th) {
    }

    public static /* synthetic */ void getSuppressedExceptions$annotations(Throwable th) {
    }
}
