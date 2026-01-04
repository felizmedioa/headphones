package O1;

import Q1.d;
import Q1.l;
import V1.b;

public abstract class a {
    public static final Class a(b bVar) {
        l.checkNotNullParameter(bVar, "<this>");
        Class a3 = ((d) bVar).a();
        if (!a3.isPrimitive()) {
            l.checkNotNull(a3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return a3;
        }
        String name = a3.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    a3 = Double.class;
                    break;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    a3 = Integer.class;
                    break;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    a3 = Byte.class;
                    break;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    a3 = Character.class;
                    break;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    a3 = Long.class;
                    break;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    a3 = Void.class;
                    break;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    a3 = Boolean.class;
                    break;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    a3 = Float.class;
                    break;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    a3 = Short.class;
                    break;
                }
                break;
        }
        l.checkNotNull(a3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return a3;
    }

    public static /* synthetic */ void getDeclaringJavaClass$annotations(Enum enumR) {
    }

    public static /* synthetic */ void getJavaClass$annotations(b bVar) {
    }

    public static /* synthetic */ void getRuntimeClassOfKClassInstance$annotations(b bVar) {
    }
}
