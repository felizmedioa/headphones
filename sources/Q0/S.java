package q0;

import I.c;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

public class S {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6601a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final View f6602b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f6603c = new ArrayList();

    @Deprecated
    public S() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = (q0.S) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof q0.S
            if (r0 == 0) goto L_0x0018
            q0.S r3 = (q0.S) r3
            android.view.View r0 = r3.f6602b
            android.view.View r1 = r2.f6602b
            if (r1 != r0) goto L_0x0018
            java.util.HashMap r0 = r2.f6601a
            java.util.HashMap r3 = r3.f6601a
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0018
            r3 = 1
            return r3
        L_0x0018:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.S.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return this.f6601a.hashCode() + (this.f6602b.hashCode() * 31);
    }

    public final String toString() {
        String k2 = c.k(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f6602b + "\n", "    values:");
        HashMap hashMap = this.f6601a;
        for (String str : hashMap.keySet()) {
            k2 = k2 + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return k2;
    }

    public S(View view) {
        this.f6602b = view;
    }
}
