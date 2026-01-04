package com.bumptech.glide.manager;

import T0.s;
import android.view.View;
import android.view.ViewTreeObserver;

public final class h implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f4254a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f4255b;

    public h(i iVar, View view) {
        this.f4255b = iVar;
        this.f4254a = view;
    }

    public void onDraw() {
        s.postOnUiThread(new g(this, this));
    }
}
