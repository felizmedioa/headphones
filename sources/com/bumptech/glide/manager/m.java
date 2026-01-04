package com.bumptech.glide.manager;

import B0.g;
import androidx.lifecycle.C0302q;
import java.util.HashMap;

public final class m implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0302q f4258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f4259b;

    public m(g gVar, C0302q qVar) {
        this.f4259b = gVar;
        this.f4258a = qVar;
    }

    public void onDestroy() {
        ((HashMap) this.f4259b.f262b).remove(this.f4258a);
    }

    public void onStart() {
    }

    public void onStop() {
    }
}
