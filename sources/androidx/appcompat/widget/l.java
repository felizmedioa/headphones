package androidx.appcompat.widget;

import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView;

public final class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView.SearchAutoComplete f2598a;

    public l(SearchView.SearchAutoComplete searchAutoComplete) {
        this.f2598a = searchAutoComplete;
    }

    public void run() {
        SearchView.SearchAutoComplete searchAutoComplete = this.f2598a;
        if (searchAutoComplete.f2436g) {
            ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
            searchAutoComplete.f2436g = false;
        }
    }
}
