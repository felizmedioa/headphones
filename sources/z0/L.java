package z0;

import E0.J;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import x0.C0789g;

public final class L implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ J f7914a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ M f7915b;

    public L(M m2, J j2) {
        this.f7915b = m2;
        this.f7914a = j2;
    }

    public void onDataReady(Object obj) {
        M m2 = this.f7915b;
        J j2 = this.f7914a;
        J j3 = m2.f7921f;
        if (j3 != null && j3 == j2) {
            M m3 = this.f7915b;
            J j4 = this.f7914a;
            q qVar = m3.f7916a.f7958p;
            if (obj == null || !qVar.c(j4.f825c.b())) {
                M m4 = m3;
                n nVar = m4.f7917b;
                J j5 = j4;
                C0789g gVar = j5.f823a;
                e eVar = j5.f825c;
                nVar.onDataFetcherReady(gVar, obj, eVar, eVar.b(), m4.f7922g);
                return;
            }
            m3.f7920e = obj;
            m3.f7917b.reschedule();
        }
    }

    public void onLoadFailed(Exception exc) {
        M m2 = this.f7915b;
        J j2 = this.f7914a;
        J j3 = m2.f7921f;
        if (j3 != null && j3 == j2) {
            M m3 = this.f7915b;
            J j4 = this.f7914a;
            n nVar = m3.f7917b;
            C0839g gVar = m3.f7922g;
            e eVar = j4.f825c;
            nVar.onDataFetcherFailed(gVar, exc, eVar, eVar.b());
        }
    }
}
