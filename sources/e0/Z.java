package E0;

import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import x0.C0783a;

public final class Z implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Object f857a;

    public Z(Object obj) {
        this.f857a = obj;
    }

    public final Class a() {
        return this.f857a.getClass();
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public void loadData(i iVar, d dVar) {
        dVar.onDataReady(this.f857a);
    }

    public void cancel() {
    }

    public void cleanup() {
    }
}
