package i0;

import P1.l;
import Q1.d;
import V1.b;
import androidx.lifecycle.V;
import java.util.ArrayList;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5563a = new ArrayList();

    public final <T extends V> void addInitializer(b bVar, l lVar) {
        Q1.l.checkNotNullParameter(bVar, "clazz");
        Q1.l.checkNotNullParameter(lVar, "initializer");
        ArrayList arrayList = this.f5563a;
        Q1.l.checkNotNullParameter(bVar, "<this>");
        Class a3 = ((d) bVar).a();
        Q1.l.checkNotNull(a3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        arrayList.add(new g(a3, lVar));
    }
}
