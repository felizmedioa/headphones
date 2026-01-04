package q0;

import O.d;

/* renamed from: q0.n  reason: case insensitive filesystem */
public final /* synthetic */ class C0663n implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f6667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0640D f6668b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f6669c;

    public /* synthetic */ C0663n(Runnable runnable, C0640D d3, Runnable runnable2) {
        this.f6667a = runnable;
        this.f6668b = d3;
        this.f6669c = runnable2;
    }

    public final void onCancel() {
        Runnable runnable = this.f6667a;
        if (runnable == null) {
            this.f6668b.d();
            this.f6669c.run();
            return;
        }
        runnable.run();
    }
}
