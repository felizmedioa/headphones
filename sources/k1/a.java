package K1;

import F1.j;
import F1.k;
import I1.e;
import Q1.l;
import java.io.Serializable;

public abstract class a implements e, d, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final e f1222a;

    public a(e eVar) {
        this.f1222a = eVar;
    }

    public e a(Object obj, e eVar) {
        l.checkNotNullParameter(eVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final d d() {
        e eVar = this.f1222a;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    public abstract Object h(Object obj);

    public final void resumeWith(Object obj) {
        e eVar = this;
        while (true) {
            f.probeCoroutineResumed(eVar);
            a aVar = (a) eVar;
            e eVar2 = aVar.f1222a;
            l.checkNotNull(eVar2);
            try {
                obj = aVar.h(obj);
                if (obj != J1.a.f1182a) {
                    int i2 = j.f937a;
                    aVar.i();
                    if (eVar2 instanceof a) {
                        eVar = eVar2;
                    } else {
                        eVar2.resumeWith(obj);
                        return;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                int i3 = j.f937a;
                obj = k.a(th);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [java.lang.StackTraceElement] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Continuation at "
            r0.<init>(r1)
            java.lang.String r1 = "<this>"
            Q1.l.checkNotNullParameter(r11, r1)
            java.lang.Class r1 = r11.getClass()
            java.lang.Class<K1.e> r2 = K1.e.class
            java.lang.annotation.Annotation r1 = r1.getAnnotation(r2)
            K1.e r1 = (K1.e) r1
            r2 = 0
            if (r1 != 0) goto L_0x001d
            goto L_0x0109
        L_0x001d:
            int r3 = r1.v()
            r4 = 1
            if (r3 > r4) goto L_0x011c
            r3 = -1
            r5 = 0
            java.lang.Class r6 = r11.getClass()     // Catch:{ Exception -> 0x003e }
            java.lang.String r7 = "label"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r7)     // Catch:{ Exception -> 0x003e }
            r6.setAccessible(r4)     // Catch:{ Exception -> 0x003e }
            java.lang.Object r6 = r6.get(r11)     // Catch:{ Exception -> 0x003e }
            boolean r7 = r6 instanceof java.lang.Integer     // Catch:{ Exception -> 0x003e }
            if (r7 == 0) goto L_0x0040
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ Exception -> 0x003e }
            goto L_0x0041
        L_0x003e:
            goto L_0x004b
        L_0x0040:
            r6 = r2
        L_0x0041:
            if (r6 == 0) goto L_0x0048
            int r6 = r6.intValue()     // Catch:{ Exception -> 0x003e }
            goto L_0x0049
        L_0x0048:
            r6 = 0
        L_0x0049:
            int r6 = r6 - r4
            goto L_0x004c
        L_0x004b:
            r6 = -1
        L_0x004c:
            if (r6 >= 0) goto L_0x004f
            goto L_0x0055
        L_0x004f:
            int[] r3 = r1.l()
            r3 = r3[r6]
        L_0x0055:
            K1.g r4 = K1.h.f1229a
            java.lang.String r4 = "continuation"
            Q1.l.checkNotNullParameter(r11, r4)
            K1.g r4 = K1.h.f1230b
            K1.g r6 = K1.h.f1229a
            if (r4 != 0) goto L_0x00a4
            java.lang.Class<java.lang.Class> r4 = java.lang.Class.class
            java.lang.String r7 = "getModule"
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x00a1 }
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r7, r8)     // Catch:{ Exception -> 0x00a1 }
            java.lang.Class r7 = r11.getClass()     // Catch:{ Exception -> 0x00a1 }
            java.lang.ClassLoader r7 = r7.getClassLoader()     // Catch:{ Exception -> 0x00a1 }
            java.lang.String r8 = "java.lang.Module"
            java.lang.Class r7 = r7.loadClass(r8)     // Catch:{ Exception -> 0x00a1 }
            java.lang.String r8 = "getDescriptor"
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x00a1 }
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r8, r9)     // Catch:{ Exception -> 0x00a1 }
            java.lang.Class r8 = r11.getClass()     // Catch:{ Exception -> 0x00a1 }
            java.lang.ClassLoader r8 = r8.getClassLoader()     // Catch:{ Exception -> 0x00a1 }
            java.lang.String r9 = "java.lang.module.ModuleDescriptor"
            java.lang.Class r8 = r8.loadClass(r9)     // Catch:{ Exception -> 0x00a1 }
            java.lang.String r9 = "name"
            java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x00a1 }
            java.lang.reflect.Method r8 = r8.getDeclaredMethod(r9, r10)     // Catch:{ Exception -> 0x00a1 }
            K1.g r9 = new K1.g     // Catch:{ Exception -> 0x00a1 }
            r9.<init>(r4, r7, r8)     // Catch:{ Exception -> 0x00a1 }
            K1.h.f1230b = r9     // Catch:{ Exception -> 0x00a1 }
            r4 = r9
            goto L_0x00a4
        L_0x00a1:
            K1.h.f1230b = r6
            r4 = r6
        L_0x00a4:
            if (r4 != r6) goto L_0x00a7
            goto L_0x00dc
        L_0x00a7:
            java.lang.reflect.Method r6 = r4.f1226a
            if (r6 == 0) goto L_0x00b6
            java.lang.Class r7 = r11.getClass()
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.Object r6 = r6.invoke(r7, r8)
            goto L_0x00b7
        L_0x00b6:
            r6 = r2
        L_0x00b7:
            if (r6 != 0) goto L_0x00ba
            goto L_0x00dc
        L_0x00ba:
            java.lang.reflect.Method r7 = r4.f1227b
            if (r7 == 0) goto L_0x00c5
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.Object r6 = r7.invoke(r6, r8)
            goto L_0x00c6
        L_0x00c5:
            r6 = r2
        L_0x00c6:
            if (r6 != 0) goto L_0x00c9
            goto L_0x00dc
        L_0x00c9:
            java.lang.reflect.Method r4 = r4.f1228c
            if (r4 == 0) goto L_0x00d4
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.Object r4 = r4.invoke(r6, r5)
            goto L_0x00d5
        L_0x00d4:
            r4 = r2
        L_0x00d5:
            boolean r5 = r4 instanceof java.lang.String
            if (r5 == 0) goto L_0x00dc
            r2 = r4
            java.lang.String r2 = (java.lang.String) r2
        L_0x00dc:
            if (r2 != 0) goto L_0x00e3
            java.lang.String r2 = r1.c()
            goto L_0x00fb
        L_0x00e3:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r2 = 47
            r4.append(r2)
            java.lang.String r2 = r1.c()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
        L_0x00fb:
            java.lang.StackTraceElement r4 = new java.lang.StackTraceElement
            java.lang.String r5 = r1.m()
            java.lang.String r1 = r1.f()
            r4.<init>(r2, r5, r1, r3)
            r2 = r4
        L_0x0109:
            if (r2 == 0) goto L_0x010c
            goto L_0x0114
        L_0x010c:
            java.lang.Class r1 = r11.getClass()
            java.lang.String r2 = r1.getName()
        L_0x0114:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        L_0x011c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Debug metadata version mismatch. Expected: 1, got "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = ". Please update the Kotlin standard library."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.a.toString():java.lang.String");
    }

    public void i() {
    }
}
