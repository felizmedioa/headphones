package androidx.fragment.app;

import I.c;
import java.util.ArrayList;

public final class H0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ J0 f3192a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0277q f3193b;

    public H0(C0277q qVar, J0 j02) {
        this.f3193b = qVar;
        this.f3192a = j02;
    }

    public void run() {
        ArrayList arrayList = this.f3193b.f3315b;
        J0 j02 = this.f3192a;
        if (arrayList.contains(j02)) {
            c.a(j02.f3206c.f3082I, j02.f3204a);
        }
    }
}
