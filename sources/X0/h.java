package X0;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public class h extends CoordinatorLayout.a {

    /* renamed from: a  reason: collision with root package name */
    public i f1863a;

    /* renamed from: b  reason: collision with root package name */
    public int f1864b = 0;

    public h() {
    }

    public boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
        n(coordinatorLayout, view, i2);
        if (this.f1863a == null) {
            this.f1863a = new i(view);
        }
        i iVar = this.f1863a;
        View view2 = iVar.f1865a;
        iVar.f1866b = view2.getTop();
        iVar.f1867c = view2.getLeft();
        this.f1863a.a();
        int i3 = this.f1864b;
        if (i3 == 0) {
            return true;
        }
        i iVar2 = this.f1863a;
        if (iVar2.f1869e && iVar2.f1868d != i3) {
            iVar2.f1868d = i3;
            iVar2.a();
        }
        this.f1864b = 0;
        return true;
    }

    public final int l() {
        i iVar = this.f1863a;
        if (iVar != null) {
            return iVar.f1868d;
        }
        return 0;
    }

    public int m() {
        return l();
    }

    public void n(CoordinatorLayout coordinatorLayout, View view, int i2) {
        coordinatorLayout.onLayoutChild(view, i2);
    }

    public void setHorizontalOffsetEnabled(boolean z2) {
        i iVar = this.f1863a;
        if (iVar != null) {
            iVar.setHorizontalOffsetEnabled(z2);
        }
    }

    public void setVerticalOffsetEnabled(boolean z2) {
        i iVar = this.f1863a;
        if (iVar != null) {
            iVar.setVerticalOffsetEnabled(z2);
        }
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
