package n;

import Z.c;
import android.database.Cursor;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.k1  reason: case insensitive filesystem */
public final class C0559k1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f6164a;

    public C0559k1(SearchView searchView) {
        this.f6164a = searchView;
    }

    public void run() {
        c cVar = this.f6164a.f2408O;
        if (cVar instanceof t1) {
            cVar.changeCursor((Cursor) null);
        }
    }
}
