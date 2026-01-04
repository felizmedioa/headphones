package com.google.android.material.textfield;

import A1.C;
import A1.C0019d;
import A1.C0024i;
import A1.C0026k;
import A1.E;
import A1.G;
import A1.I;
import A1.J;
import A1.K;
import A1.L;
import A1.M;
import A1.O;
import A1.q;
import A1.s;
import A1.v;
import A1.y;
import A1.z;
import I.g;
import Q.c;
import S.C0123b;
import S.C0167x0;
import S.C0170z;
import T.h;
import Y1.H;
import a0.C0213b;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.d;
import com.google.android.material.internal.CheckableImageButton;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashSet;
import n.C0564m0;
import n.C0592y;
import n.C0595z0;
import o1.C0619g;
import o1.C0620h;
import q0.C0647K;
import q0.C0662m;
import s1.C0716c;
import w1.C0756c;
import w1.C0757d;
import w1.C0761h;
import w1.C0762i;
import w1.C0763j;
import w1.C0765l;

public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: C0  reason: collision with root package name */
    public static final int[][] f4799C0 = {new int[]{16842919}, new int[0]};

    /* renamed from: A  reason: collision with root package name */
    public ColorStateList f4800A;

    /* renamed from: A0  reason: collision with root package name */
    public boolean f4801A0;

    /* renamed from: B  reason: collision with root package name */
    public ColorStateList f4802B;

    /* renamed from: B0  reason: collision with root package name */
    public boolean f4803B0;

    /* renamed from: C  reason: collision with root package name */
    public boolean f4804C;

    /* renamed from: D  reason: collision with root package name */
    public CharSequence f4805D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f4806E;

    /* renamed from: F  reason: collision with root package name */
    public C0761h f4807F;

    /* renamed from: G  reason: collision with root package name */
    public C0761h f4808G;

    /* renamed from: H  reason: collision with root package name */
    public StateListDrawable f4809H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f4810I;

    /* renamed from: J  reason: collision with root package name */
    public C0761h f4811J;

    /* renamed from: K  reason: collision with root package name */
    public C0761h f4812K;

    /* renamed from: L  reason: collision with root package name */
    public C0765l f4813L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f4814M;
    public final int N;

    /* renamed from: O  reason: collision with root package name */
    public int f4815O;

    /* renamed from: P  reason: collision with root package name */
    public int f4816P;

    /* renamed from: Q  reason: collision with root package name */
    public int f4817Q;

    /* renamed from: R  reason: collision with root package name */
    public int f4818R;

    /* renamed from: S  reason: collision with root package name */
    public int f4819S;

    /* renamed from: T  reason: collision with root package name */
    public int f4820T;

    /* renamed from: U  reason: collision with root package name */
    public int f4821U;

    /* renamed from: V  reason: collision with root package name */
    public final Rect f4822V;

    /* renamed from: W  reason: collision with root package name */
    public final Rect f4823W;

    /* renamed from: a  reason: collision with root package name */
    public final FrameLayout f4824a;

    /* renamed from: a0  reason: collision with root package name */
    public final RectF f4825a0;

    /* renamed from: b  reason: collision with root package name */
    public final E f4826b;

    /* renamed from: b0  reason: collision with root package name */
    public Typeface f4827b0;

    /* renamed from: c  reason: collision with root package name */
    public final v f4828c;

    /* renamed from: c0  reason: collision with root package name */
    public ColorDrawable f4829c0;

    /* renamed from: d  reason: collision with root package name */
    public EditText f4830d;

    /* renamed from: d0  reason: collision with root package name */
    public int f4831d0;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f4832e;

    /* renamed from: e0  reason: collision with root package name */
    public final LinkedHashSet f4833e0;

    /* renamed from: f  reason: collision with root package name */
    public int f4834f;

    /* renamed from: f0  reason: collision with root package name */
    public ColorDrawable f4835f0;

    /* renamed from: g  reason: collision with root package name */
    public int f4836g;

    /* renamed from: g0  reason: collision with root package name */
    public int f4837g0;
    public int h;

    /* renamed from: h0  reason: collision with root package name */
    public Drawable f4838h0;

    /* renamed from: i  reason: collision with root package name */
    public int f4839i;

    /* renamed from: i0  reason: collision with root package name */
    public ColorStateList f4840i0;

    /* renamed from: j  reason: collision with root package name */
    public final z f4841j;

    /* renamed from: j0  reason: collision with root package name */
    public ColorStateList f4842j0;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4843k;

    /* renamed from: k0  reason: collision with root package name */
    public int f4844k0;

    /* renamed from: l  reason: collision with root package name */
    public int f4845l;

    /* renamed from: l0  reason: collision with root package name */
    public int f4846l0;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4847m;

    /* renamed from: m0  reason: collision with root package name */
    public int f4848m0;

    /* renamed from: n  reason: collision with root package name */
    public K f4849n;

    /* renamed from: n0  reason: collision with root package name */
    public ColorStateList f4850n0;

    /* renamed from: o  reason: collision with root package name */
    public C0564m0 f4851o;

    /* renamed from: o0  reason: collision with root package name */
    public int f4852o0;

    /* renamed from: p  reason: collision with root package name */
    public int f4853p;

    /* renamed from: p0  reason: collision with root package name */
    public int f4854p0;

    /* renamed from: q  reason: collision with root package name */
    public int f4855q;

    /* renamed from: q0  reason: collision with root package name */
    public int f4856q0;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f4857r;

    /* renamed from: r0  reason: collision with root package name */
    public int f4858r0;

    /* renamed from: s  reason: collision with root package name */
    public boolean f4859s;

    /* renamed from: s0  reason: collision with root package name */
    public int f4860s0;

    /* renamed from: t  reason: collision with root package name */
    public C0564m0 f4861t;

    /* renamed from: t0  reason: collision with root package name */
    public int f4862t0;

    /* renamed from: u  reason: collision with root package name */
    public ColorStateList f4863u;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f4864u0;

    /* renamed from: v  reason: collision with root package name */
    public int f4865v;

    /* renamed from: v0  reason: collision with root package name */
    public final C0619g f4866v0;

    /* renamed from: w  reason: collision with root package name */
    public C0662m f4867w;

    /* renamed from: w0  reason: collision with root package name */
    public boolean f4868w0;

    /* renamed from: x  reason: collision with root package name */
    public C0662m f4869x;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f4870x0;

    /* renamed from: y  reason: collision with root package name */
    public ColorStateList f4871y;

    /* renamed from: y0  reason: collision with root package name */
    public ValueAnimator f4872y0;

    /* renamed from: z  reason: collision with root package name */
    public ColorStateList f4873z;

    /* renamed from: z0  reason: collision with root package name */
    public boolean f4874z0;

    public static class a extends C0123b {

        /* renamed from: d  reason: collision with root package name */
        public final TextInputLayout f4875d;

        public a(TextInputLayout textInputLayout) {
            this.f4875d = textInputLayout;
        }

        public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
            Editable editable;
            boolean z2;
            String str;
            h hVar2 = hVar;
            super.onInitializeAccessibilityNodeInfo(view, hVar);
            TextInputLayout textInputLayout = this.f4875d;
            EditText editText = textInputLayout.getEditText();
            if (editText != null) {
                editable = editText.getText();
            } else {
                editable = null;
            }
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean isEmpty = TextUtils.isEmpty(editable);
            boolean isEmpty2 = TextUtils.isEmpty(hint);
            boolean z3 = textInputLayout.f4864u0;
            boolean isEmpty3 = TextUtils.isEmpty(error);
            if (!isEmpty3 || !TextUtils.isEmpty(counterOverflowDescription)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!isEmpty2) {
                str = hint.toString();
            } else {
                str = "";
            }
            E e2 = textInputLayout.f4826b;
            C0564m0 m0Var = e2.f114b;
            if (m0Var.getVisibility() == 0) {
                hVar2.setLabelFor(m0Var);
                hVar2.setTraversalAfter(m0Var);
            } else {
                hVar2.setTraversalAfter(e2.f116d);
            }
            if (!isEmpty) {
                hVar2.setText(editable);
            } else if (!TextUtils.isEmpty(str)) {
                hVar2.setText(str);
                if (!z3 && placeholderText != null) {
                    hVar2.setText(str + ", " + placeholderText);
                }
            } else if (placeholderText != null) {
                hVar2.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    hVar2.setHintText(str);
                } else {
                    if (!isEmpty) {
                        str = editable + ", " + str;
                    }
                    hVar2.setText(str);
                }
                hVar2.setShowingHintText(isEmpty);
            }
            if (editable == null || editable.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            hVar2.setMaxTextLength(counterMaxLength);
            if (z2) {
                if (isEmpty3) {
                    error = counterOverflowDescription;
                }
                hVar2.setError(error);
            }
            C0564m0 m0Var2 = textInputLayout.f4841j.f237y;
            if (m0Var2 != null) {
                hVar2.setLabelFor(m0Var2);
            }
            textInputLayout.f4828c.b().onInitializeAccessibilityNodeInfo(view, hVar2);
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.f4875d.f4828c.b().onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public TextInputLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    private Drawable getEditTextBoxBackground() {
        int i2;
        EditText editText = this.f4830d;
        if (!(editText instanceof AutoCompleteTextView) || H.y(editText)) {
            return this.f4807F;
        }
        int r2 = d.r(this.f4830d, R.attr.colorControlHighlight);
        int i3 = this.f4815O;
        int[][] iArr = f4799C0;
        if (i3 == 2) {
            Context context = getContext();
            C0761h hVar = this.f4807F;
            TypedValue c3 = C0716c.c(context, R.attr.colorSurface, "TextInputLayout");
            int i4 = c3.resourceId;
            if (i4 != 0) {
                i2 = g.b(context, i4);
            } else {
                i2 = c3.data;
            }
            C0761h hVar2 = new C0761h(hVar.f7319a.f7341a);
            int L2 = d.L(r2, i2, 0.1f);
            hVar2.setFillColor(new ColorStateList(iArr, new int[]{L2, 0}));
            hVar2.setTint(i2);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{L2, i2});
            C0761h hVar3 = new C0761h(hVar.f7319a.f7341a);
            hVar3.setTint(-1);
            return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hVar2, hVar3), hVar});
        } else if (i3 != 1) {
            return null;
        } else {
            C0761h hVar4 = this.f4807F;
            int i5 = this.f4821U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{d.L(r2, i5, 0.1f), i5}), hVar4, hVar4);
        }
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f4809H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f4809H = stateListDrawable;
            stateListDrawable.addState(new int[]{16842922}, getOrCreateOutlinedDropDownMenuBackground());
            this.f4809H.addState(new int[0], f(false));
        }
        return this.f4809H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f4808G == null) {
            this.f4808G = f(true);
        }
        return this.f4808G;
    }

    public static void k(ViewGroup viewGroup, boolean z2) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.setEnabled(z2);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z2);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f4830d == null) {
            if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f4830d = editText;
            int i2 = this.f4834f;
            if (i2 != -1) {
                setMinEms(i2);
            } else {
                setMinWidth(this.h);
            }
            int i3 = this.f4836g;
            if (i3 != -1) {
                setMaxEms(i3);
            } else {
                setMaxWidth(this.f4839i);
            }
            this.f4810I = false;
            i();
            setTextInputAccessibilityDelegate(new a(this));
            Typeface typeface = this.f4830d.getTypeface();
            C0619g gVar = this.f4866v0;
            gVar.setTypefaces(typeface);
            gVar.setExpandedTextSize(this.f4830d.getTextSize());
            int i4 = Build.VERSION.SDK_INT;
            gVar.setExpandedLetterSpacing(this.f4830d.getLetterSpacing());
            int gravity = this.f4830d.getGravity();
            gVar.setCollapsedTextGravity((gravity & -113) | 48);
            gVar.setExpandedTextGravity(gravity);
            Method method = C0167x0.f1675a;
            this.f4862t0 = editText.getMinimumHeight();
            this.f4830d.addTextChangedListener(new A1.H(this, editText));
            if (this.f4840i0 == null) {
                this.f4840i0 = this.f4830d.getHintTextColors();
            }
            if (this.f4804C) {
                if (TextUtils.isEmpty(this.f4805D)) {
                    CharSequence hint = this.f4830d.getHint();
                    this.f4832e = hint;
                    setHint(hint);
                    this.f4830d.setHint((CharSequence) null);
                }
                this.f4806E = true;
            }
            if (i4 >= 29) {
                p();
            }
            if (this.f4851o != null) {
                n(this.f4830d.getText());
            }
            r();
            this.f4841j.b();
            this.f4826b.bringToFront();
            v vVar = this.f4828c;
            vVar.bringToFront();
            Iterator it = this.f4833e0.iterator();
            while (it.hasNext()) {
                ((s) ((L) it.next())).onEditTextAttached(this);
            }
            vVar.m();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            u(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f4805D)) {
            this.f4805D = charSequence;
            this.f4866v0.setText(charSequence);
            if (!this.f4864u0) {
                j();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z2) {
        if (this.f4859s != z2) {
            if (z2) {
                C0564m0 m0Var = this.f4861t;
                if (m0Var != null) {
                    this.f4824a.addView(m0Var);
                    this.f4861t.setVisibility(0);
                }
            } else {
                C0564m0 m0Var2 = this.f4861t;
                if (m0Var2 != null) {
                    m0Var2.setVisibility(8);
                }
                this.f4861t = null;
            }
            this.f4859s = z2;
        }
    }

    public final void a(float f2) {
        C0619g gVar = this.f4866v0;
        if (gVar.f6436b != f2) {
            if (this.f4872y0 == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f4872y0 = valueAnimator;
                valueAnimator.setInterpolator(H.I(getContext(), R.attr.motionEasingEmphasizedInterpolator, W0.a.f1804b));
                this.f4872y0.setDuration((long) H.H(getContext(), R.attr.motionDurationMedium4, 167));
                this.f4872y0.addUpdateListener(new J(this));
            }
            this.f4872y0.setFloatValues(new float[]{gVar.f6436b, f2});
            this.f4872y0.start();
        }
    }

    public void addOnEditTextAttachedListener(L l2) {
        this.f4833e0.add(l2);
        if (this.f4830d != null) {
            ((s) l2).onEditTextAttached(this);
        }
    }

    public void addOnEndIconChangedListener(M m2) {
        this.f4828c.f189j.add(m2);
    }

    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & -113) | 16;
            FrameLayout frameLayout = this.f4824a;
            frameLayout.addView(view, layoutParams2);
            frameLayout.setLayoutParams(layoutParams);
            t();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i2, layoutParams);
    }

    public final void b() {
        ColorStateList colorStateList;
        int i2;
        int i3;
        C0761h hVar = this.f4807F;
        if (hVar != null) {
            C0765l lVar = hVar.f7319a.f7341a;
            C0765l lVar2 = this.f4813L;
            if (lVar != lVar2) {
                hVar.setShapeAppearanceModel(lVar2);
            }
            if (this.f4815O == 2 && (i2 = this.f4817Q) > -1 && (i3 = this.f4820T) != 0) {
                this.f4807F.setStroke((float) i2, i3);
            }
            int i4 = this.f4821U;
            if (this.f4815O == 1) {
                i4 = K.a.b(this.f4821U, d.q(getContext(), R.attr.colorSurface, 0));
            }
            this.f4821U = i4;
            this.f4807F.setFillColor(ColorStateList.valueOf(i4));
            C0761h hVar2 = this.f4811J;
            if (!(hVar2 == null || this.f4812K == null)) {
                if (this.f4817Q > -1 && this.f4820T != 0) {
                    if (this.f4830d.isFocused()) {
                        colorStateList = ColorStateList.valueOf(this.f4844k0);
                    } else {
                        colorStateList = ColorStateList.valueOf(this.f4820T);
                    }
                    hVar2.setFillColor(colorStateList);
                    this.f4812K.setFillColor(ColorStateList.valueOf(this.f4820T));
                }
                invalidate();
            }
            s();
        }
    }

    public final int c() {
        float d3;
        if (!this.f4804C) {
            return 0;
        }
        int i2 = this.f4815O;
        C0619g gVar = this.f4866v0;
        if (i2 == 0) {
            d3 = gVar.d();
        } else if (i2 != 2) {
            return 0;
        } else {
            d3 = gVar.d() / 2.0f;
        }
        return (int) d3;
    }

    public void clearOnEditTextAttachedListeners() {
        this.f4833e0.clear();
    }

    public void clearOnEndIconChangedListeners() {
        this.f4828c.f189j.clear();
    }

    public final C0662m d() {
        C0662m mVar = new C0662m();
        mVar.f6557c = (long) H.H(getContext(), R.attr.motionDurationShort2, 87);
        mVar.f6558d = H.I(getContext(), R.attr.motionEasingLinearInterpolator, W0.a.f1803a);
        return mVar;
    }

    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i2) {
        EditText editText = this.f4830d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i2);
            return;
        }
        if (this.f4832e != null) {
            boolean z2 = this.f4806E;
            this.f4806E = false;
            CharSequence hint = editText.getHint();
            this.f4830d.setHint(this.f4832e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i2);
            } finally {
                this.f4830d.setHint(hint);
                this.f4806E = z2;
            }
        } else {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i2);
            onProvideAutofillVirtualStructure(viewStructure, i2);
            FrameLayout frameLayout = this.f4824a;
            viewStructure.setChildCount(frameLayout.getChildCount());
            for (int i3 = 0; i3 < frameLayout.getChildCount(); i3++) {
                View childAt = frameLayout.getChildAt(i3);
                ViewStructure newChild = viewStructure.newChild(i3);
                childAt.dispatchProvideAutofillStructure(newChild, i2);
                if (childAt == this.f4830d) {
                    newChild.setHint(getHint());
                }
            }
        }
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f4801A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f4801A0 = false;
    }

    public void draw(Canvas canvas) {
        C0761h hVar;
        super.draw(canvas);
        boolean z2 = this.f4804C;
        C0619g gVar = this.f4866v0;
        if (z2) {
            gVar.draw(canvas);
        }
        if (this.f4812K != null && (hVar = this.f4811J) != null) {
            hVar.draw(canvas);
            if (this.f4830d.isFocused()) {
                Rect bounds = this.f4812K.getBounds();
                Rect bounds2 = this.f4811J.getBounds();
                float f2 = gVar.f6436b;
                int centerX = bounds2.centerX();
                bounds.left = W0.a.c(centerX, bounds2.left, f2);
                bounds.right = W0.a.c(centerX, bounds2.right, f2);
                this.f4812K.draw(canvas);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f4874z0
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 1
            r4.f4874z0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            o1.g r3 = r4.f4866v0
            if (r3 == 0) goto L_0x002f
            r3.f6424Q = r1
            android.content.res.ColorStateList r1 = r3.f6461o
            if (r1 == 0) goto L_0x0020
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L_0x002a
        L_0x0020:
            android.content.res.ColorStateList r1 = r3.f6459n
            if (r1 == 0) goto L_0x002f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L_0x002f
        L_0x002a:
            r3.recalculate()
            r1 = 1
            goto L_0x0030
        L_0x002f:
            r1 = 0
        L_0x0030:
            android.widget.EditText r3 = r4.f4830d
            if (r3 == 0) goto L_0x0047
            java.lang.reflect.Method r3 = S.C0167x0.f1675a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L_0x0043
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r0 = 0
        L_0x0044:
            r4.u(r0, r2)
        L_0x0047:
            r4.r()
            r4.x()
            if (r1 == 0) goto L_0x0052
            r4.invalidate()
        L_0x0052:
            r4.f4874z0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        if (!this.f4804C || TextUtils.isEmpty(this.f4805D) || !(this.f4807F instanceof C0026k)) {
            return false;
        }
        return true;
    }

    public final C0761h f(boolean z2) {
        float f2;
        float f3;
        ColorStateList colorStateList;
        int i2;
        float dimensionPixelOffset = (float) getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        if (z2) {
            f2 = dimensionPixelOffset;
        } else {
            f2 = 0.0f;
        }
        EditText editText = this.f4830d;
        if (editText instanceof C) {
            f3 = ((C) editText).getPopupElevation();
        } else {
            f3 = (float) getResources().getDimensionPixelOffset(R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        }
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C0763j jVar = C0765l.f7363m;
        C0765l.a aVar = new C0765l.a();
        aVar.e(f2);
        aVar.f(f2);
        aVar.c(dimensionPixelOffset);
        aVar.d(dimensionPixelOffset);
        C0765l a3 = aVar.a();
        EditText editText2 = this.f4830d;
        if (editText2 instanceof C) {
            colorStateList = ((C) editText2).getDropDownBackgroundTintList();
        } else {
            colorStateList = null;
        }
        Context context = getContext();
        if (colorStateList == null) {
            Paint paint = C0761h.f7318x;
            TypedValue c3 = C0716c.c(context, R.attr.colorSurface, C0761h.class.getSimpleName());
            int i3 = c3.resourceId;
            if (i3 != 0) {
                i2 = g.b(context, i3);
            } else {
                i2 = c3.data;
            }
            colorStateList = ColorStateList.valueOf(i2);
        }
        C0761h hVar = new C0761h();
        hVar.initializeElevationOverlay(context);
        hVar.setFillColor(colorStateList);
        hVar.setElevation(f3);
        hVar.setShapeAppearanceModel(a3);
        hVar.setPadding(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return hVar;
    }

    public final int g(int i2, boolean z2) {
        int compoundPaddingLeft;
        if (!z2 && getPrefixText() != null) {
            compoundPaddingLeft = this.f4826b.a();
        } else if (!z2 || getSuffixText() == null) {
            compoundPaddingLeft = this.f4830d.getCompoundPaddingLeft();
        } else {
            compoundPaddingLeft = this.f4828c.c();
        }
        return compoundPaddingLeft + i2;
    }

    public int getBaseline() {
        EditText editText = this.f4830d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public C0761h getBoxBackground() {
        int i2 = this.f4815O;
        if (i2 == 1 || i2 == 2) {
            return this.f4807F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f4821U;
    }

    public int getBoxBackgroundMode() {
        return this.f4815O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f4816P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean c3 = o1.M.c(this);
        RectF rectF = this.f4825a0;
        if (c3) {
            return this.f4813L.h.a(rectF);
        }
        return this.f4813L.f7370g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean c3 = o1.M.c(this);
        RectF rectF = this.f4825a0;
        if (c3) {
            return this.f4813L.f7370g.a(rectF);
        }
        return this.f4813L.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean c3 = o1.M.c(this);
        RectF rectF = this.f4825a0;
        if (c3) {
            return this.f4813L.f7368e.a(rectF);
        }
        return this.f4813L.f7369f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean c3 = o1.M.c(this);
        RectF rectF = this.f4825a0;
        if (c3) {
            return this.f4813L.f7369f.a(rectF);
        }
        return this.f4813L.f7368e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f4848m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f4850n0;
    }

    public int getBoxStrokeWidth() {
        return this.f4818R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f4819S;
    }

    public int getCounterMaxLength() {
        return this.f4845l;
    }

    public CharSequence getCounterOverflowDescription() {
        C0564m0 m0Var;
        if (!this.f4843k || !this.f4847m || (m0Var = this.f4851o) == null) {
            return null;
        }
        return m0Var.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f4873z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f4871y;
    }

    public ColorStateList getCursorColor() {
        return this.f4800A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f4802B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f4840i0;
    }

    public EditText getEditText() {
        return this.f4830d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f4828c.f187g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f4828c.f187g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f4828c.f192m;
    }

    public int getEndIconMode() {
        return this.f4828c.f188i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f4828c.f193n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f4828c.f187g;
    }

    public CharSequence getError() {
        z zVar = this.f4841j;
        if (zVar.f229q) {
            return zVar.f228p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f4841j.f232t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f4841j.f231s;
    }

    public int getErrorCurrentTextColors() {
        C0564m0 m0Var = this.f4841j.f230r;
        if (m0Var != null) {
            return m0Var.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f4828c.f183c.getDrawable();
    }

    public CharSequence getHelperText() {
        z zVar = this.f4841j;
        if (zVar.f236x) {
            return zVar.f235w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C0564m0 m0Var = this.f4841j.f237y;
        if (m0Var != null) {
            return m0Var.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f4804C) {
            return this.f4805D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f4866v0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C0619g gVar = this.f4866v0;
        return gVar.e(gVar.f6461o);
    }

    public ColorStateList getHintTextColor() {
        return this.f4842j0;
    }

    public K getLengthCounter() {
        return this.f4849n;
    }

    public int getMaxEms() {
        return this.f4836g;
    }

    public int getMaxWidth() {
        return this.f4839i;
    }

    public int getMinEms() {
        return this.f4834f;
    }

    public int getMinWidth() {
        return this.h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f4828c.f187g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f4828c.f187g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f4859s) {
            return this.f4857r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f4865v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f4863u;
    }

    public CharSequence getPrefixText() {
        return this.f4826b.f115c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f4826b.f114b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f4826b.f114b;
    }

    public C0765l getShapeAppearanceModel() {
        return this.f4813L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f4826b.f116d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f4826b.f116d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f4826b.f119g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f4826b.h;
    }

    public CharSequence getSuffixText() {
        return this.f4828c.f195p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f4828c.f196q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f4828c.f196q;
    }

    public Typeface getTypeface() {
        return this.f4827b0;
    }

    public final int h(int i2, boolean z2) {
        int compoundPaddingRight;
        if (!z2 && getSuffixText() != null) {
            compoundPaddingRight = this.f4828c.c();
        } else if (!z2 || getPrefixText() == null) {
            compoundPaddingRight = this.f4830d.getCompoundPaddingRight();
        } else {
            compoundPaddingRight = this.f4826b.a();
        }
        return i2 - compoundPaddingRight;
    }

    /* JADX WARNING: type inference failed for: r0v37, types: [w1.h, A1.k] */
    public final void i() {
        int i2 = this.f4815O;
        if (i2 == 0) {
            this.f4807F = null;
            this.f4811J = null;
            this.f4812K = null;
        } else if (i2 == 1) {
            this.f4807F = new C0761h(this.f4813L);
            this.f4811J = new C0761h();
            this.f4812K = new C0761h();
        } else if (i2 == 2) {
            if (!this.f4804C || (this.f4807F instanceof C0026k)) {
                this.f4807F = new C0761h(this.f4813L);
            } else {
                C0765l lVar = this.f4813L;
                int i3 = C0026k.f151z;
                if (lVar == null) {
                    lVar = new C0765l();
                }
                C0024i iVar = new C0024i(lVar, new RectF());
                ? hVar = new C0761h((C0761h.a) iVar);
                hVar.f152y = iVar;
                this.f4807F = hVar;
            }
            this.f4811J = null;
            this.f4812K = null;
        } else {
            throw new IllegalArgumentException(this.f4815O + " is illegal; only @BoxBackgroundMode constants are supported.");
        }
        s();
        x();
        if (this.f4815O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f4816P = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (d.I(getContext())) {
                this.f4816P = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f4830d != null && this.f4815O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f4830d;
                Method method = C0167x0.f1675a;
                C0167x0.setPaddingRelative(editText, editText.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), this.f4830d.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (d.I(getContext())) {
                EditText editText2 = this.f4830d;
                Method method2 = C0167x0.f1675a;
                C0167x0.setPaddingRelative(editText2, editText2.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), this.f4830d.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f4815O != 0) {
            t();
        }
        EditText editText3 = this.f4830d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i4 = this.f4815O;
                if (i4 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i4 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public final void j() {
        if (e()) {
            int width = this.f4830d.getWidth();
            int gravity = this.f4830d.getGravity();
            C0619g gVar = this.f4866v0;
            RectF rectF = this.f4825a0;
            gVar.getCollapsedTextActualBounds(rectF, width, gravity);
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                float f2 = rectF.left;
                float f3 = (float) this.N;
                rectF.left = f2 - f3;
                rectF.right += f3;
                rectF.offset((float) (-getPaddingLeft()), (((float) (-getPaddingTop())) - (rectF.height() / 2.0f)) + ((float) this.f4817Q));
                C0026k kVar = (C0026k) this.f4807F;
                kVar.getClass();
                kVar.n(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
        }
    }

    public final void l(C0564m0 m0Var, int i2) {
        try {
            Y.C.setTextAppearance(m0Var, i2);
            if (Build.VERSION.SDK_INT < 23 || m0Var.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        Y.C.setTextAppearance(m0Var, 2131820954);
        m0Var.setTextColor(g.b(getContext(), R.color.design_error));
    }

    public final boolean m() {
        z zVar = this.f4841j;
        if (zVar.f227o != 1 || zVar.f230r == null || TextUtils.isEmpty(zVar.f228p)) {
            return false;
        }
        return true;
    }

    public final void n(Editable editable) {
        int i2;
        boolean z2;
        int i3;
        ((G) this.f4849n).getClass();
        if (editable != null) {
            i2 = editable.length();
        } else {
            i2 = 0;
        }
        boolean z3 = this.f4847m;
        int i4 = this.f4845l;
        String str = null;
        if (i4 == -1) {
            this.f4851o.setText(String.valueOf(i2));
            this.f4851o.setContentDescription((CharSequence) null);
            this.f4847m = false;
        } else {
            if (i2 > i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f4847m = z2;
            Context context = getContext();
            C0564m0 m0Var = this.f4851o;
            int i5 = this.f4845l;
            if (this.f4847m) {
                i3 = R.string.character_counter_overflowed_content_description;
            } else {
                i3 = R.string.character_counter_content_description;
            }
            m0Var.setContentDescription(context.getString(i3, new Object[]{Integer.valueOf(i2), Integer.valueOf(i5)}));
            if (z3 != this.f4847m) {
                o();
            }
            c c3 = c.c();
            C0564m0 m0Var2 = this.f4851o;
            String string = getContext().getString(R.string.character_counter_pattern, new Object[]{Integer.valueOf(i2), Integer.valueOf(this.f4845l)});
            if (string == null) {
                c3.getClass();
            } else {
                str = c3.d(string, c3.f1455c).toString();
            }
            m0Var2.setText(str);
        }
        if (this.f4830d != null && z3 != this.f4847m) {
            u(false, false);
            x();
            r();
        }
    }

    public final void o() {
        int i2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0564m0 m0Var = this.f4851o;
        if (m0Var != null) {
            if (this.f4847m) {
                i2 = this.f4853p;
            } else {
                i2 = this.f4855q;
            }
            l(m0Var, i2);
            if (!this.f4847m && (colorStateList2 = this.f4871y) != null) {
                this.f4851o.setTextColor(colorStateList2);
            }
            if (this.f4847m && (colorStateList = this.f4873z) != null) {
                this.f4851o.setTextColor(colorStateList);
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f4866v0.maybeUpdateFontWeightAdjustment(configuration);
    }

    public void onGlobalLayout() {
        int max;
        v vVar = this.f4828c;
        vVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z2 = false;
        this.f4803B0 = false;
        if (this.f4830d != null && this.f4830d.getMeasuredHeight() < (max = Math.max(vVar.getMeasuredHeight(), this.f4826b.getMeasuredHeight()))) {
            this.f4830d.setMinimumHeight(max);
            z2 = true;
        }
        boolean q2 = q();
        if (z2 || q2) {
            this.f4830d.post(new C0019d(2, this));
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        super.onLayout(z2, i2, i3, i4, i5);
        EditText editText = this.f4830d;
        if (editText != null) {
            Rect rect = this.f4822V;
            C0620h.getDescendantRect(this, editText, rect);
            C0761h hVar = this.f4811J;
            if (hVar != null) {
                int i8 = rect.bottom;
                hVar.setBounds(rect.left, i8 - this.f4818R, rect.right, i8);
            }
            C0761h hVar2 = this.f4812K;
            if (hVar2 != null) {
                int i9 = rect.bottom;
                hVar2.setBounds(rect.left, i9 - this.f4819S, rect.right, i9);
            }
            if (this.f4804C) {
                float textSize = this.f4830d.getTextSize();
                C0619g gVar = this.f4866v0;
                gVar.setExpandedTextSize(textSize);
                int gravity = this.f4830d.getGravity();
                gVar.setCollapsedTextGravity((gravity & -113) | 48);
                gVar.setExpandedTextGravity(gravity);
                if (this.f4830d != null) {
                    boolean c3 = o1.M.c(this);
                    int i10 = rect.bottom;
                    Rect rect2 = this.f4823W;
                    rect2.bottom = i10;
                    int i11 = this.f4815O;
                    if (i11 == 1) {
                        rect2.left = g(rect.left, c3);
                        rect2.top = rect.top + this.f4816P;
                        rect2.right = h(rect.right, c3);
                    } else if (i11 != 2) {
                        rect2.left = g(rect.left, c3);
                        rect2.top = getPaddingTop();
                        rect2.right = h(rect.right, c3);
                    } else {
                        rect2.left = this.f4830d.getPaddingLeft() + rect.left;
                        rect2.top = rect.top - c();
                        rect2.right = rect.right - this.f4830d.getPaddingRight();
                    }
                    gVar.setCollapsedBounds(rect2);
                    if (this.f4830d != null) {
                        TextPaint textPaint = gVar.f6427T;
                        textPaint.setTextSize(gVar.f6455l);
                        textPaint.setTypeface(gVar.f6473y);
                        textPaint.setLetterSpacing(gVar.f6445f0);
                        float f2 = -textPaint.ascent();
                        rect2.left = this.f4830d.getCompoundPaddingLeft() + rect.left;
                        if (this.f4815O != 1 || this.f4830d.getMinLines() > 1) {
                            i6 = rect.top + this.f4830d.getCompoundPaddingTop();
                        } else {
                            i6 = (int) (((float) rect.centerY()) - (f2 / 2.0f));
                        }
                        rect2.top = i6;
                        rect2.right = rect.right - this.f4830d.getCompoundPaddingRight();
                        if (this.f4815O != 1 || this.f4830d.getMinLines() > 1) {
                            i7 = rect.bottom - this.f4830d.getCompoundPaddingBottom();
                        } else {
                            i7 = (int) (((float) rect2.top) + f2);
                        }
                        rect2.bottom = i7;
                        gVar.setExpandedBounds(rect2);
                        gVar.recalculate();
                        if (e() && !this.f4864u0) {
                            j();
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            }
        }
    }

    public final void onMeasure(int i2, int i3) {
        EditText editText;
        super.onMeasure(i2, i3);
        boolean z2 = this.f4803B0;
        v vVar = this.f4828c;
        if (!z2) {
            vVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f4803B0 = true;
        }
        if (!(this.f4861t == null || (editText = this.f4830d) == null)) {
            this.f4861t.setGravity(editText.getGravity());
            this.f4861t.setPadding(this.f4830d.getCompoundPaddingLeft(), this.f4830d.getCompoundPaddingTop(), this.f4830d.getCompoundPaddingRight(), this.f4830d.getCompoundPaddingBottom());
        }
        vVar.m();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof O)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        O o2 = (O) parcelable;
        super.onRestoreInstanceState(o2.f2075a);
        setError(o2.f129c);
        if (o2.f130d) {
            post(new I(this));
        }
        requestLayout();
    }

    public void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        boolean z2 = true;
        if (i2 != 1) {
            z2 = false;
        }
        if (z2 != this.f4814M) {
            C0756c cVar = this.f4813L.f7368e;
            RectF rectF = this.f4825a0;
            float a3 = cVar.a(rectF);
            float a4 = this.f4813L.f7369f.a(rectF);
            float a5 = this.f4813L.h.a(rectF);
            float a6 = this.f4813L.f7370g.a(rectF);
            C0765l lVar = this.f4813L;
            C0757d dVar = lVar.f7364a;
            C0757d dVar2 = lVar.f7365b;
            C0757d dVar3 = lVar.f7367d;
            C0757d dVar4 = lVar.f7366c;
            C0765l.a aVar = new C0765l.a();
            aVar.f7375a = dVar2;
            float b3 = C0765l.a.b(dVar2);
            if (b3 != -1.0f) {
                aVar.e(b3);
            }
            aVar.f7376b = dVar;
            float b4 = C0765l.a.b(dVar);
            if (b4 != -1.0f) {
                aVar.f(b4);
            }
            aVar.f7378d = dVar4;
            float b5 = C0765l.a.b(dVar4);
            if (b5 != -1.0f) {
                aVar.c(b5);
            }
            aVar.f7377c = dVar3;
            float b6 = C0765l.a.b(dVar3);
            if (b6 != -1.0f) {
                aVar.d(b6);
            }
            aVar.e(a4);
            aVar.f(a3);
            aVar.c(a6);
            aVar.d(a5);
            C0765l a7 = aVar.a();
            this.f4814M = z2;
            setShapeAppearanceModel(a7);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, a0.b, A1.O] */
    public final Parcelable onSaveInstanceState() {
        boolean z2;
        ? bVar = new C0213b(super.onSaveInstanceState());
        if (m()) {
            bVar.f129c = getError();
        }
        v vVar = this.f4828c;
        if (vVar.f188i == 0 || !vVar.f187g.f4695d) {
            z2 = false;
        } else {
            z2 = true;
        }
        bVar.f130d = z2;
        return bVar;
    }

    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f4800A;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue a3 = C0716c.a(context, R.attr.colorControlActivated);
            if (a3 != null) {
                int i2 = a3.resourceId;
                if (i2 != 0) {
                    colorStateList2 = g.c(context, i2);
                } else {
                    int i3 = a3.data;
                    if (i3 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i3);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.f4830d;
        if (editText != null && editText.getTextCursorDrawable() != null) {
            Drawable mutate = L.c.d(this.f4830d.getTextCursorDrawable()).mutate();
            if ((m() || (this.f4851o != null && this.f4847m)) && (colorStateList = this.f4802B) != null) {
                colorStateList2 = colorStateList;
            }
            L.c.setTintList(mutate, colorStateList2);
        }
    }

    @Deprecated
    public void passwordVisibilityToggleRequested(boolean z2) {
        v vVar = this.f4828c;
        if (vVar.f188i == 1) {
            CheckableImageButton checkableImageButton = vVar.f187g;
            checkableImageButton.performClick();
            if (z2) {
                checkableImageButton.jumpDrawablesToCurrentState();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x010d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q() {
        /*
            r10 = this;
            android.widget.EditText r0 = r10.f4830d
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            android.graphics.drawable.Drawable r0 = r10.getStartIconDrawable()
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 1
            if (r0 != 0) goto L_0x0020
            java.lang.CharSequence r0 = r10.getPrefixText()
            if (r0 == 0) goto L_0x005f
            android.widget.TextView r0 = r10.getPrefixTextView()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x005f
        L_0x0020:
            A1.E r0 = r10.f4826b
            int r6 = r0.getMeasuredWidth()
            if (r6 <= 0) goto L_0x005f
            int r0 = r0.getMeasuredWidth()
            android.widget.EditText r6 = r10.f4830d
            int r6 = r6.getPaddingLeft()
            int r0 = r0 - r6
            android.graphics.drawable.ColorDrawable r6 = r10.f4829c0
            if (r6 == 0) goto L_0x003b
            int r6 = r10.f4831d0
            if (r6 == r0) goto L_0x0047
        L_0x003b:
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.f4829c0 = r6
            r10.f4831d0 = r0
            r6.setBounds(r1, r1, r0, r5)
        L_0x0047:
            android.widget.EditText r0 = r10.f4830d
            android.graphics.drawable.Drawable[] r0 = r0.getCompoundDrawablesRelative()
            r6 = r0[r1]
            android.graphics.drawable.ColorDrawable r7 = r10.f4829c0
            if (r6 == r7) goto L_0x0078
            android.widget.EditText r6 = r10.f4830d
            r8 = r0[r5]
            r9 = r0[r3]
            r0 = r0[r4]
            Y.C.setCompoundDrawablesRelative(r6, r7, r8, r9, r0)
            goto L_0x0076
        L_0x005f:
            android.graphics.drawable.ColorDrawable r0 = r10.f4829c0
            if (r0 == 0) goto L_0x0078
            android.widget.EditText r0 = r10.f4830d
            android.graphics.drawable.Drawable[] r0 = r0.getCompoundDrawablesRelative()
            android.widget.EditText r6 = r10.f4830d
            r7 = r0[r5]
            r8 = r0[r3]
            r0 = r0[r4]
            Y.C.setCompoundDrawablesRelative(r6, r2, r7, r8, r0)
            r10.f4829c0 = r2
        L_0x0076:
            r0 = 1
            goto L_0x0079
        L_0x0078:
            r0 = 0
        L_0x0079:
            A1.v r6 = r10.f4828c
            boolean r7 = r6.e()
            if (r7 != 0) goto L_0x008f
            int r7 = r6.f188i
            if (r7 == 0) goto L_0x008b
            boolean r7 = r6.d()
            if (r7 != 0) goto L_0x008f
        L_0x008b:
            java.lang.CharSequence r7 = r6.f195p
            if (r7 == 0) goto L_0x010d
        L_0x008f:
            int r7 = r6.getMeasuredWidth()
            if (r7 <= 0) goto L_0x010d
            n.m0 r7 = r6.f196q
            int r7 = r7.getMeasuredWidth()
            android.widget.EditText r8 = r10.f4830d
            int r8 = r8.getPaddingRight()
            int r7 = r7 - r8
            boolean r8 = r6.e()
            if (r8 == 0) goto L_0x00ab
            com.google.android.material.internal.CheckableImageButton r2 = r6.f183c
            goto L_0x00b7
        L_0x00ab:
            int r8 = r6.f188i
            if (r8 == 0) goto L_0x00b7
            boolean r8 = r6.d()
            if (r8 == 0) goto L_0x00b7
            com.google.android.material.internal.CheckableImageButton r2 = r6.f187g
        L_0x00b7:
            if (r2 == 0) goto L_0x00ca
            int r6 = r2.getMeasuredWidth()
            int r6 = r6 + r7
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.getMarginStart()
            int r7 = r2 + r6
        L_0x00ca:
            android.widget.EditText r2 = r10.f4830d
            android.graphics.drawable.Drawable[] r2 = r2.getCompoundDrawablesRelative()
            android.graphics.drawable.ColorDrawable r6 = r10.f4835f0
            if (r6 == 0) goto L_0x00eb
            int r8 = r10.f4837g0
            if (r8 == r7) goto L_0x00eb
            r10.f4837g0 = r7
            r6.setBounds(r1, r1, r7, r5)
            android.widget.EditText r0 = r10.f4830d
            r1 = r2[r1]
            r3 = r2[r5]
            android.graphics.drawable.ColorDrawable r6 = r10.f4835f0
            r2 = r2[r4]
            Y.C.setCompoundDrawablesRelative(r0, r1, r3, r6, r2)
            return r5
        L_0x00eb:
            if (r6 != 0) goto L_0x00f9
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.f4835f0 = r6
            r10.f4837g0 = r7
            r6.setBounds(r1, r1, r7, r5)
        L_0x00f9:
            r3 = r2[r3]
            android.graphics.drawable.ColorDrawable r6 = r10.f4835f0
            if (r3 == r6) goto L_0x012f
            r10.f4838h0 = r3
            android.widget.EditText r0 = r10.f4830d
            r1 = r2[r1]
            r3 = r2[r5]
            r2 = r2[r4]
            Y.C.setCompoundDrawablesRelative(r0, r1, r3, r6, r2)
            return r5
        L_0x010d:
            android.graphics.drawable.ColorDrawable r6 = r10.f4835f0
            if (r6 == 0) goto L_0x012f
            android.widget.EditText r6 = r10.f4830d
            android.graphics.drawable.Drawable[] r6 = r6.getCompoundDrawablesRelative()
            r3 = r6[r3]
            android.graphics.drawable.ColorDrawable r7 = r10.f4835f0
            if (r3 != r7) goto L_0x012b
            android.widget.EditText r0 = r10.f4830d
            r1 = r6[r1]
            r3 = r6[r5]
            android.graphics.drawable.Drawable r7 = r10.f4838h0
            r4 = r6[r4]
            Y.C.setCompoundDrawablesRelative(r0, r1, r3, r7, r4)
            goto L_0x012c
        L_0x012b:
            r5 = r0
        L_0x012c:
            r10.f4835f0 = r2
            return r5
        L_0x012f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        C0564m0 m0Var;
        EditText editText = this.f4830d;
        if (editText != null && this.f4815O == 0 && (background = editText.getBackground()) != null) {
            int[] iArr = C0595z0.f6269a;
            Drawable mutate = background.mutate();
            if (m()) {
                mutate.setColorFilter(C0592y.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
            } else if (!this.f4847m || (m0Var = this.f4851o) == null) {
                L.c.clearColorFilter(mutate);
                this.f4830d.refreshDrawableState();
            } else {
                mutate.setColorFilter(C0592y.c(m0Var.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public void refreshEndIconDrawableState() {
        v vVar = this.f4828c;
        d.U(vVar.f181a, vVar.f187g, vVar.f190k);
    }

    public void refreshErrorIconDrawableState() {
        v vVar = this.f4828c;
        d.U(vVar.f181a, vVar.f183c, vVar.f184d);
    }

    public void refreshStartIconDrawableState() {
        E e2 = this.f4826b;
        d.U(e2.f113a, e2.f116d, e2.f117e);
    }

    public void removeOnEditTextAttachedListener(L l2) {
        this.f4833e0.remove(l2);
    }

    public void removeOnEndIconChangedListener(M m2) {
        this.f4828c.f189j.remove(m2);
    }

    public final void s() {
        EditText editText = this.f4830d;
        if (editText != null && this.f4807F != null) {
            if ((this.f4810I || editText.getBackground() == null) && this.f4815O != 0) {
                C0167x0.setBackground(this.f4830d, getEditTextBoxBackground());
                this.f4810I = true;
            }
        }
    }

    public void setBoxBackgroundColor(int i2) {
        if (this.f4821U != i2) {
            this.f4821U = i2;
            this.f4852o0 = i2;
            this.f4856q0 = i2;
            this.f4858r0 = i2;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i2) {
        setBoxBackgroundColor(g.b(getContext(), i2));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f4852o0 = defaultColor;
        this.f4821U = defaultColor;
        this.f4854p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f4856q0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f4858r0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i2) {
        if (i2 != this.f4815O) {
            this.f4815O = i2;
            if (this.f4830d != null) {
                i();
            }
        }
    }

    public void setBoxCollapsedPaddingTop(int i2) {
        this.f4816P = i2;
    }

    public void setBoxCornerFamily(int i2) {
        C0765l lVar = this.f4813L;
        lVar.getClass();
        C0765l.a aVar = new C0765l.a(lVar);
        C0756c cVar = this.f4813L.f7368e;
        C0757d a3 = C0762i.a(i2);
        aVar.f7375a = a3;
        float b3 = C0765l.a.b(a3);
        if (b3 != -1.0f) {
            aVar.e(b3);
        }
        aVar.f7379e = cVar;
        C0756c cVar2 = this.f4813L.f7369f;
        C0757d a4 = C0762i.a(i2);
        aVar.f7376b = a4;
        float b4 = C0765l.a.b(a4);
        if (b4 != -1.0f) {
            aVar.f(b4);
        }
        aVar.f7380f = cVar2;
        C0756c cVar3 = this.f4813L.h;
        C0757d a5 = C0762i.a(i2);
        aVar.f7378d = a5;
        float b5 = C0765l.a.b(a5);
        if (b5 != -1.0f) {
            aVar.c(b5);
        }
        aVar.h = cVar3;
        C0756c cVar4 = this.f4813L.f7370g;
        C0757d a6 = C0762i.a(i2);
        aVar.f7377c = a6;
        float b6 = C0765l.a.b(a6);
        if (b6 != -1.0f) {
            aVar.d(b6);
        }
        aVar.f7381g = cVar4;
        this.f4813L = aVar.a();
        b();
    }

    public void setBoxCornerRadii(float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        boolean c3 = o1.M.c(this);
        this.f4814M = c3;
        if (c3) {
            f6 = f3;
        } else {
            f6 = f2;
        }
        if (!c3) {
            f2 = f3;
        }
        if (c3) {
            f7 = f5;
        } else {
            f7 = f4;
        }
        if (!c3) {
            f4 = f5;
        }
        C0761h hVar = this.f4807F;
        if (hVar != null && hVar.i() == f6) {
            C0761h hVar2 = this.f4807F;
            if (hVar2.f7319a.f7341a.f7369f.a(hVar2.g()) == f2) {
                C0761h hVar3 = this.f4807F;
                if (hVar3.f7319a.f7341a.h.a(hVar3.g()) == f7) {
                    C0761h hVar4 = this.f4807F;
                    if (hVar4.f7319a.f7341a.f7370g.a(hVar4.g()) == f4) {
                        return;
                    }
                }
            }
        }
        C0765l lVar = this.f4813L;
        lVar.getClass();
        C0765l.a aVar = new C0765l.a(lVar);
        aVar.e(f6);
        aVar.f(f2);
        aVar.c(f7);
        aVar.d(f4);
        this.f4813L = aVar.a();
        b();
    }

    public void setBoxCornerRadiiResources(int i2, int i3, int i4, int i5) {
        setBoxCornerRadii(getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i3), getContext().getResources().getDimension(i5), getContext().getResources().getDimension(i4));
    }

    public void setBoxStrokeColor(int i2) {
        if (this.f4848m0 != i2) {
            this.f4848m0 = i2;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f4844k0 = colorStateList.getDefaultColor();
            this.f4860s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f4846l0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            this.f4848m0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else if (this.f4848m0 != colorStateList.getDefaultColor()) {
            this.f4848m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f4850n0 != colorStateList) {
            this.f4850n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i2) {
        this.f4818R = i2;
        x();
    }

    public void setBoxStrokeWidthFocused(int i2) {
        this.f4819S = i2;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i2) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i2));
    }

    public void setBoxStrokeWidthResource(int i2) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i2));
    }

    public void setCounterEnabled(boolean z2) {
        if (this.f4843k != z2) {
            Editable editable = null;
            z zVar = this.f4841j;
            if (z2) {
                C0564m0 m0Var = new C0564m0(getContext());
                this.f4851o = m0Var;
                m0Var.setId(R.id.textinput_counter);
                Typeface typeface = this.f4827b0;
                if (typeface != null) {
                    this.f4851o.setTypeface(typeface);
                }
                this.f4851o.setMaxLines(1);
                zVar.a(this.f4851o, 2);
                C0170z.setMarginStart((ViewGroup.MarginLayoutParams) this.f4851o.getLayoutParams(), getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f4851o != null) {
                    EditText editText = this.f4830d;
                    if (editText != null) {
                        editable = editText.getText();
                    }
                    n(editable);
                }
            } else {
                zVar.g(this.f4851o, 2);
                this.f4851o = null;
            }
            this.f4843k = z2;
        }
    }

    public void setCounterMaxLength(int i2) {
        Editable editable;
        if (this.f4845l != i2) {
            if (i2 > 0) {
                this.f4845l = i2;
            } else {
                this.f4845l = -1;
            }
            if (this.f4843k && this.f4851o != null) {
                EditText editText = this.f4830d;
                if (editText == null) {
                    editable = null;
                } else {
                    editable = editText.getText();
                }
                n(editable);
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i2) {
        if (this.f4853p != i2) {
            this.f4853p = i2;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f4873z != colorStateList) {
            this.f4873z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i2) {
        if (this.f4855q != i2) {
            this.f4855q = i2;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f4871y != colorStateList) {
            this.f4871y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f4800A != colorStateList) {
            this.f4800A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f4802B != colorStateList) {
            this.f4802B = colorStateList;
            if (m() || (this.f4851o != null && this.f4847m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f4840i0 = colorStateList;
        this.f4842j0 = colorStateList;
        if (this.f4830d != null) {
            u(false, false);
        }
    }

    public void setEnabled(boolean z2) {
        k(this, z2);
        super.setEnabled(z2);
    }

    public void setEndIconActivated(boolean z2) {
        this.f4828c.f187g.setActivated(z2);
    }

    public void setEndIconCheckable(boolean z2) {
        this.f4828c.f187g.setCheckable(z2);
    }

    public void setEndIconContentDescription(int i2) {
        v vVar = this.f4828c;
        CharSequence text = i2 != 0 ? vVar.getResources().getText(i2) : null;
        CheckableImageButton checkableImageButton = vVar.f187g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i2) {
        v vVar = this.f4828c;
        Drawable q2 = i2 != 0 ? H.q(vVar.getContext(), i2) : null;
        CheckableImageButton checkableImageButton = vVar.f187g;
        checkableImageButton.setImageDrawable(q2);
        if (q2 != null) {
            ColorStateList colorStateList = vVar.f190k;
            PorterDuff.Mode mode = vVar.f191l;
            TextInputLayout textInputLayout = vVar.f181a;
            d.c(textInputLayout, checkableImageButton, colorStateList, mode);
            d.U(textInputLayout, checkableImageButton, vVar.f190k);
        }
    }

    public void setEndIconMinSize(int i2) {
        v vVar = this.f4828c;
        if (i2 < 0) {
            vVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        } else if (i2 != vVar.f192m) {
            vVar.f192m = i2;
            CheckableImageButton checkableImageButton = vVar.f187g;
            checkableImageButton.setMinimumWidth(i2);
            checkableImageButton.setMinimumHeight(i2);
            CheckableImageButton checkableImageButton2 = vVar.f183c;
            checkableImageButton2.setMinimumWidth(i2);
            checkableImageButton2.setMinimumHeight(i2);
        }
    }

    public void setEndIconMode(int i2) {
        this.f4828c.g(i2);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        v vVar = this.f4828c;
        View.OnLongClickListener onLongClickListener = vVar.f194o;
        CheckableImageButton checkableImageButton = vVar.f187g;
        checkableImageButton.setOnClickListener(onClickListener);
        d.V(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        v vVar = this.f4828c;
        vVar.f194o = onLongClickListener;
        CheckableImageButton checkableImageButton = vVar.f187g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        d.V(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        v vVar = this.f4828c;
        vVar.f193n = scaleType;
        vVar.f187g.setScaleType(scaleType);
        vVar.f183c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        v vVar = this.f4828c;
        if (vVar.f190k != colorStateList) {
            vVar.f190k = colorStateList;
            d.c(vVar.f181a, vVar.f187g, colorStateList, vVar.f191l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        v vVar = this.f4828c;
        if (vVar.f191l != mode) {
            vVar.f191l = mode;
            d.c(vVar.f181a, vVar.f187g, vVar.f190k, mode);
        }
    }

    public void setEndIconVisible(boolean z2) {
        this.f4828c.h(z2);
    }

    public void setError(CharSequence charSequence) {
        z zVar = this.f4841j;
        if (!zVar.f229q) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            zVar.c();
            zVar.f228p = charSequence;
            zVar.f230r.setText(charSequence);
            int i2 = zVar.f226n;
            if (i2 != 1) {
                zVar.f227o = 1;
            }
            zVar.i(i2, zVar.f227o, zVar.h(zVar.f230r, charSequence));
            return;
        }
        zVar.f();
    }

    public void setErrorAccessibilityLiveRegion(int i2) {
        z zVar = this.f4841j;
        zVar.f232t = i2;
        C0564m0 m0Var = zVar.f230r;
        if (m0Var != null) {
            C0167x0.setAccessibilityLiveRegion(m0Var, i2);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        z zVar = this.f4841j;
        zVar.f231s = charSequence;
        C0564m0 m0Var = zVar.f230r;
        if (m0Var != null) {
            m0Var.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z2) {
        z zVar = this.f4841j;
        if (zVar.f229q != z2) {
            zVar.c();
            TextInputLayout textInputLayout = zVar.h;
            if (z2) {
                C0564m0 m0Var = new C0564m0(zVar.f220g);
                zVar.f230r = m0Var;
                m0Var.setId(R.id.textinput_error);
                zVar.f230r.setTextAlignment(5);
                Typeface typeface = zVar.f213B;
                if (typeface != null) {
                    zVar.f230r.setTypeface(typeface);
                }
                int i2 = zVar.f233u;
                zVar.f233u = i2;
                C0564m0 m0Var2 = zVar.f230r;
                if (m0Var2 != null) {
                    textInputLayout.l(m0Var2, i2);
                }
                ColorStateList colorStateList = zVar.f234v;
                zVar.f234v = colorStateList;
                C0564m0 m0Var3 = zVar.f230r;
                if (!(m0Var3 == null || colorStateList == null)) {
                    m0Var3.setTextColor(colorStateList);
                }
                CharSequence charSequence = zVar.f231s;
                zVar.f231s = charSequence;
                C0564m0 m0Var4 = zVar.f230r;
                if (m0Var4 != null) {
                    m0Var4.setContentDescription(charSequence);
                }
                int i3 = zVar.f232t;
                zVar.f232t = i3;
                C0564m0 m0Var5 = zVar.f230r;
                if (m0Var5 != null) {
                    C0167x0.setAccessibilityLiveRegion(m0Var5, i3);
                }
                zVar.f230r.setVisibility(4);
                zVar.a(zVar.f230r, 0);
            } else {
                zVar.f();
                zVar.g(zVar.f230r, 0);
                zVar.f230r = null;
                textInputLayout.r();
                textInputLayout.x();
            }
            zVar.f229q = z2;
        }
    }

    public void setErrorIconDrawable(int i2) {
        v vVar = this.f4828c;
        vVar.i(i2 != 0 ? H.q(vVar.getContext(), i2) : null);
        d.U(vVar.f181a, vVar.f183c, vVar.f184d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        v vVar = this.f4828c;
        CheckableImageButton checkableImageButton = vVar.f183c;
        View.OnLongClickListener onLongClickListener = vVar.f186f;
        checkableImageButton.setOnClickListener(onClickListener);
        d.V(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        v vVar = this.f4828c;
        vVar.f186f = onLongClickListener;
        CheckableImageButton checkableImageButton = vVar.f183c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        d.V(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        v vVar = this.f4828c;
        if (vVar.f184d != colorStateList) {
            vVar.f184d = colorStateList;
            d.c(vVar.f181a, vVar.f183c, colorStateList, vVar.f185e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        v vVar = this.f4828c;
        if (vVar.f185e != mode) {
            vVar.f185e = mode;
            d.c(vVar.f181a, vVar.f183c, vVar.f184d, mode);
        }
    }

    public void setErrorTextAppearance(int i2) {
        z zVar = this.f4841j;
        zVar.f233u = i2;
        C0564m0 m0Var = zVar.f230r;
        if (m0Var != null) {
            zVar.h.l(m0Var, i2);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        z zVar = this.f4841j;
        zVar.f234v = colorStateList;
        C0564m0 m0Var = zVar.f230r;
        if (m0Var != null && colorStateList != null) {
            m0Var.setTextColor(colorStateList);
        }
    }

    public void setExpandedHintEnabled(boolean z2) {
        if (this.f4868w0 != z2) {
            this.f4868w0 = z2;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        z zVar = this.f4841j;
        if (!isEmpty) {
            if (!zVar.f236x) {
                setHelperTextEnabled(true);
            }
            zVar.c();
            zVar.f235w = charSequence;
            zVar.f237y.setText(charSequence);
            int i2 = zVar.f226n;
            if (i2 != 2) {
                zVar.f227o = 2;
            }
            zVar.i(i2, zVar.f227o, zVar.h(zVar.f237y, charSequence));
        } else if (zVar.f236x) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        z zVar = this.f4841j;
        zVar.f212A = colorStateList;
        C0564m0 m0Var = zVar.f237y;
        if (m0Var != null && colorStateList != null) {
            m0Var.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z2) {
        z zVar = this.f4841j;
        if (zVar.f236x != z2) {
            zVar.c();
            if (z2) {
                C0564m0 m0Var = new C0564m0(zVar.f220g);
                zVar.f237y = m0Var;
                m0Var.setId(R.id.textinput_helper_text);
                zVar.f237y.setTextAlignment(5);
                Typeface typeface = zVar.f213B;
                if (typeface != null) {
                    zVar.f237y.setTypeface(typeface);
                }
                zVar.f237y.setVisibility(4);
                C0167x0.setAccessibilityLiveRegion(zVar.f237y, 1);
                int i2 = zVar.f238z;
                zVar.f238z = i2;
                C0564m0 m0Var2 = zVar.f237y;
                if (m0Var2 != null) {
                    Y.C.setTextAppearance(m0Var2, i2);
                }
                ColorStateList colorStateList = zVar.f212A;
                zVar.f212A = colorStateList;
                C0564m0 m0Var3 = zVar.f237y;
                if (!(m0Var3 == null || colorStateList == null)) {
                    m0Var3.setTextColor(colorStateList);
                }
                zVar.a(zVar.f237y, 1);
                zVar.f237y.setAccessibilityDelegate(new y(zVar));
            } else {
                zVar.c();
                int i3 = zVar.f226n;
                if (i3 == 2) {
                    zVar.f227o = 0;
                }
                zVar.i(i3, zVar.f227o, zVar.h(zVar.f237y, ""));
                zVar.g(zVar.f237y, 1);
                zVar.f237y = null;
                TextInputLayout textInputLayout = zVar.h;
                textInputLayout.r();
                textInputLayout.x();
            }
            zVar.f236x = z2;
        }
    }

    public void setHelperTextTextAppearance(int i2) {
        z zVar = this.f4841j;
        zVar.f238z = i2;
        C0564m0 m0Var = zVar.f237y;
        if (m0Var != null) {
            Y.C.setTextAppearance(m0Var, i2);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f4804C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z2) {
        this.f4870x0 = z2;
    }

    public void setHintEnabled(boolean z2) {
        if (z2 != this.f4804C) {
            this.f4804C = z2;
            if (!z2) {
                this.f4806E = false;
                if (!TextUtils.isEmpty(this.f4805D) && TextUtils.isEmpty(this.f4830d.getHint())) {
                    this.f4830d.setHint(this.f4805D);
                }
                setHintInternal((CharSequence) null);
            } else {
                CharSequence hint = this.f4830d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f4805D)) {
                        setHint(hint);
                    }
                    this.f4830d.setHint((CharSequence) null);
                }
                this.f4806E = true;
            }
            if (this.f4830d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i2) {
        C0619g gVar = this.f4866v0;
        gVar.setCollapsedTextAppearance(i2);
        this.f4842j0 = gVar.f6461o;
        if (this.f4830d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f4842j0 != colorStateList) {
            if (this.f4840i0 == null) {
                this.f4866v0.setCollapsedTextColor(colorStateList);
            }
            this.f4842j0 = colorStateList;
            if (this.f4830d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(K k2) {
        this.f4849n = k2;
    }

    public void setMaxEms(int i2) {
        this.f4836g = i2;
        EditText editText = this.f4830d;
        if (editText != null && i2 != -1) {
            editText.setMaxEms(i2);
        }
    }

    public void setMaxWidth(int i2) {
        this.f4839i = i2;
        EditText editText = this.f4830d;
        if (editText != null && i2 != -1) {
            editText.setMaxWidth(i2);
        }
    }

    public void setMaxWidthResource(int i2) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    public void setMinEms(int i2) {
        this.f4834f = i2;
        EditText editText = this.f4830d;
        if (editText != null && i2 != -1) {
            editText.setMinEms(i2);
        }
    }

    public void setMinWidth(int i2) {
        this.h = i2;
        EditText editText = this.f4830d;
        if (editText != null && i2 != -1) {
            editText.setMinWidth(i2);
        }
    }

    public void setMinWidthResource(int i2) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i2) {
        v vVar = this.f4828c;
        vVar.f187g.setContentDescription(i2 != 0 ? vVar.getResources().getText(i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i2) {
        v vVar = this.f4828c;
        vVar.f187g.setImageDrawable(i2 != 0 ? H.q(vVar.getContext(), i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z2) {
        v vVar = this.f4828c;
        if (z2 && vVar.f188i != 1) {
            vVar.g(1);
        } else if (!z2) {
            vVar.g(0);
        } else {
            vVar.getClass();
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        v vVar = this.f4828c;
        vVar.f190k = colorStateList;
        d.c(vVar.f181a, vVar.f187g, colorStateList, vVar.f191l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        v vVar = this.f4828c;
        vVar.f191l = mode;
        d.c(vVar.f181a, vVar.f187g, vVar.f190k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        Editable editable;
        if (this.f4861t == null) {
            C0564m0 m0Var = new C0564m0(getContext());
            this.f4861t = m0Var;
            m0Var.setId(R.id.textinput_placeholder);
            C0167x0.setImportantForAccessibility(this.f4861t, 2);
            C0662m d3 = d();
            this.f4867w = d3;
            d3.f6556b = 67;
            this.f4869x = d();
            setPlaceholderTextAppearance(this.f4865v);
            setPlaceholderTextColor(this.f4863u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f4859s) {
                setPlaceholderTextEnabled(true);
            }
            this.f4857r = charSequence;
        }
        EditText editText = this.f4830d;
        if (editText == null) {
            editable = null;
        } else {
            editable = editText.getText();
        }
        v(editable);
    }

    public void setPlaceholderTextAppearance(int i2) {
        this.f4865v = i2;
        C0564m0 m0Var = this.f4861t;
        if (m0Var != null) {
            Y.C.setTextAppearance(m0Var, i2);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f4863u != colorStateList) {
            this.f4863u = colorStateList;
            C0564m0 m0Var = this.f4861t;
            if (m0Var != null && colorStateList != null) {
                m0Var.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        CharSequence charSequence2;
        E e2 = this.f4826b;
        e2.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        e2.f115c = charSequence2;
        e2.f114b.setText(charSequence);
        e2.e();
    }

    public void setPrefixTextAppearance(int i2) {
        Y.C.setTextAppearance(this.f4826b.f114b, i2);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f4826b.f114b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        C0761h hVar = this.f4807F;
        if (hVar != null && hVar.f7319a.f7341a != lVar) {
            this.f4813L = lVar;
            b();
        }
    }

    public void setStartIconCheckable(boolean z2) {
        this.f4826b.f116d.setCheckable(z2);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f4826b.f116d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i2) {
        setStartIconDrawable(i2 != 0 ? H.q(getContext(), i2) : null);
    }

    public void setStartIconMinSize(int i2) {
        E e2 = this.f4826b;
        if (i2 < 0) {
            e2.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        } else if (i2 != e2.f119g) {
            e2.f119g = i2;
            CheckableImageButton checkableImageButton = e2.f116d;
            checkableImageButton.setMinimumWidth(i2);
            checkableImageButton.setMinimumHeight(i2);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        E e2 = this.f4826b;
        View.OnLongClickListener onLongClickListener = e2.f120i;
        CheckableImageButton checkableImageButton = e2.f116d;
        checkableImageButton.setOnClickListener(onClickListener);
        d.V(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        E e2 = this.f4826b;
        e2.f120i = onLongClickListener;
        CheckableImageButton checkableImageButton = e2.f116d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        d.V(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        E e2 = this.f4826b;
        e2.h = scaleType;
        e2.f116d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        E e2 = this.f4826b;
        if (e2.f117e != colorStateList) {
            e2.f117e = colorStateList;
            d.c(e2.f113a, e2.f116d, colorStateList, e2.f118f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        E e2 = this.f4826b;
        if (e2.f118f != mode) {
            e2.f118f = mode;
            d.c(e2.f113a, e2.f116d, e2.f117e, mode);
        }
    }

    public void setStartIconVisible(boolean z2) {
        this.f4826b.c(z2);
    }

    public void setSuffixText(CharSequence charSequence) {
        CharSequence charSequence2;
        v vVar = this.f4828c;
        vVar.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        vVar.f195p = charSequence2;
        vVar.f196q.setText(charSequence);
        vVar.n();
    }

    public void setSuffixTextAppearance(int i2) {
        Y.C.setTextAppearance(this.f4828c.f196q, i2);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f4828c.f196q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(a aVar) {
        EditText editText = this.f4830d;
        if (editText != null) {
            C0167x0.setAccessibilityDelegate(editText, aVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f4827b0) {
            this.f4827b0 = typeface;
            this.f4866v0.setTypefaces(typeface);
            z zVar = this.f4841j;
            if (typeface != zVar.f213B) {
                zVar.f213B = typeface;
                C0564m0 m0Var = zVar.f230r;
                if (m0Var != null) {
                    m0Var.setTypeface(typeface);
                }
                C0564m0 m0Var2 = zVar.f237y;
                if (m0Var2 != null) {
                    m0Var2.setTypeface(typeface);
                }
            }
            C0564m0 m0Var3 = this.f4851o;
            if (m0Var3 != null) {
                m0Var3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f4815O != 1) {
            FrameLayout frameLayout = this.f4824a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int c3 = c();
            if (c3 != layoutParams.topMargin) {
                layoutParams.topMargin = c3;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        ColorStateList colorStateList;
        C0564m0 m0Var;
        ColorStateList colorStateList2;
        int i2;
        boolean isEnabled = isEnabled();
        EditText editText = this.f4830d;
        if (editText == null || TextUtils.isEmpty(editText.getText())) {
            z4 = false;
        } else {
            z4 = true;
        }
        EditText editText2 = this.f4830d;
        if (editText2 == null || !editText2.hasFocus()) {
            z5 = false;
        } else {
            z5 = true;
        }
        ColorStateList colorStateList3 = this.f4840i0;
        C0619g gVar = this.f4866v0;
        if (colorStateList3 != null) {
            gVar.setCollapsedAndExpandedTextColor(colorStateList3);
        }
        Editable editable = null;
        if (!isEnabled) {
            ColorStateList colorStateList4 = this.f4840i0;
            if (colorStateList4 != null) {
                i2 = colorStateList4.getColorForState(new int[]{-16842910}, this.f4860s0);
            } else {
                i2 = this.f4860s0;
            }
            gVar.setCollapsedAndExpandedTextColor(ColorStateList.valueOf(i2));
        } else if (m()) {
            C0564m0 m0Var2 = this.f4841j.f230r;
            if (m0Var2 != null) {
                colorStateList2 = m0Var2.getTextColors();
            } else {
                colorStateList2 = null;
            }
            gVar.setCollapsedAndExpandedTextColor(colorStateList2);
        } else if (this.f4847m && (m0Var = this.f4851o) != null) {
            gVar.setCollapsedAndExpandedTextColor(m0Var.getTextColors());
        } else if (z5 && (colorStateList = this.f4842j0) != null) {
            gVar.setCollapsedTextColor(colorStateList);
        }
        v vVar = this.f4828c;
        E e2 = this.f4826b;
        if (z4 || !this.f4868w0 || (isEnabled() && z5)) {
            if (z3 || this.f4864u0) {
                ValueAnimator valueAnimator = this.f4872y0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f4872y0.cancel();
                }
                if (!z2 || !this.f4870x0) {
                    gVar.setExpansionFraction(1.0f);
                } else {
                    a(1.0f);
                }
                this.f4864u0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f4830d;
                if (editText3 != null) {
                    editable = editText3.getText();
                }
                v(editable);
                e2.f121j = false;
                e2.e();
                vVar.f197r = false;
                vVar.n();
            }
        } else if (z3 || !this.f4864u0) {
            ValueAnimator valueAnimator2 = this.f4872y0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f4872y0.cancel();
            }
            if (!z2 || !this.f4870x0) {
                gVar.setExpansionFraction(0.0f);
            } else {
                a(0.0f);
            }
            if (e() && !((C0026k) this.f4807F).f152y.f150v.isEmpty() && e()) {
                ((C0026k) this.f4807F).n(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f4864u0 = true;
            C0564m0 m0Var3 = this.f4861t;
            if (m0Var3 != null && this.f4859s) {
                m0Var3.setText((CharSequence) null);
                C0647K.beginDelayedTransition(this.f4824a, this.f4869x);
                this.f4861t.setVisibility(4);
            }
            e2.f121j = true;
            e2.e();
            vVar.f197r = true;
            vVar.n();
        }
    }

    public final void v(Editable editable) {
        int i2;
        ((G) this.f4849n).getClass();
        if (editable != null) {
            i2 = editable.length();
        } else {
            i2 = 0;
        }
        FrameLayout frameLayout = this.f4824a;
        if (i2 != 0 || this.f4864u0) {
            C0564m0 m0Var = this.f4861t;
            if (m0Var != null && this.f4859s) {
                m0Var.setText((CharSequence) null);
                C0647K.beginDelayedTransition(frameLayout, this.f4869x);
                this.f4861t.setVisibility(4);
            }
        } else if (this.f4861t != null && this.f4859s && !TextUtils.isEmpty(this.f4857r)) {
            this.f4861t.setText(this.f4857r);
            C0647K.beginDelayedTransition(frameLayout, this.f4867w);
            this.f4861t.setVisibility(0);
            this.f4861t.bringToFront();
            announceForAccessibility(this.f4857r);
        }
    }

    public final void w(boolean z2, boolean z3) {
        int defaultColor = this.f4850n0.getDefaultColor();
        int colorForState = this.f4850n0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f4850n0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z2) {
            this.f4820T = colorForState2;
        } else if (z3) {
            this.f4820T = colorForState;
        } else {
            this.f4820T = defaultColor;
        }
    }

    public final void x() {
        boolean z2;
        C0564m0 m0Var;
        EditText editText;
        EditText editText2;
        if (this.f4807F != null && this.f4815O != 0) {
            boolean z3 = false;
            if (isFocused() || ((editText2 = this.f4830d) != null && editText2.hasFocus())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (isHovered() || ((editText = this.f4830d) != null && editText.isHovered())) {
                z3 = true;
            }
            if (!isEnabled()) {
                this.f4820T = this.f4860s0;
            } else if (m()) {
                if (this.f4850n0 != null) {
                    w(z2, z3);
                } else {
                    this.f4820T = getErrorCurrentTextColors();
                }
            } else if (!this.f4847m || (m0Var = this.f4851o) == null) {
                if (z2) {
                    this.f4820T = this.f4848m0;
                } else if (z3) {
                    this.f4820T = this.f4846l0;
                } else {
                    this.f4820T = this.f4844k0;
                }
            } else if (this.f4850n0 != null) {
                w(z2, z3);
            } else {
                this.f4820T = m0Var.getCurrentTextColor();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                p();
            }
            v vVar = this.f4828c;
            vVar.l();
            CheckableImageButton checkableImageButton = vVar.f183c;
            ColorStateList colorStateList = vVar.f184d;
            TextInputLayout textInputLayout = vVar.f181a;
            d.U(textInputLayout, checkableImageButton, colorStateList);
            ColorStateList colorStateList2 = vVar.f190k;
            CheckableImageButton checkableImageButton2 = vVar.f187g;
            d.U(textInputLayout, checkableImageButton2, colorStateList2);
            if (vVar.b() instanceof q) {
                if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                    d.c(textInputLayout, checkableImageButton2, vVar.f190k, vVar.f191l);
                } else {
                    Drawable mutate = L.c.d(checkableImageButton2.getDrawable()).mutate();
                    L.c.setTint(mutate, textInputLayout.getErrorCurrentTextColors());
                    checkableImageButton2.setImageDrawable(mutate);
                }
            }
            refreshStartIconDrawableState();
            if (this.f4815O == 2) {
                int i2 = this.f4817Q;
                if (!z2 || !isEnabled()) {
                    this.f4817Q = this.f4818R;
                } else {
                    this.f4817Q = this.f4819S;
                }
                if (this.f4817Q != i2 && e() && !this.f4864u0) {
                    if (e()) {
                        ((C0026k) this.f4807F).n(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    j();
                }
            }
            if (this.f4815O == 1) {
                if (!isEnabled()) {
                    this.f4821U = this.f4854p0;
                } else if (z3 && !z2) {
                    this.f4821U = this.f4858r0;
                } else if (z2) {
                    this.f4821U = this.f4856q0;
                } else {
                    this.f4821U = this.f4852o0;
                }
            }
            b();
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textInputStyle);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f4826b.b(drawable);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TextInputLayout(android.content.Context r20, android.util.AttributeSet r21, int r22) {
        /*
            r19 = this;
            r0 = r19
            r2 = r21
            r4 = r22
            r7 = 2131821377(0x7f110341, float:1.9275495E38)
            r1 = r20
            android.content.Context r1 = C1.a.a(r1, r2, r4, r7)
            r0.<init>(r1, r2, r4)
            r8 = -1
            r0.f4834f = r8
            r0.f4836g = r8
            r0.h = r8
            r0.f4839i = r8
            A1.z r1 = new A1.z
            r1.<init>(r0)
            r0.f4841j = r1
            A1.G r1 = new A1.G
            r3 = 0
            r1.<init>(r3)
            r0.f4849n = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f4822V = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f4823W = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f4825a0 = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f4833e0 = r1
            o1.g r1 = new o1.g
            r1.<init>(r0)
            r0.f4866v0 = r1
            r9 = 0
            r0.f4803B0 = r9
            android.content.Context r3 = r0.getContext()
            r10 = 1
            r0.setOrientation(r10)
            r0.setWillNotDraw(r9)
            r0.setAddStatesFromChildren(r10)
            android.widget.FrameLayout r11 = new android.widget.FrameLayout
            r11.<init>(r3)
            r0.f4824a = r11
            r11.setAddStatesFromChildren(r10)
            android.view.animation.LinearInterpolator r5 = W0.a.f1803a
            r1.setTextSizeInterpolator(r5)
            r1.setPositionInterpolator(r5)
            r5 = 8388659(0x800033, float:1.1755015E-38)
            r1.setCollapsedTextGravity(r5)
            int[] r1 = V0.a.f1776M
            r12 = 22
            r13 = 20
            r14 = 40
            r15 = 45
            r5 = 49
            int[] r6 = new int[]{r12, r13, r14, r15, r5}
            r16 = 49
            r5 = 2131821377(0x7f110341, float:1.9275495E38)
            o1.F.a(r3, r2, r4, r5)
            r13 = r3
            r3 = r1
            r1 = r13
            r13 = 49
            o1.F.b(r1, r2, r3, r4, r5, r6)
            n.A1 r6 = new n.A1
            android.content.res.TypedArray r3 = r1.obtainStyledAttributes(r2, r3, r4, r5)
            r6.<init>(r1, r3)
            A1.E r5 = new A1.E
            r5.<init>(r0, r6)
            r0.f4826b = r5
            r12 = 48
            boolean r12 = r3.getBoolean(r12, r10)
            r0.f4804C = r12
            r12 = 4
            java.lang.CharSequence r12 = r3.getText(r12)
            r0.setHint((java.lang.CharSequence) r12)
            r12 = 47
            boolean r12 = r3.getBoolean(r12, r10)
            r0.f4870x0 = r12
            r12 = 42
            boolean r12 = r3.getBoolean(r12, r10)
            r0.f4868w0 = r12
            r12 = 6
            boolean r17 = r3.hasValue(r12)
            if (r17 == 0) goto L_0x00d5
            int r12 = r3.getInt(r12, r8)
            r0.setMinEms(r12)
            goto L_0x00e3
        L_0x00d5:
            r12 = 3
            boolean r17 = r3.hasValue(r12)
            if (r17 == 0) goto L_0x00e3
            int r12 = r3.getDimensionPixelSize(r12, r8)
            r0.setMinWidth(r12)
        L_0x00e3:
            r12 = 5
            boolean r17 = r3.hasValue(r12)
            r15 = 2
            if (r17 == 0) goto L_0x00f3
            int r12 = r3.getInt(r12, r8)
            r0.setMaxEms(r12)
            goto L_0x0100
        L_0x00f3:
            boolean r12 = r3.hasValue(r15)
            if (r12 == 0) goto L_0x0100
            int r12 = r3.getDimensionPixelSize(r15, r8)
            r0.setMaxWidth(r12)
        L_0x0100:
            w1.l$a r2 = w1.C0765l.b(r1, r2, r4, r7)
            w1.l r2 = r2.a()
            r0.f4813L = r2
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131100414(0x7f0602fe, float:1.7813209E38)
            int r2 = r2.getDimensionPixelOffset(r4)
            r0.N = r2
            r2 = 9
            int r2 = r3.getDimensionPixelOffset(r2, r9)
            r0.f4816P = r2
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131100415(0x7f0602ff, float:1.781321E38)
            int r2 = r2.getDimensionPixelSize(r4)
            r4 = 16
            int r2 = r3.getDimensionPixelSize(r4, r2)
            r0.f4818R = r2
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131100416(0x7f060300, float:1.7813213E38)
            int r2 = r2.getDimensionPixelSize(r4)
            r4 = 17
            int r2 = r3.getDimensionPixelSize(r4, r2)
            r0.f4819S = r2
            int r2 = r0.f4818R
            r0.f4817Q = r2
            r2 = 13
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r3.getDimension(r2, r4)
            r7 = 12
            float r7 = r3.getDimension(r7, r4)
            r12 = 10
            float r12 = r3.getDimension(r12, r4)
            r15 = 11
            float r4 = r3.getDimension(r15, r4)
            w1.l r15 = r0.f4813L
            r15.getClass()
            w1.l$a r14 = new w1.l$a
            r14.<init>(r15)
            r15 = 0
            int r18 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            if (r18 < 0) goto L_0x0175
            r14.e(r2)
        L_0x0175:
            int r2 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r2 < 0) goto L_0x017c
            r14.f(r7)
        L_0x017c:
            int r2 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r2 < 0) goto L_0x0183
            r14.d(r12)
        L_0x0183:
            int r2 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r2 < 0) goto L_0x018a
            r14.c(r4)
        L_0x018a:
            w1.l r2 = r14.a()
            r0.f4813L = r2
            r2 = 7
            android.content.res.ColorStateList r2 = com.bumptech.glide.d.t(r1, r6, r2)
            if (r2 == 0) goto L_0x01f0
            int r4 = r2.getDefaultColor()
            r0.f4852o0 = r4
            r0.f4821U = r4
            boolean r4 = r2.isStateful()
            r7 = 16843623(0x1010367, float:2.3696E-38)
            r12 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            if (r4 == 0) goto L_0x01d0
            int[] r4 = new int[]{r12}
            int r4 = r2.getColorForState(r4, r8)
            r0.f4854p0 = r4
            r4 = 16842908(0x101009c, float:2.3693995E-38)
            r12 = 16842910(0x101009e, float:2.3694E-38)
            int[] r4 = new int[]{r4, r12}
            int r4 = r2.getColorForState(r4, r8)
            r0.f4856q0 = r4
            int[] r4 = new int[]{r7, r12}
            int r2 = r2.getColorForState(r4, r8)
            r0.f4858r0 = r2
            goto L_0x01fa
        L_0x01d0:
            int r2 = r0.f4852o0
            r0.f4856q0 = r2
            r2 = 2131034832(0x7f0502d0, float:1.7680193E38)
            android.content.res.ColorStateList r2 = I.g.c(r1, r2)
            int[] r4 = new int[]{r12}
            int r4 = r2.getColorForState(r4, r8)
            r0.f4854p0 = r4
            int[] r4 = new int[]{r7}
            int r2 = r2.getColorForState(r4, r8)
            r0.f4858r0 = r2
            goto L_0x01fa
        L_0x01f0:
            r0.f4821U = r9
            r0.f4852o0 = r9
            r0.f4854p0 = r9
            r0.f4856q0 = r9
            r0.f4858r0 = r9
        L_0x01fa:
            boolean r2 = r3.hasValue(r10)
            if (r2 == 0) goto L_0x0208
            android.content.res.ColorStateList r2 = r6.a(r10)
            r0.f4842j0 = r2
            r0.f4840i0 = r2
        L_0x0208:
            r2 = 14
            android.content.res.ColorStateList r4 = com.bumptech.glide.d.t(r1, r6, r2)
            int r2 = r3.getColor(r2, r9)
            r0.f4848m0 = r2
            r2 = 2131034859(0x7f0502eb, float:1.7680247E38)
            int r2 = I.g.b(r1, r2)
            r0.f4844k0 = r2
            r2 = 2131034860(0x7f0502ec, float:1.768025E38)
            int r2 = I.g.b(r1, r2)
            r0.f4860s0 = r2
            r2 = 2131034863(0x7f0502ef, float:1.7680256E38)
            int r2 = I.g.b(r1, r2)
            r0.f4846l0 = r2
            if (r4 == 0) goto L_0x0234
            r0.setBoxStrokeColorStateList(r4)
        L_0x0234:
            r2 = 15
            boolean r4 = r3.hasValue(r2)
            if (r4 == 0) goto L_0x0243
            android.content.res.ColorStateList r1 = com.bumptech.glide.d.t(r1, r6, r2)
            r0.setBoxStrokeErrorColor(r1)
        L_0x0243:
            int r1 = r3.getResourceId(r13, r8)
            if (r1 == r8) goto L_0x0250
            int r1 = r3.getResourceId(r13, r9)
            r0.setHintTextAppearance(r1)
        L_0x0250:
            r1 = 24
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.f4800A = r1
            r1 = 25
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.f4802B = r1
            r1 = 40
            int r1 = r3.getResourceId(r1, r9)
            r2 = 35
            java.lang.CharSequence r2 = r3.getText(r2)
            r4 = 34
            int r4 = r3.getInt(r4, r10)
            r7 = 36
            boolean r7 = r3.getBoolean(r7, r9)
            r12 = 45
            int r12 = r3.getResourceId(r12, r9)
            r13 = 44
            boolean r13 = r3.getBoolean(r13, r9)
            r14 = 43
            java.lang.CharSequence r14 = r3.getText(r14)
            r15 = 57
            int r15 = r3.getResourceId(r15, r9)
            r10 = 56
            java.lang.CharSequence r10 = r3.getText(r10)
            r8 = 18
            boolean r8 = r3.getBoolean(r8, r9)
            r9 = 19
            r21 = r14
            r14 = -1
            int r9 = r3.getInt(r9, r14)
            r0.setCounterMaxLength(r9)
            r9 = 0
            r14 = 22
            int r14 = r3.getResourceId(r14, r9)
            r0.f4855q = r14
            r14 = 20
            int r14 = r3.getResourceId(r14, r9)
            r0.f4853p = r14
            r14 = 8
            int r14 = r3.getInt(r14, r9)
            r0.setBoxBackgroundMode(r14)
            r0.setErrorContentDescription(r2)
            r0.setErrorAccessibilityLiveRegion(r4)
            int r2 = r0.f4853p
            r0.setCounterOverflowTextAppearance(r2)
            r0.setHelperTextTextAppearance(r12)
            r0.setErrorTextAppearance(r1)
            int r1 = r0.f4855q
            r0.setCounterTextAppearance(r1)
            r0.setPlaceholderText(r10)
            r0.setPlaceholderTextAppearance(r15)
            r1 = 41
            boolean r2 = r3.hasValue(r1)
            if (r2 == 0) goto L_0x02ed
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.setErrorTextColor(r1)
        L_0x02ed:
            r1 = 46
            boolean r2 = r3.hasValue(r1)
            if (r2 == 0) goto L_0x02fc
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.setHelperTextColor(r1)
        L_0x02fc:
            r1 = 50
            boolean r2 = r3.hasValue(r1)
            if (r2 == 0) goto L_0x030b
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.setHintTextColor(r1)
        L_0x030b:
            r1 = 23
            boolean r2 = r3.hasValue(r1)
            if (r2 == 0) goto L_0x031a
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.setCounterTextColor(r1)
        L_0x031a:
            r1 = 21
            boolean r2 = r3.hasValue(r1)
            if (r2 == 0) goto L_0x0329
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.setCounterOverflowTextColor(r1)
        L_0x0329:
            r1 = 58
            boolean r2 = r3.hasValue(r1)
            if (r2 == 0) goto L_0x0338
            android.content.res.ColorStateList r1 = r6.a(r1)
            r0.setPlaceholderTextColor(r1)
        L_0x0338:
            A1.v r1 = new A1.v
            r1.<init>(r0, r6)
            r0.f4828c = r1
            r2 = 1
            r9 = 0
            boolean r3 = r3.getBoolean(r9, r2)
            r6.recycle()
            r4 = 2
            S.C0167x0.setImportantForAccessibility(r0, r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 26
            if (r4 < r6) goto L_0x0355
            S.C0167x0.setImportantForAutofill(r0, r2)
        L_0x0355:
            r11.addView(r5)
            r11.addView(r1)
            r0.addView(r11)
            r0.setEnabled(r3)
            r0.setHelperTextEnabled(r13)
            r0.setErrorEnabled(r7)
            r0.setCounterEnabled(r8)
            r1 = r21
            r0.setHelperText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setHint(int i2) {
        setHint(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setStartIconContentDescription(int i2) {
        setStartIconContentDescription(i2 != 0 ? getResources().getText(i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f4828c.f187g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f4828c.f187g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f4828c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f4828c.f187g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        v vVar = this.f4828c;
        CheckableImageButton checkableImageButton = vVar.f187g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = vVar.f190k;
            PorterDuff.Mode mode = vVar.f191l;
            TextInputLayout textInputLayout = vVar.f181a;
            d.c(textInputLayout, checkableImageButton, colorStateList, mode);
            d.U(textInputLayout, checkableImageButton, vVar.f190k);
        }
    }
}
