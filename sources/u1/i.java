package u1;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageButton;
import com.google.android.material.search.SearchView;

public final class i implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f7061a;

    public i(SearchView searchView) {
        this.f7061a = searchView;
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5;
        ImageButton imageButton = this.f7061a.f4745k;
        if (charSequence.length() > 0) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        imageButton.setVisibility(i5);
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
