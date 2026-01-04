package Q1;

import P1.c;
import P1.d;
import P1.f;
import P1.g;
import P1.h;
import P1.i;
import P1.j;
import P1.k;
import P1.l;
import P1.m;
import P1.n;
import P1.o;
import P1.p;
import P1.q;
import P1.r;
import P1.s;
import P1.t;
import P1.u;
import P1.v;
import P1.w;
import V1.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class e implements b, d {

    /* renamed from: b  reason: collision with root package name */
    public static final Map f1502b;

    /* renamed from: a  reason: collision with root package name */
    public final Class f1503a;

    public static final class a {
        public a(g gVar) {
        }
    }

    static {
        new a((g) null);
        int i2 = 0;
        Class[] clsArr = {P1.a.class, l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, P1.b.class, c.class, d.class, P1.e.class, f.class, g.class, h.class, i.class, j.class, k.class, m.class, n.class, o.class};
        l.checkNotNullParameter(clsArr, "elements");
        l.checkNotNullParameter(clsArr, "<this>");
        List asList = Arrays.asList(clsArr);
        l.checkNotNullExpressionValue(asList, "asList(this)");
        ArrayList arrayList = new ArrayList(G1.m.a(asList));
        for (Object next : asList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                G1.l.throwIndexOverflow();
            }
            arrayList.add(new F1.g((Class) next, Integer.valueOf(i2)));
            i2 = i3;
        }
        f1502b = G1.u.c(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        l.checkNotNullExpressionValue(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            l.checkNotNullExpressionValue(str, "kotlinName");
            sb.append(X1.j.b(str));
            sb.append("CompanionObject");
            F1.g gVar = new F1.g(sb.toString(), str.concat(".Companion"));
            hashMap3.put(gVar.f934a, gVar.f935b);
        }
        for (Map.Entry entry : f1502b.entrySet()) {
            int intValue = ((Number) entry.getValue()).intValue();
            String name = ((Class) entry.getKey()).getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G1.t.a(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), X1.j.b((String) entry2.getValue()));
        }
    }

    public e(Class<?> cls) {
        l.checkNotNullParameter(cls, "jClass");
        this.f1503a = cls;
    }

    public final Class a() {
        return this.f1503a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e) || !O1.a.a(this).equals(O1.a.a((b) obj))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return O1.a.a(this).hashCode();
    }

    public final String toString() {
        return this.f1503a.toString() + " (Kotlin reflection is not available)";
    }

    public static /* synthetic */ void getSealedSubclasses$annotations() {
    }

    public static /* synthetic */ void getSupertypes$annotations() {
    }

    public static /* synthetic */ void getTypeParameters$annotations() {
    }

    public static /* synthetic */ void getVisibility$annotations() {
    }

    public static /* synthetic */ void isAbstract$annotations() {
    }

    public static /* synthetic */ void isCompanion$annotations() {
    }

    public static /* synthetic */ void isData$annotations() {
    }

    public static /* synthetic */ void isFinal$annotations() {
    }

    public static /* synthetic */ void isFun$annotations() {
    }

    public static /* synthetic */ void isInner$annotations() {
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ void isSealed$annotations() {
    }

    public static /* synthetic */ void isValue$annotations() {
    }
}
