package com.google.android.material.datepicker;

import android.graphics.Canvas;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

public final class m extends RecyclerView.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f4581a;

    public m(s sVar) {
        this.f4581a = sVar;
        H.c((Calendar) null);
        H.c((Calendar) null);
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.m mVar) {
        if ((recyclerView.getAdapter() instanceof J) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            J j2 = (J) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            this.f4581a.getClass();
            throw null;
        }
    }
}
