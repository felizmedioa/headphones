package A1;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.search.SearchView;

/* renamed from: A1.m  reason: case insensitive filesystem */
public final /* synthetic */ class C0028m implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f155a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f156b;

    public /* synthetic */ C0028m(int i2, Object obj) {
        this.f155a = i2;
        this.f156b = obj;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        Object obj = this.f156b;
        switch (this.f155a) {
            case 0:
                q qVar = (q) obj;
                qVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long currentTimeMillis = System.currentTimeMillis() - qVar.f170o;
                    if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        qVar.f168m = false;
                    }
                    qVar.q();
                    qVar.f168m = true;
                    qVar.f170o = System.currentTimeMillis();
                }
                return false;
            default:
                int i2 = SearchView.f4732D;
                SearchView searchView = (SearchView) obj;
                if (searchView.b()) {
                    searchView.clearFocusAndHideKeyboard();
                }
                return false;
        }
    }
}
