package androidx.fragment.app;

import Q1.l;
import androidx.lifecycle.V;
import androidx.lifecycle.Y;
import i0.f;
import j0.C0487b;

/* renamed from: androidx.fragment.app.m0  reason: case insensitive filesystem */
public final class C0273m0 implements Y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3299a;

    public /* synthetic */ C0273m0(int i2) {
        this.f3299a = i2;
    }

    public final V a(Class cls) {
        switch (this.f3299a) {
            case 0:
                return new n0(true);
            default:
                return new C0487b();
        }
    }

    public final V b(Class cls, f fVar) {
        switch (this.f3299a) {
            case 0:
                l.checkNotNullParameter(cls, "modelClass");
                l.checkNotNullParameter(fVar, "extras");
                return a(cls);
            default:
                l.checkNotNullParameter(cls, "modelClass");
                l.checkNotNullParameter(fVar, "extras");
                return a(cls);
        }
    }
}
