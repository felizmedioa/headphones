package g;

import android.view.View;
import android.widget.AbsListView;
import androidx.appcompat.app.AlertController;

/* renamed from: g.g  reason: case insensitive filesystem */
public final class C0433g implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5421a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f5422b;

    public C0433g(View view, View view2) {
        this.f5421a = view;
        this.f5422b = view2;
    }

    public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
        AlertController.b(absListView, this.f5421a, this.f5422b);
    }

    public void onScrollStateChanged(AbsListView absListView, int i2) {
    }
}
