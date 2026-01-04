package androidx.lifecycle;

import G1.j;
import Q1.l;
import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public abstract class U {

    /* renamed from: a  reason: collision with root package name */
    public static final List f3457a;

    /* renamed from: b  reason: collision with root package name */
    public static final List f3458b;

    static {
        Class<N> cls = N.class;
        Class[] clsArr = {Application.class, cls};
        l.checkNotNullParameter(clsArr, "elements");
        l.checkNotNullParameter(clsArr, "<this>");
        List asList = Arrays.asList(clsArr);
        l.checkNotNullExpressionValue(asList, "asList(this)");
        f3457a = asList;
        List<N> singletonList = Collections.singletonList(cls);
        l.checkNotNullExpressionValue(singletonList, "singletonList(element)");
        f3458b = singletonList;
    }

    public static final Constructor a(Class cls, List list) {
        l.checkNotNullParameter(cls, "modelClass");
        l.checkNotNullParameter(list, "signature");
        Constructor[] constructors = cls.getConstructors();
        l.checkNotNullExpressionValue(constructors, "modelClass.constructors");
        int length = constructors.length;
        int i2 = 0;
        while (i2 < length) {
            Constructor constructor = constructors[i2];
            Class[] parameterTypes = constructor.getParameterTypes();
            l.checkNotNullExpressionValue(parameterTypes, "constructor.parameterTypes");
            List b3 = j.b(parameterTypes);
            if (l.a(list, b3)) {
                l.checkNotNull(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            } else if (list.size() != b3.size() || !b3.containsAll(list)) {
                i2++;
            } else {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final V b(Class cls, Constructor constructor, Object... objArr) {
        l.checkNotNullParameter(cls, "modelClass");
        l.checkNotNullParameter(constructor, "constructor");
        l.checkNotNullParameter(objArr, "params");
        try {
            return (V) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Failed to access " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e4.getCause());
        }
    }
}
