package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.u  reason: case insensitive filesystem */
public final class C0330u {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3893a;

    /* renamed from: b  reason: collision with root package name */
    public int f3894b;

    /* renamed from: c  reason: collision with root package name */
    public int f3895c;

    /* renamed from: d  reason: collision with root package name */
    public int f3896d;

    /* renamed from: e  reason: collision with root package name */
    public int f3897e;

    /* renamed from: f  reason: collision with root package name */
    public int f3898f;

    /* renamed from: g  reason: collision with root package name */
    public int f3899g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public int f3900i;

    /* renamed from: j  reason: collision with root package name */
    public int f3901j;

    /* renamed from: k  reason: collision with root package name */
    public List f3902k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3903l;

    public final View a(RecyclerView.k kVar) {
        List list = this.f3902k;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = ((RecyclerView.o) this.f3902k.get(i2)).f3700a;
                RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
                if (!gVar.f3657a.h() && this.f3896d == gVar.f3657a.b()) {
                    assignPositionFromScrapList(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = kVar.i(Long.MAX_VALUE, this.f3896d).f3700a;
        this.f3896d += this.f3897e;
        return view2;
    }

    public void assignPositionFromScrapList() {
        assignPositionFromScrapList((View) null);
    }

    public void assignPositionFromScrapList(View view) {
        int b3;
        int size = this.f3902k.size();
        View view2 = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = ((RecyclerView.o) this.f3902k.get(i3)).f3700a;
            RecyclerView.g gVar = (RecyclerView.g) view3.getLayoutParams();
            if (view3 != view && !gVar.f3657a.h() && (b3 = (gVar.f3657a.b() - this.f3896d) * this.f3897e) >= 0 && b3 < i2) {
                view2 = view3;
                if (b3 == 0) {
                    break;
                }
                i2 = b3;
            }
        }
        if (view2 == null) {
            this.f3896d = -1;
        } else {
            this.f3896d = ((RecyclerView.g) view2.getLayoutParams()).f3657a.b();
        }
    }
}
