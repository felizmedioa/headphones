package Q1;

import G1.j;
import V1.e;
import V1.f;
import java.util.Collections;

public class s {

    /* renamed from: a  reason: collision with root package name */
    public static final t f1510a;

    static {
        t tVar = null;
        try {
            tVar = (t) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (tVar == null) {
            tVar = new t();
        }
        f1510a = tVar;
    }

    public static void setUpperBounds(f fVar, e eVar) {
        f1510a.setUpperBounds(fVar, Collections.singletonList(eVar));
    }

    public static void setUpperBounds(f fVar, e... eVarArr) {
        f1510a.setUpperBounds(fVar, j.b(eVarArr));
    }
}
