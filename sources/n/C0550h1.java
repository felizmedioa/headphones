package n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.g;

/* renamed from: n.h1  reason: case insensitive filesystem */
public final class C0550h1 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6155a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f6156b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f6157c;

    public C0550h1(g gVar) {
        this.f6157c = gVar;
    }

    public void onAnimationCancel(Animator animator) {
        this.f6155a = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.f6155a) {
            g gVar = this.f6157c;
            gVar.f2590j = null;
            gVar.setVisibility(this.f6156b);
        }
    }

    public void onAnimationStart(Animator animator) {
        this.f6157c.setVisibility(0);
        this.f6155a = false;
    }
}
