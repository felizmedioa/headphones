package o1;

import S.C0123b;
import T.h;
import android.view.View;
import com.google.android.material.internal.NavigationMenuItemView;

public final class r extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ NavigationMenuItemView f6496d;

    public r(NavigationMenuItemView navigationMenuItemView) {
        this.f6496d = navigationMenuItemView;
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        hVar.setCheckable(this.f6496d.f4710x);
    }
}
