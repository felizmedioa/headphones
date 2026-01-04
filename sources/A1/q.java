package A1;

import S.C0167x0;
import T.d;
import T.h;
import W0.a;
import Y1.H;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.syrstore.buds3prosamsung.R;

public final class q extends w {

    /* renamed from: e  reason: collision with root package name */
    public final int f161e;

    /* renamed from: f  reason: collision with root package name */
    public final int f162f;

    /* renamed from: g  reason: collision with root package name */
    public final TimeInterpolator f163g;
    public AutoCompleteTextView h;

    /* renamed from: i  reason: collision with root package name */
    public final C0016a f164i = new C0016a(1, this);

    /* renamed from: j  reason: collision with root package name */
    public final C0017b f165j = new C0017b(this, 1);

    /* renamed from: k  reason: collision with root package name */
    public final C0030o f166k = new C0030o(0, this);

    /* renamed from: l  reason: collision with root package name */
    public boolean f167l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f168m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f169n;

    /* renamed from: o  reason: collision with root package name */
    public long f170o = Long.MAX_VALUE;

    /* renamed from: p  reason: collision with root package name */
    public AccessibilityManager f171p;

    /* renamed from: q  reason: collision with root package name */
    public ValueAnimator f172q;

    /* renamed from: r  reason: collision with root package name */
    public ValueAnimator f173r;

    public q(v vVar) {
        super(vVar);
        this.f162f = H.H(vVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f161e = H.H(vVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f163g = H.I(vVar.getContext(), R.attr.motionEasingLinearInterpolator, a.f1803a);
    }

    public void afterEditTextChanged(Editable editable) {
        if (this.f171p.isTouchExplorationEnabled() && H.y(this.h) && !this.f205d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new C0019d(1, this));
    }

    public final int b() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    public final int c() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    public final View.OnFocusChangeListener d() {
        return this.f165j;
    }

    public final View.OnClickListener e() {
        return this.f164i;
    }

    public final d g() {
        return this.f166k;
    }

    public final boolean h(int i2) {
        if (i2 != 0) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        return this.f167l;
    }

    public final boolean k() {
        return this.f169n;
    }

    public final void n() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        TimeInterpolator timeInterpolator = this.f163g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration((long) this.f162f);
        ofFloat.addUpdateListener(new C0027l(0, this));
        this.f173r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration((long) this.f161e);
        ofFloat2.addUpdateListener(new C0027l(0, this));
        this.f172q = ofFloat2;
        ofFloat2.addListener(new p(this));
        this.f171p = (AccessibilityManager) this.f204c.getSystemService("accessibility");
    }

    public final void o() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener((View.OnTouchListener) null);
            this.h.setOnDismissListener((AutoCompleteTextView.OnDismissListener) null);
        }
    }

    public void onEditTextAttached(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            this.h = autoCompleteTextView;
            autoCompleteTextView.setOnTouchListener(new C0028m(0, this));
            this.h.setOnDismissListener(new C0029n(this));
            this.h.setThreshold(0);
            TextInputLayout textInputLayout = this.f202a;
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!H.y(editText) && this.f171p.isTouchExplorationEnabled()) {
                C0167x0.setImportantForAccessibility(this.f205d, 2);
            }
            textInputLayout.setEndIconVisible(true);
            return;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        boolean z2;
        if (!H.y(this.h)) {
            hVar.setClassName(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            z2 = hVar.f1698a.isShowingHintText();
        } else {
            z2 = hVar.c(4);
        }
        if (z2) {
            hVar.setHintText((CharSequence) null);
        }
    }

    @SuppressLint({"WrongConstant"})
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        boolean z2;
        if (this.f171p.isEnabled() && !H.y(this.h)) {
            if ((accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f169n && !this.h.isPopupShowing()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (accessibilityEvent.getEventType() == 1 || z2) {
                q();
                this.f168m = true;
                this.f170o = System.currentTimeMillis();
            }
        }
    }

    public final void p(boolean z2) {
        if (this.f169n != z2) {
            this.f169n = z2;
            this.f173r.cancel();
            this.f172q.start();
        }
    }

    public final void q() {
        boolean z2;
        if (this.h != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.f170o;
            if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.f168m = false;
            }
            if (!this.f168m) {
                p(!this.f169n);
                if (this.f169n) {
                    this.h.requestFocus();
                    this.h.showDropDown();
                    return;
                }
                this.h.dismissDropDown();
                return;
            }
            this.f168m = false;
        }
    }
}
