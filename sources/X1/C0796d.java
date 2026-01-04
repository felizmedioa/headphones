package x1;

import T.z;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: x1.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0796d implements z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f7601a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f7602b;

    public /* synthetic */ C0796d(SideSheetBehavior sideSheetBehavior, int i2) {
        this.f7601a = sideSheetBehavior;
        this.f7602b = i2;
    }

    public final boolean c(View view) {
        this.f7601a.setState(this.f7602b);
        return true;
    }
}
