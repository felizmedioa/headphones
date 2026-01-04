package m;

import android.view.MenuItem;
import m.C0515g;

/* renamed from: m.e  reason: case insensitive filesystem */
public final class C0513e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0515g.a f5749a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MenuItem f5750b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f5751c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0514f f5752d;

    public C0513e(C0514f fVar, C0515g.a aVar, MenuItem menuItem, l lVar) {
        this.f5752d = fVar;
        this.f5749a = aVar;
        this.f5750b = menuItem;
        this.f5751c = lVar;
    }

    public void run() {
        C0515g.a aVar = this.f5749a;
        if (aVar != null) {
            C0514f fVar = this.f5752d;
            fVar.f5753a.f5754A = true;
            aVar.f5780b.close(false);
            fVar.f5753a.f5754A = false;
        }
        MenuItem menuItem = this.f5750b;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.f5751c.m(menuItem, (z) null, 4);
        }
    }
}
