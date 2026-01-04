package Q1;

import F1.n;
import I.c;
import java.util.Arrays;

public abstract class l {
    public static boolean a(Object obj, Object obj2) {
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    public static String b(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = l.class.getName();
        int i2 = 0;
        while (!stackTrace[i2].getClassName().equals(name)) {
            i2++;
        }
        while (stackTrace[i2].getClassName().equals(name)) {
            i2++;
        }
        StackTraceElement stackTraceElement = stackTrace[i2];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        return "Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str;
    }

    public static void c(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    public static void checkExpressionValueIsNotNull(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(c.k(str, " must not be null"));
            c(illegalStateException, l.class.getName());
            throw illegalStateException;
        }
    }

    public static void checkFieldIsNotNull(Object obj, String str, String str2) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Field specified as non-null is null: " + str + "." + str2);
            c(illegalStateException, l.class.getName());
            throw illegalStateException;
        }
    }

    public static void checkHasClass(String str) {
        String replace = str.replace('/', '.');
        try {
            Class.forName(replace);
        } catch (ClassNotFoundException e2) {
            ClassNotFoundException classNotFoundException = new ClassNotFoundException(c.l("Class ", replace, " is not found. Please update the Kotlin runtime to the latest version"), e2);
            c(classNotFoundException, l.class.getName());
            throw classNotFoundException;
        }
    }

    public static void checkNotNull(Object obj) {
        if (obj == null) {
            throwJavaNpe();
        }
    }

    public static void checkNotNullExpressionValue(Object obj, String str) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException(c.k(str, " must not be null"));
            c(nullPointerException, l.class.getName());
            throw nullPointerException;
        }
    }

    public static void checkNotNullParameter(Object obj, String str) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException(b(str));
            c(nullPointerException, l.class.getName());
            throw nullPointerException;
        }
    }

    public static void checkParameterIsNotNull(Object obj, String str) {
        if (obj == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(b(str));
            c(illegalArgumentException, l.class.getName());
            throw illegalArgumentException;
        }
    }

    public static void checkReturnedValueIsNotNull(Object obj, String str, String str2) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Method specified as non-null returned null: " + str + "." + str2);
            c(illegalStateException, l.class.getName());
            throw illegalStateException;
        }
    }

    public static void needClassReification() {
        throwUndefinedForReified();
    }

    public static void reifiedOperationMarker(int i2, String str) {
        throwUndefinedForReified();
    }

    public static void throwAssert() {
        AssertionError assertionError = new AssertionError();
        c(assertionError, l.class.getName());
        throw assertionError;
    }

    public static void throwIllegalArgument() {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        c(illegalArgumentException, l.class.getName());
        throw illegalArgumentException;
    }

    public static void throwIllegalState() {
        IllegalStateException illegalStateException = new IllegalStateException();
        c(illegalStateException, l.class.getName());
        throw illegalStateException;
    }

    public static void throwJavaNpe() {
        NullPointerException nullPointerException = new NullPointerException();
        c(nullPointerException, l.class.getName());
        throw nullPointerException;
    }

    public static void throwNpe() {
        F1.c cVar = new F1.c();
        c(cVar, l.class.getName());
        throw cVar;
    }

    public static void throwUndefinedForReified() {
        throwUndefinedForReified("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void throwUninitializedProperty(String str) {
        n nVar = new n(str);
        c(nVar, l.class.getName());
        throw nVar;
    }

    public static void throwUninitializedPropertyAccessException(String str) {
        throwUninitializedProperty("lateinit property " + str + " has not been initialized");
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throwJavaNpe(str);
        }
    }

    public static void needClassReification(String str) {
        throwUndefinedForReified(str);
    }

    public static void reifiedOperationMarker(int i2, String str, String str2) {
        throwUndefinedForReified(str2);
    }

    public static void throwUndefinedForReified(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void checkFieldIsNotNull(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(str);
            c(illegalStateException, l.class.getName());
            throw illegalStateException;
        }
    }

    public static void checkReturnedValueIsNotNull(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(str);
            c(illegalStateException, l.class.getName());
            throw illegalStateException;
        }
    }

    public static void throwAssert(String str) {
        AssertionError assertionError = new AssertionError(str);
        c(assertionError, l.class.getName());
        throw assertionError;
    }

    public static void throwIllegalArgument(String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        c(illegalArgumentException, l.class.getName());
        throw illegalArgumentException;
    }

    public static void throwIllegalState(String str) {
        IllegalStateException illegalStateException = new IllegalStateException(str);
        c(illegalStateException, l.class.getName());
        throw illegalStateException;
    }

    public static void throwJavaNpe(String str) {
        NullPointerException nullPointerException = new NullPointerException(str);
        c(nullPointerException, l.class.getName());
        throw nullPointerException;
    }

    public static void throwNpe(String str) {
        F1.c cVar = new F1.c(str);
        c(cVar, l.class.getName());
        throw cVar;
    }

    public static void checkHasClass(String str, String str2) {
        String replace = str.replace('/', '.');
        try {
            Class.forName(replace);
        } catch (ClassNotFoundException e2) {
            ClassNotFoundException classNotFoundException = new ClassNotFoundException("Class " + replace + " is not found: this code requires the Kotlin runtime of version at least " + str2, e2);
            c(classNotFoundException, l.class.getName());
            throw classNotFoundException;
        }
    }
}
