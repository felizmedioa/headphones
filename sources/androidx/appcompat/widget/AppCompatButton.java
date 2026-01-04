package androidx.appcompat.widget;

import S.C0126c0;
import Y.C;
import Y.C0175d;
import Y.G;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.syrstore.buds3prosamsung.R;
import n.B;
import n.C0549h0;
import n.C0581s0;
import n.C0582t;
import n.H0;
import n.R1;
import n.w1;
import n.x1;

public class AppCompatButton extends Button implements C0126c0, C0175d, G, H0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0582t f2381a;

    /* renamed from: b  reason: collision with root package name */
    public final C0549h0 f2382b;

    /* renamed from: c  reason: collision with root package name */
    public B f2383c;

    public AppCompatButton(Context context) {
        this(context, (AttributeSet) null);
    }

    private B getEmojiTextViewHelper() {
        if (this.f2383c == null) {
            this.f2383c = new B(this);
        }
        return this.f2383c;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f2381a;
        if (tVar != null) {
            tVar.a();
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public int getAutoSizeMaxTextSize() {
        if (R1.f6032c) {
            return super.getAutoSizeMaxTextSize();
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            return Math.round(h0Var.f6150i.f6191e);
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (R1.f6032c) {
            return super.getAutoSizeMinTextSize();
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            return Math.round(h0Var.f6150i.f6190d);
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (R1.f6032c) {
            return super.getAutoSizeStepGranularity();
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            return Math.round(h0Var.f6150i.f6189c);
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (R1.f6032c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            return h0Var.f6150i.f6192f;
        }
        return new int[0];
    }

    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (!R1.f6032c) {
            C0549h0 h0Var = this.f2382b;
            if (h0Var != null) {
                return h0Var.f6150i.f6187a;
            }
            return 0;
        } else if (super.getAutoSizeTextType() == 1) {
            return 1;
        } else {
            return 0;
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C.b(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f2381a;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f2381a;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2382b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2382b.e();
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null && !R1.f6032c) {
            h0Var.f6150i.a();
        }
    }

    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null && !R1.f6032c) {
            C0581s0 s0Var = h0Var.f6150i;
            if (s0Var.f()) {
                s0Var.a();
            }
        }
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        if (R1.f6032c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
            return;
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            h0Var.h(i2, i3, i4, i5);
        }
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (R1.f6032c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
            return;
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            h0Var.i(iArr, i2);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (R1.f6032c) {
            super.setAutoSizeTextTypeWithDefaults(i2);
            return;
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            h0Var.j(i2);
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f2381a;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f2381a;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C.c(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().d(z2);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z2) {
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            h0Var.f6143a.setAllCaps(z2);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f2381a;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f2381a;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0549h0 h0Var = this.f2382b;
        h0Var.k(colorStateList);
        h0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0549h0 h0Var = this.f2382b;
        h0Var.l(mode);
        h0Var.b();
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null) {
            h0Var.g(context, i2);
        }
    }

    public void setTextSize(int i2, float f2) {
        boolean z2 = R1.f6032c;
        if (z2) {
            super.setTextSize(i2, f2);
            return;
        }
        C0549h0 h0Var = this.f2382b;
        if (h0Var != null && !z2) {
            C0581s0 s0Var = h0Var.f6150i;
            if (!s0Var.f()) {
                s0Var.g(i2, f2);
            }
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        x1.a(context);
        w1.checkAppCompatTheme(this, getContext());
        C0582t tVar = new C0582t(this);
        this.f2381a = tVar;
        tVar.d(attributeSet, i2);
        C0549h0 h0Var = new C0549h0(this);
        this.f2382b = h0Var;
        h0Var.f(attributeSet, i2);
        h0Var.b();
        getEmojiTextViewHelper().b(attributeSet, i2);
    }
}
