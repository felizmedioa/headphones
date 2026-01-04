package androidx.fragment.app;

import I.c;
import androidx.fragment.app.D;
import java.lang.reflect.InvocationTargetException;

public final class X extends M {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f3228b;

    public X(FragmentManager fragmentManager) {
        this.f3228b = fragmentManager;
    }

    public final D a(ClassLoader classLoader, String str) {
        try {
            return (D) M.c(this.f3228b.f3178v.f3213b.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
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
