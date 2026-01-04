package m;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.c;
import com.syrstore.buds3prosamsung.R;
import g.C0435i;
import m.C0516h;

public class m implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, y {

    /* renamed from: a  reason: collision with root package name */
    public final l f5825a;

    /* renamed from: b  reason: collision with root package name */
    public C0435i f5826b;

    /* renamed from: c  reason: collision with root package name */
    public C0516h f5827c;

    /* renamed from: d  reason: collision with root package name */
    public y f5828d;

    public m(l lVar) {
        this.f5825a = lVar;
    }

    public final boolean a(l lVar) {
        y yVar = this.f5828d;
        if (yVar != null) {
            return yVar.a(lVar);
        }
        return false;
    }

    public void dismiss() {
        C0435i iVar = this.f5826b;
        if (iVar != null) {
            iVar.dismiss();
        }
    }

    public void onClick(DialogInterface dialogInterface, int i2) {
        C0516h hVar = this.f5827c;
        if (hVar.f5789i == null) {
            hVar.f5789i = new C0516h.a();
        }
        this.f5825a.m((p) hVar.f5789i.getItem(i2), (z) null, 0);
    }

    public void onCloseMenu(l lVar, boolean z2) {
        if (z2 || lVar == this.f5825a) {
            dismiss();
        }
        y yVar = this.f5828d;
        if (yVar != null) {
            yVar.onCloseMenu(lVar, z2);
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        this.f5827c.onCloseMenu(this.f5825a, true);
    }

    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        l lVar = this.f5825a;
        if (i2 == 82 || i2 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f5826b.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f5826b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                lVar.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return lVar.performShortcut(i2, keyEvent, 0);
    }

    public void setPresenterCallback(y yVar) {
        this.f5828d = yVar;
    }

    public void show(IBinder iBinder) {
        l lVar = this.f5825a;
        c cVar = new c(lVar.f5800a);
        AlertController.a aVar = cVar.f2280a;
        C0516h hVar = new C0516h(aVar.f2267a, (int) R.layout.abc_list_menu_item_layout);
        this.f5827c = hVar;
        hVar.setCallback(this);
        lVar.addMenuPresenter(this.f5827c);
        C0516h hVar2 = this.f5827c;
        if (hVar2.f5789i == null) {
            hVar2.f5789i = new C0516h.a();
        }
        aVar.f2273g = hVar2.f5789i;
        aVar.h = this;
        View view = lVar.f5814p;
        if (view != null) {
            aVar.f2271e = view;
        } else {
            aVar.f2269c = lVar.f5813o;
            aVar.f2270d = lVar.f5812n;
        }
        aVar.f2272f = this;
        C0435i a3 = cVar.a();
        this.f5826b = a3;
        a3.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f5826b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f5826b.show();
    }
}
