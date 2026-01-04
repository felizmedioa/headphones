package androidx.fragment.app;

import android.transition.Transition;

/* renamed from: androidx.fragment.app.p  reason: case insensitive filesystem */
public final class C0276p extends C0275o {

    /* renamed from: c  reason: collision with root package name */
    public final Object f3311c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3312d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f3313e;

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0276p(androidx.fragment.app.L0 r5, O.e r6, boolean r7, boolean r8) {
        /*
            r4 = this;
            r4.<init>(r5, r6)
            int r6 = r5.f3204a
            java.lang.Object r0 = androidx.fragment.app.D.f3073Z
            r1 = 0
            r2 = 2
            r3 = 1
            androidx.fragment.app.D r5 = r5.f3206c
            if (r6 != r2) goto L_0x004b
            if (r7 == 0) goto L_0x0021
            androidx.fragment.app.C r6 = r5.f3085L
            if (r6 != 0) goto L_0x0015
            goto L_0x001b
        L_0x0015:
            java.lang.Object r2 = r6.f3063l
            if (r2 != r0) goto L_0x0029
            if (r6 != 0) goto L_0x001d
        L_0x001b:
            r2 = r1
            goto L_0x0029
        L_0x001d:
            java.lang.Object r6 = r6.f3062k
        L_0x001f:
            r2 = r6
            goto L_0x0029
        L_0x0021:
            androidx.fragment.app.C r6 = r5.f3085L
            if (r6 != 0) goto L_0x0026
            goto L_0x001b
        L_0x0026:
            java.lang.Object r6 = r6.f3060i
            goto L_0x001f
        L_0x0029:
            r4.f3311c = r2
            if (r7 == 0) goto L_0x003b
            androidx.fragment.app.C r6 = r5.f3085L
            if (r6 == 0) goto L_0x0048
            java.lang.Boolean r6 = r6.f3066o
            if (r6 != 0) goto L_0x0036
            goto L_0x0048
        L_0x0036:
            boolean r3 = r6.booleanValue()
            goto L_0x0048
        L_0x003b:
            androidx.fragment.app.C r6 = r5.f3085L
            if (r6 == 0) goto L_0x0048
            java.lang.Boolean r6 = r6.f3067p
            if (r6 != 0) goto L_0x0044
            goto L_0x0048
        L_0x0044:
            boolean r3 = r6.booleanValue()
        L_0x0048:
            r4.f3312d = r3
            goto L_0x006a
        L_0x004b:
            if (r7 == 0) goto L_0x005e
            androidx.fragment.app.C r6 = r5.f3085L
            if (r6 != 0) goto L_0x0052
            goto L_0x0058
        L_0x0052:
            java.lang.Object r2 = r6.f3061j
            if (r2 != r0) goto L_0x0066
            if (r6 != 0) goto L_0x005a
        L_0x0058:
            r2 = r1
            goto L_0x0066
        L_0x005a:
            java.lang.Object r6 = r6.f3060i
        L_0x005c:
            r2 = r6
            goto L_0x0066
        L_0x005e:
            androidx.fragment.app.C r6 = r5.f3085L
            if (r6 != 0) goto L_0x0063
            goto L_0x0058
        L_0x0063:
            java.lang.Object r6 = r6.f3062k
            goto L_0x005c
        L_0x0066:
            r4.f3311c = r2
            r4.f3312d = r3
        L_0x006a:
            if (r8 == 0) goto L_0x008b
            if (r7 == 0) goto L_0x0081
            androidx.fragment.app.C r5 = r5.f3085L
            if (r5 != 0) goto L_0x0073
            goto L_0x007e
        L_0x0073:
            java.lang.Object r6 = r5.f3065n
            if (r6 != r0) goto L_0x007d
            if (r5 != 0) goto L_0x007a
            goto L_0x007e
        L_0x007a:
            java.lang.Object r1 = r5.f3064m
            goto L_0x007e
        L_0x007d:
            r1 = r6
        L_0x007e:
            r4.f3313e = r1
            return
        L_0x0081:
            androidx.fragment.app.C r5 = r5.f3085L
            if (r5 != 0) goto L_0x0086
            goto L_0x0088
        L_0x0086:
            java.lang.Object r1 = r5.f3064m
        L_0x0088:
            r4.f3313e = r1
            return
        L_0x008b:
            r4.f3313e = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0276p.<init>(androidx.fragment.app.L0, O.e, boolean, boolean):void");
    }

    public final E0 j(Object obj) {
        if (obj == null) {
            return null;
        }
        C0 c02 = x0.f3386a;
        if (c02 != null && (obj instanceof Transition)) {
            return c02;
        }
        E0 e02 = x0.f3387b;
        if (e02 != null && e02.b(obj)) {
            return e02;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + ((L0) this.f3309a).f3206c + " is not a valid framework Transition or AndroidX Transition");
    }
}
