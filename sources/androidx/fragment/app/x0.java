package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import q0.C0668t;

public abstract class x0 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0 f3386a = new E0();

    /* renamed from: b  reason: collision with root package name */
    public static final E0 f3387b;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.fragment.app.E0, androidx.fragment.app.C0] */
    static {
        E0 e02;
        try {
            e02 = C0668t.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            e02 = null;
        }
        f3387b = e02;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(androidx.fragment.app.D r4, androidx.fragment.app.D r5, boolean r6, s.C0699b r7, boolean r8) {
        /*
            r0 = 0
            if (r6 == 0) goto L_0x000c
            androidx.fragment.app.C r4 = r5.f3085L
            if (r4 != 0) goto L_0x0009
        L_0x0007:
            r4 = r0
            goto L_0x0013
        L_0x0009:
            H.N r4 = r4.f3068q
            goto L_0x0013
        L_0x000c:
            androidx.fragment.app.C r4 = r4.f3085L
            if (r4 != 0) goto L_0x0011
            goto L_0x0007
        L_0x0011:
            H.N r4 = r4.f3068q
        L_0x0013:
            if (r4 == 0) goto L_0x0042
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r1 = r7.f6861c
            r2 = 0
        L_0x0022:
            if (r2 >= r1) goto L_0x0039
            java.lang.Object r3 = r7.g(r2)
            java.lang.String r3 = (java.lang.String) r3
            r6.add(r3)
            java.lang.Object r3 = r7.j(r2)
            android.view.View r3 = (android.view.View) r3
            r5.add(r3)
            int r2 = r2 + 1
            goto L_0x0022
        L_0x0039:
            if (r8 == 0) goto L_0x003f
            r4.onSharedElementStart(r6, r5, r0)
            return
        L_0x003f:
            r4.onSharedElementEnd(r6, r5, r0)
        L_0x0042:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.x0.a(androidx.fragment.app.D, androidx.fragment.app.D, boolean, s.b, boolean):void");
    }

    public static void b(ArrayList arrayList, int i2) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i2);
        }
    }
}
