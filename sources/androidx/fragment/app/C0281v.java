package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;

/* renamed from: androidx.fragment.app.v  reason: case insensitive filesystem */
public final class C0281v extends K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ B f3345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0282w f3346b;

    public C0281v(C0282w wVar, B b3) {
        this.f3346b = wVar;
        this.f3345a = b3;
    }

    public final View a(int i2) {
        B b3 = this.f3345a;
        if (b3.b()) {
            return b3.a(i2);
        }
        Dialog dialog = this.f3346b.f3366l0;
        if (dialog != null) {
            return dialog.findViewById(i2);
        }
        return null;
    }

    public final boolean b() {
        if (this.f3345a.b() || this.f3346b.f3370p0) {
            return true;
        }
        return false;
    }
}
