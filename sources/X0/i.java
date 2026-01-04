package X0;

import S.C0167x0;
import android.view.View;

public class i {

    /* renamed from: a  reason: collision with root package name */
    public final View f1865a;

    /* renamed from: b  reason: collision with root package name */
    public int f1866b;

    /* renamed from: c  reason: collision with root package name */
    public int f1867c;

    /* renamed from: d  reason: collision with root package name */
    public int f1868d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1869e = true;

    public i(View view) {
        this.f1865a = view;
    }

    public final void a() {
        int i2 = this.f1868d;
        View view = this.f1865a;
        C0167x0.offsetTopAndBottom(view, i2 - (view.getTop() - this.f1866b));
        C0167x0.offsetLeftAndRight(view, 0 - (view.getLeft() - this.f1867c));
    }

    public void setVerticalOffsetEnabled(boolean z2) {
        this.f1869e = z2;
    }

    public void setHorizontalOffsetEnabled(boolean z2) {
    }
}
