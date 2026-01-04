package q0;

public final class N extends C0644H {

    /* renamed from: a  reason: collision with root package name */
    public O f6594a;

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onTransitionEnd(C0640D d3) {
        O o2 = this.f6594a;
        int i2 = o2.f6597F - 1;
        o2.f6597F = i2;
        if (i2 == 0) {
            o2.f6598G = false;
            o2.l();
        }
        d3.v(this);
    }

    public void onTransitionStart(C0640D d3) {
        O o2 = this.f6594a;
        if (!o2.f6598G) {
            o2.B();
            o2.f6598G = true;
        }
    }
}
