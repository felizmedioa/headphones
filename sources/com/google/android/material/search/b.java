package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.SearchBar;

public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f4763a;

    public b(c cVar) {
        this.f4763a = cVar;
    }

    public void onAnimationEnd(Animator animator) {
        for (SearchBar.a onAnimationEnd : this.f4763a.f4764a) {
            onAnimationEnd.onAnimationEnd();
        }
    }
}
