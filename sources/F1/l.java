package F1;

import P1.a;
import Q1.g;
import java.io.Serializable;

public final class l implements d, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public a f938a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f939b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f940c;

    public l(a aVar, Object obj) {
        Q1.l.checkNotNullParameter(aVar, "initializer");
        this.f938a = aVar;
        this.f939b = m.f941b;
        this.f940c = obj == null ? this : obj;
    }

    public final Object a() {
        Object obj;
        Object obj2 = this.f939b;
        m mVar = m.f941b;
        if (obj2 != mVar) {
            return obj2;
        }
        synchronized (this.f940c) {
            obj = this.f939b;
            if (obj == mVar) {
                a aVar = this.f938a;
                Q1.l.checkNotNull(aVar);
                obj = aVar.b();
                this.f939b = obj;
                this.f938a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.f939b != m.f941b) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(a aVar, Object obj, int i2, g gVar) {
        this(aVar, (i2 & 2) != 0 ? null : obj);
    }
}
