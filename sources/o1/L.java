package o1;

import S.C0167x0;
import android.view.View;

public class L {

    /* renamed from: a  reason: collision with root package name */
    public int f6395a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6396b;

    /* renamed from: c  reason: collision with root package name */
    public int f6397c;

    /* renamed from: d  reason: collision with root package name */
    public int f6398d;

    public L(int i2, int i3, int i4, int i5) {
        this.f6395a = i2;
        this.f6396b = i3;
        this.f6397c = i4;
        this.f6398d = i5;
    }

    public void applyToView(View view) {
        C0167x0.setPaddingRelative(view, this.f6395a, this.f6396b, this.f6397c, this.f6398d);
    }

    public L(L l2) {
        this.f6395a = l2.f6395a;
        this.f6396b = l2.f6396b;
        this.f6397c = l2.f6397c;
        this.f6398d = l2.f6398d;
    }
}
