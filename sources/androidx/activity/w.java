package androidx.activity;

import P1.a;
import Q1.m;

public final class w extends m implements a {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OnBackPressedDispatcher f2218b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(OnBackPressedDispatcher onBackPressedDispatcher) {
        super(0);
        this.f2218b = onBackPressedDispatcher;
    }

    public final /* bridge */ /* synthetic */ Object b() {
        invoke();
        return F1.m.f942c;
    }

    public final void invoke() {
        this.f2218b.b();
    }
}
