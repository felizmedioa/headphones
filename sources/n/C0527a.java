package n;

import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.a;

/* renamed from: n.a  reason: case insensitive filesystem */
public final class C0527a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0533c f6094a;

    public C0527a(C0533c cVar) {
        this.f6094a = cVar;
    }

    public void run() {
        a aVar = ((ActionBarContextView) this.f6094a).f6122d;
        if (aVar != null) {
            aVar.k();
        }
    }
}
