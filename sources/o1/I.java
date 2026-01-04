package o1;

import S.Y0;
import android.view.View;

public final class I implements K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f6391a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f6392b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f6393c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ K f6394d;

    public I(boolean z2, boolean z3, boolean z4, K k2) {
        this.f6391a = z2;
        this.f6392b = z3;
        this.f6393c = z4;
        this.f6394d = k2;
    }

    public final Y0 h(View view, Y0 y02, L l2) {
        if (this.f6391a) {
            l2.f6398d = y02.a() + l2.f6398d;
        }
        boolean c3 = M.c(view);
        if (this.f6392b) {
            if (c3) {
                l2.f6397c = y02.b() + l2.f6397c;
            } else {
                l2.f6395a = y02.b() + l2.f6395a;
            }
        }
        if (this.f6393c) {
            if (c3) {
                l2.f6395a = y02.c() + l2.f6395a;
            } else {
                l2.f6397c = y02.c() + l2.f6397c;
            }
        }
        l2.applyToView(view);
        K k2 = this.f6394d;
        if (k2 != null) {
            return k2.h(view, y02, l2);
        }
        return y02;
    }
}
