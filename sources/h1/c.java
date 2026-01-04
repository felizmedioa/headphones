package H1;

import Q1.l;
import java.util.Comparator;

public final class c implements Comparator {

    /* renamed from: b  reason: collision with root package name */
    public static final c f1109b = new c(0);

    /* renamed from: c  reason: collision with root package name */
    public static final c f1110c = new c(1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1111a;

    public /* synthetic */ c(int i2) {
        this.f1111a = i2;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.f1111a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                l.checkNotNullParameter(comparable, "a");
                l.checkNotNullParameter(comparable2, "b");
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                l.checkNotNullParameter(comparable3, "a");
                l.checkNotNullParameter(comparable4, "b");
                return comparable4.compareTo(comparable3);
        }
    }

    public final Comparator reversed() {
        switch (this.f1111a) {
            case 0:
                return f1110c;
            default:
                return f1109b;
        }
    }
}
