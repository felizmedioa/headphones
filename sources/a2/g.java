package a2;

import I1.k;

public final class g extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final transient k f2117a;

    public g(k kVar) {
        this.f2117a = kVar;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final String getLocalizedMessage() {
        return this.f2117a.toString();
    }
}
