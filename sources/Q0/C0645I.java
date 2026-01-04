package q0;

import java.util.ArrayList;
import s.C0699b;

/* renamed from: q0.I  reason: case insensitive filesystem */
public final class C0645I extends C0644H {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0699b f6584a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0646J f6585b;

    public C0645I(C0646J j2, C0699b bVar) {
        this.f6585b = j2;
        this.f6584a = bVar;
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onTransitionEnd(C0640D d3) {
        ((ArrayList) this.f6584a.getOrDefault(this.f6585b.f6587b, (Object) null)).remove(d3);
        d3.v(this);
    }
}
