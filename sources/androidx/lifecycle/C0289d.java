package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d  reason: case insensitive filesystem */
public final class C0289d {

    /* renamed from: c  reason: collision with root package name */
    public static final C0289d f3479c = new C0289d();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3480a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3481b = new HashMap();

    public static void b(HashMap hashMap, C0288c cVar, C0300o oVar, Class cls) {
        C0300o oVar2 = (C0300o) hashMap.get(cVar);
        if (oVar2 != null && oVar != oVar2) {
            Method method = cVar.f3478b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + oVar2 + ", new value " + oVar);
        } else if (oVar2 == null) {
            hashMap.put(cVar, oVar);
        }
    }

    public final C0287b a(Class cls, Method[] methodArr) {
        int i2;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f3480a;
        if (superclass != null) {
            C0287b bVar = (C0287b) hashMap2.get(superclass);
            if (bVar == null) {
                bVar = a(superclass, (Method[]) null);
            }
            hashMap.putAll(bVar.f3476b);
        }
        for (Class cls2 : cls.getInterfaces()) {
            C0287b bVar2 = (C0287b) hashMap2.get(cls2);
            if (bVar2 == null) {
                bVar2 = a(cls2, (Method[]) null);
            }
            for (Map.Entry entry : bVar2.f3476b.entrySet()) {
                b(hashMap, (C0288c) entry.getKey(), (C0300o) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            G g2 = (G) method.getAnnotation(G.class);
            if (g2 != null) {
                Class[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i2 = 0;
                } else if (C0308x.class.isAssignableFrom(parameterTypes[0])) {
                    i2 = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                C0300o value = g2.value();
                if (parameterTypes.length > 1) {
                    if (!C0300o.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == C0300o.ON_ANY) {
                        i2 = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new C0288c(i2, method), value, cls);
                    z2 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0287b bVar3 = new C0287b(hashMap);
        hashMap2.put(cls, bVar3);
        this.f3481b.put(cls, Boolean.valueOf(z2));
        return bVar3;
    }
}
