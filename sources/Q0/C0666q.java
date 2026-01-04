package q0;

import android.view.View;
import java.util.ArrayList;

/* renamed from: q0.q  reason: case insensitive filesystem */
public final class C0666q extends C0644H {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f6672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f6673b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f6674c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ArrayList f6675d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f6676e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ArrayList f6677f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0668t f6678g;

    public C0666q(C0668t tVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f6678g = tVar;
        this.f6672a = obj;
        this.f6673b = arrayList;
        this.f6674c = obj2;
        this.f6675d = arrayList2;
        this.f6676e = obj3;
        this.f6677f = arrayList3;
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onTransitionEnd(C0640D d3) {
        d3.v(this);
    }

    public void onTransitionStart(C0640D d3) {
        C0668t tVar = this.f6678g;
        Object obj = this.f6672a;
        if (obj != null) {
            tVar.replaceTargets(obj, this.f6673b, (ArrayList<View>) null);
        }
        Object obj2 = this.f6674c;
        if (obj2 != null) {
            tVar.replaceTargets(obj2, this.f6675d, (ArrayList<View>) null);
        }
        Object obj3 = this.f6676e;
        if (obj3 != null) {
            tVar.replaceTargets(obj3, this.f6677f, (ArrayList<View>) null);
        }
    }
}
