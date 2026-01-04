package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b  reason: case insensitive filesystem */
public final class C0287b {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3475a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3476b;

    public C0287b(HashMap hashMap) {
        this.f3476b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            C0300o oVar = (C0300o) entry.getValue();
            List list = (List) this.f3475a.get(oVar);
            if (list == null) {
                list = new ArrayList();
                this.f3475a.put(oVar, list);
            }
            list.add((C0288c) entry.getKey());
        }
    }

    public static void a(List list, C0308x xVar, C0300o oVar, C0307w wVar) {
        if (list != null) {
            int size = list.size() - 1;
            while (size >= 0) {
                C0288c cVar = (C0288c) list.get(size);
                cVar.getClass();
                try {
                    int i2 = cVar.f3477a;
                    Method method = cVar.f3478b;
                    if (i2 == 0) {
                        method.invoke(wVar, new Object[0]);
                    } else if (i2 == 1) {
                        method.invoke(wVar, new Object[]{xVar});
                    } else if (i2 == 2) {
                        method.invoke(wVar, new Object[]{xVar, oVar});
                    }
                    size--;
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
    }
}
