package o1;

/* renamed from: o1.a  reason: case insensitive filesystem */
public final class C0613a implements C0626n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0615c f6400a;

    public C0613a(C0615c cVar) {
        this.f6400a = cVar;
    }

    public void onCheckedChanged(o oVar, boolean z2) {
        C0615c cVar = this.f6400a;
        if (z2) {
            if (!cVar.a(oVar)) {
                return;
            }
        } else if (!cVar.e(oVar, cVar.f6405e)) {
            return;
        }
        cVar.d();
    }
}
