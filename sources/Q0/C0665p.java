package q0;

import android.view.View;
import java.util.ArrayList;

/* renamed from: q0.p  reason: case insensitive filesystem */
public final class C0665p implements C0642F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6670a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f6671b;

    public C0665p(View view, ArrayList arrayList) {
        this.f6670a = view;
        this.f6671b = arrayList;
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onTransitionEnd(C0640D d3) {
        d3.v(this);
        this.f6670a.setVisibility(8);
        ArrayList arrayList = this.f6671b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((View) arrayList.get(i2)).setVisibility(0);
        }
    }

    public void onTransitionStart(C0640D d3) {
        d3.v(this);
        d3.a(this);
    }

    public void onTransitionCancel(C0640D d3) {
    }

    public void onTransitionPause(C0640D d3) {
    }

    public void onTransitionResume(C0640D d3) {
    }
}
