package n;

import S.C0126c0;
import Y.F;
import Y.G;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.syrstore.buds3prosamsung.R;

/* renamed from: n.u  reason: case insensitive filesystem */
public class C0584u extends CheckBox implements F, C0126c0, H0, G {

    /* renamed from: a  reason: collision with root package name */
    public final C0588w f6226a;

    /* renamed from: b  reason: collision with root package name */
    public final C0582t f6227b;

    /* renamed from: c  reason: collision with root package name */
    public final C0549h0 f6228c;

    /* renamed from: d  reason: collision with root package name */
    public B f6229d;

    public C0584u(Context context) {
        this(context, (AttributeSet) null);
    }

    private B getEmojiTextViewHelper() {
        if (this.f6229d == null) {
            this.f6229d = new B(this);
        }
        return this.f6229d;
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f6227b;
        if (tVar != null) {
            tVar.a();
        }
        C0549h0 h0Var = this.f6228c;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f6227b;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f6227b;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C0588w wVar = this.f6226a;
        if (wVar != null) {
            return wVar.f6235a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0588w wVar = this.f6226a;
        if (wVar != null) {
            return wVar.f6236b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6228c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6228c.e();
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f6227b;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f6227b;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0588w wVar = this.f6226a;
        if (wVar == null) {
            return;
        }
        if (wVar.f6239e) {
            wVar.f6239e = false;
            return;
        }
        wVar.f6239e = true;
        wVar.a();
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6228c;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6228c;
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
        C0582t tVar = this.f6227b;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f6227b;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0588w wVar = this.f6226a;
        if (wVar != null) {
            wVar.f6235a = colorStateList;
            wVar.f6237c = true;
            wVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0588w wVar = this.f6226a;
        if (wVar != null) {
            wVar.f6236b = mode;
            wVar.f6238d = true;
            wVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0549h0 h0Var = this.f6228c;
        h0Var.k(colorStateList);
        h0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0549h0 h0Var = this.f6228c;
        h0Var.l(mode);
        h0Var.b();
    }

    public C0584u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0584u(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        x1.a(context);
        w1.checkAppCompatTheme(this, getContext());
        C0588w wVar = new C0588w(this);
        this.f6226a = wVar;
        wVar.c(attributeSet, i2);
        C0582t tVar = new C0582t(this);
        this.f6227b = tVar;
        tVar.d(attributeSet, i2);
        C0549h0 h0Var = new C0549h0(this);
        this.f6228c = h0Var;
        h0Var.f(attributeSet, i2);
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    public void setButtonDrawable(int i2) {
        setButtonDrawable(H.q(getContext(), i2));
    }
}
