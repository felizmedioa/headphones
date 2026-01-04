package a1;

import A1.C0019d;
import S.C0167x0;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;

/* renamed from: a1.g  reason: case insensitive filesystem */
public final class C0220g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2085a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f2086b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2087c;

    /* renamed from: d  reason: collision with root package name */
    public final Runnable f2088d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout.a f2089e;

    public C0220g(SideSheetBehavior sideSheetBehavior) {
        this.f2089e = sideSheetBehavior;
        this.f2088d = new C0019d(11, this);
    }

    public final void a(int i2) {
        switch (this.f2085a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f2089e;
                WeakReference weakReference = bottomSheetBehavior.f4429V;
                if (weakReference != null && weakReference.get() != null) {
                    this.f2086b = i2;
                    if (!this.f2087c) {
                        C0167x0.postOnAnimation((View) bottomSheetBehavior.f4429V.get(), (C0219f) this.f2088d);
                        this.f2087c = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f2089e;
                WeakReference weakReference2 = sideSheetBehavior.f4784p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f2086b = i2;
                    if (!this.f2087c) {
                        C0167x0.postOnAnimation((View) sideSheetBehavior.f4784p.get(), (C0019d) this.f2088d);
                        this.f2087c = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public C0220g(BottomSheetBehavior bottomSheetBehavior) {
        this.f2089e = bottomSheetBehavior;
        this.f2088d = new C0219f(this);
    }
}
