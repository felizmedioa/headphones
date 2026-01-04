package A0;

public final class j implements r {

    /* renamed from: a  reason: collision with root package name */
    public final k f69a;

    /* renamed from: b  reason: collision with root package name */
    public int f70b;

    /* renamed from: c  reason: collision with root package name */
    public Class f71c;

    public j(k kVar) {
        this.f69a = kVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f70b == jVar.f70b && this.f71c == jVar.f71c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3 = this.f70b * 31;
        Class cls = this.f71c;
        if (cls != null) {
            i2 = cls.hashCode();
        } else {
            i2 = 0;
        }
        return i3 + i2;
    }

    public void offer() {
        this.f69a.offer(this);
    }

    public final String toString() {
        return "Key{size=" + this.f70b + "array=" + this.f71c + '}';
    }
}
