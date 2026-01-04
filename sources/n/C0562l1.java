package n;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.l1  reason: case insensitive filesystem */
public final class C0562l1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f6166a;

    public C0562l1(SearchView searchView) {
        this.f6166a = searchView;
    }

    public void onFocusChange(View view, boolean z2) {
        SearchView searchView = this.f6166a;
        View.OnFocusChangeListener onFocusChangeListener = searchView.f2405K;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z2);
        }
    }
}
