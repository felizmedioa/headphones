package a2;

import I1.k;
import Q1.l;
import Y1.w0;

public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public static final z f2101a = new z("NO_THREAD_ELEMENTS");

    /* renamed from: b  reason: collision with root package name */
    public static final B f2102b = B.f2097c;

    /* renamed from: c  reason: collision with root package name */
    public static final B f2103c = B.f2098d;

    /* renamed from: d  reason: collision with root package name */
    public static final B f2104d = B.f2099e;

    public static final Object a(k kVar, Object obj) {
        if (obj == null) {
            obj = kVar.h(0, f2102b);
            l.checkNotNull(obj);
        }
        if (obj == 0) {
            return f2101a;
        }
        if (obj instanceof Integer) {
            return kVar.h(new F(kVar, ((Number) obj).intValue()), f2104d);
        }
        l.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((Y1.C) ((w0) obj)).c(kVar);
    }

    public static final void restoreThreadContext(k kVar, Object obj) {
        if (obj != f2101a) {
            if (obj instanceof F) {
                ((F) obj).restore(kVar);
                return;
            }
            Object h = kVar.h((Object) null, f2103c);
            l.checkNotNull(h, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((w0) h).restoreThreadContext(kVar, obj);
        }
    }
}
