package u1;

import android.view.View;
import com.google.android.material.search.SearchView;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7053a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchView f7054b;

    public /* synthetic */ d(SearchView searchView, int i2) {
        this.f7053a = i2;
        this.f7054b = searchView;
    }

    public final void onClick(View view) {
        SearchView searchView = this.f7054b;
        switch (this.f7053a) {
            case 0:
                int i2 = SearchView.f4732D;
                searchView.hide();
                return;
            case 1:
                int i3 = SearchView.f4732D;
                searchView.clearText();
                if (searchView.f4758x) {
                    searchView.requestFocusAndShowKeyboard();
                    return;
                }
                return;
            default:
                int i4 = SearchView.f4732D;
                searchView.show();
                return;
        }
    }
}
