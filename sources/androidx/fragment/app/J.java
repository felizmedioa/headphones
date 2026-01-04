package androidx.fragment.app;

import S.V;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

public final class J extends AnimationSet implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f3197a;

    /* renamed from: b  reason: collision with root package name */
    public final View f3198b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3199c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3200d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3201e = true;

    public J(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f3197a = viewGroup;
        this.f3198b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    public final boolean getTransformation(long j2, Transformation transformation) {
        this.f3201e = true;
        if (this.f3199c) {
            return !this.f3200d;
        }
        if (!super.getTransformation(j2, transformation)) {
            this.f3199c = true;
            V.a(this.f3197a, this);
        }
        return true;
    }

    public void run() {
        boolean z2 = this.f3199c;
        ViewGroup viewGroup = this.f3197a;
        if (z2 || !this.f3201e) {
            viewGroup.endViewTransition(this.f3198b);
            this.f3200d = true;
            return;
        }
        this.f3201e = false;
        viewGroup.post(this);
    }

    public final boolean getTransformation(long j2, Transformation transformation, float f2) {
        this.f3201e = true;
        if (this.f3199c) {
            return !this.f3200d;
        }
        if (!super.getTransformation(j2, transformation, f2)) {
            this.f3199c = true;
            V.a(this.f3197a, this);
        }
        return true;
    }
}
