package F;

import S.C0144l0;
import S.C0167x0;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.Comparator;
import m0.C0523g;
import u.m;
import x.l;

public final class c implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f903a;

    public /* synthetic */ c(int i2) {
        this.f903a = i2;
    }

    public final int compare(Object obj, Object obj2) {
        boolean z2;
        boolean z3;
        switch (this.f903a) {
            case 0:
                Method method = C0167x0.f1675a;
                float m2 = C0144l0.m((View) obj);
                float m3 = C0144l0.m((View) obj2);
                if (m2 > m3) {
                    return -1;
                }
                if (m2 < m3) {
                    return 1;
                }
                return 0;
            case 1:
                C0523g gVar = (C0523g) obj;
                C0523g gVar2 = (C0523g) obj2;
                RecyclerView recyclerView = gVar.f5897d;
                if (recyclerView == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (gVar2.f5897d == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2 == z3) {
                    boolean z4 = gVar.f5894a;
                    if (z4 == gVar2.f5894a) {
                        int i2 = gVar2.f5895b - gVar.f5895b;
                        if (i2 != 0) {
                            return i2;
                        }
                        int i3 = gVar.f5896c - gVar2.f5896c;
                        if (i3 != 0) {
                            return i3;
                        }
                        return 0;
                    } else if (z4) {
                        return -1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                } else {
                    return -1;
                }
                return 1;
            case 2:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 3:
                return ((m) obj).f6984c - ((m) obj2).f6984c;
            case 4:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            default:
                return Integer.compare(((l) obj).f7506a, ((l) obj2).f7506a);
        }
    }
}
