package I1;

import P1.p;
import Q1.l;
import java.io.Serializable;

public final class d implements k, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final k f1123a;

    /* renamed from: b  reason: collision with root package name */
    public final i f1124b;

    public d(k kVar, i iVar) {
        l.checkNotNullParameter(kVar, "left");
        l.checkNotNullParameter(iVar, "element");
        this.f1123a = kVar;
        this.f1124b = iVar;
    }

    public final i b(j jVar) {
        l.checkNotNullParameter(jVar, "key");
        d dVar = this;
        while (true) {
            i b3 = dVar.f1124b.b(jVar);
            if (b3 != null) {
                return b3;
            }
            k kVar = dVar.f1123a;
            if (!(kVar instanceof d)) {
                return kVar.b(jVar);
            }
            dVar = (d) kVar;
        }
    }

    public final boolean equals(Object obj) {
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            dVar.getClass();
            int i2 = 2;
            d dVar2 = dVar;
            int i3 = 2;
            while (true) {
                k kVar = dVar2.f1123a;
                if (kVar instanceof d) {
                    dVar2 = (d) kVar;
                } else {
                    dVar2 = null;
                }
                if (dVar2 == null) {
                    break;
                }
                i3++;
            }
            d dVar3 = this;
            while (true) {
                k kVar2 = dVar3.f1123a;
                if (kVar2 instanceof d) {
                    dVar3 = (d) kVar2;
                } else {
                    dVar3 = null;
                }
                if (dVar3 == null) {
                    break;
                }
                i2++;
            }
            if (i3 == i2) {
                d dVar4 = this;
                while (true) {
                    i iVar = dVar4.f1124b;
                    if (l.a(dVar.b(iVar.getKey()), iVar)) {
                        k kVar3 = dVar4.f1123a;
                        if (!(kVar3 instanceof d)) {
                            l.checkNotNull(kVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                            i iVar2 = (i) kVar3;
                            z2 = l.a(dVar.b(iVar2.getKey()), iVar2);
                            break;
                        }
                        dVar4 = (d) kVar3;
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final k f(j jVar) {
        l.checkNotNullParameter(jVar, "key");
        i iVar = this.f1124b;
        i b3 = iVar.b(jVar);
        k kVar = this.f1123a;
        if (b3 != null) {
            return kVar;
        }
        k f2 = kVar.f(jVar);
        if (f2 == kVar) {
            return this;
        }
        if (f2 == l.f1126a) {
            return iVar;
        }
        return new d(f2, iVar);
    }

    public final k g(k kVar) {
        return com.bumptech.glide.d.Q(this, kVar);
    }

    public final Object h(Object obj, p pVar) {
        l.checkNotNullParameter(pVar, "operation");
        return pVar.f(this.f1123a.h(obj, pVar), this.f1124b);
    }

    public final int hashCode() {
        return this.f1124b.hashCode() + this.f1123a.hashCode();
    }

    public final String toString() {
        return "[" + ((String) h("", c.f1120c)) + ']';
    }
}
