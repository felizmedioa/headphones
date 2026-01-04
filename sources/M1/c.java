package m1;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final View f5921a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5922b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f5923c = 0;

    public c(C0526b bVar) {
        this.f5921a = (View) bVar;
    }

    public void onRestoreInstanceState(Bundle bundle) {
        this.f5922b = bundle.getBoolean("expanded", false);
        this.f5923c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f5922b) {
            View view = this.f5921a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).dispatchDependentViewsChanged(view);
            }
        }
    }

    public void setExpandedComponentIdHint(int i2) {
        this.f5923c = i2;
    }
}
