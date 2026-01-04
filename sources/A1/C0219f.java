package a1;

import b0.C0347i;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: a1.f  reason: case insensitive filesystem */
public final class C0219f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0220g f2084a;

    public C0219f(C0220g gVar) {
        this.f2084a = gVar;
    }

    public void run() {
        C0220g gVar = this.f2084a;
        gVar.f2087c = false;
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) gVar.f2089e;
        C0347i iVar = bottomSheetBehavior.N;
        if (iVar != null && iVar.e()) {
            gVar.a(gVar.f2086b);
        } else if (bottomSheetBehavior.f4421M == 2) {
            bottomSheetBehavior.v(gVar.f2086b);
        }
    }
}
