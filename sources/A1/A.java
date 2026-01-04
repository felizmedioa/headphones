package A1;

import android.view.View;
import android.widget.AdapterView;
import n.W0;

public final class A implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C f99a;

    public A(C c3) {
        this.f99a = c3;
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        Object obj;
        C c3 = this.f99a;
        W0 w02 = c3.f103e;
        if (i2 >= 0) {
            obj = c3.getAdapter().getItem(i2);
        } else if (!w02.f6067F.isShowing()) {
            obj = null;
        } else {
            obj = w02.f6070c.getSelectedItem();
        }
        C.a(c3, obj);
        AdapterView.OnItemClickListener onItemClickListener = c3.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i2 < 0) {
                if (!w02.f6067F.isShowing()) {
                    view = null;
                } else {
                    view = w02.f6070c.getSelectedView();
                }
                if (!w02.f6067F.isShowing()) {
                    i2 = -1;
                } else {
                    i2 = w02.f6070c.getSelectedItemPosition();
                }
                if (!w02.f6067F.isShowing()) {
                    j2 = Long.MIN_VALUE;
                } else {
                    j2 = w02.f6070c.getSelectedItemId();
                }
            }
            onItemClickListener.onItemClick(w02.f6070c, view, i2, j2);
        }
        w02.dismiss();
    }
}
