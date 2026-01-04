package n;

import S.C0126c0;
import Y.C;
import Y.E;
import Y.G;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.syrstore.buds3prosamsung.R;

/* renamed from: n.v  reason: case insensitive filesystem */
public class C0586v extends CheckedTextView implements E, C0126c0, H0, G {

    /* renamed from: a  reason: collision with root package name */
    public final C0588w f6230a;

    /* renamed from: b  reason: collision with root package name */
    public final C0582t f6231b;

    /* renamed from: c  reason: collision with root package name */
    public final C0549h0 f6232c;

    /* renamed from: d  reason: collision with root package name */
    public B f6233d;

    public C0586v(Context context) {
        this(context, (AttributeSet) null);
    }

    private B getEmojiTextViewHelper() {
        if (this.f6233d == null) {
            this.f6233d = new B(this);
        }
        return this.f6233d;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0549h0 h0Var = this.f6232c;
        if (h0Var != null) {
            h0Var.b();
        }
        C0582t tVar = this.f6231b;
        if (tVar != null) {
            tVar.a();
        }
        C0588w wVar = this.f6230a;
        if (wVar != null) {
            wVar.b();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C.b(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0582t tVar = this.f6231b;
        if (tVar != null) {
            return tVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0582t tVar = this.f6231b;
        if (tVar != null) {
            return tVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0588w wVar = this.f6230a;
        if (wVar != null) {
            return wVar.f6235a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0588w wVar = this.f6230a;
        if (wVar != null) {
            return wVar.f6236b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6232c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6232c.e();
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        H.E(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0582t tVar = this.f6231b;
        if (tVar != null) {
            tVar.e();
        }
    }

    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C0582t tVar = this.f6231b;
        if (tVar != null) {
            tVar.f(i2);
        }
    }

    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0588w wVar = this.f6230a;
        if (wVar == null) {
            return;
        }
        if (wVar.f6239e) {
            wVar.f6239e = false;
            return;
        }
        wVar.f6239e = true;
        wVar.b();
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6232c;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0549h0 h0Var = this.f6232c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0582t tVar = this.f6231b;
        if (tVar != null) {
            tVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0582t tVar = this.f6231b;
        if (tVar != null) {
            tVar.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0588w wVar = this.f6230a;
        if (wVar != null) {
            wVar.f6235a = colorStateList;
            wVar.f6237c = true;
            wVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0588w wVar = this.f6230a;
        if (wVar != null) {
            wVar.f6236b = mode;
            wVar.f6238d = true;
            wVar.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0549h0 h0Var = this.f6232c;
        h0Var.k(colorStateList);
        h0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0549h0 h0Var = this.f6232c;
        h0Var.l(mode);
        h0Var.b();
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        C0549h0 h0Var = this.f6232c;
        if (h0Var != null) {
            h0Var.g(context, i2);
        }
    }

    public C0586v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|(2:6|7)|10|11|(1:15)|16|(1:18)|19|(1:21)|22|23) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0061 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0586v(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            n.x1.a(r10)
            r9.<init>(r10, r11, r12)
            android.content.Context r10 = r9.getContext()
            n.w1.checkAppCompatTheme(r9, r10)
            n.h0 r10 = new n.h0
            r10.<init>(r9)
            r9.f6232c = r10
            r10.f(r11, r12)
            r10.b()
            n.t r10 = new n.t
            r10.<init>(r9)
            r9.f6231b = r10
            r10.d(r11, r12)
            n.w r10 = new n.w
            r10.<init>(r9)
            r9.f6230a = r10
            android.content.Context r10 = r9.getContext()
            int[] r3 = f.C0412a.f5165l
            r0 = 0
            n.A1 r10 = n.A1.e(r10, r11, r3, r12, r0)
            android.content.res.TypedArray r8 = r10.f5931b
            android.content.Context r2 = r9.getContext()
            r7 = 0
            android.content.res.TypedArray r5 = r10.f5931b
            r1 = r9
            r4 = r11
            r6 = r12
            S.C0167x0.saveAttributeDataForStyleable(r1, r2, r3, r4, r5, r6, r7)
            r11 = 1
            boolean r12 = r8.hasValue(r11)     // Catch:{ all -> 0x005e }
            if (r12 == 0) goto L_0x0061
            int r11 = r8.getResourceId(r11, r0)     // Catch:{ all -> 0x005e }
            if (r11 == 0) goto L_0x0061
            android.content.Context r12 = r9.getContext()     // Catch:{ NotFoundException -> 0x0061 }
            android.graphics.drawable.Drawable r11 = Y1.H.q(r12, r11)     // Catch:{ NotFoundException -> 0x0061 }
            r9.setCheckMarkDrawable((android.graphics.drawable.Drawable) r11)     // Catch:{ NotFoundException -> 0x0061 }
            goto L_0x0078
        L_0x005e:
            r0 = move-exception
            r11 = r0
            goto L_0x00a5
        L_0x0061:
            boolean r11 = r8.hasValue(r0)     // Catch:{ all -> 0x005e }
            if (r11 == 0) goto L_0x0078
            int r11 = r8.getResourceId(r0, r0)     // Catch:{ all -> 0x005e }
            if (r11 == 0) goto L_0x0078
            android.content.Context r12 = r9.getContext()     // Catch:{ all -> 0x005e }
            android.graphics.drawable.Drawable r11 = Y1.H.q(r12, r11)     // Catch:{ all -> 0x005e }
            r9.setCheckMarkDrawable((android.graphics.drawable.Drawable) r11)     // Catch:{ all -> 0x005e }
        L_0x0078:
            r11 = 2
            boolean r12 = r8.hasValue(r11)     // Catch:{ all -> 0x005e }
            if (r12 == 0) goto L_0x0086
            android.content.res.ColorStateList r11 = r10.a(r11)     // Catch:{ all -> 0x005e }
            Y.C0176e.setCheckMarkTintList(r9, r11)     // Catch:{ all -> 0x005e }
        L_0x0086:
            r11 = 3
            boolean r12 = r8.hasValue(r11)     // Catch:{ all -> 0x005e }
            if (r12 == 0) goto L_0x009a
            r12 = -1
            int r11 = r8.getInt(r11, r12)     // Catch:{ all -> 0x005e }
            r12 = 0
            android.graphics.PorterDuff$Mode r11 = n.C0595z0.c(r11, r12)     // Catch:{ all -> 0x005e }
            Y.C0176e.setCheckMarkTintMode(r9, r11)     // Catch:{ all -> 0x005e }
        L_0x009a:
            r10.recycle()
            n.B r10 = r9.getEmojiTextViewHelper()
            r10.b(r4, r6)
            return
        L_0x00a5:
            r10.recycle()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C0586v.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCheckMarkDrawable(int i2) {
        setCheckMarkDrawable(H.q(getContext(), i2));
    }
}
