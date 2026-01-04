package A1;

import S.C0167x0;
import W0.a;
import W0.b;
import Y1.H;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.d;
import com.google.android.material.textfield.TextInputLayout;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import n.C0564m0;

public final class z {

    /* renamed from: A  reason: collision with root package name */
    public ColorStateList f212A;

    /* renamed from: B  reason: collision with root package name */
    public Typeface f213B;

    /* renamed from: a  reason: collision with root package name */
    public final int f214a;

    /* renamed from: b  reason: collision with root package name */
    public final int f215b;

    /* renamed from: c  reason: collision with root package name */
    public final int f216c;

    /* renamed from: d  reason: collision with root package name */
    public final TimeInterpolator f217d;

    /* renamed from: e  reason: collision with root package name */
    public final TimeInterpolator f218e;

    /* renamed from: f  reason: collision with root package name */
    public final TimeInterpolator f219f;

    /* renamed from: g  reason: collision with root package name */
    public final Context f220g;
    public final TextInputLayout h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f221i;

    /* renamed from: j  reason: collision with root package name */
    public int f222j;

    /* renamed from: k  reason: collision with root package name */
    public FrameLayout f223k;

    /* renamed from: l  reason: collision with root package name */
    public AnimatorSet f224l;

    /* renamed from: m  reason: collision with root package name */
    public final float f225m;

    /* renamed from: n  reason: collision with root package name */
    public int f226n;

    /* renamed from: o  reason: collision with root package name */
    public int f227o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f228p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f229q;

    /* renamed from: r  reason: collision with root package name */
    public C0564m0 f230r;

    /* renamed from: s  reason: collision with root package name */
    public CharSequence f231s;

    /* renamed from: t  reason: collision with root package name */
    public int f232t;

    /* renamed from: u  reason: collision with root package name */
    public int f233u;

    /* renamed from: v  reason: collision with root package name */
    public ColorStateList f234v;

    /* renamed from: w  reason: collision with root package name */
    public CharSequence f235w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f236x;

    /* renamed from: y  reason: collision with root package name */
    public C0564m0 f237y;

    /* renamed from: z  reason: collision with root package name */
    public int f238z;

    public z(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f220g = context;
        this.h = textInputLayout;
        this.f225m = (float) context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f214a = H.H(context, R.attr.motionDurationShort4, 217);
        this.f215b = H.H(context, R.attr.motionDurationMedium4, 167);
        this.f216c = H.H(context, R.attr.motionDurationShort4, 167);
        this.f217d = H.I(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, a.f1806d);
        LinearInterpolator linearInterpolator = a.f1803a;
        this.f218e = H.I(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f219f = H.I(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(C0564m0 m0Var, int i2) {
        if (this.f221i == null && this.f223k == null) {
            Context context = this.f220g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f221i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f221i;
            TextInputLayout textInputLayout = this.h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f223k = new FrameLayout(context);
            this.f221i.addView(this.f223k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i2 == 0 || i2 == 1) {
            this.f223k.setVisibility(0);
            this.f223k.addView(m0Var);
        } else {
            this.f221i.addView(m0Var, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f221i.setVisibility(0);
        this.f222j++;
    }

    public final void b() {
        if (this.f221i != null) {
            TextInputLayout textInputLayout = this.h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f220g;
                boolean I2 = d.I(context);
                LinearLayout linearLayout = this.f221i;
                Method method = C0167x0.f1675a;
                int paddingStart = editText.getPaddingStart();
                if (I2) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (I2) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (I2) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                C0167x0.setPaddingRelative(linearLayout, paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f224l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z2, C0564m0 m0Var, int i2, int i3, int i4) {
        boolean z3;
        float f2;
        long j2;
        TimeInterpolator timeInterpolator;
        if (m0Var != null && z2) {
            if (i2 == i4 || i2 == i3) {
                if (i4 == i2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m0Var, View.ALPHA, new float[]{f2});
                int i5 = this.f216c;
                if (z3) {
                    j2 = (long) this.f215b;
                } else {
                    j2 = (long) i5;
                }
                ofFloat.setDuration(j2);
                if (z3) {
                    timeInterpolator = this.f218e;
                } else {
                    timeInterpolator = this.f219f;
                }
                ofFloat.setInterpolator(timeInterpolator);
                if (i2 == i4 && i3 != 0) {
                    ofFloat.setStartDelay((long) i5);
                }
                arrayList.add(ofFloat);
                if (i4 == i2 && i3 != 0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(m0Var, View.TRANSLATION_Y, new float[]{-this.f225m, 0.0f});
                    ofFloat2.setDuration((long) this.f214a);
                    ofFloat2.setInterpolator(this.f217d);
                    ofFloat2.setStartDelay((long) i5);
                    arrayList.add(ofFloat2);
                }
            }
        }
    }

    public final TextView e(int i2) {
        if (i2 == 1) {
            return this.f230r;
        }
        if (i2 != 2) {
            return null;
        }
        return this.f237y;
    }

    public final void f() {
        this.f228p = null;
        c();
        if (this.f226n == 1) {
            if (!this.f236x || TextUtils.isEmpty(this.f235w)) {
                this.f227o = 0;
            } else {
                this.f227o = 2;
            }
        }
        i(this.f226n, this.f227o, h(this.f230r, ""));
    }

    public final void g(C0564m0 m0Var, int i2) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f221i;
        if (linearLayout != null) {
            if ((i2 == 0 || i2 == 1) && (frameLayout = this.f223k) != null) {
                frameLayout.removeView(m0Var);
            } else {
                linearLayout.removeView(m0Var);
            }
            int i3 = this.f222j - 1;
            this.f222j = i3;
            LinearLayout linearLayout2 = this.f221i;
            if (i3 == 0) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    public final boolean h(C0564m0 m0Var, CharSequence charSequence) {
        Method method = C0167x0.f1675a;
        TextInputLayout textInputLayout = this.h;
        if (!textInputLayout.isLaidOut() || !textInputLayout.isEnabled()) {
            return false;
        }
        if (this.f227o != this.f226n || m0Var == null || !TextUtils.equals(m0Var.getText(), charSequence)) {
            return true;
        }
        return false;
    }

    public final void i(int i2, int i3, boolean z2) {
        TextView e2;
        TextView e3;
        if (i2 != i3) {
            if (z2) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f224l = animatorSet;
                ArrayList arrayList = new ArrayList();
                int i4 = i2;
                int i5 = i3;
                d(arrayList, this.f236x, this.f237y, 2, i4, i5);
                d(arrayList, this.f229q, this.f230r, 1, i4, i5);
                b.playTogether(animatorSet, arrayList);
                int i6 = i3;
                animatorSet.addListener(new x(this, i6, e(i2), i2, e(i3)));
                animatorSet.start();
            } else if (i2 != i3) {
                if (!(i3 == 0 || (e3 = e(i3)) == null)) {
                    e3.setVisibility(0);
                    e3.setAlpha(1.0f);
                }
                if (!(i2 == 0 || (e2 = e(i2)) == null)) {
                    e2.setVisibility(4);
                    if (i2 == 1) {
                        e2.setText((CharSequence) null);
                    }
                }
                this.f226n = i3;
            }
            TextInputLayout textInputLayout = this.h;
            textInputLayout.r();
            textInputLayout.u(z2, false);
            textInputLayout.x();
        }
    }
}
