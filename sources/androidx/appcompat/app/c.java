package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import androidx.appcompat.app.AlertController;
import g.C0435i;
import m.m;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public final AlertController.a f2280a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2281b;

    public c(Context context) {
        this(context, C0435i.e(context, 0));
    }

    public final C0435i a() {
        AlertController.a aVar = this.f2280a;
        C0435i iVar = new C0435i(aVar.f2267a, this.f2281b);
        aVar.apply(iVar.f5426f);
        iVar.setCancelable(true);
        iVar.setCanceledOnTouchOutside(true);
        iVar.setOnCancelListener((DialogInterface.OnCancelListener) null);
        iVar.setOnDismissListener((DialogInterface.OnDismissListener) null);
        m mVar = aVar.f2272f;
        if (mVar != null) {
            iVar.setOnKeyListener(mVar);
        }
        return iVar;
    }

    public c(Context context, int i2) {
        this.f2280a = new AlertController.a(new ContextThemeWrapper(context, C0435i.e(context, i2)));
        this.f2281b = i2;
    }
}
