package a1;

import T.z;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: a1.e  reason: case insensitive filesystem */
public final class C0218e implements z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2082a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f2083b;

    public C0218e(BottomSheetBehavior bottomSheetBehavior, int i2) {
        this.f2083b = bottomSheetBehavior;
        this.f2082a = i2;
    }

    public final boolean c(View view) {
        this.f2083b.setState(this.f2082a);
        return true;
    }
}
