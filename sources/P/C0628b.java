package p;

/* renamed from: p.b  reason: case insensitive filesystem */
public final class C0628b extends C0631e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6522c;

    public C0628b(C0629c cVar, C0629c cVar2, int i2) {
        this.f6522c = i2;
        this.f6530a = cVar2;
        this.f6531b = cVar;
    }

    public final C0629c a(C0629c cVar) {
        switch (this.f6522c) {
            case 0:
                return cVar.f6526d;
            default:
                return cVar.f6525c;
        }
    }

    public final C0629c b(C0629c cVar) {
        switch (this.f6522c) {
            case 0:
                return cVar.f6525c;
            default:
                return cVar.f6526d;
        }
    }
}
