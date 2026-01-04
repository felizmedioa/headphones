package S;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomappbar.BottomAppBar;

public final /* synthetic */ class X implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1582a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f1583b;

    public /* synthetic */ X(View view, int i2) {
        this.f1582a = i2;
        this.f1583b = view;
    }

    public final void run() {
        View view = this.f1583b;
        switch (this.f1582a) {
            case 0:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            default:
                int i2 = BottomAppBar.f4377v0;
                view.requestLayout();
                return;
        }
    }
}
