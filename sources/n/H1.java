package n;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.o;
import m.C0509a;

public final class H1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final C0509a f5972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o f5973b;

    public H1(o oVar) {
        this.f5973b = oVar;
        this.f5972a = new C0509a(oVar.f2602a.getContext(), 0, 16908332, 0, 0, oVar.f2610j);
    }

    public void onClick(View view) {
        o oVar = this.f5973b;
        Window.Callback callback = oVar.f2613m;
        if (callback != null && oVar.f2614n) {
            callback.onMenuItemSelected(0, this.f5972a);
        }
    }
}
