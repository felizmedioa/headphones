package androidx.lifecycle;

import I.c;
import Q1.l;
import X1.j;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: androidx.lifecycle.z  reason: case insensitive filesystem */
public abstract class C0310z {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f3503a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f3504b = new HashMap();

    public static void a(Constructor constructor, C0307w wVar) {
        try {
            Object newInstance = constructor.newInstance(new Object[]{wVar});
            l.checkNotNullExpressionValue(newInstance, "{\n            constructo…tance(`object`)\n        }");
            if (newInstance != null) {
                throw new ClassCastException();
            }
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static final String b(String str) {
        l.checkNotNullParameter(str, "className");
        StringBuilder sb = new StringBuilder();
        l.checkNotNullParameter(str, "<this>");
        l.checkNotNullParameter(".", "oldValue");
        l.checkNotNullParameter("_", "newValue");
        int i2 = 0;
        int a3 = j.a(0, str, ".");
        if (a3 >= 0) {
            int length = str.length();
            if (length >= 0) {
                StringBuilder sb2 = new StringBuilder(length);
                do {
                    sb2.append(str, i2, a3);
                    sb2.append("_");
                    i2 = a3 + 1;
                    if (a3 >= str.length() || (a3 = j.a(i2, str, ".")) <= 0) {
                        sb2.append(str, i2, str.length());
                        str = sb2.toString();
                        l.checkNotNullExpressionValue(str, "stringBuilder.append(this, i, length).toString()");
                    }
                    sb2.append(str, i2, a3);
                    sb2.append("_");
                    i2 = a3 + 1;
                    break;
                } while ((a3 = j.a(i2, str, ".")) <= 0);
                sb2.append(str, i2, str.length());
                str = sb2.toString();
                l.checkNotNullExpressionValue(str, "stringBuilder.append(this, i, length).toString()");
            } else {
                throw new OutOfMemoryError();
            }
        }
        return c.m(sb, str, "_LifecycleAdapter");
    }

    public static int c(Class cls) {
        Constructor<?> constructor;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        int i2 = 1;
        HashMap hashMap = f3503a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package packageR = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                if (packageR != null) {
                    str = packageR.getName();
                } else {
                    str = "";
                }
                l.checkNotNullExpressionValue(str, "fullPackage");
                if (str.length() != 0) {
                    l.checkNotNullExpressionValue(canonicalName, "name");
                    canonicalName = canonicalName.substring(str.length() + 1);
                    l.checkNotNullExpressionValue(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                l.checkNotNullExpressionValue(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String b3 = b(canonicalName);
                if (str.length() != 0) {
                    b3 = str + '.' + b3;
                }
                Class<?> cls2 = Class.forName(b3);
                l.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
                constructor = cls2.getDeclaredConstructor(new Class[]{cls});
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e2) {
                throw new RuntimeException(e2);
            }
            HashMap hashMap2 = f3504b;
            if (constructor != null) {
                List<?> singletonList = Collections.singletonList(constructor);
                l.checkNotNullExpressionValue(singletonList, "singletonList(element)");
                hashMap2.put(cls, singletonList);
            } else {
                C0289d dVar = C0289d.f3479c;
                HashMap hashMap3 = dVar.f3481b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z2 = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                hashMap3.put(cls, Boolean.FALSE);
                                z2 = false;
                                break;
                            } else if (((G) declaredMethods[i3].getAnnotation(G.class)) != null) {
                                dVar.a(cls, declaredMethods);
                                z2 = true;
                                break;
                            } else {
                                i3++;
                            }
                        }
                    } catch (NoClassDefFoundError e3) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e3);
                    }
                }
                if (!z2) {
                    Class superclass = cls.getSuperclass();
                    Class<C0307w> cls3 = C0307w.class;
                    if (superclass == null || !cls3.isAssignableFrom(superclass)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        l.checkNotNullExpressionValue(superclass, "superclass");
                        if (c(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            l.checkNotNull(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    Class[] interfaces = cls.getInterfaces();
                    l.checkNotNullExpressionValue(interfaces, "klass.interfaces");
                    int length2 = interfaces.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length2) {
                            Class cls4 = interfaces[i4];
                            if (cls4 == null || !cls3.isAssignableFrom(cls4)) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                l.checkNotNullExpressionValue(cls4, "intrface");
                                if (c(cls4) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls4);
                                l.checkNotNull(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                            i4++;
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i2 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i2));
        return i2;
    }
}
