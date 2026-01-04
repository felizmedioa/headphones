package m;

import android.view.MenuItem;
import n.X0;

/* renamed from: m.f  reason: case insensitive filesystem */
public final class C0514f implements X0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0515g f5753a;

    public C0514f(C0515g gVar) {
        this.f5753a = gVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: m.g$a} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onItemHoverEnter(m.l r8, android.view.MenuItem r9) {
        /*
            r7 = this;
            m.g r0 = r7.f5753a
            android.os.Handler r1 = r0.f5760g
            r2 = 0
            r1.removeCallbacksAndMessages(r2)
            java.util.ArrayList r0 = r0.f5761i
            int r3 = r0.size()
            r4 = 0
        L_0x000f:
            r5 = -1
            if (r4 >= r3) goto L_0x0020
            java.lang.Object r6 = r0.get(r4)
            m.g$a r6 = (m.C0515g.a) r6
            m.l r6 = r6.f5780b
            if (r8 != r6) goto L_0x001d
            goto L_0x0021
        L_0x001d:
            int r4 = r4 + 1
            goto L_0x000f
        L_0x0020:
            r4 = -1
        L_0x0021:
            if (r4 != r5) goto L_0x0024
            return
        L_0x0024:
            int r4 = r4 + 1
            int r3 = r0.size()
            if (r4 >= r3) goto L_0x0033
            java.lang.Object r0 = r0.get(r4)
            r2 = r0
            m.g$a r2 = (m.C0515g.a) r2
        L_0x0033:
            m.e r0 = new m.e
            r0.<init>(r7, r2, r9, r8)
            long r2 = android.os.SystemClock.uptimeMillis()
            r4 = 200(0xc8, double:9.9E-322)
            long r2 = r2 + r4
            r1.postAtTime(r0, r8, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m.C0514f.onItemHoverEnter(m.l, android.view.MenuItem):void");
    }

    public void onItemHoverExit(l lVar, MenuItem menuItem) {
        this.f5753a.f5760g.removeCallbacksAndMessages(lVar);
    }
}
