package androidx.activity;

import P1.l;
import Q1.m;

public final class t extends m implements l {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OnBackPressedDispatcher f2215b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t(OnBackPressedDispatcher onBackPressedDispatcher) {
        super(1);
        this.f2215b = onBackPressedDispatcher;
    }

    public final /* bridge */ /* synthetic */ Object g(Object obj) {
        invoke((C0231b) obj);
        return F1.m.f942c;
    }

    public final void invoke(C0231b bVar) {
        Q1.l.checkNotNullParameter(bVar, "backEvent");
        this.f2215b.d(bVar);
    }
}
