package W1;

import G1.o;
import P1.p;
import Q1.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class n extends m {
    public static List a(a aVar) {
        l.checkNotNullParameter(aVar, "<this>");
        l.checkNotNullParameter(aVar, "<this>");
        ArrayList arrayList = new ArrayList();
        l.checkNotNullParameter(aVar, "<this>");
        l.checkNotNullParameter(arrayList, "destination");
        Iterator it = aVar.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        l.checkNotNullParameter(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return o.f967a;
        }
        if (size != 1) {
            return arrayList;
        }
        List singletonList = Collections.singletonList(arrayList.get(0));
        l.checkNotNullExpressionValue(singletonList, "singletonList(element)");
        return singletonList;
    }

    public static final <T> void forEach(d dVar, P1.l lVar) {
        l.checkNotNullParameter(dVar, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (Object g2 : dVar) {
            lVar.g(g2);
        }
    }

    public static final <T> void forEachIndexed(d dVar, p pVar) {
        l.checkNotNullParameter(dVar, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int i2 = 0;
        for (Object next : dVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                G1.l.throwIndexOverflow();
            }
            pVar.f(Integer.valueOf(i2), next);
            i2 = i3;
        }
    }
}
