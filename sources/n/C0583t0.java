package n;

import S.C0126c0;
import Y.G;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* renamed from: n.t0  reason: case insensitive filesystem */
public class C0583t0 extends ToggleButton implements C0126c0, H0, G {

    /* renamed from: a  reason: collision with root package name */
    public final C0582t f6203a;

    /* renamed from: b  reason: collision with root package name */
    public final C0549h0 f6204b;

    /* renamed from: c  reason: collision with root package name */
    public B f6205c;

    public C0583t0(Context context) {
        this(context, (AttributeSet) null);
    }

    private B getEmojiTextViewHelper() {
        if (this.f6205c == null) {
            this.f6205c = new B(this);
        }
        return this.f6205c;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f6203a;
        if (tVar != null) {
            tVar.a();
        }
        C0549h0 h0Var = this.f6204b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f6203a;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f6203a;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6204b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6204b.e();
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f6203a;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f6203a;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6204b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6204b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().d(z2);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f6203a;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f6203a;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0549h0 h0Var = this.f6204b;
        h0Var.k(colorStateList);
        h0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0549h0 h0Var = this.f6204b;
        h0Var.l(mode);
        h0Var.b();
    }

    public C0583t0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842827);
    }

    public C0583t0(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        w1.checkAppCompatTheme(this, getContext());
        C0582t tVar = new C0582t(this);
        this.f6203a = tVar;
        tVar.d(attributeSet, i2);
        C0549h0 h0Var = new C0549h0(this);
        this.f6204b = h0Var;
        h0Var.f(attributeSet, i2);
        getEmojiTextViewHelper().b(attributeSet, i2);
    }
}
