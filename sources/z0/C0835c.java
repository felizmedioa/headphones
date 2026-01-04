package z0;

import T0.q;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import x0.C0789g;

/* renamed from: z0.c  reason: case insensitive filesystem */
public final class C0835c extends WeakReference {

    /* renamed from: a  reason: collision with root package name */
    public final C0789g f7925a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f7926b;

    /* renamed from: c  reason: collision with root package name */
    public C0831I f7927c;

    public C0835c(C0789g gVar, C0825C c3, ReferenceQueue referenceQueue, boolean z2) {
        super(c3, referenceQueue);
        C0831I i2;
        q.b(gVar, "Argument must not be null");
        this.f7925a = gVar;
        boolean z3 = c3.f7874a;
        if (!z3 || !z2) {
            i2 = null;
        } else {
            i2 = c3.f7876c;
            q.b(i2, "Argument must not be null");
        }
        this.f7927c = i2;
        this.f7926b = z3;
    }
}
