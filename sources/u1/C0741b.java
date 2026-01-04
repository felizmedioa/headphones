package u1;

import T.e;
import android.view.View;
import com.google.android.material.search.SearchBar;

/* renamed from: u1.b  reason: case insensitive filesystem */
public final class C0741b implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchBar f7050a;

    public C0741b(SearchBar searchBar) {
        this.f7050a = searchBar;
    }

    public void onViewAttachedToWindow(View view) {
        SearchBar searchBar = this.f7050a;
        searchBar.f4728k0.addTouchExplorationStateChangeListener(new e(searchBar.f4729l0));
    }

    public void onViewDetachedFromWindow(View view) {
        SearchBar searchBar = this.f7050a;
        searchBar.f4728k0.removeTouchExplorationStateChangeListener(new e(searchBar.f4729l0));
    }
}
