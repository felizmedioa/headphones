package G1;

import F1.g;
import Q1.l;
import W1.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class u extends t {
    public static void b() {
        l.checkNotNull(p.f968a, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
    }

    public static Map c(ArrayList arrayList) {
        l.checkNotNullParameter(arrayList, "<this>");
        p pVar = p.f968a;
        int size = arrayList.size();
        if (size == 0) {
            b();
            return pVar;
        } else if (size != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(t.a(arrayList.size()));
            l.checkNotNullParameter(arrayList, "<this>");
            l.checkNotNullParameter(linkedHashMap, "destination");
            putAll(linkedHashMap, (Iterable<? extends g>) arrayList);
            return linkedHashMap;
        } else {
            g gVar = (g) arrayList.get(0);
            l.checkNotNullParameter(gVar, "pair");
            Map singletonMap = Collections.singletonMap(gVar.f934a, gVar.f935b);
            l.checkNotNullExpressionValue(singletonMap, "singletonMap(pair.first, pair.second)");
            return singletonMap;
        }
    }

    public static final <K, V> void putAll(Map<? super K, ? super V> map, g[] gVarArr) {
        l.checkNotNullParameter(map, "<this>");
        l.checkNotNullParameter(gVarArr, "pairs");
        for (g gVar : gVarArr) {
            map.put(gVar.f934a, gVar.f935b);
        }
    }

    public static final <K, V> void putAll(Map<? super K, ? super V> map, Iterable<? extends g> iterable) {
        l.checkNotNullParameter(map, "<this>");
        l.checkNotNullParameter(iterable, "pairs");
        for (g gVar : iterable) {
            map.put(gVar.f934a, gVar.f935b);
        }
    }

    public static final <K, V> void putAll(Map<? super K, ? super V> map, d dVar) {
        l.checkNotNullParameter(map, "<this>");
        l.checkNotNullParameter(dVar, "pairs");
        Iterator it = dVar.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            map.put(gVar.f934a, gVar.f935b);
        }
    }
}
