package androidx.fragment.app;

import java.util.ArrayList;

public final class I0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ J0 f3195a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0277q f3196b;

    public I0(C0277q qVar, J0 j02) {
        this.f3196b = qVar;
        this.f3195a = j02;
    }

    public void run() {
        C0277q qVar = this.f3196b;
        ArrayList arrayList = qVar.f3315b;
        J0 j02 = this.f3195a;
        arrayList.remove(j02);
        qVar.f3316c.remove(j02);
    }
}
