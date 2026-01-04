package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import y1.C0810b;
import y1.C0811c;

public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: k  reason: collision with root package name */
    public final C0810b f4793k = new C0810b(this);

    public final boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f4793k.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        return super.d(coordinatorLayout, view, motionEvent);
    }

    public final boolean l(View view) {
        this.f4793k.getClass();
        return view instanceof C0811c;
    }
}
