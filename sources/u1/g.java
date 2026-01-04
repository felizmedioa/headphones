package u1;

import S.S;
import S.Y0;
import android.view.View;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;
import o1.K;
import o1.L;
import o1.M;

public final /* synthetic */ class g implements K, S {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f7060a;

    public /* synthetic */ g(SearchView searchView) {
        this.f7060a = searchView;
    }

    public Y0 h(View view, Y0 y02, L l2) {
        int i2;
        int i3;
        MaterialToolbar materialToolbar = this.f7060a.f4742g;
        boolean c3 = M.c(materialToolbar);
        if (c3) {
            i2 = l2.f6397c;
        } else {
            i2 = l2.f6395a;
        }
        if (c3) {
            i3 = l2.f6395a;
        } else {
            i3 = l2.f6397c;
        }
        materialToolbar.setPadding(y02.b() + i2, l2.f6396b, y02.c() + i3, l2.f6398d);
        return y02;
    }

    public Y0 i(View view, Y0 y02) {
        SearchView.a(this.f7060a, y02);
        return y02;
    }
}
