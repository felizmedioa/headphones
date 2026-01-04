package L1;

import java.lang.reflect.Method;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f1298a;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.Class[]} */
    /* JADX WARNING: type inference failed for: r5v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
            java.lang.reflect.Method[] r1 = r0.getMethods()
            java.lang.String r2 = "throwableMethods"
            Q1.l.checkNotNullExpressionValue(r1, r2)
            int r2 = r1.length
            r3 = 0
            r4 = 0
        L_0x000e:
            r5 = 0
            if (r4 >= r2) goto L_0x003e
            r6 = r1[r4]
            java.lang.String r7 = r6.getName()
            java.lang.String r8 = "addSuppressed"
            boolean r7 = Q1.l.a(r7, r8)
            if (r7 == 0) goto L_0x003b
            java.lang.Class[] r7 = r6.getParameterTypes()
            java.lang.String r8 = "it.parameterTypes"
            Q1.l.checkNotNullExpressionValue(r7, r8)
            java.lang.String r8 = "<this>"
            Q1.l.checkNotNullParameter(r7, r8)
            int r8 = r7.length
            r9 = 1
            if (r8 != r9) goto L_0x0033
            r5 = r7[r3]
        L_0x0033:
            boolean r5 = Q1.l.a(r5, r0)
            if (r5 == 0) goto L_0x003b
            r5 = r6
            goto L_0x003e
        L_0x003b:
            int r4 = r4 + 1
            goto L_0x000e
        L_0x003e:
            f1298a = r5
            int r0 = r1.length
        L_0x0041:
            if (r3 >= r0) goto L_0x0055
            r2 = r1[r3]
            java.lang.String r2 = r2.getName()
            java.lang.String r4 = "getSuppressed"
            boolean r2 = Q1.l.a(r2, r4)
            if (r2 == 0) goto L_0x0052
            return
        L_0x0052:
            int r3 = r3 + 1
            goto L_0x0041
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.a.<clinit>():void");
    }
}
