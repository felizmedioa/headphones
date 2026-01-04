package I1;

import P1.p;
import Q1.l;
import Q1.m;

public final class c extends m implements p {

    /* renamed from: c  reason: collision with root package name */
    public static final c f1120c = new c(2, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final c f1121d = new c(2, 1);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1122b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i2, int i3) {
        super(i2);
        this.f1122b = i3;
    }

    public final Object f(Object obj, Object obj2) {
        d dVar;
        switch (this.f1122b) {
            case 0:
                String str = (String) obj;
                i iVar = (i) obj2;
                l.checkNotNullParameter(str, "acc");
                l.checkNotNullParameter(iVar, "element");
                if (str.length() == 0) {
                    return iVar.toString();
                }
                return str + ", " + iVar;
            default:
                k kVar = (k) obj;
                i iVar2 = (i) obj2;
                l.checkNotNullParameter(kVar, "acc");
                l.checkNotNullParameter(iVar2, "element");
                k f2 = kVar.f(iVar2.getKey());
                l lVar = l.f1126a;
                if (f2 == lVar) {
                    return iVar2;
                }
                f fVar = f.f1125a;
                g gVar = (g) f2.b(fVar);
                if (gVar == null) {
                    dVar = new d(f2, iVar2);
                } else {
                    k f3 = f2.f(fVar);
                    if (f3 == lVar) {
                        return new d(iVar2, gVar);
                    }
                    dVar = new d(new d(f3, iVar2), gVar);
                }
                return dVar;
        }
    }
}
