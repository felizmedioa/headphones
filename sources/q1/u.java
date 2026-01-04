package Q1;

import F1.b;
import P1.a;
import P1.l;
import P1.p;

public class u {
    public static void a(int i2, Object obj) {
        int i3;
        if (obj != null) {
            if (obj instanceof b) {
                if (obj instanceof h) {
                    i3 = ((h) obj).c();
                } else if (obj instanceof a) {
                    i3 = 0;
                } else if (obj instanceof l) {
                    i3 = 1;
                } else if (obj instanceof p) {
                    i3 = 2;
                } else {
                    i3 = -1;
                }
                if (i3 == i2) {
                    return;
                }
            }
            throwCce(obj, "kotlin.jvm.functions.Function" + i2);
        }
    }

    public static void throwCce(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        throwCce(name + " cannot be cast to " + str);
    }

    public static void throwCce(String str) {
        ClassCastException classCastException = new ClassCastException(str);
        l.c(classCastException, u.class.getName());
        throw classCastException;
    }
}
