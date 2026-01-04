package Y1;

import P1.l;

/* renamed from: Y1.q  reason: case insensitive filesystem */
public final class C0200q {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2006a;

    /* renamed from: b  reason: collision with root package name */
    public final C0190g f2007b;

    /* renamed from: c  reason: collision with root package name */
    public final l f2008c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2009d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f2010e;

    public C0200q(Object obj, C0190g gVar, l lVar, Object obj2, Throwable th) {
        this.f2006a = obj;
        this.f2007b = gVar;
        this.f2008c = lVar;
        this.f2009d = obj2;
        this.f2010e = th;
    }

    public static C0200q a(C0200q qVar, C0190g gVar, Throwable th, int i2) {
        Object obj = qVar.f2006a;
        if ((i2 & 2) != 0) {
            gVar = qVar.f2007b;
        }
        C0190g gVar2 = gVar;
        l lVar = qVar.f2008c;
        Object obj2 = qVar.f2009d;
        if ((i2 & 16) != 0) {
            th = qVar.f2010e;
        }
        qVar.getClass();
        return new C0200q(obj, gVar2, lVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0200q)) {
            return false;
        }
        C0200q qVar = (C0200q) obj;
        if (Q1.l.a(this.f2006a, qVar.f2006a) && Q1.l.a(this.f2007b, qVar.f2007b) && Q1.l.a(this.f2008c, qVar.f2008c) && Q1.l.a(this.f2009d, qVar.f2009d) && Q1.l.a(this.f2010e, qVar.f2010e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        Object obj = this.f2006a;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        int i7 = i2 * 31;
        C0190g gVar = this.f2007b;
        if (gVar == null) {
            i3 = 0;
        } else {
            i3 = gVar.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        l lVar = this.f2008c;
        if (lVar == null) {
            i4 = 0;
        } else {
            i4 = lVar.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Object obj2 = this.f2009d;
        if (obj2 == null) {
            i5 = 0;
        } else {
            i5 = obj2.hashCode();
        }
        int i10 = (i9 + i5) * 31;
        Throwable th = this.f2010e;
        if (th != null) {
            i6 = th.hashCode();
        }
        return i10 + i6;
    }

    public final void invokeHandlers(C0193j jVar, Throwable th) {
        C0190g gVar = this.f2007b;
        if (gVar != null) {
            jVar.callCancelHandler(gVar, th);
        }
        l lVar = this.f2008c;
        if (lVar != null) {
            jVar.callOnCancellation(lVar, th);
        }
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f2006a + ", cancelHandler=" + this.f2007b + ", onCancellation=" + this.f2008c + ", idempotentResume=" + this.f2009d + ", cancelCause=" + this.f2010e + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ C0200q(java.lang.Object r2, Y1.C0190g r3, P1.l r4, java.lang.Object r5, java.lang.Throwable r6, int r7, Q1.g r8) {
        /*
            r1 = this;
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto L_0x0006
            r3 = r0
        L_0x0006:
            r8 = r7 & 4
            if (r8 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            r8 = r7 & 8
            if (r8 == 0) goto L_0x0010
            r5 = r0
        L_0x0010:
            r7 = r7 & 16
            if (r7 == 0) goto L_0x001b
            r7 = r0
        L_0x0015:
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r1
            goto L_0x001d
        L_0x001b:
            r7 = r6
            goto L_0x0015
        L_0x001d:
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.C0200q.<init>(java.lang.Object, Y1.g, P1.l, java.lang.Object, java.lang.Throwable, int, Q1.g):void");
    }
}
