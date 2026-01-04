package o1;

import android.view.View;

public final /* synthetic */ class H implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6389a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f6390b;

    public /* synthetic */ H(View view, boolean z2) {
        this.f6389a = view;
        this.f6390b = z2;
    }

    public final void run() {
        M.showKeyboard(this.f6389a, this.f6390b);
    }
}
