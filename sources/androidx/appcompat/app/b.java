package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;
import g.O;

public final class b implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlertController f2278a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AlertController.a f2279b;

    public b(AlertController.a aVar, AlertController alertController) {
        this.f2279b = aVar;
        this.f2278a = alertController;
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        AlertController.a aVar = this.f2279b;
        DialogInterface.OnClickListener onClickListener = aVar.h;
        O o2 = this.f2278a.f2241b;
        onClickListener.onClick(o2, i2);
        if (!aVar.f2274i) {
            o2.dismiss();
        }
    }
}
