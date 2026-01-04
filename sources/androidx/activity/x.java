package androidx.activity;

import P1.a;
import Q1.m;

public final class x extends m implements a {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OnBackPressedDispatcher f2219b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x(OnBackPressedDispatcher onBackPressedDispatcher) {
        super(0);
        this.f2219b = onBackPressedDispatcher;
    }

    public final /* bridge */ /* synthetic */ Object b() {
        invoke();
        return F1.m.f942c;
    }

    public final void invoke() {
        this.f2219b.onBackPressed();
    }
}
