package g;

import Y.r;
import android.view.View;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;

/* renamed from: g.e  reason: case insensitive filesystem */
public final class C0431e implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5377a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f5378b;

    public C0431e(View view, View view2) {
        this.f5377a = view;
        this.f5378b = view2;
    }

    public void onScrollChange(NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        AlertController.b(nestedScrollView, this.f5377a, this.f5378b);
    }
}
