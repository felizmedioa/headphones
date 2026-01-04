package com.google.android.material.floatingactionbutton;

import W0.h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public interface d {
    AnimatorSet a();

    void addAnimationListener(Animator.AnimatorListener animatorListener);

    boolean b();

    int c();

    void onAnimationCancel();

    void onAnimationEnd();

    void onAnimationStart(Animator animator);

    void onChange(ExtendedFloatingActionButton.b bVar);

    void performNow();

    void removeAnimationListener(Animator.AnimatorListener animatorListener);

    void setMotionSpec(h hVar);
}
