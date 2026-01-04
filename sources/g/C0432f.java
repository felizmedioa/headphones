package g;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* renamed from: g.f  reason: case insensitive filesystem */
public final class C0432f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5418a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f5419b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AlertController f5420c;

    public C0432f(AlertController alertController, View view, View view2) {
        this.f5420c = alertController;
        this.f5418a = view;
        this.f5419b = view2;
    }

    public void run() {
        AlertController.b(this.f5420c.f2223A, this.f5418a, this.f5419b);
    }
}
