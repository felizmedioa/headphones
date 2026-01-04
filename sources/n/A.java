package n;

import S.C0126c0;
import S.C0133g;
import S.C0137i;
import S.C0145m;
import S.C0167x0;
import S.U;
import Y.C;
import Y.D;
import Y.G;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.syrstore.buds3prosamsung.R;
import d0.C0386a;

public class A extends EditText implements C0126c0, U, H0, G {

    /* renamed from: a  reason: collision with root package name */
    public final C0582t f5924a;

    /* renamed from: b  reason: collision with root package name */
    public final C0549h0 f5925b;

    /* renamed from: c  reason: collision with root package name */
    public final C0528a0 f5926c;

    /* renamed from: d  reason: collision with root package name */
    public final D f5927d;

    /* renamed from: e  reason: collision with root package name */
    public final I f5928e;

    /* renamed from: f  reason: collision with root package name */
    public C0594z f5929f;

    public A(Context context) {
        this(context, (AttributeSet) null);
    }

    private C0594z getSuperCaller() {
        if (this.f5929f == null) {
            this.f5929f = new C0594z(this);
        }
        return this.f5929f;
    }

    public final C0145m a(C0145m mVar) {
        return this.f5927d.a(this, mVar);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0582t tVar = this.f5924a;
        if (tVar != null) {
            tVar.a();
        }
        C0549h0 h0Var = this.f5925b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C.b(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f5924a;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f5924a;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f5925b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f5925b.e();
    }

    public TextClassifier getTextClassifier() {
        C0528a0 a0Var;
        if (Build.VERSION.SDK_INT >= 28 || (a0Var = this.f5926c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = a0Var.f6096b;
        if (textClassifier == null) {
            return Z.a(a0Var.f6095a);
        }
        return textClassifier;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
        if (r1 != null) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005c, code lost:
        if (r1 != null) goto L_0x0045;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r6) {
        /*
            r5 = this;
            android.view.inputmethod.InputConnection r0 = super.onCreateInputConnection(r6)
            n.h0 r1 = r5.f5925b
            r1.getClass()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 >= r2) goto L_0x0018
            if (r0 == 0) goto L_0x0018
            java.lang.CharSequence r3 = r5.getText()
            X.c.setInitialSurroundingText(r6, r3)
        L_0x0018:
            Y1.H.E(r0, r6, r5)
            if (r0 == 0) goto L_0x0071
            if (r1 > r2) goto L_0x0071
            java.lang.String[] r2 = S.C0167x0.h(r5)
            if (r2 == 0) goto L_0x0071
            X.c.setContentMimeTypes(r6, r2)
            A1.o r2 = new A1.o
            r3 = 2
            r2.<init>(r3, r5)
            if (r6 == 0) goto L_0x0069
            r3 = 25
            if (r1 < r3) goto L_0x003b
            X.d r1 = new X.d
            r1.<init>(r0, r2)
        L_0x0039:
            r0 = r1
            goto L_0x0071
        L_0x003b:
            java.lang.String[] r4 = X.c.f1837a
            if (r1 < r3) goto L_0x0047
            java.lang.String[] r1 = r6.contentMimeTypes
            if (r1 == 0) goto L_0x005f
        L_0x0045:
            r4 = r1
            goto L_0x005f
        L_0x0047:
            android.os.Bundle r1 = r6.extras
            if (r1 != 0) goto L_0x004c
            goto L_0x005f
        L_0x004c:
            java.lang.String r3 = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"
            java.lang.String[] r1 = r1.getStringArray(r3)
            if (r1 != 0) goto L_0x005c
            android.os.Bundle r1 = r6.extras
            java.lang.String r3 = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"
            java.lang.String[] r1 = r1.getStringArray(r3)
        L_0x005c:
            if (r1 == 0) goto L_0x005f
            goto L_0x0045
        L_0x005f:
            int r1 = r4.length
            if (r1 != 0) goto L_0x0063
            goto L_0x0071
        L_0x0063:
            X.e r1 = new X.e
            r1.<init>(r0, r2)
            goto L_0x0039
        L_0x0069:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r0 = "editorInfo must be non-null"
            r6.<init>(r0)
            throw r6
        L_0x0071:
            n.I r1 = r5.f5928e
            d0.d r6 = r1.c(r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: n.A.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30 && i2 < 33) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 < 31 && i2 >= 24 && dragEvent.getLocalState() == null && C0167x0.h(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z2 = L.a(dragEvent, this, activity);
            }
        }
        if (z2) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    public final boolean onTextContextMenuItem(int i2) {
        ClipData clipData;
        int i3;
        if (Build.VERSION.SDK_INT >= 31 || C0167x0.h(this) == null || (i2 != 16908322 && i2 != 16908337)) {
            return super.onTextContextMenuItem(i2);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (clipboardManager == null) {
            clipData = null;
        } else {
            clipData = clipboardManager.getPrimaryClip();
        }
        if (clipData != null && clipData.getItemCount() > 0) {
            C0133g gVar = new C0133g(clipData, 1);
            if (i2 == 16908322) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            C0137i iVar = gVar.f1626a;
            iVar.setFlags(i3);
            C0167x0.l(this, iVar.a());
        }
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f5924a;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f5924a;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f5925b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f5925b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C.c(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        ((C0386a) this.f5928e.f5977c).setEnabled(z2);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f5928e.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f5924a;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f5924a;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0549h0 h0Var = this.f5925b;
        h0Var.k(colorStateList);
        h0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0549h0 h0Var = this.f5925b;
        h0Var.l(mode);
        h0Var.b();
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0549h0 h0Var = this.f5925b;
        if (h0Var != null) {
            h0Var.g(context, i2);
        }
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        C0528a0 a0Var;
        if (Build.VERSION.SDK_INT >= 28 || (a0Var = this.f5926c) == null) {
            getSuperCaller().setTextClassifier(textClassifier);
        } else {
            a0Var.setTextClassifier(textClassifier);
        }
    }

    public A(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return super.getEditableText();
    }

    /* JADX WARNING: type inference failed for: r4v4, types: [java.lang.Object, n.a0] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        x1.a(context);
        w1.checkAppCompatTheme(this, getContext());
        C0582t tVar = new C0582t(this);
        this.f5924a = tVar;
        tVar.d(attributeSet, i2);
        C0549h0 h0Var = new C0549h0(this);
        this.f5925b = h0Var;
        h0Var.f(attributeSet, i2);
        h0Var.b();
        ? obj = new Object();
        obj.f6095a = this;
        this.f5926c = obj;
        this.f5927d = new D();
        I i3 = new I((EditText) this);
        this.f5928e = i3;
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
