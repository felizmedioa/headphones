package Q1;

import V1.e;
import V1.f;
import java.util.List;

public class t {
    public static String a(h hVar) {
        String obj = hVar.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }

    public void setUpperBounds(f fVar, List<e> list) {
        ((v) fVar).setUpperBounds(list);
    }
}
