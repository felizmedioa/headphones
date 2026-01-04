package Q1;

public final class n implements d {

    /* renamed from: a  reason: collision with root package name */
    public final Class f1507a;

    public n(Class<?> cls, String str) {
        l.checkNotNullParameter(cls, "jClass");
        l.checkNotNullParameter(str, "moduleName");
        this.f1507a = cls;
    }

    public final Class a() {
        return this.f1507a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        if (l.a(this.f1507a, ((n) obj).f1507a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1507a.hashCode();
    }

    public final String toString() {
        return this.f1507a.toString() + " (Kotlin reflection is not available)";
    }
}
