package a1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: a1.a  reason: case insensitive filesystem */
public final class C0214a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f2076a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2077b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f2078c;

    public C0214a(BottomSheetBehavior bottomSheetBehavior, View view, int i2) {
        this.f2078c = bottomSheetBehavior;
        this.f2076a = view;
        this.f2077b = i2;
    }

    public void run() {
        this.f2078c.x(this.f2076a, this.f2077b, false);
    }
}
