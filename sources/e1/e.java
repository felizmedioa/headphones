package e1;

import L.c;
import Y.C0177f;
import Y.C0179h;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k1.C0495c;
import n.C0584u;
import o1.M;
import r0.C0695b;
import r0.f;
import r0.i;

public class e extends C0584u {

    /* renamed from: A  reason: collision with root package name */
    public static final int[][] f5129A = {new int[]{16842910, R.attr.state_error}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: B  reason: collision with root package name */
    public static final int f5130B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f5131y = {R.attr.state_indeterminate};

    /* renamed from: z  reason: collision with root package name */
    public static final int[] f5132z = {R.attr.state_error};

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashSet f5133e;

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashSet f5134f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f5135g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5136i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5137j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f5138k;

    /* renamed from: l  reason: collision with root package name */
    public Drawable f5139l;

    /* renamed from: m  reason: collision with root package name */
    public Drawable f5140m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f5141n;

    /* renamed from: o  reason: collision with root package name */
    public ColorStateList f5142o;

    /* renamed from: p  reason: collision with root package name */
    public ColorStateList f5143p;

    /* renamed from: q  reason: collision with root package name */
    public PorterDuff.Mode f5144q;

    /* renamed from: r  reason: collision with root package name */
    public int f5145r;

    /* renamed from: s  reason: collision with root package name */
    public int[] f5146s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5147t;

    /* renamed from: u  reason: collision with root package name */
    public CharSequence f5148u;

    /* renamed from: v  reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f5149v;

    /* renamed from: w  reason: collision with root package name */
    public final i f5150w;

    /* renamed from: x  reason: collision with root package name */
    public final C0411a f5151x;

    public e(Context context) {
        this(context, (AttributeSet) null);
    }

    private String getButtonStateDescription() {
        int i2 = this.f5145r;
        if (i2 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        if (i2 == 0) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_unchecked);
        }
        return getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f5135g == null) {
            int r2 = d.r(this, R.attr.colorControlActivated);
            int r3 = d.r(this, R.attr.colorError);
            int r4 = d.r(this, R.attr.colorSurface);
            int r5 = d.r(this, R.attr.colorOnSurface);
            this.f5135g = new ColorStateList(f5129A, new int[]{d.L(r4, r3, 1.0f), d.L(r4, r2, 1.0f), d.L(r4, r5, 0.54f), d.L(r4, r5, 0.38f), d.L(r4, r5, 0.38f)});
        }
        return this.f5135g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f5142o;
        if (colorStateList != null) {
            return colorStateList;
        }
        if (super.getButtonTintList() != null) {
            return super.getButtonTintList();
        }
        return getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        f fVar;
        this.f5139l = C0495c.a(this.f5139l, this.f5142o, C0177f.b(this));
        this.f5140m = C0495c.a(this.f5140m, this.f5143p, this.f5144q);
        if (this.f5141n) {
            i iVar = this.f5150w;
            if (iVar != null) {
                Drawable drawable = iVar.f6754a;
                C0411a aVar = this.f5151x;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (aVar.f6739a == null) {
                        aVar.f6739a = new C0695b(aVar);
                    }
                    boolean unused = animatedVectorDrawable.unregisterAnimationCallback(aVar.f6739a);
                }
                ArrayList arrayList = iVar.f6751e;
                if (!(arrayList == null || aVar == null)) {
                    arrayList.remove(aVar);
                    if (iVar.f6751e.size() == 0 && (fVar = iVar.f6750d) != null) {
                        iVar.f6748b.f6743b.removeListener(fVar);
                        iVar.f6750d = null;
                    }
                }
                iVar.registerAnimationCallback(aVar);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable2 = this.f5139l;
                if ((drawable2 instanceof AnimatedStateListDrawable) && iVar != null) {
                    ((AnimatedStateListDrawable) drawable2).addTransition(R.id.checked, R.id.unchecked, iVar, false);
                    ((AnimatedStateListDrawable) this.f5139l).addTransition(R.id.indeterminate, R.id.unchecked, iVar, false);
                }
            }
        }
        Drawable drawable3 = this.f5139l;
        if (!(drawable3 == null || (colorStateList2 = this.f5142o) == null)) {
            c.setTintList(drawable3, colorStateList2);
        }
        Drawable drawable4 = this.f5140m;
        if (!(drawable4 == null || (colorStateList = this.f5143p) == null)) {
            c.setTintList(drawable4, colorStateList);
        }
        Drawable drawable5 = this.f5139l;
        Drawable drawable6 = this.f5140m;
        if (drawable5 == null) {
            drawable5 = drawable6;
        } else if (drawable6 != null) {
            int intrinsicWidth = drawable6.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable5.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable6.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable5.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable5.getIntrinsicWidth() || intrinsicHeight > drawable5.getIntrinsicHeight()) {
                float f2 = ((float) intrinsicWidth) / ((float) intrinsicHeight);
                if (f2 >= ((float) drawable5.getIntrinsicWidth()) / ((float) drawable5.getIntrinsicHeight())) {
                    int intrinsicWidth2 = drawable5.getIntrinsicWidth();
                    intrinsicHeight = (int) (((float) intrinsicWidth2) / f2);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable5.getIntrinsicHeight();
                    intrinsicWidth = (int) (f2 * ((float) intrinsicHeight));
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable5, drawable6});
                layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
                layerDrawable.setLayerGravity(1, 17);
                drawable5 = layerDrawable;
            } else {
                LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{drawable5, drawable6});
                int max = Math.max((drawable5.getIntrinsicWidth() - intrinsicWidth) / 2, 0);
                int max2 = Math.max((drawable5.getIntrinsicHeight() - intrinsicHeight) / 2, 0);
                layerDrawable2.setLayerInset(1, max, max2, max, max2);
                drawable5 = layerDrawable2;
            }
        }
        super.setButtonDrawable(drawable5);
        refreshDrawableState();
    }

    public void addOnCheckedStateChangedListener(b bVar) {
        this.f5134f.add(bVar);
    }

    public void addOnErrorChangedListener(c cVar) {
        this.f5133e.add(cVar);
    }

    public void clearOnCheckedStateChangedListeners() {
        this.f5134f.clear();
    }

    public void clearOnErrorChangedListeners() {
        this.f5133e.clear();
    }

    public Drawable getButtonDrawable() {
        return this.f5139l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f5140m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f5143p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f5144q;
    }

    public ColorStateList getButtonTintList() {
        return this.f5142o;
    }

    public int getCheckedState() {
        return this.f5145r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f5138k;
    }

    public final boolean isChecked() {
        if (this.f5145r == 1) {
            return true;
        }
        return false;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h && this.f5142o == null && this.f5143p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public final int[] onCreateDrawableState(int i2) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f5131y);
        }
        if (this.f5137j) {
            View.mergeDrawableStates(onCreateDrawableState, f5132z);
        }
        int i3 = 0;
        while (true) {
            if (i3 >= onCreateDrawableState.length) {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
            int i4 = onCreateDrawableState[i3];
            if (i4 == 16842912) {
                copyOf = onCreateDrawableState;
                break;
            } else if (i4 == 0) {
                copyOf = (int[]) onCreateDrawableState.clone();
                copyOf[i3] = 16842912;
                break;
            } else {
                i3++;
            }
        }
        this.f5146s = copyOf;
        return onCreateDrawableState;
    }

    public final void onDraw(Canvas canvas) {
        Drawable a3;
        int i2;
        if (!this.f5136i || !TextUtils.isEmpty(getText()) || (a3 = C0179h.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        if (M.c(this)) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        int width = ((getWidth() - a3.getIntrinsicWidth()) / 2) * i2;
        int save = canvas.save();
        canvas.translate((float) width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = a3.getBounds();
            c.setHotspotBounds(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f5137j) {
            accessibilityNodeInfo.setText(accessibilityNodeInfo.getText() + ", " + this.f5138k);
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f5128a);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, e1.d] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f5128a = getCheckedState();
        return baseSavedState;
    }

    public void removeOnCheckedStateChangedListener(b bVar) {
        this.f5134f.remove(bVar);
    }

    public void removeOnErrorChangedListener(c cVar) {
        this.f5133e.remove(cVar);
    }

    public void setButtonDrawable(int i2) {
        setButtonDrawable(H.q(getContext(), i2));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f5140m = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i2) {
        setButtonIconDrawable(H.q(getContext(), i2));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f5143p != colorStateList) {
            this.f5143p = colorStateList;
            a();
        }
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f5144q != mode) {
            this.f5144q = mode;
            a();
        }
    }

    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f5142o != colorStateList) {
            this.f5142o = colorStateList;
            a();
        }
    }

    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z2) {
        this.f5136i = z2;
    }

    public void setChecked(boolean z2) {
        setCheckedState(z2 ? 1 : 0);
    }

    public void setCheckedState(int i2) {
        boolean z2;
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f5145r != i2) {
            this.f5145r = i2;
            if (i2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            super.setChecked(z2);
            refreshDrawableState();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30 && this.f5148u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (!this.f5147t) {
                this.f5147t = true;
                LinkedHashSet linkedHashSet = this.f5134f;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                }
                if (!(this.f5145r == 2 || (onCheckedChangeListener = this.f5149v) == null)) {
                    onCheckedChangeListener.onCheckedChanged(this, isChecked());
                }
                if (i3 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                    autofillManager.notifyValueChanged(this);
                }
                this.f5147t = false;
            }
        }
    }

    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f5138k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i2) {
        CharSequence charSequence;
        if (i2 != 0) {
            charSequence = getResources().getText(i2);
        } else {
            charSequence = null;
        }
        setErrorAccessibilityLabel(charSequence);
    }

    public void setErrorShown(boolean z2) {
        if (this.f5137j != z2) {
            this.f5137j = z2;
            refreshDrawableState();
            Iterator it = this.f5133e.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f5149v = onCheckedChangeListener;
    }

    public void setStateDescription(CharSequence charSequence) {
        this.f5148u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 30 && charSequence == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.h = z2;
        if (z2) {
            C0179h.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            C0179h.setButtonTintList(this, (ColorStateList) null);
        }
    }

    public void toggle() {
        setChecked(!isChecked());
    }

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    public void setButtonDrawable(Drawable drawable) {
        this.f5139l = drawable;
        this.f5141n = false;
        a();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x006b A[Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0083 A[Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x013f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(android.content.Context r12, android.util.AttributeSet r13, int r14) {
        /*
            r11 = this;
            r0 = 2131821594(0x7f11041a, float:1.9275936E38)
            android.content.Context r12 = C1.a.a(r12, r13, r14, r0)
            r11.<init>(r12, r13, r14)
            java.util.LinkedHashSet r12 = new java.util.LinkedHashSet
            r12.<init>()
            r11.f5133e = r12
            java.util.LinkedHashSet r12 = new java.util.LinkedHashSet
            r12.<init>()
            r11.f5134f = r12
            android.content.Context r12 = r11.getContext()
            java.lang.String r1 = "parser error"
            java.lang.String r2 = "AnimatedVDCompat"
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 24
            r6 = 2
            r7 = 0
            r8 = 1
            r5 = 2131165392(0x7f0700d0, float:1.7945E38)
            if (r0 < r4) goto L_0x0052
            r0.i r0 = new r0.i
            r0.<init>(r12)
            android.content.res.Resources r1 = r12.getResources()
            android.content.res.Resources$Theme r12 = r12.getTheme()
            java.lang.ThreadLocal r2 = J.r.f1163a
            android.graphics.drawable.Drawable r12 = J.j.a(r1, r5, r12)
            r0.f6754a = r12
            r0.e r1 = r0.f6752f
            r12.setCallback(r1)
            r0.h r12 = new r0.h
            android.graphics.drawable.Drawable r1 = r0.f6754a
            android.graphics.drawable.Drawable$ConstantState r1 = r1.getConstantState()
            r12.<init>(r1)
            goto L_0x0093
        L_0x0052:
            int r0 = r0.i.f6747g
            android.content.res.Resources r0 = r12.getResources()
            android.content.res.XmlResourceParser r0 = r0.getXml(r5)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            android.util.AttributeSet r4 = android.util.Xml.asAttributeSet(r0)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
        L_0x0060:
            int r5 = r0.next()     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            if (r5 == r6) goto L_0x0069
            if (r5 == r8) goto L_0x0069
            goto L_0x0060
        L_0x0069:
            if (r5 != r6) goto L_0x0083
            android.content.res.Resources r5 = r12.getResources()     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            android.content.res.Resources$Theme r9 = r12.getTheme()     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            r0.i r10 = new r0.i     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            r10.<init>(r12)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            r10.inflate(r5, r0, r4, r9)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            r0 = r10
            goto L_0x0093
        L_0x007d:
            r0 = move-exception
            r12 = r0
            goto L_0x008b
        L_0x0080:
            r0 = move-exception
            r12 = r0
            goto L_0x008f
        L_0x0083:
            org.xmlpull.v1.XmlPullParserException r12 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            java.lang.String r0 = "No start tag found"
            r12.<init>(r0)     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
            throw r12     // Catch:{ XmlPullParserException -> 0x0080, IOException -> 0x007d }
        L_0x008b:
            android.util.Log.e(r2, r1, r12)
            goto L_0x0092
        L_0x008f:
            android.util.Log.e(r2, r1, r12)
        L_0x0092:
            r0 = r7
        L_0x0093:
            r11.f5150w = r0
            e1.a r12 = new e1.a
            r12.<init>(r11)
            r11.f5151x = r12
            android.content.Context r0 = r11.getContext()
            android.graphics.drawable.Drawable r12 = Y.C0179h.a(r11)
            r11.f5139l = r12
            android.content.res.ColorStateList r12 = r11.getSuperButtonTintList()
            r11.f5142o = r12
            r11.setSupportButtonTintList(r7)
            int[] r2 = V0.a.f1799x
            r12 = 0
            int[] r5 = new int[r12]
            r4 = 2131821594(0x7f11041a, float:1.9275936E38)
            o1.F.a(r0, r13, r14, r4)
            r1 = r13
            r3 = r14
            o1.F.b(r0, r1, r2, r3, r4, r5)
            n.A1 r5 = new n.A1
            android.content.res.TypedArray r13 = r0.obtainStyledAttributes(r13, r2, r14, r4)
            r5.<init>(r0, r13)
            android.graphics.drawable.Drawable r1 = r5.b(r6)
            r11.f5140m = r1
            android.graphics.drawable.Drawable r1 = r11.f5139l
            if (r1 == 0) goto L_0x0104
            r1 = 2130903628(0x7f03024c, float:1.741408E38)
            boolean r1 = s1.C0716c.b(r0, r1, r12)
            if (r1 == 0) goto L_0x0104
            int r1 = r13.getResourceId(r12, r12)
            int r2 = r13.getResourceId(r8, r12)
            int r3 = f5130B
            if (r1 != r3) goto L_0x0104
            if (r2 != 0) goto L_0x0104
            super.setButtonDrawable((android.graphics.drawable.Drawable) r7)
            r1 = 2131165391(0x7f0700cf, float:1.7944998E38)
            android.graphics.drawable.Drawable r1 = Y1.H.q(r0, r1)
            r11.f5139l = r1
            r11.f5141n = r8
            android.graphics.drawable.Drawable r1 = r11.f5140m
            if (r1 != 0) goto L_0x0104
            r1 = 2131165393(0x7f0700d1, float:1.7945002E38)
            android.graphics.drawable.Drawable r1 = Y1.H.q(r0, r1)
            r11.f5140m = r1
        L_0x0104:
            r1 = 3
            android.content.res.ColorStateList r0 = com.bumptech.glide.d.t(r0, r5, r1)
            r11.f5143p = r0
            r0 = 4
            r1 = -1
            int r0 = r13.getInt(r0, r1)
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r0 = o1.M.d(r0, r1)
            r11.f5144q = r0
            r0 = 10
            boolean r0 = r13.getBoolean(r0, r12)
            r11.h = r0
            r0 = 6
            boolean r0 = r13.getBoolean(r0, r8)
            r11.f5136i = r0
            r0 = 9
            boolean r0 = r13.getBoolean(r0, r12)
            r11.f5137j = r0
            r0 = 8
            java.lang.CharSequence r0 = r13.getText(r0)
            r11.f5138k = r0
            r0 = 7
            boolean r1 = r13.hasValue(r0)
            if (r1 == 0) goto L_0x0146
            int r12 = r13.getInt(r0, r12)
            r11.setCheckedState(r12)
        L_0x0146:
            r5.recycle()
            r11.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.e.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
