package n;

import S.C0126c0;
import Y.C;
import Y.G;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.syrstore.buds3prosamsung.R;
import d0.C0386a;

/* renamed from: n.s  reason: case insensitive filesystem */
public class C0580s extends AutoCompleteTextView implements C0126c0, H0, G {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f6181d = {16843126};

    /* renamed from: a  reason: collision with root package name */
    public final C0582t f6182a;

    /* renamed from: b  reason: collision with root package name */
    public final C0549h0 f6183b;

    /* renamed from: c  reason: collision with root package name */
    public final I f6184c;

    public C0580s(Context context) {
        this(context, (AttributeSet) null);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f6182a;
        if (tVar != null) {
            tVar.a();
        }
        C0549h0 h0Var = this.f6183b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C.b(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f6182a;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f6182a;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6183b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6183b.e();
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        H.E(onCreateInputConnection, editorInfo, this);
        return this.f6184c.c(onCreateInputConnection, editorInfo);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f6182a;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f6182a;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6183b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6183b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C.c(this, callback));
    }

    public void setDropDownBackgroundResource(int i2) {
        setDropDownBackgroundDrawable(H.q(getContext(), i2));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        ((C0386a) this.f6184c.f5977c).setEnabled(z2);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f6184c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f6182a;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f6182a;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0549h0 h0Var = this.f6183b;
        h0Var.k(colorStateList);
        h0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0549h0 h0Var = this.f6183b;
        h0Var.l(mode);
        h0Var.b();
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0549h0 h0Var = this.f6183b;
        if (h0Var != null) {
            h0Var.g(context, i2);
        }
    }

    public C0580s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0580s(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        x1.a(context);
        w1.checkAppCompatTheme(this, getContext());
        A1 e2 = A1.e(getContext(), attributeSet, f6181d, i2, 0);
        if (e2.f5931b.hasValue(0)) {
            setDropDownBackgroundDrawable(e2.b(0));
        }
        e2.recycle();
        C0582t tVar = new C0582t(this);
        this.f6182a = tVar;
        tVar.d(attributeSet, i2);
        C0549h0 h0Var = new C0549h0(this);
        this.f6183b = h0Var;
        h0Var.f(attributeSet, i2);
        h0Var.b();
        I i3 = new I((EditText) this);
        this.f6184c = i3;
        i3.b(attributeSet, i2);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener a3 = i3.a(keyListener);
            if (a3 != keyListener) {
                super.setKeyListener(a3);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        }
    }
}
