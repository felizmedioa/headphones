package n;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

/* renamed from: n.n1  reason: case insensitive filesystem */
public final class C0568n1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f6177a;

    public C0568n1(SearchView searchView) {
        this.f6177a = searchView;
    }

    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
        this.f6177a.o();
        return true;
    }
}
