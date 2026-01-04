package n;

import android.view.View;
import androidx.appcompat.widget.g;

/* renamed from: n.g1  reason: case insensitive filesystem */
public final class C0547g1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6140a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f6141b;

    public C0547g1(g gVar, View view) {
        this.f6141b = gVar;
        this.f6140a = view;
    }

    public void run() {
        View view = this.f6140a;
        int left = view.getLeft();
        g gVar = this.f6141b;
        gVar.smoothScrollTo(left - ((gVar.getWidth() - view.getWidth()) / 2), 0);
        gVar.f2582a = null;
    }
}
