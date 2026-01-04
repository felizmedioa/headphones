package n;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.p1  reason: case insensitive filesystem */
public final class C0574p1 implements AdapterView.OnItemSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f6179a;

    public C0574p1(SearchView searchView) {
        this.f6179a = searchView;
    }

    public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.f6179a.m(i2);
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
