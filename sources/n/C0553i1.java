package n;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.i1  reason: case insensitive filesystem */
public final class C0553i1 implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f6159a;

    public C0553i1(SearchView searchView) {
        this.f6159a = searchView;
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        SearchView searchView = this.f6159a;
        Editable text = searchView.f2423p.getText();
        searchView.f2415V = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        searchView.t(!isEmpty);
        int i5 = 8;
        if (searchView.f2414U && !searchView.N && isEmpty) {
            searchView.f2428u.setVisibility(8);
            i5 = 0;
        }
        searchView.f2430w.setVisibility(i5);
        searchView.p();
        searchView.s();
        charSequence.toString();
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
