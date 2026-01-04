package z0;

import P0.h;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final y f8010a;

    /* renamed from: b  reason: collision with root package name */
    public final h f8011b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f8012c;

    public s(t tVar, h hVar, y yVar) {
        this.f8012c = tVar;
        this.f8011b = hVar;
        this.f8010a = yVar;
    }

    public void cancel() {
        synchronized (this.f8012c) {
            this.f8010a.i(this.f8011b);
        }
    }
}
