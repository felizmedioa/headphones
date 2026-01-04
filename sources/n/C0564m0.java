package n;

import K.i;
import Q.g;
import Q.h;
import S.C0126c0;
import X.c;
import Y.C;
import Y.C0175d;
import Y.G;
import Y1.H;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: n.m0  reason: case insensitive filesystem */
public class C0564m0 extends TextView implements C0126c0, G, C0175d, H0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0582t f6168a;

    /* renamed from: b  reason: collision with root package name */
    public final C0549h0 f6169b;

    /* renamed from: c  reason: collision with root package name */
    public final C0528a0 f6170c;

    /* renamed from: d  reason: collision with root package name */
    public B f6171d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6172e;

    /* renamed from: f  reason: collision with root package name */
    public C0555j0 f6173f;

    /* renamed from: g  reason: collision with root package name */
    public Future f6174g;

    public C0564m0(Context context) {
        this(context, (AttributeSet) null);
    }

    private B getEmojiTextViewHelper() {
        if (this.f6171d == null) {
            this.f6171d = new B(this);
        }
        return this.f6171d;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f6168a;
        if (tVar != null) {
            tVar.a();
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public int getAutoSizeMaxTextSize() {
        if (R1.f6032c) {
            return super.getAutoSizeMaxTextSize();
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            return Math.round(h0Var.f6150i.f6191e);
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (R1.f6032c) {
            return super.getAutoSizeMinTextSize();
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            return Math.round(h0Var.f6150i.f6190d);
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (R1.f6032c) {
            return super.getAutoSizeStepGranularity();
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            return Math.round(h0Var.f6150i.f6189c);
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (R1.f6032c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            return h0Var.f6150i.f6192f;
        }
        return new int[0];
    }

    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (!R1.f6032c) {
            C0549h0 h0Var = this.f6169b;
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

    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public C0552i0 getSuperCaller() {
        if (this.f6173f == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                this.f6173f = new C0561l0(this);
            } else if (i2 >= 28) {
                this.f6173f = new C0558k0(this);
            } else if (i2 >= 26) {
                this.f6173f = new C0555j0(this);
            }
        }
        return this.f6173f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f6168a;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f6168a;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6169b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6169b.e();
    }

    public CharSequence getText() {
        j();
        return super.getText();
    }

    public TextClassifier getTextClassifier() {
        C0528a0 a0Var;
        if (Build.VERSION.SDK_INT >= 28 || (a0Var = this.f6170c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = a0Var.f6096b;
        if (textClassifier == null) {
            return Z.a(a0Var.f6095a);
        }
        return textClassifier;
    }

    public g getTextMetricsParamsCompat() {
        return C.a(this);
    }

    public final void j() {
        Future future = this.f6174g;
        if (future != null) {
            try {
                this.f6174g = null;
                if (future.get() == null) {
                    C.setPrecomputedText(this, (h) null);
                    return;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f6169b.getClass();
        if (Build.VERSION.SDK_INT < 30 && onCreateInputConnection != null) {
            c.setInitialSurroundingText(editorInfo, getText());
        }
        H.E(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30 && i2 < 33 && onCheckIsTextEditor()) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null && !R1.f6032c) {
            h0Var.f6150i.a();
        }
    }

    public void onMeasure(int i2, int i3) {
        j();
        super.onMeasure(i2, i3);
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        C0549h0 h0Var = this.f6169b;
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
            ((C0555j0) getSuperCaller()).setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
            return;
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.h(i2, i3, i4, i5);
        }
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (R1.f6032c) {
            ((C0555j0) getSuperCaller()).setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
            return;
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.i(iArr, i2);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (R1.f6032c) {
            ((C0555j0) getSuperCaller()).setAutoSizeTextTypeWithDefaults(i2);
            return;
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.j(i2);
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f6168a;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f6168a;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.b();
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

    public void setFirstBaselineToTopHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().setFirstBaselineToTopHeight(i2);
        } else {
            C.setFirstBaselineToTopHeight(this, i2);
        }
    }

    public void setLastBaselineToBottomHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().setLastBaselineToBottomHeight(i2);
        } else {
            C.setLastBaselineToBottomHeight(this, i2);
        }
    }

    public void setLineHeight(int i2) {
        C.setLineHeight(this, i2);
    }

    public void setPrecomputedText(h hVar) {
        C.setPrecomputedText(this, hVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f6168a;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f6168a;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0549h0 h0Var = this.f6169b;
        h0Var.k(colorStateList);
        h0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0549h0 h0Var = this.f6169b;
        h0Var.l(mode);
        h0Var.b();
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.g(context, i2);
        }
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        C0528a0 a0Var;
        if (Build.VERSION.SDK_INT >= 28 || (a0Var = this.f6170c) == null) {
            ((C0555j0) getSuperCaller()).setTextClassifier(textClassifier);
        } else {
            a0Var.setTextClassifier(textClassifier);
        }
    }

    public void setTextFuture(Future<h> future) {
        this.f6174g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(g gVar) {
        C.setTextMetricsParams(this, gVar);
    }

    public void setTextSize(int i2, float f2) {
        boolean z2 = R1.f6032c;
        if (z2) {
            super.setTextSize(i2, f2);
            return;
        }
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null && !z2) {
            C0581s0 s0Var = h0Var.f6150i;
            if (!s0Var.f()) {
                s0Var.g(i2, f2);
            }
        }
    }

    public void setTypeface(Typeface typeface, int i2) {
        Typeface typeface2;
        if (!this.f6172e) {
            if (typeface == null || i2 <= 0) {
                typeface2 = null;
            } else {
                Context context = getContext();
                H h = i.f1204a;
                if (context != null) {
                    typeface2 = Typeface.create(typeface, i2);
                } else {
                    throw new IllegalArgumentException("Context cannot be null");
                }
            }
            this.f6172e = true;
            if (typeface2 != null) {
                typeface = typeface2;
            }
            try {
                super.setTypeface(typeface, i2);
            } finally {
                this.f6172e = false;
            }
        }
    }

    public C0564m0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public void setLineHeight(int i2, float f2) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().setLineHeight(i2, f2);
        } else {
            C.setLineHeight(this, i2, f2);
        }
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.Object, n.a0] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0564m0(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        x1.a(context);
        this.f6172e = false;
        this.f6173f = null;
        w1.checkAppCompatTheme(this, getContext());
        C0582t tVar = new C0582t(this);
        this.f6168a = tVar;
        tVar.d(attributeSet, i2);
        C0549h0 h0Var = new C0549h0(this);
        this.f6169b = h0Var;
        h0Var.f(attributeSet, i2);
        h0Var.b();
        ? obj = new Object();
        obj.f6095a = this;
        this.f6170c = obj;
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable q2 = i2 != 0 ? H.q(context, i2) : null;
        Drawable q3 = i3 != 0 ? H.q(context, i3) : null;
        Drawable q4 = i4 != 0 ? H.q(context, i4) : null;
        if (i5 != 0) {
            drawable = H.q(context, i5);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(q2, q3, q4, drawable);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable q2 = i2 != 0 ? H.q(context, i2) : null;
        Drawable q3 = i3 != 0 ? H.q(context, i3) : null;
        Drawable q4 = i4 != 0 ? H.q(context, i4) : null;
        if (i5 != 0) {
            drawable = H.q(context, i5);
        }
        setCompoundDrawablesWithIntrinsicBounds(q2, q3, q4, drawable);
        C0549h0 h0Var = this.f6169b;
        if (h0Var != null) {
            h0Var.b();
        }
    }
}
