package Y1;

import I1.j;
import I1.k;
import Q1.g;
import Q1.l;

public final class C extends I1.a implements w0 {

    /* renamed from: c  reason: collision with root package name */
    public static final a f1923c = new a((g) null);

    /* renamed from: b  reason: collision with root package name */
    public final long f1924b;

    public static final class a implements j {
        public a(g gVar) {
        }
    }

    public C(long j2) {
        super(f1923c);
        this.f1924b = j2;
    }

    public final String c(k kVar) {
        String str;
        D d3 = (D) kVar.b(D.f1925c);
        if (d3 == null || (str = d3.f1926b) == null) {
            str = "coroutine";
        }
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        l.checkNotNullParameter(name, "<this>");
        l.checkNotNullParameter(name, "<this>");
        l.checkNotNullParameter(" @", "string");
        int lastIndexOf = name.lastIndexOf(" @", name.length() - 1);
        if (lastIndexOf < 0) {
            lastIndexOf = name.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + lastIndexOf + 10);
        String substring = name.substring(0, lastIndexOf);
        l.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(substring);
        sb.append(" @");
        sb.append(str);
        sb.append('#');
        sb.append(this.f1924b);
        String sb2 = sb.toString();
        l.checkNotNullExpressionValue(sb2, "StringBuilder(capacity).…builderAction).toString()");
        currentThread.setName(sb2);
        return name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C) && this.f1924b == ((C) obj).f1924b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f1924b;
        return (int) (j2 ^ (j2 >>> 32));
    }

    public final String toString() {
        return "CoroutineId(" + this.f1924b + ')';
    }

    public void restoreThreadContext(k kVar, String str) {
        Thread.currentThread().setName(str);
    }
}
