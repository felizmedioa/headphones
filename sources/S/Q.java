package S;

import android.view.View;
import android.view.ViewGroup;

public class Q {

    /* renamed from: a  reason: collision with root package name */
    public int f1559a;

    /* renamed from: b  reason: collision with root package name */
    public int f1560b;

    public Q(ViewGroup viewGroup) {
    }

    public void onNestedScrollAccepted(View view, View view2, int i2) {
        onNestedScrollAccepted(view, view2, i2, 0);
    }

    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        if (i3 == 1) {
            this.f1560b = i2;
        } else {
            this.f1559a = i2;
        }
    }

    public void onStopNestedScroll(View view, int i2) {
        if (i2 == 1) {
            this.f1560b = 0;
        } else {
            this.f1559a = 0;
        }
    }
}
