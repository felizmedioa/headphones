package n;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.o1  reason: case insensitive filesystem */
public final class C0571o1 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f6178a;

    public C0571o1(SearchView searchView) {
        this.f6178a = searchView;
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.f6178a.l(i2);
    }
}
