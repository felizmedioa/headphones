package A0;

import java.util.ArrayList;
import java.util.HashMap;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final g f67a = new g((r) null);

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f68b = new HashMap();

    public final Object a(r rVar) {
        int i2;
        HashMap hashMap = this.f68b;
        g gVar = (g) hashMap.get(rVar);
        if (gVar == null) {
            gVar = new g(rVar);
            hashMap.put(rVar, gVar);
        } else {
            rVar.offer();
        }
        g gVar2 = gVar.f66d;
        gVar2.f65c = gVar.f65c;
        gVar.f65c.f66d = gVar2;
        g gVar3 = this.f67a;
        gVar.f66d = gVar3;
        g gVar4 = gVar3.f65c;
        gVar.f65c = gVar4;
        gVar4.f66d = gVar;
        gVar.f66d.f65c = gVar;
        ArrayList arrayList = gVar.f64b;
        if (arrayList != null) {
            i2 = arrayList.size();
        } else {
            i2 = 0;
        }
        if (i2 > 0) {
            return gVar.f64b.remove(i2 - 1);
        }
        return null;
    }

    public final Object b() {
        int i2;
        g gVar = this.f67a;
        g gVar2 = gVar.f66d;
        while (true) {
            Object obj = null;
            if (gVar2.equals(gVar)) {
                return null;
            }
            ArrayList arrayList = gVar2.f64b;
            if (arrayList != null) {
                i2 = arrayList.size();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                obj = gVar2.f64b.remove(i2 - 1);
            }
            if (obj != null) {
                return obj;
            }
            g gVar3 = gVar2.f66d;
            gVar3.f65c = gVar2.f65c;
            gVar2.f65c.f66d = gVar3;
            HashMap hashMap = this.f68b;
            r rVar = gVar2.f63a;
            hashMap.remove(rVar);
            rVar.offer();
            gVar2 = gVar2.f66d;
        }
    }

    public void put(r rVar, Object obj) {
        HashMap hashMap = this.f68b;
        g gVar = (g) hashMap.get(rVar);
        if (gVar == null) {
            gVar = new g(rVar);
            gVar.f66d = gVar;
            g gVar2 = this.f67a;
            gVar.f66d = gVar2.f66d;
            gVar.f65c = gVar2;
            gVar2.f66d = gVar;
            gVar.f66d.f65c = gVar;
            hashMap.put(rVar, gVar);
        } else {
            rVar.offer();
        }
        gVar.add(obj);
    }

    public final String toString() {
        int i2;
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        g gVar = this.f67a;
        g gVar2 = gVar.f65c;
        boolean z2 = false;
        while (!gVar2.equals(gVar)) {
            sb.append('{');
            sb.append(gVar2.f63a);
            sb.append(':');
            ArrayList arrayList = gVar2.f64b;
            if (arrayList != null) {
                i2 = arrayList.size();
            } else {
                i2 = 0;
            }
            sb.append(i2);
            sb.append("}, ");
            gVar2 = gVar2.f65c;
            z2 = true;
        }
        if (z2) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
