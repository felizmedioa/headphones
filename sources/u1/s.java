package u1;

import A1.C0027l;
import L.c;
import S.C0167x0;
import W0.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.activity.C0231b;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import h0.C0467b;
import i.n;
import java.lang.reflect.Method;
import o1.C0622j;
import o1.C0623k;
import o1.G;
import o1.M;
import o1.p;
import o1.q;
import o1.t;
import q1.C0685k;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final SearchView f7079a;

    /* renamed from: b  reason: collision with root package name */
    public final View f7080b;

    /* renamed from: c  reason: collision with root package name */
    public final ClippableRoundedCornerLayout f7081c;

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f7082d;

    /* renamed from: e  reason: collision with root package name */
    public final FrameLayout f7083e;

    /* renamed from: f  reason: collision with root package name */
    public final MaterialToolbar f7084f;

    /* renamed from: g  reason: collision with root package name */
    public final Toolbar f7085g;
    public final TextView h;

    /* renamed from: i  reason: collision with root package name */
    public final EditText f7086i;

    /* renamed from: j  reason: collision with root package name */
    public final ImageButton f7087j;

    /* renamed from: k  reason: collision with root package name */
    public final View f7088k;

    /* renamed from: l  reason: collision with root package name */
    public final TouchObserverFrameLayout f7089l;

    /* renamed from: m  reason: collision with root package name */
    public final C0685k f7090m;

    /* renamed from: n  reason: collision with root package name */
    public AnimatorSet f7091n;

    /* renamed from: o  reason: collision with root package name */
    public SearchBar f7092o;

    public s(SearchView searchView) {
        this.f7079a = searchView;
        this.f7080b = searchView.f4736a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f4737b;
        this.f7081c = clippableRoundedCornerLayout;
        this.f7082d = searchView.f4740e;
        this.f7083e = searchView.f4741f;
        this.f7084f = searchView.f4742g;
        this.f7085g = searchView.h;
        this.h = searchView.f4743i;
        this.f7086i = searchView.f4744j;
        this.f7087j = searchView.f4745k;
        this.f7088k = searchView.f4746l;
        this.f7089l = searchView.f4747m;
        this.f7090m = new C0685k(clippableRoundedCornerLayout);
    }

    public static void a(s sVar, float f2) {
        ActionMenuView b3;
        sVar.f7087j.setAlpha(f2);
        sVar.f7088k.setAlpha(f2);
        sVar.f7089l.setAlpha(f2);
        if (sVar.f7079a.f4757w && (b3 = G.b(sVar.f7084f)) != null) {
            b3.setAlpha(f2);
        }
    }

    public final void b(AnimatorSet animatorSet) {
        ImageButton c3 = G.c(this.f7084f);
        if (c3 != null) {
            Drawable c4 = c.c(c3.getDrawable());
            if (this.f7079a.f4756v) {
                if (c4 instanceof n) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                    ofFloat.addUpdateListener(new C0027l(3, (n) c4));
                    animatorSet.playTogether(new Animator[]{ofFloat});
                }
                if (c4 instanceof C0622j) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                    ofFloat2.addUpdateListener(new C0027l(4, (C0622j) c4));
                    animatorSet.playTogether(new Animator[]{ofFloat2});
                    return;
                }
                return;
            }
            if (c4 instanceof n) {
                ((n) c4).setProgress(1.0f);
            }
            if (c4 instanceof C0622j) {
                ((C0622j) c4).setProgress(1.0f);
            }
        }
    }

    public final AnimatorSet c(boolean z2) {
        long j2;
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f7084f;
        ImageButton c3 = G.c(materialToolbar);
        if (c3 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) f(c3), 0.0f});
            ofFloat.addUpdateListener(new q((p) new A1.G(4), c3));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{(float) g(), 0.0f});
            ofFloat2.addUpdateListener(q.b(c3));
            animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        }
        ActionMenuView b3 = G.b(materialToolbar);
        if (b3 != null) {
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{(float) e(b3), 0.0f});
            ofFloat3.addUpdateListener(new q((p) new A1.G(4), b3));
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(new float[]{(float) g(), 0.0f});
            ofFloat4.addUpdateListener(q.b(b3));
            animatorSet.playTogether(new Animator[]{ofFloat3, ofFloat4});
        }
        if (z2) {
            j2 = 300;
        } else {
            j2 = 250;
        }
        animatorSet.setDuration(j2);
        animatorSet.setInterpolator(t.a(z2, a.f1804b));
        return animatorSet;
    }

    public void cancelBackProgress() {
        this.f7090m.cancelBackProgress(this.f7092o);
        AnimatorSet animatorSet = this.f7091n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.f7091n = null;
    }

    public final AnimatorSet d(boolean z2) {
        Interpolator interpolator;
        long j2;
        float f2;
        char c3;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        boolean z3 = z2;
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f7091n == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            b(animatorSet2);
            if (z3) {
                j11 = 300;
            } else {
                j11 = 250;
            }
            animatorSet2.setDuration(j11);
            animatorSet2.setInterpolator(t.a(z3, a.f1804b));
            animatorSet.playTogether(new Animator[]{animatorSet2, c(z2)});
        }
        if (z3) {
            interpolator = a.f1803a;
        } else {
            interpolator = a.f1804b;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        if (z3) {
            j2 = 300;
        } else {
            j2 = 250;
        }
        ofFloat.setDuration(j2);
        ofFloat.setInterpolator(t.a(z3, interpolator));
        ofFloat.addUpdateListener(q.a(this.f7080b));
        C0685k kVar = this.f7090m;
        Rect rect = kVar.f6707j;
        Rect rect2 = kVar.f6708k;
        SearchView searchView = this.f7079a;
        if (rect != null) {
            c3 = 0;
            f2 = 0.0f;
        } else {
            f2 = 0.0f;
            c3 = 0;
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f7081c;
        if (rect2 == null) {
            rect2 = M.a(clippableRoundedCornerLayout, this.f7092o);
        }
        Rect rect3 = new Rect(rect2);
        float cornerSize = this.f7092o.getCornerSize();
        float max = Math.max(clippableRoundedCornerLayout.getCornerRadius(), (float) kVar.c());
        o1.s sVar = new o1.s(rect3);
        Object[] objArr = new Object[2];
        objArr[c3] = rect2;
        objArr[1] = rect;
        ValueAnimator ofObject = ValueAnimator.ofObject(sVar, objArr);
        ofObject.addUpdateListener(new l(this, cornerSize, max, rect3));
        if (z3) {
            j3 = 300;
        } else {
            j3 = 250;
        }
        ofObject.setDuration(j3);
        C0467b bVar = a.f1804b;
        ofObject.setInterpolator(t.a(z3, bVar));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        if (z3) {
            j4 = 50;
        } else {
            j4 = 42;
        }
        ofFloat2.setDuration(j4);
        if (z3) {
            j5 = 250;
        } else {
            j5 = 0;
        }
        ofFloat2.setStartDelay(j5);
        LinearInterpolator linearInterpolator = a.f1803a;
        ofFloat2.setInterpolator(t.a(z3, linearInterpolator));
        View[] viewArr = new View[1];
        viewArr[c3] = this.f7087j;
        ofFloat2.addUpdateListener(q.a(viewArr));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        if (z3) {
            j6 = 150;
        } else {
            j6 = 83;
        }
        ofFloat3.setDuration(j6);
        if (z3) {
            j7 = 75;
        } else {
            j7 = 0;
        }
        ofFloat3.setStartDelay(j7);
        ofFloat3.setInterpolator(t.a(z3, linearInterpolator));
        View view = this.f7088k;
        TouchObserverFrameLayout touchObserverFrameLayout = this.f7089l;
        View[] viewArr2 = new View[2];
        viewArr2[c3] = view;
        viewArr2[1] = touchObserverFrameLayout;
        ofFloat3.addUpdateListener(q.a(viewArr2));
        float[] fArr = new float[2];
        fArr[c3] = (((float) touchObserverFrameLayout.getHeight()) * 0.050000012f) / 2.0f;
        fArr[1] = f2;
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr);
        AnimatorSet animatorSet4 = animatorSet;
        if (z3) {
            j8 = 300;
        } else {
            j8 = 250;
        }
        ofFloat4.setDuration(j8);
        ofFloat4.setInterpolator(t.a(z3, bVar));
        View[] viewArr3 = new View[1];
        viewArr3[c3] = view;
        ofFloat4.addUpdateListener(q.b(viewArr3));
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(new float[]{0.95f, 1.0f});
        if (z3) {
            j9 = 300;
        } else {
            j9 = 250;
        }
        ofFloat5.setDuration(j9);
        ofFloat5.setInterpolator(t.a(z3, bVar));
        View[] viewArr4 = new View[1];
        viewArr4[c3] = touchObserverFrameLayout;
        ofFloat5.addUpdateListener(new q((p) new A1.G(6), viewArr4));
        Animator[] animatorArr = new Animator[3];
        animatorArr[c3] = ofFloat3;
        animatorArr[1] = ofFloat4;
        animatorArr[2] = ofFloat5;
        animatorSet3.playTogether(animatorArr);
        AnimatorSet i2 = i(z3, false, this.f7082d);
        Toolbar toolbar = this.f7085g;
        AnimatorSet i3 = i(z3, false, toolbar);
        ValueAnimator ofFloat6 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        Toolbar toolbar2 = toolbar;
        if (z3) {
            j10 = 300;
        } else {
            j10 = 250;
        }
        ofFloat6.setDuration(j10);
        ofFloat6.setInterpolator(t.a(z3, bVar));
        if (searchView.f4757w) {
            ofFloat6.addUpdateListener(new C0623k(G.b(toolbar2), G.b(this.f7084f)));
        }
        Animator[] animatorArr2 = {ofFloat, ofObject, ofFloat2, animatorSet3, i2, i3, ofFloat6, i(z3, true, this.f7086i), i(z3, true, this.h)};
        AnimatorSet animatorSet5 = animatorSet4;
        animatorSet5.playTogether(animatorArr2);
        animatorSet5.addListener(new r(this, z3));
        return animatorSet5;
    }

    public final int e(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        if (M.c(this.f7092o)) {
            return this.f7092o.getLeft() - marginEnd;
        }
        return (this.f7092o.getRight() - this.f7079a.getWidth()) + marginEnd;
    }

    public final int f(View view) {
        int marginStart = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginStart();
        SearchBar searchBar = this.f7092o;
        Method method = C0167x0.f1675a;
        int paddingStart = searchBar.getPaddingStart();
        if (M.c(this.f7092o)) {
            return ((this.f7092o.getWidth() - this.f7092o.getRight()) + marginStart) - paddingStart;
        }
        return (this.f7092o.getLeft() - marginStart) + paddingStart;
    }

    public void finishBackProgress() {
        this.f7090m.finishBackProgress(j().getTotalDuration(), this.f7092o);
        if (this.f7091n != null) {
            c(false).start();
            this.f7091n.resume();
        }
        this.f7091n = null;
    }

    public final int g() {
        FrameLayout frameLayout = this.f7083e;
        int top = frameLayout.getTop();
        return ((this.f7092o.getBottom() + this.f7092o.getTop()) / 2) - ((frameLayout.getBottom() + top) / 2);
    }

    public final AnimatorSet h(boolean z2) {
        long j2;
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f7081c;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) clippableRoundedCornerLayout.getHeight(), 0.0f});
        ofFloat.addUpdateListener(q.b(clippableRoundedCornerLayout));
        animatorSet.playTogether(new Animator[]{ofFloat});
        b(animatorSet);
        animatorSet.setInterpolator(t.a(z2, a.f1804b));
        if (z2) {
            j2 = 350;
        } else {
            j2 = 300;
        }
        animatorSet.setDuration(j2);
        return animatorSet;
    }

    public final AnimatorSet i(boolean z2, boolean z3, View view) {
        int i2;
        long j2;
        if (z3) {
            i2 = f(view);
        } else {
            i2 = e(view);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) i2, 0.0f});
        ofFloat.addUpdateListener(new q((p) new A1.G(4), view));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{(float) g(), 0.0f});
        ofFloat2.addUpdateListener(q.b(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        if (z2) {
            j2 = 300;
        } else {
            j2 = 250;
        }
        animatorSet.setDuration(j2);
        animatorSet.setInterpolator(t.a(z2, a.f1804b));
        return animatorSet;
    }

    public final AnimatorSet j() {
        SearchBar searchBar = this.f7092o;
        SearchView searchView = this.f7079a;
        if (searchBar != null) {
            if (searchView.b()) {
                searchView.clearFocusAndHideKeyboard();
            }
            AnimatorSet d3 = d(false);
            d3.addListener(new o(this));
            d3.start();
            return d3;
        }
        if (searchView.b()) {
            searchView.clearFocusAndHideKeyboard();
        }
        AnimatorSet h2 = h(false);
        h2.addListener(new q(this));
        h2.start();
        return h2;
    }

    public void updateBackProgress(C0231b bVar) {
        if (bVar.f2186c > 0.0f) {
            SearchBar searchBar = this.f7092o;
            this.f7090m.updateBackProgress(bVar, searchBar, searchBar.getCornerSize());
            AnimatorSet animatorSet = this.f7091n;
            if (animatorSet == null) {
                SearchView searchView = this.f7079a;
                if (searchView.b()) {
                    searchView.clearFocusAndHideKeyboard();
                }
                if (searchView.f4756v) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    b(animatorSet2);
                    animatorSet2.setDuration(250);
                    animatorSet2.setInterpolator(t.a(false, a.f1804b));
                    this.f7091n = animatorSet2;
                    animatorSet2.start();
                    this.f7091n.pause();
                    return;
                }
                return;
            }
            animatorSet.setCurrentPlayTime((long) (bVar.f2186c * ((float) animatorSet.getDuration())));
        }
    }
}
