package Q1;

import V1.a;
import java.io.Serializable;

public abstract class c implements a, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public transient a f1496a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1497b;

    /* renamed from: c  reason: collision with root package name */
    public final Class f1498c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1499d;

    /* renamed from: e  reason: collision with root package name */
    public final String f1500e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f1501f;

    public c() {
        this(b.f1495a);
    }

    public abstract a a();

    public final d d() {
        Class cls = this.f1498c;
        if (cls == null) {
            return null;
        }
        if (this.f1501f) {
            s.f1510a.getClass();
            return new n(cls, "");
        }
        s.f1510a.getClass();
        return new e(cls);
    }

    public c(Object obj) {
        this(obj, (Class) null, (String) null, (String) null, false);
    }

    public c(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f1497b = obj;
        this.f1498c = cls;
        this.f1499d = str;
        this.f1500e = str2;
        this.f1501f = z2;
    }
}
