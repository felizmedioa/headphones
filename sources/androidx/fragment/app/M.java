package androidx.fragment.app;

import I.c;
import androidx.fragment.app.D;
import java.lang.reflect.InvocationTargetException;
import s.C0709l;

public class M {

    /* renamed from: a  reason: collision with root package name */
    public static final C0709l f3211a = new C0709l();

    public static Class b(ClassLoader classLoader, String str) {
        C0709l lVar = f3211a;
        C0709l lVar2 = (C0709l) lVar.getOrDefault(classLoader, (Object) null);
        if (lVar2 == null) {
            lVar2 = new C0709l();
            lVar.put(classLoader, lVar2);
        }
        Class cls = (Class) lVar2.getOrDefault(str, (Object) null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        lVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassNotFoundException e2) {
            throw new D.a(c.l("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        } catch (ClassCastException e3) {
            throw new D.a(c.l("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e3);
        }
    }

    public D a(ClassLoader classLoader, String str) {
        try {
            return (D) c(classLoader, str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (InstantiationException e2) {
            throw new D.a(c.l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (IllegalAccessException e3) {
            throw new D.a(c.l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
        } catch (NoSuchMethodException e4) {
            throw new D.a(c.l("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e4);
        } catch (InvocationTargetException e5) {
            throw new D.a(c.l("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e5);
        }
    }
}
