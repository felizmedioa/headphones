package androidx.activity;

import P1.a;

public final class m extends Q1.m implements a {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f2202b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(ComponentActivity componentActivity) {
        super(0);
        this.f2202b = componentActivity;
    }

    public final /* bridge */ /* synthetic */ Object b() {
        invoke();
        return F1.m.f942c;
    }

    public final void invoke() {
        this.f2202b.reportFullyDrawn();
    }
}
