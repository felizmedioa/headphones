package A1;

import S.C0167x0;
import S.C0170z;
import Y.C;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.d;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import n.A1;
import n.C0564m0;
import o1.M;
import t1.b;
import t1.c;

public final class E extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f113a;

    /* renamed from: b  reason: collision with root package name */
    public final C0564m0 f114b;

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f115c;

    /* renamed from: d  reason: collision with root package name */
    public final CheckableImageButton f116d;

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f117e;

    /* renamed from: f  reason: collision with root package name */
    public PorterDuff.Mode f118f;

    /* renamed from: g  reason: collision with root package name */
    public int f119g;
    public ImageView.ScaleType h;

    /* renamed from: i  reason: collision with root package name */
    public View.OnLongClickListener f120i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f121j;

    public E(TextInputLayout textInputLayout, A1 a12) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.f113a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, this, false);
        this.f116d = checkableImageButton;
        if (Build.VERSION.SDK_INT <= 22) {
            int[] iArr = c.f6926a;
            checkableImageButton.setBackground(b.b(checkableImageButton.getContext(), (int) TypedValue.applyDimension(1, (float) 4, checkableImageButton.getContext().getResources().getDisplayMetrics())));
        }
        C0564m0 m0Var = new C0564m0(getContext());
        this.f114b = m0Var;
        if (d.I(getContext())) {
            C0170z.setMarginEnd((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.f120i;
        CharSequence charSequence = null;
        checkableImageButton.setOnClickListener((View.OnClickListener) null);
        d.V(checkableImageButton, onLongClickListener);
        this.f120i = null;
        checkableImageButton.setOnLongClickListener((View.OnLongClickListener) null);
        d.V(checkableImageButton, (View.OnLongClickListener) null);
        TypedArray typedArray = a12.f5931b;
        if (typedArray.hasValue(69)) {
            this.f117e = d.t(getContext(), a12, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f118f = M.d(typedArray.getInt(70, -1), (PorterDuff.Mode) null);
        }
        if (typedArray.hasValue(66)) {
            b(a12.b(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize >= 0) {
            if (dimensionPixelSize != this.f119g) {
                this.f119g = dimensionPixelSize;
                checkableImageButton.setMinimumWidth(dimensionPixelSize);
                checkableImageButton.setMinimumHeight(dimensionPixelSize);
            }
            if (typedArray.hasValue(68)) {
                ImageView.ScaleType l2 = d.l(typedArray.getInt(68, -1));
                this.h = l2;
                checkableImageButton.setScaleType(l2);
            }
            m0Var.setVisibility(8);
            m0Var.setId(R.id.textinput_prefix_text);
            m0Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            C0167x0.setAccessibilityLiveRegion(m0Var, 1);
            C.setTextAppearance(m0Var, typedArray.getResourceId(60, 0));
            if (typedArray.hasValue(61)) {
                m0Var.setTextColor(a12.a(61));
            }
            CharSequence text2 = typedArray.getText(59);
            this.f115c = !TextUtils.isEmpty(text2) ? text2 : charSequence;
            m0Var.setText(text2);
            e();
            addView(checkableImageButton);
            addView(m0Var);
            return;
        }
        throw new IllegalArgumentException("startIconSize cannot be less than 0");
    }

    public final int a() {
        int i2;
        CheckableImageButton checkableImageButton = this.f116d;
        if (checkableImageButton.getVisibility() == 0) {
            i2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            i2 = 0;
        }
        Method method = C0167x0.f1675a;
        return this.f114b.getPaddingStart() + getPaddingStart() + i2;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f116d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f117e;
            PorterDuff.Mode mode = this.f118f;
            TextInputLayout textInputLayout = this.f113a;
            d.c(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            d.U(textInputLayout, checkableImageButton, this.f117e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f120i;
        checkableImageButton.setOnClickListener((View.OnClickListener) null);
        d.V(checkableImageButton, onLongClickListener);
        this.f120i = null;
        checkableImageButton.setOnLongClickListener((View.OnLongClickListener) null);
        d.V(checkableImageButton, (View.OnLongClickListener) null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription((CharSequence) null);
        }
    }

    public final void c(boolean z2) {
        boolean z3;
        CheckableImageButton checkableImageButton = this.f116d;
        int i2 = 0;
        if (checkableImageButton.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 != z2) {
            if (!z2) {
                i2 = 8;
            }
            checkableImageButton.setVisibility(i2);
            d();
            e();
        }
    }

    public final void d() {
        int i2;
        EditText editText = this.f113a.f4830d;
        if (editText != null) {
            if (this.f116d.getVisibility() == 0) {
                i2 = 0;
            } else {
                Method method = C0167x0.f1675a;
                i2 = editText.getPaddingStart();
            }
            C0167x0.setPaddingRelative(this.f114b, i2, editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
        }
    }

    public final void e() {
        int i2;
        int i3 = 8;
        if (this.f115c == null || this.f121j) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        if (this.f116d.getVisibility() == 0 || i2 == 0) {
            i3 = 0;
        }
        setVisibility(i3);
        this.f114b.setVisibility(i2);
        this.f113a.q();
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        d();
    }
}
