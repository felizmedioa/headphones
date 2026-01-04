package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0306v;

/* renamed from: androidx.fragment.app.f0  reason: case insensitive filesystem */
public final class C0259f0 implements p0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0302q f3267a;

    /* renamed from: b  reason: collision with root package name */
    public final p0 f3268b;

    /* renamed from: c  reason: collision with root package name */
    public final C0306v f3269c;

    public C0259f0(C0302q qVar, p0 p0Var, C0306v vVar) {
        this.f3267a = qVar;
        this.f3268b = p0Var;
        this.f3269c = vVar;
    }

    public void onFragmentResult(String str, Bundle bundle) {
        ((C0259f0) this.f3268b).onFragmentResult(str, bundle);
    }

    public void removeObserver() {
        this.f3267a.removeObserver(this.f3269c);
    }
}
