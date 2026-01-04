package androidx.viewpager2.adapter;

import android.view.ViewParent;
import androidx.fragment.app.C0248a;
import androidx.fragment.app.D;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0306v;
import androidx.recyclerview.widget.RecyclerView;
import s.C0702e;
import u0.m;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public e f3939a;

    /* renamed from: b  reason: collision with root package name */
    public f f3940b;

    /* renamed from: c  reason: collision with root package name */
    public C0306v f3941c;

    /* renamed from: d  reason: collision with root package name */
    public m f3942d;

    /* renamed from: e  reason: collision with root package name */
    public long f3943e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ h f3944f;

    public g(h hVar) {
        this.f3944f = hVar;
    }

    public static m a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof m) {
            return (m) parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public final void b(boolean z2) {
        int currentItem;
        boolean z3;
        h hVar = this.f3944f;
        FragmentManager fragmentManager = hVar.f3946d;
        if (!fragmentManager.J() && this.f3942d.getScrollState() == 0) {
            C0702e eVar = hVar.f3947e;
            if (eVar.e() != 0 && hVar.a() != 0 && (currentItem = this.f3942d.getCurrentItem()) < hVar.a()) {
                long j2 = (long) currentItem;
                if (j2 != this.f3943e || z2) {
                    D d3 = null;
                    D d4 = (D) eVar.c(j2, (Long) null);
                    if (d4 != null && d4.j()) {
                        this.f3943e = j2;
                        fragmentManager.getClass();
                        C0248a aVar = new C0248a(fragmentManager);
                        for (int i2 = 0; i2 < eVar.e(); i2++) {
                            long d5 = eVar.d(i2);
                            D d6 = (D) eVar.f(i2);
                            if (d6.j()) {
                                if (d5 != this.f3943e) {
                                    aVar.g(d6, C0301p.f3487d);
                                } else {
                                    d3 = d6;
                                }
                                if (d5 == this.f3943e) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                d6.setMenuVisibility(z3);
                            }
                        }
                        if (d3 != null) {
                            aVar.g(d3, C0301p.f3488e);
                        }
                        if (!aVar.f3371a.isEmpty()) {
                            aVar.commitNow();
                        }
                    }
                }
            }
        }
    }
}
