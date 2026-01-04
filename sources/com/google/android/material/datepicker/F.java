package com.google.android.material.datepicker;

import androidx.recyclerview.widget.C0332w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public abstract class F extends LinearLayoutManager {
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.m mVar, int i2) {
        C0332w wVar = new C0332w(recyclerView.getContext());
        wVar.setTargetPosition(i2);
        startSmoothScroll(wVar);
    }
}
