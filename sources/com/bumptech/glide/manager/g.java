package com.bumptech.glide.manager;

import H0.C0119w;
import android.view.View;

public final class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f4252a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h f4253b;

    public g(h hVar, h hVar2) {
        this.f4253b = hVar;
        this.f4252a = hVar2;
    }

    public void run() {
        C0119w.a().unblockHardwareBitmaps();
        this.f4253b.f4255b.f4257b = true;
        View view = this.f4253b.f4254a;
        view.getViewTreeObserver().removeOnDrawListener(this.f4252a);
        this.f4253b.f4255b.f4256a.clear();
    }
}
