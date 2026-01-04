package Y1;

import Q1.l;
import java.util.concurrent.CancellationException;

public final class g0 extends CancellationException {

    /* renamed from: a  reason: collision with root package name */
    public final transient f0 f1973a;

    public g0(String str, Throwable th, f0 f0Var) {
        super(str);
        this.f1973a = f0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (!l.a(g0Var.getMessage(), getMessage()) || !l.a(g0Var.f1973a, this.f1973a) || !l.a(g0Var.getCause(), getCause())) {
            return false;
        }
        return true;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i2;
        String message = getMessage();
        l.checkNotNull(message);
        int hashCode = (this.f1973a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i2 = cause.hashCode();
        } else {
            i2 = 0;
        }
        return hashCode + i2;
    }

    public final String toString() {
        return super.toString() + "; job=" + this.f1973a;
    }
}
