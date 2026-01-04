package androidx.fragment.app;

import s.C0699b;

/* renamed from: androidx.fragment.app.j  reason: case insensitive filesystem */
public final class C0266j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L0 f3283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L0 f3284b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f3285c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0699b f3286d;

    public C0266j(L0 l02, L0 l03, boolean z2, C0699b bVar) {
        this.f3283a = l02;
        this.f3284b = l03;
        this.f3285c = z2;
        this.f3286d = bVar;
    }

    public void run() {
        x0.a(this.f3283a.f3206c, this.f3284b.f3206c, this.f3285c, this.f3286d, false);
    }
}
