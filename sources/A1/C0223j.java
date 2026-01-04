package a1;

import S.N0;
import S.Y0;
import W0.a;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: a1.j  reason: case insensitive filesystem */
public class C0223j extends N0.b {

    /* renamed from: c  reason: collision with root package name */
    public final View f2092c;

    /* renamed from: d  reason: collision with root package name */
    public int f2093d;

    /* renamed from: e  reason: collision with root package name */
    public int f2094e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f2095f = new int[2];

    public C0223j(View view) {
        super(0);
        this.f2092c = view;
    }

    public final Y0 a(Y0 y02, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            N0 n02 = (N0) it.next();
            if ((n02.f1547a.c() & 8) != 0) {
                this.f2092c.setTranslationY((float) a.c(this.f2094e, 0, n02.f1547a.b()));
                break;
            }
        }
        return y02;
    }

    public final N0.a b(N0.a aVar) {
        View view = this.f2092c;
        int[] iArr = this.f2095f;
        view.getLocationOnScreen(iArr);
        int i2 = this.f2093d - iArr[1];
        this.f2094e = i2;
        view.setTranslationY((float) i2);
        return aVar;
    }

    public void onEnd(N0 n02) {
        this.f2092c.setTranslationY(0.0f);
    }

    public void onPrepare(N0 n02) {
        View view = this.f2092c;
        int[] iArr = this.f2095f;
        view.getLocationOnScreen(iArr);
        this.f2093d = iArr[1];
    }
}
