package T0;

import S.S;
import S.Y0;
import android.view.View;

public final class b implements S {

    /* renamed from: a  reason: collision with root package name */
    public final int f1721a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1722b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1723c;

    public b(byte[] bArr, int i2, int i3) {
        this.f1723c = bArr;
        this.f1721a = i2;
        this.f1722b = i3;
    }

    public Y0 i(View view, Y0 y02) {
        int i2 = y02.f1589a.g(7).f1197b;
        View view2 = (View) this.f1723c;
        int i3 = this.f1721a;
        if (i3 >= 0) {
            view2.getLayoutParams().height = i3 + i2;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f1722b + i2, view2.getPaddingRight(), view2.getPaddingBottom());
        return y02;
    }

    public b(View view, int i2, int i3) {
        this.f1721a = i2;
        this.f1723c = view;
        this.f1722b = i3;
    }
}
