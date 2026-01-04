package androidx.fragment.app;

import S.C0167x0;
import android.view.View;
import java.util.ArrayList;

public final class D0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3124b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3125c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3126d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ArrayList f3127e;

    public D0(int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f3123a = i2;
        this.f3124b = arrayList;
        this.f3125c = arrayList2;
        this.f3126d = arrayList3;
        this.f3127e = arrayList4;
    }

    public void run() {
        for (int i2 = 0; i2 < this.f3123a; i2++) {
            C0167x0.setTransitionName((View) this.f3124b.get(i2), (String) this.f3125c.get(i2));
            C0167x0.setTransitionName((View) this.f3126d.get(i2), (String) this.f3127e.get(i2));
        }
    }
}
