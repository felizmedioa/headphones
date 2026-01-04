package C;

import android.view.View;

public final class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f676a;

    public x(View view) {
        this.f676a = view;
    }

    public void run() {
        this.f676a.setNestedScrollingEnabled(true);
    }
}
