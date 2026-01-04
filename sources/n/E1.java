package n;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

public final class E1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Toolbar f5955a;

    public E1(Toolbar toolbar) {
        this.f5955a = toolbar;
    }

    public void onClick(View view) {
        this.f5955a.collapseActionView();
    }
}
