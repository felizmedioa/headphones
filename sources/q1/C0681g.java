package q1;

import android.view.View;

/* renamed from: q1.g  reason: case insensitive filesystem */
public final class C0681g {

    /* renamed from: a  reason: collision with root package name */
    public final C0677c f6699a;

    /* renamed from: b  reason: collision with root package name */
    public final C0676b f6700b;

    /* renamed from: c  reason: collision with root package name */
    public final View f6701c;

    public <T extends View & C0676b> C0681g(T t2) {
        this((C0676b) t2, t2);
    }

    public void startListeningForBackCallbacks() {
        C0677c cVar = this.f6699a;
        if (cVar != null) {
            cVar.startListeningForBackCallbacks(this.f6700b, this.f6701c, false);
        }
    }

    public void startListeningForBackCallbacksWithPriorityOverlay() {
        C0677c cVar = this.f6699a;
        if (cVar != null) {
            cVar.startListeningForBackCallbacks(this.f6700b, this.f6701c, true);
        }
    }

    public void stopListeningForBackCallbacks() {
        C0677c cVar = this.f6699a;
        if (cVar != null) {
            cVar.stopListeningForBackCallbacks(this.f6701c);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: q1.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: q1.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: q1.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: q1.c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0681g(q1.C0676b r3, android.view.View r4) {
        /*
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L_0x000f
            q1.e r0 = new q1.e
            r0.<init>()
            goto L_0x001a
        L_0x000f:
            r1 = 33
            if (r0 < r1) goto L_0x0019
            q1.c r0 = new q1.c
            r0.<init>()
            goto L_0x001a
        L_0x0019:
            r0 = 0
        L_0x001a:
            r2.f6699a = r0
            r2.f6700b = r3
            r2.f6701c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.C0681g.<init>(q1.b, android.view.View):void");
    }
}
