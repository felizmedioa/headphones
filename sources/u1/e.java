package u1;

import android.widget.EditText;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import o1.M;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7055a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchView f7056b;

    public /* synthetic */ e(SearchView searchView, int i2) {
        this.f7055a = i2;
        this.f7056b = searchView;
    }

    public final void run() {
        switch (this.f7055a) {
            case 0:
                SearchView searchView = this.f7056b;
                EditText editText = searchView.f4744j;
                editText.clearFocus();
                SearchBar searchBar = searchView.f4754t;
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
                M.hideKeyboard(editText, searchView.f4760z);
                return;
            case 1:
                SearchView searchView2 = this.f7056b;
                EditText editText2 = searchView2.f4744j;
                if (editText2.requestFocus()) {
                    editText2.sendAccessibilityEvent(8);
                }
                M.showKeyboard(editText2, searchView2.f4760z);
                return;
            case 2:
                this.f7056b.show();
                return;
            default:
                SearchView searchView3 = this.f7056b;
                if (searchView3.f4758x) {
                    searchView3.requestFocusAndShowKeyboard();
                    return;
                }
                return;
        }
    }
}
