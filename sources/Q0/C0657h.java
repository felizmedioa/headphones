package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import com.syrstore.buds3prosamsung.R;

/* renamed from: q0.h  reason: case insensitive filesystem */
public final class C0657h extends AnimatorListenerAdapter implements C0642F {

    /* renamed from: a  reason: collision with root package name */
    public final View f6622a;

    /* renamed from: b  reason: collision with root package name */
    public final Rect f6623b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6624c;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f6625d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6626e;

    /* renamed from: f  reason: collision with root package name */
    public final int f6627f;

    /* renamed from: g  reason: collision with root package name */
    public final int f6628g;
    public final int h;

    /* renamed from: i  reason: collision with root package name */
    public final int f6629i;

    /* renamed from: j  reason: collision with root package name */
    public final int f6630j;

    /* renamed from: k  reason: collision with root package name */
    public final int f6631k;

    /* renamed from: l  reason: collision with root package name */
    public final int f6632l;

    /* renamed from: m  reason: collision with root package name */
    public final int f6633m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6634n;

    public C0657h(View view, Rect rect, boolean z2, Rect rect2, boolean z3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f6622a = view;
        this.f6623b = rect;
        this.f6624c = z2;
        this.f6625d = rect2;
        this.f6626e = z3;
        this.f6627f = i2;
        this.f6628g = i3;
        this.h = i4;
        this.f6629i = i5;
        this.f6630j = i6;
        this.f6631k = i7;
        this.f6632l = i8;
        this.f6633m = i9;
    }

    public void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    public void onAnimationStart(Animator animator) {
        onAnimationStart(animator, false);
    }

    public void onTransitionCancel(C0640D d3) {
        this.f6634n = true;
    }

    public /* bridge */ /* synthetic */ void onTransitionEnd(C0640D d3, boolean z2) {
        C0641E.a(this, d3, z2);
    }

    public void onTransitionPause(C0640D d3) {
        Rect rect;
        View view = this.f6622a;
        view.setTag(R.id.transition_clip, view.getClipBounds());
        if (this.f6626e) {
            rect = null;
        } else {
            rect = this.f6625d;
        }
        view.setClipBounds(rect);
    }

    public void onTransitionResume(C0640D d3) {
        View view = this.f6622a;
        view.setTag(R.id.transition_clip, (Object) null);
        view.setClipBounds((Rect) view.getTag(R.id.transition_clip));
    }

    public /* bridge */ /* synthetic */ void onTransitionStart(C0640D d3, boolean z2) {
        C0641E.b(this, d3, z2);
    }

    public void onAnimationEnd(Animator animator, boolean z2) {
        if (!this.f6634n) {
            Rect rect = null;
            if (z2) {
                if (!this.f6624c) {
                    rect = this.f6623b;
                }
            } else if (!this.f6626e) {
                rect = this.f6625d;
            }
            View view = this.f6622a;
            view.setClipBounds(rect);
            if (z2) {
                W.a(view, this.f6627f, this.f6628g, this.h, this.f6629i);
            } else {
                W.a(view, this.f6630j, this.f6631k, this.f6632l, this.f6633m);
            }
        }
    }

    public void onAnimationStart(Animator animator, boolean z2) {
        int i2 = this.h;
        int i3 = this.f6627f;
        int i4 = this.f6632l;
        int i5 = this.f6630j;
        int max = Math.max(i2 - i3, i4 - i5);
        int i6 = this.f6629i;
        int i7 = this.f6628g;
        int i8 = this.f6633m;
        int i9 = this.f6631k;
        int max2 = Math.max(i6 - i7, i8 - i9);
        if (z2) {
            i3 = i5;
        }
        if (z2) {
            i7 = i9;
        }
        View view = this.f6622a;
        W.a(view, i3, i7, max + i3, max2 + i7);
        view.setClipBounds(z2 ? this.f6625d : this.f6623b);
    }

    public void onTransitionEnd(C0640D d3) {
    }

    public void onTransitionStart(C0640D d3) {
    }
}
