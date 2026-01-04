package Z1;

import P1.l;
import Q1.m;
import Z1.c;

public final class d extends m implements l {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f2068b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c.a f2069c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(c cVar, c.a aVar) {
        super(1);
        this.f2068b = cVar;
        this.f2069c = aVar;
    }

    public final /* bridge */ /* synthetic */ Object g(Object obj) {
        invoke((Throwable) obj);
        return F1.m.f942c;
    }

    public final void invoke(Throwable th) {
        c cVar = this.f2068b;
        cVar.f2062c.removeCallbacks(this.f2069c);
    }
}
