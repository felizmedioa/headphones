package T0;

public abstract class q {
    public static void a(Object obj) {
        b(obj, "Argument must not be null");
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void checkArgument(boolean z2) {
        checkArgument(z2, "");
    }

    public static void checkArgument(boolean z2, String str) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }
}
