package n1;

public final class s extends v {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6323e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ y f6324f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(y yVar, int i2) {
        super(yVar);
        this.f6323e = i2;
        this.f6324f = yVar;
    }

    public final float a() {
        switch (this.f6323e) {
            case 0:
                y yVar = this.f6324f;
                return yVar.h + yVar.f6349i;
            case 1:
                y yVar2 = this.f6324f;
                return yVar2.h + yVar2.f6350j;
            default:
                return this.f6324f.h;
        }
    }
}
