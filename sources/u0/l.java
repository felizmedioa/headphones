package u0;

import T.h;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public final class l extends LinearLayoutManager {

    /* renamed from: G  reason: collision with root package name */
    public final /* synthetic */ m f7016G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context) {
        super(context);
        this.f7016G = mVar;
    }

    public final boolean K(RecyclerView.k kVar, RecyclerView.m mVar, int i2, Bundle bundle) {
        this.f7016G.f7035t.getClass();
        return super.K(kVar, mVar, i2, bundle);
    }

    public final boolean M(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z3) {
        return false;
    }

    public final void Y(RecyclerView.m mVar, int[] iArr) {
        m mVar2 = this.f7016G;
        int offscreenPageLimit = mVar2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.Y(mVar, iArr);
            return;
        }
        int pageSize = mVar2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    public void onInitializeAccessibilityNodeInfo(RecyclerView.k kVar, RecyclerView.m mVar, h hVar) {
        super.onInitializeAccessibilityNodeInfo(kVar, mVar, hVar);
        this.f7016G.f7035t.getClass();
    }
}
