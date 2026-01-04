package n;

import m.D;
import n.T;

public final class O extends M0 {

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ T.b f6023j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ T f6024k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public O(T t2, T t3, T.b bVar) {
        super(t3);
        this.f6024k = t2;
        this.f6023j = bVar;
    }

    public final D b() {
        return this.f6023j;
    }

    public final boolean c() {
        T t2 = this.f6024k;
        if (t2.getInternalPopup().a()) {
            return true;
        }
        t2.f6044f.show(t2.getTextDirection(), t2.getTextAlignment());
        return true;
    }
}
