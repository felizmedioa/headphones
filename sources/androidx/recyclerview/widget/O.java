package androidx.recyclerview.widget;

import S.C0167x0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public final class O extends RecyclerView.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3552a;

    public O(RecyclerView recyclerView) {
        this.f3552a = recyclerView;
    }

    public final void a() {
        boolean z2 = RecyclerView.f3557x0;
        RecyclerView recyclerView = this.f3552a;
        if (!z2 || !recyclerView.f3615r || !recyclerView.f3613q) {
            recyclerView.f3626y = true;
            recyclerView.requestLayout();
            return;
        }
        C0167x0.postOnAnimation(recyclerView, recyclerView.h);
    }

    public void onChanged() {
        RecyclerView recyclerView = this.f3552a;
        recyclerView.g((String) null);
        recyclerView.f3593f0.f3691g = true;
        recyclerView.T(true);
        if (!recyclerView.f3588d.g()) {
            recyclerView.requestLayout();
        }
    }

    public void onItemRangeChanged(int i2, int i3, Object obj) {
        RecyclerView recyclerView = this.f3552a;
        recyclerView.g((String) null);
        C0312b bVar = recyclerView.f3588d;
        if (i3 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f3771b;
        arrayList.add(bVar.h(obj, 4, i2, i3));
        bVar.f3775f |= 4;
        if (arrayList.size() == 1) {
            a();
        }
    }

    public void onItemRangeInserted(int i2, int i3) {
        RecyclerView recyclerView = this.f3552a;
        recyclerView.g((String) null);
        C0312b bVar = recyclerView.f3588d;
        if (i3 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f3771b;
        arrayList.add(bVar.h((Object) null, 1, i2, i3));
        bVar.f3775f |= 1;
        if (arrayList.size() == 1) {
            a();
        }
    }

    public void onItemRangeMoved(int i2, int i3, int i4) {
        RecyclerView recyclerView = this.f3552a;
        recyclerView.g((String) null);
        C0312b bVar = recyclerView.f3588d;
        bVar.getClass();
        if (i2 != i3) {
            if (i4 == 1) {
                ArrayList arrayList = bVar.f3771b;
                arrayList.add(bVar.h((Object) null, 8, i2, i3));
                bVar.f3775f |= 8;
                if (arrayList.size() == 1) {
                    a();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
    }

    public void onItemRangeRemoved(int i2, int i3) {
        RecyclerView recyclerView = this.f3552a;
        recyclerView.g((String) null);
        C0312b bVar = recyclerView.f3588d;
        if (i3 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f3771b;
        arrayList.add(bVar.h((Object) null, 2, i2, i3));
        bVar.f3775f |= 2;
        if (arrayList.size() == 1) {
            a();
        }
    }
}
