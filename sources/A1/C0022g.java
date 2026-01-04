package A1;

import W0.a;
import Y1.H;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.syrstore.buds3prosamsung.R;

/* renamed from: A1.g  reason: case insensitive filesystem */
public final class C0022g extends w {

    /* renamed from: e  reason: collision with root package name */
    public final int f141e;

    /* renamed from: f  reason: collision with root package name */
    public final int f142f;

    /* renamed from: g  reason: collision with root package name */
    public final TimeInterpolator f143g;
    public final TimeInterpolator h;

    /* renamed from: i  reason: collision with root package name */
    public EditText f144i;

    /* renamed from: j  reason: collision with root package name */
    public final C0016a f145j = new C0016a(0, this);

    /* renamed from: k  reason: collision with root package name */
    public final C0017b f146k = new C0017b(this, 0);

    /* renamed from: l  reason: collision with root package name */
    public AnimatorSet f147l;

    /* renamed from: m  reason: collision with root package name */
    public ValueAnimator f148m;

    public C0022g(v vVar) {
        super(vVar);
        this.f141e = H.H(vVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f142f = H.H(vVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f143g = H.I(vVar.getContext(), R.attr.motionEasingLinearInterpolator, a.f1803a);
        this.h = H.I(vVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f1806d);
    }

    public final void afterEditTextChanged(Editable editable) {
        if (this.f203b.f195p == null) {
            p(q());
        }
    }

    public final int b() {
        return R.string.clear_text_end_icon_content_description;
    }

    public final int c() {
        return R.drawable.mtrl_ic_cancel;
    }

    public final View.OnFocusChangeListener d() {
        return this.f146k;
    }

    public final View.OnClickListener e() {
        return this.f145j;
    }

    public final View.OnFocusChangeListener f() {
        return this.f146k;
    }

    public final void l(boolean z2) {
        if (this.f203b.f195p != null) {
            p(z2);
        }
    }

    public final void n() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.8f, 1.0f});
        ofFloat.setInterpolator(this.h);
        ofFloat.setDuration((long) this.f142f);
        ofFloat.addUpdateListener(new C0018c(this, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        TimeInterpolator timeInterpolator = this.f143g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i2 = this.f141e;
        ofFloat2.setDuration((long) i2);
        ofFloat2.addUpdateListener(new C0018c(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f147l = animatorSet;
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        this.f147l.addListener(new C0020e(this));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration((long) i2);
        ofFloat3.addUpdateListener(new C0018c(this, 0));
        this.f148m = ofFloat3;
        ofFloat3.addListener(new C0021f(this));
    }

    public final void o() {
        EditText editText = this.f144i;
        if (editText != null) {
            editText.post(new C0019d(0, this));
        }
    }

    public void onEditTextAttached(EditText editText) {
        this.f144i = editText;
        this.f202a.setEndIconVisible(q());
    }

    public final void p(boolean z2) {
        boolean z3;
        if (this.f203b.d() == z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && !this.f147l.isRunning()) {
            this.f148m.cancel();
            this.f147l.start();
            if (z3) {
                this.f147l.end();
            }
        } else if (!z2) {
            this.f147l.cancel();
            this.f148m.start();
            if (z3) {
                this.f148m.end();
            }
        }
    }

    public final boolean q() {
        EditText editText = this.f144i;
        if (editText == null) {
            return false;
        }
        if ((editText.hasFocus() || this.f205d.hasFocus()) && this.f144i.getText().length() > 0) {
            return true;
        }
        return false;
    }
}
