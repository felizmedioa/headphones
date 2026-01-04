package com.google.android.material.floatingactionbutton;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import n1.u;

public final class c implements u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton.a f4691a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton f4692b;

    public c(FloatingActionButton floatingActionButton, FloatingActionButton.a aVar) {
        this.f4692b = floatingActionButton;
        this.f4691a = aVar;
    }

    public void onHidden() {
        this.f4691a.onHidden(this.f4692b);
    }

    public void onShown() {
        this.f4691a.onShown(this.f4692b);
    }
}
