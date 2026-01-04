package T0;

public class p {

    /* renamed from: a  reason: collision with root package name */
    public Class f1744a;

    /* renamed from: b  reason: collision with root package name */
    public Class f1745b;

    /* renamed from: c  reason: collision with root package name */
    public Class f1746c;

    public p() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f1744a.equals(pVar.f1744a) && this.f1745b.equals(pVar.f1745b) && s.a(this.f1746c, pVar.f1746c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = (this.f1745b.hashCode() + (this.f1744a.hashCode() * 31)) * 31;
        Class cls = this.f1746c;
        if (cls != null) {
            i2 = cls.hashCode();
        } else {
            i2 = 0;
        }
        return hashCode + i2;
    }

    public void set(Class<?> cls, Class<?> cls2) {
        set(cls, cls2, (Class<?>) null);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f1744a + ", second=" + this.f1745b + '}';
    }

    public p(Class<?> cls, Class<?> cls2) {
        set(cls, cls2);
    }

    public void set(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f1744a = cls;
        this.f1745b = cls2;
        this.f1746c = cls3;
    }

    public p(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        set(cls, cls2, cls3);
    }
}
