package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import n1.c;

public final class a extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4686a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f4687b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton.b f4688c;

    public a(c cVar, ExtendedFloatingActionButton.b bVar) {
        this.f4687b = cVar;
        this.f4688c = bVar;
    }

    public void onAnimationCancel(Animator animator) {
        this.f4686a = true;
        this.f4687b.onAnimationCancel();
    }

    public void onAnimationEnd(Animator animator) {
        c cVar = this.f4687b;
        cVar.onAnimationEnd();
        if (!this.f4686a) {
            cVar.onChange(this.f4688c);
        }
    }

    public void onAnimationStart(Animator animator) {
        this.f4687b.onAnimationStart(animator);
        this.f4686a = false;
    }
}
