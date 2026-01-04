package C;

import D.i;
import android.view.View;
import androidx.constraintlayout.widget.g;

public final class S implements i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q f517a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f518b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f519c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f520d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ T f521e;

    public S(T t2, Q q2, int i2, boolean z2, int i3) {
        this.f521e = t2;
        this.f517a = q2;
        this.f518b = i2;
        this.f519c = z2;
        this.f520d = i3;
    }

    public void onNewValue(int i2, int i3, int i4) {
        Q q2 = this.f517a;
        int i5 = q2.f516v;
        q2.setSharedValueCurrent(i3);
        if (this.f518b == i2 && i5 != i3) {
            T t2 = this.f521e;
            boolean z2 = this.f519c;
            int i6 = this.f520d;
            if (z2) {
                if (i6 == i3) {
                    int childCount = t2.f522a.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        H h = t2.f522a;
                        View childAt = h.getChildAt(i7);
                        if (q2.c(childAt)) {
                            View view = childAt;
                            int currentState = h.getCurrentState();
                            View view2 = view;
                            g r2 = h.r(currentState);
                            q2.a(t2, t2.f522a, currentState, r2, view2);
                        }
                    }
                }
            } else if (i6 != i3) {
                int childCount2 = t2.f522a.getChildCount();
                for (int i8 = 0; i8 < childCount2; i8++) {
                    H h2 = t2.f522a;
                    View childAt2 = h2.getChildAt(i8);
                    if (q2.c(childAt2)) {
                        View view3 = childAt2;
                        int currentState2 = h2.getCurrentState();
                        View view4 = view3;
                        g r3 = h2.r(currentState2);
                        q2.a(t2, t2.f522a, currentState2, r3, view4);
                    }
                }
            }
        }
    }
}
