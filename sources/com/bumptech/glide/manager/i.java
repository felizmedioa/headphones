package com.bumptech.glide.manager;

import android.app.Activity;
import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class i implements j {

    /* renamed from: a  reason: collision with root package name */
    public final Set f4256a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f4257b;

    public void registerSelf(Activity activity) {
        if (!this.f4257b && this.f4256a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new h(this, decorView));
        }
    }
}
