package M0;

import java.util.ArrayList;
import java.util.Iterator;

public class g {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1309a = new ArrayList();

    public final synchronized e a(Class cls, Class cls2) {
        boolean z2;
        if (cls2.isAssignableFrom(cls)) {
            return h.f1310a;
        }
        Iterator it = this.f1309a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (!fVar.f1306a.isAssignableFrom(cls) || !cls2.isAssignableFrom(fVar.f1307b)) {
                z2 = false;
                continue;
            } else {
                z2 = true;
                continue;
            }
            if (z2) {
                return fVar.f1308c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public final synchronized ArrayList b(Class cls, Class cls2) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator it = this.f1309a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (!fVar.f1306a.isAssignableFrom(cls) || !cls2.isAssignableFrom(fVar.f1307b)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !arrayList.contains(fVar.f1307b)) {
                arrayList.add(fVar.f1307b);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void register(Class<Z> cls, Class<R> cls2, e eVar) {
        this.f1309a.add(new f(cls, cls2, eVar));
    }
}
