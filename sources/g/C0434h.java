package g;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* renamed from: g.h  reason: case insensitive filesystem */
public final class C0434h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5423a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f5424b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AlertController f5425c;

    public C0434h(AlertController alertController, View view, View view2) {
        this.f5425c = alertController;
        this.f5423a = view;
        this.f5424b = view2;
    }

    public void run() {
        AlertController.b(this.f5425c.f2246g, this.f5423a, this.f5424b);
    }
}
