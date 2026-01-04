package H1;

import P1.l;
import java.util.Comparator;

public final class a implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f1107a;

    public a(l lVar) {
        this.f1107a = lVar;
    }

    public final int compare(Object obj, Object obj2) {
        l lVar = this.f1107a;
        Comparable comparable = (Comparable) lVar.g(obj);
        Comparable comparable2 = (Comparable) lVar.g(obj2);
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }
}
