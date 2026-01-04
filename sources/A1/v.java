package A1;

import S.C0167x0;
import S.C0170z;
import T.d;
import T.e;
import Y1.H;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashSet;
import n.C0564m0;
import t1.b;
import t1.c;

public final class v extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f181a;

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f182b;

    /* renamed from: c  reason: collision with root package name */
    public final CheckableImageButton f183c;

    /* renamed from: d  reason: collision with root package name */
    public ColorStateList f184d;

    /* renamed from: e  reason: collision with root package name */
    public PorterDuff.Mode f185e;

    /* renamed from: f  reason: collision with root package name */
    public View.OnLongClickListener f186f;

    /* renamed from: g  reason: collision with root package name */
    public final CheckableImageButton f187g;
    public final u h;

    /* renamed from: i  reason: collision with root package name */
    public int f188i = 0;

    /* renamed from: j  reason: collision with root package name */
    public final LinkedHashSet f189j = new LinkedHashSet();

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f190k;

    /* renamed from: l  reason: collision with root package name */
    public PorterDuff.Mode f191l;

    /* renamed from: m  reason: collision with root package name */
    public int f192m;

    /* renamed from: n  reason: collision with root package name */
    public ImageView.ScaleType f193n;

    /* renamed from: o  reason: collision with root package name */
    public View.OnLongClickListener f194o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f195p;

    /* renamed from: q  reason: collision with root package name */
    public final C0564m0 f196q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f197r;

    /* renamed from: s  reason: collision with root package name */
    public EditText f198s;

    /* renamed from: t  reason: collision with root package name */
    public final AccessibilityManager f199t;

    /* renamed from: u  reason: collision with root package name */
    public d f200u;

    /* renamed from: v  reason: collision with root package name */
    public final r f201v = new r(this);

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v(com.google.android.material.textfield.TextInputLayout r18, n.A1 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            android.content.Context r3 = r1.getContext()
            r0.<init>(r3)
            r3 = 0
            r0.f188i = r3
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            r0.f189j = r4
            A1.r r4 = new A1.r
            r4.<init>(r0)
            r0.f201v = r4
            A1.s r4 = new A1.s
            r4.<init>(r0)
            android.content.Context r5 = r0.getContext()
            java.lang.String r6 = "accessibility"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.view.accessibility.AccessibilityManager r5 = (android.view.accessibility.AccessibilityManager) r5
            r0.f199t = r5
            r0.f181a = r1
            r5 = 8
            r0.setVisibility(r5)
            r0.setOrientation(r3)
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r7 = -2
            r8 = -1
            r9 = 8388613(0x800005, float:1.175495E-38)
            r6.<init>(r7, r8, r9)
            r0.setLayoutParams(r6)
            android.widget.FrameLayout r6 = new android.widget.FrameLayout
            android.content.Context r9 = r0.getContext()
            r6.<init>(r9)
            r0.f182b = r6
            r6.setVisibility(r5)
            android.widget.LinearLayout$LayoutParams r9 = new android.widget.LinearLayout$LayoutParams
            r9.<init>(r7, r8)
            r6.setLayoutParams(r9)
            android.content.Context r9 = r0.getContext()
            android.view.LayoutInflater r9 = android.view.LayoutInflater.from(r9)
            r10 = 2131231212(0x7f0801ec, float:1.8078499E38)
            com.google.android.material.internal.CheckableImageButton r10 = r0.a(r0, r9, r10)
            r0.f183c = r10
            r11 = 2131231211(0x7f0801eb, float:1.8078497E38)
            com.google.android.material.internal.CheckableImageButton r9 = r0.a(r6, r9, r11)
            r0.f187g = r9
            A1.u r11 = new A1.u
            r11.<init>(r0, r2)
            r0.h = r11
            n.m0 r11 = new n.m0
            android.content.Context r12 = r0.getContext()
            r11.<init>(r12)
            r0.f196q = r11
            android.content.res.TypedArray r12 = r2.f5931b
            r13 = 38
            boolean r14 = r12.hasValue(r13)
            if (r14 == 0) goto L_0x009e
            android.content.Context r14 = r0.getContext()
            android.content.res.ColorStateList r13 = com.bumptech.glide.d.t(r14, r2, r13)
            r0.f184d = r13
        L_0x009e:
            r13 = 39
            boolean r14 = r12.hasValue(r13)
            r15 = 0
            if (r14 == 0) goto L_0x00b1
            int r13 = r12.getInt(r13, r8)
            android.graphics.PorterDuff$Mode r13 = o1.M.d(r13, r15)
            r0.f185e = r13
        L_0x00b1:
            r13 = 37
            boolean r14 = r12.hasValue(r13)
            if (r14 == 0) goto L_0x00c0
            android.graphics.drawable.Drawable r13 = r2.b(r13)
            r0.i(r13)
        L_0x00c0:
            android.content.res.Resources r13 = r0.getResources()
            r14 = 2131755064(0x7f100038, float:1.9140997E38)
            java.lang.CharSequence r13 = r13.getText(r14)
            r10.setContentDescription(r13)
            r13 = 2
            S.C0167x0.setImportantForAccessibility(r10, r13)
            r10.setClickable(r3)
            r10.setPressable(r3)
            r10.setFocusable(r3)
            r13 = 53
            boolean r14 = r12.hasValue(r13)
            if (r14 != 0) goto L_0x0107
            r14 = 32
            boolean r16 = r12.hasValue(r14)
            if (r16 == 0) goto L_0x00f5
            android.content.Context r7 = r0.getContext()
            android.content.res.ColorStateList r7 = com.bumptech.glide.d.t(r7, r2, r14)
            r0.f190k = r7
        L_0x00f5:
            r7 = 33
            boolean r14 = r12.hasValue(r7)
            if (r14 == 0) goto L_0x0107
            int r7 = r12.getInt(r7, r8)
            android.graphics.PorterDuff$Mode r7 = o1.M.d(r7, r15)
            r0.f191l = r7
        L_0x0107:
            r7 = 30
            boolean r14 = r12.hasValue(r7)
            r5 = 1
            if (r14 == 0) goto L_0x0136
            int r7 = r12.getInt(r7, r3)
            r0.g(r7)
            r7 = 27
            boolean r13 = r12.hasValue(r7)
            if (r13 == 0) goto L_0x012c
            java.lang.CharSequence r7 = r12.getText(r7)
            java.lang.CharSequence r13 = r9.getContentDescription()
            if (r13 == r7) goto L_0x012c
            r9.setContentDescription(r7)
        L_0x012c:
            r7 = 26
            boolean r7 = r12.getBoolean(r7, r5)
            r9.setCheckable(r7)
            goto L_0x0176
        L_0x0136:
            boolean r7 = r12.hasValue(r13)
            if (r7 == 0) goto L_0x0176
            r7 = 54
            boolean r14 = r12.hasValue(r7)
            if (r14 == 0) goto L_0x014e
            android.content.Context r14 = r0.getContext()
            android.content.res.ColorStateList r7 = com.bumptech.glide.d.t(r14, r2, r7)
            r0.f190k = r7
        L_0x014e:
            r7 = 55
            boolean r14 = r12.hasValue(r7)
            if (r14 == 0) goto L_0x0160
            int r7 = r12.getInt(r7, r8)
            android.graphics.PorterDuff$Mode r7 = o1.M.d(r7, r15)
            r0.f191l = r7
        L_0x0160:
            boolean r7 = r12.getBoolean(r13, r3)
            r0.g(r7)
            r7 = 51
            java.lang.CharSequence r7 = r12.getText(r7)
            java.lang.CharSequence r13 = r9.getContentDescription()
            if (r13 == r7) goto L_0x0176
            r9.setContentDescription(r7)
        L_0x0176:
            android.content.res.Resources r7 = r0.getResources()
            r13 = 2131100354(0x7f0602c2, float:1.7813087E38)
            int r7 = r7.getDimensionPixelSize(r13)
            r13 = 29
            int r7 = r12.getDimensionPixelSize(r13, r7)
            if (r7 < 0) goto L_0x0212
            int r13 = r0.f192m
            if (r7 == r13) goto L_0x019b
            r0.f192m = r7
            r9.setMinimumWidth(r7)
            r9.setMinimumHeight(r7)
            r10.setMinimumWidth(r7)
            r10.setMinimumHeight(r7)
        L_0x019b:
            r7 = 31
            boolean r13 = r12.hasValue(r7)
            if (r13 == 0) goto L_0x01b3
            int r7 = r12.getInt(r7, r8)
            android.widget.ImageView$ScaleType r7 = com.bumptech.glide.d.l(r7)
            r0.f193n = r7
            r9.setScaleType(r7)
            r10.setScaleType(r7)
        L_0x01b3:
            r7 = 8
            r11.setVisibility(r7)
            r7 = 2131231220(0x7f0801f4, float:1.8078515E38)
            r11.setId(r7)
            android.widget.LinearLayout$LayoutParams r7 = new android.widget.LinearLayout$LayoutParams
            r8 = 1117782016(0x42a00000, float:80.0)
            r13 = -2
            r7.<init>(r13, r13, r8)
            r11.setLayoutParams(r7)
            S.C0167x0.setAccessibilityLiveRegion(r11, r5)
            r5 = 72
            int r3 = r12.getResourceId(r5, r3)
            Y.C.setTextAppearance(r11, r3)
            r3 = 73
            boolean r5 = r12.hasValue(r3)
            if (r5 == 0) goto L_0x01e4
            android.content.res.ColorStateList r2 = r2.a(r3)
            r11.setTextColor(r2)
        L_0x01e4:
            r2 = 71
            java.lang.CharSequence r2 = r12.getText(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L_0x01f1
            goto L_0x01f2
        L_0x01f1:
            r15 = r2
        L_0x01f2:
            r0.f195p = r15
            r11.setText(r2)
            r0.n()
            r6.addView(r9)
            r0.addView(r11)
            r0.addView(r6)
            r0.addView(r10)
            r1.addOnEditTextAttachedListener(r4)
            A1.t r1 = new A1.t
            r1.<init>(r0)
            r0.addOnAttachStateChangeListener(r1)
            return
        L_0x0212:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "endIconSize cannot be less than 0"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.v.<init>(com.google.android.material.textfield.TextInputLayout, n.A1):void");
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i2) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i2);
        if (Build.VERSION.SDK_INT <= 22) {
            int[] iArr = c.f6926a;
            checkableImageButton.setBackground(b.b(checkableImageButton.getContext(), (int) TypedValue.applyDimension(1, (float) 4, checkableImageButton.getContext().getResources().getDisplayMetrics())));
        }
        if (com.bumptech.glide.d.I(getContext())) {
            C0170z.setMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final w b() {
        w wVar;
        int i2 = this.f188i;
        u uVar = this.h;
        SparseArray sparseArray = uVar.f177a;
        w wVar2 = (w) sparseArray.get(i2);
        if (wVar2 != null) {
            return wVar2;
        }
        v vVar = uVar.f178b;
        if (i2 == -1) {
            wVar = new C0023h(vVar, 0);
        } else if (i2 == 0) {
            wVar = new C0023h(vVar, 1);
        } else if (i2 == 1) {
            wVar = new D(vVar, uVar.f180d);
        } else if (i2 == 2) {
            wVar = new C0022g(vVar);
        } else if (i2 == 3) {
            wVar = new q(vVar);
        } else {
            throw new IllegalArgumentException(I.c.h(i2, "Invalid end icon mode: "));
        }
        sparseArray.append(i2, wVar);
        return wVar;
    }

    public final int c() {
        int i2;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f187g;
            i2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            i2 = 0;
        }
        Method method = C0167x0.f1675a;
        return this.f196q.getPaddingEnd() + getPaddingEnd() + i2;
    }

    public final boolean d() {
        if (this.f182b.getVisibility() == 0 && this.f187g.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.f183c.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void f(boolean z2) {
        boolean z3;
        boolean isActivated;
        boolean z4;
        w b3 = b();
        boolean j2 = b3.j();
        CheckableImageButton checkableImageButton = this.f187g;
        boolean z5 = true;
        if (!j2 || (z4 = checkableImageButton.f4695d) == b3.k()) {
            z3 = false;
        } else {
            checkableImageButton.setChecked(!z4);
            z3 = true;
        }
        if (!(b3 instanceof q) || (isActivated = checkableImageButton.isActivated()) == b3.i()) {
            z5 = z3;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z2 || z5) {
            com.bumptech.glide.d.U(this.f181a, checkableImageButton, this.f190k);
        }
    }

    public final void g(int i2) {
        boolean z2;
        Drawable drawable;
        if (this.f188i != i2) {
            w b3 = b();
            d dVar = this.f200u;
            AccessibilityManager accessibilityManager = this.f199t;
            if (!(dVar == null || accessibilityManager == null)) {
                accessibilityManager.removeTouchExplorationStateChangeListener(new e(dVar));
            }
            CharSequence charSequence = null;
            this.f200u = null;
            b3.o();
            this.f188i = i2;
            Iterator it = this.f189j.iterator();
            if (!it.hasNext()) {
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h(z2);
                w b4 = b();
                int i3 = this.h.f179c;
                if (i3 == 0) {
                    i3 = b4.c();
                }
                if (i3 != 0) {
                    drawable = H.q(getContext(), i3);
                } else {
                    drawable = null;
                }
                CheckableImageButton checkableImageButton = this.f187g;
                checkableImageButton.setImageDrawable(drawable);
                TextInputLayout textInputLayout = this.f181a;
                if (drawable != null) {
                    com.bumptech.glide.d.c(textInputLayout, checkableImageButton, this.f190k, this.f191l);
                    com.bumptech.glide.d.U(textInputLayout, checkableImageButton, this.f190k);
                }
                int b5 = b4.b();
                if (b5 != 0) {
                    charSequence = getResources().getText(b5);
                }
                if (checkableImageButton.getContentDescription() != charSequence) {
                    checkableImageButton.setContentDescription(charSequence);
                }
                checkableImageButton.setCheckable(b4.j());
                if (b4.h(textInputLayout.getBoxBackgroundMode())) {
                    b4.n();
                    d g2 = b4.g();
                    this.f200u = g2;
                    if (!(g2 == null || accessibilityManager == null)) {
                        Method method = C0167x0.f1675a;
                        if (isAttachedToWindow()) {
                            accessibilityManager.addTouchExplorationStateChangeListener(new e(this.f200u));
                        }
                    }
                    View.OnClickListener e2 = b4.e();
                    View.OnLongClickListener onLongClickListener = this.f194o;
                    checkableImageButton.setOnClickListener(e2);
                    com.bumptech.glide.d.V(checkableImageButton, onLongClickListener);
                    EditText editText = this.f198s;
                    if (editText != null) {
                        b4.onEditTextAttached(editText);
                        j(b4);
                    }
                    com.bumptech.glide.d.c(textInputLayout, checkableImageButton, this.f190k, this.f191l);
                    f(true);
                    return;
                }
                throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i2);
            }
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final void h(boolean z2) {
        int i2;
        if (d() != z2) {
            if (z2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            this.f187g.setVisibility(i2);
            k();
            m();
            this.f181a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f183c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        com.bumptech.glide.d.c(this.f181a, checkableImageButton, this.f184d, this.f185e);
    }

    public final void j(w wVar) {
        if (this.f198s != null) {
            if (wVar.d() != null) {
                this.f198s.setOnFocusChangeListener(wVar.d());
            }
            if (wVar.f() != null) {
                this.f187g.setOnFocusChangeListener(wVar.f());
            }
        }
    }

    public final void k() {
        int i2;
        char c3;
        int i3 = 8;
        if (this.f187g.getVisibility() != 0 || e()) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        this.f182b.setVisibility(i2);
        if (this.f195p == null || this.f197r) {
            c3 = 8;
        } else {
            c3 = 0;
        }
        if (d() || e() || c3 == 0) {
            i3 = 0;
        }
        setVisibility(i3);
    }

    public final void l() {
        int i2;
        CheckableImageButton checkableImageButton = this.f183c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f181a;
        if (drawable == null || !textInputLayout.f4841j.f229q || !textInputLayout.m()) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        checkableImageButton.setVisibility(i2);
        k();
        m();
        if (this.f188i == 0) {
            textInputLayout.q();
        }
    }

    public final void m() {
        int i2;
        TextInputLayout textInputLayout = this.f181a;
        if (textInputLayout.f4830d != null) {
            if (d() || e()) {
                i2 = 0;
            } else {
                EditText editText = textInputLayout.f4830d;
                Method method = C0167x0.f1675a;
                i2 = editText.getPaddingEnd();
            }
            C0167x0.setPaddingRelative(this.f196q, getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.f4830d.getPaddingTop(), i2, textInputLayout.f4830d.getPaddingBottom());
        }
    }

    public final void n() {
        int i2;
        C0564m0 m0Var = this.f196q;
        int visibility = m0Var.getVisibility();
        boolean z2 = false;
        if (this.f195p == null || this.f197r) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        if (visibility != i2) {
            w b3 = b();
            if (i2 == 0) {
                z2 = true;
            }
            b3.l(z2);
        }
        k();
        m0Var.setVisibility(i2);
        this.f181a.q();
    }
}
