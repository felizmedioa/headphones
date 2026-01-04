package androidx.appcompat.widget;

import L.c;
import S.C0167x0;
import Y.C;
import Y1.H;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.emoji2.text.p;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import k.C0490a;
import n.A1;
import n.B;
import n.C0549h0;
import n.C0595z0;
import n.H0;
import n.R1;
import n.u1;
import n.v1;
import n.w1;

public class SwitchCompat extends CompoundButton implements H0 {

    /* renamed from: R  reason: collision with root package name */
    public static final u1 f2444R = new Property(Float.class, "thumbPos");

    /* renamed from: S  reason: collision with root package name */
    public static final int[] f2445S = {16842912};

    /* renamed from: A  reason: collision with root package name */
    public int f2446A;

    /* renamed from: B  reason: collision with root package name */
    public int f2447B;

    /* renamed from: C  reason: collision with root package name */
    public int f2448C;

    /* renamed from: D  reason: collision with root package name */
    public int f2449D;

    /* renamed from: E  reason: collision with root package name */
    public int f2450E;

    /* renamed from: F  reason: collision with root package name */
    public int f2451F;

    /* renamed from: G  reason: collision with root package name */
    public int f2452G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f2453H;

    /* renamed from: I  reason: collision with root package name */
    public final TextPaint f2454I;

    /* renamed from: J  reason: collision with root package name */
    public ColorStateList f2455J;

    /* renamed from: K  reason: collision with root package name */
    public StaticLayout f2456K;

    /* renamed from: L  reason: collision with root package name */
    public StaticLayout f2457L;

    /* renamed from: M  reason: collision with root package name */
    public C0490a f2458M;
    public ObjectAnimator N;

    /* renamed from: O  reason: collision with root package name */
    public B f2459O;

    /* renamed from: P  reason: collision with root package name */
    public v1 f2460P;

    /* renamed from: Q  reason: collision with root package name */
    public final Rect f2461Q;

    /* renamed from: a  reason: collision with root package name */
    public Drawable f2462a;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f2463b;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuff.Mode f2464c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2465d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2466e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f2467f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f2468g;
    public PorterDuff.Mode h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2469i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f2470j;

    /* renamed from: k  reason: collision with root package name */
    public int f2471k;

    /* renamed from: l  reason: collision with root package name */
    public int f2472l;

    /* renamed from: m  reason: collision with root package name */
    public int f2473m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2474n;

    /* renamed from: o  reason: collision with root package name */
    public CharSequence f2475o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f2476p;

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f2477q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f2478r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2479s;

    /* renamed from: t  reason: collision with root package name */
    public int f2480t;

    /* renamed from: u  reason: collision with root package name */
    public final int f2481u;

    /* renamed from: v  reason: collision with root package name */
    public float f2482v;

    /* renamed from: w  reason: collision with root package name */
    public float f2483w;

    /* renamed from: x  reason: collision with root package name */
    public final VelocityTracker f2484x;

    /* renamed from: y  reason: collision with root package name */
    public final int f2485y;

    /* renamed from: z  reason: collision with root package name */
    public float f2486z;

    public SwitchCompat(Context context) {
        this(context, (AttributeSet) null);
    }

    private B getEmojiTextViewHelper() {
        if (this.f2459O == null) {
            this.f2459O = new B(this);
        }
        return this.f2459O;
    }

    private boolean getTargetCheckedState() {
        if (this.f2486z > 0.5f) {
            return true;
        }
        return false;
    }

    private int getThumbOffset() {
        float f2;
        boolean z2 = R1.f6030a;
        if (getLayoutDirection() == 1) {
            f2 = 1.0f - this.f2486z;
        } else {
            f2 = this.f2486z;
        }
        return (int) ((f2 * ((float) getThumbScrollRange())) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f2467f;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.f2461Q;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.f2462a;
        if (drawable2 != null) {
            rect = C0595z0.b(drawable2);
        } else {
            rect = C0595z0.f6271c;
        }
        return ((((this.f2446A - this.f2448C) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f2477q = charSequence;
        B emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod P2 = emojiTextViewHelper.f5934b.f4991a.P(this.f2458M);
        if (P2 != null) {
            charSequence = P2.getTransformation(charSequence, this);
        }
        this.f2478r = charSequence;
        this.f2457L = null;
        if (this.f2479s) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f2475o = charSequence;
        B emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod P2 = emojiTextViewHelper.f5934b.f4991a.P(this.f2458M);
        if (P2 != null) {
            charSequence = P2.getTransformation(charSequence, this);
        }
        this.f2476p = charSequence;
        this.f2456K = null;
        if (this.f2479s) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f2462a;
        if (drawable == null) {
            return;
        }
        if (this.f2465d || this.f2466e) {
            Drawable mutate = c.d(drawable).mutate();
            this.f2462a = mutate;
            if (this.f2465d) {
                c.setTintList(mutate, this.f2463b);
            }
            if (this.f2466e) {
                c.setTintMode(this.f2462a, this.f2464c);
            }
            if (this.f2462a.isStateful()) {
                this.f2462a.setState(getDrawableState());
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f2467f;
        if (drawable == null) {
            return;
        }
        if (this.f2469i || this.f2470j) {
            Drawable mutate = c.d(drawable).mutate();
            this.f2467f = mutate;
            if (this.f2469i) {
                c.setTintList(mutate, this.f2468g);
            }
            if (this.f2470j) {
                c.setTintMode(this.f2467f, this.h);
            }
            if (this.f2467f.isStateful()) {
                this.f2467f.setState(getDrawableState());
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f2475o);
        setTextOffInternal(this.f2477q);
        requestLayout();
    }

    public final void d() {
        if (this.f2460P == null && this.f2459O.f5934b.f4991a.z() && p.f3019l != null) {
            p a3 = p.a();
            int b3 = a3.b();
            if (b3 == 3 || b3 == 0) {
                v1 v1Var = new v1(this);
                this.f2460P = v1Var;
                a3.registerInitCallback(v1Var);
            }
        }
    }

    public void draw(Canvas canvas) {
        Rect rect;
        int i2;
        int i3;
        int i4 = this.f2449D;
        int i5 = this.f2450E;
        int i6 = this.f2451F;
        int i7 = this.f2452G;
        int thumbOffset = getThumbOffset() + i4;
        Drawable drawable = this.f2462a;
        if (drawable != null) {
            rect = C0595z0.b(drawable);
        } else {
            rect = C0595z0.f6271c;
        }
        Drawable drawable2 = this.f2467f;
        Rect rect2 = this.f2461Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i8 = rect2.left;
            thumbOffset += i8;
            if (rect != null) {
                int i9 = rect.left;
                if (i9 > i8) {
                    i4 += i9 - i8;
                }
                int i10 = rect.top;
                int i11 = rect2.top;
                if (i10 > i11) {
                    i2 = (i10 - i11) + i5;
                } else {
                    i2 = i5;
                }
                int i12 = rect.right;
                int i13 = rect2.right;
                if (i12 > i13) {
                    i6 -= i12 - i13;
                }
                int i14 = rect.bottom;
                int i15 = rect2.bottom;
                if (i14 > i15) {
                    i3 = i7 - (i14 - i15);
                    this.f2467f.setBounds(i4, i2, i6, i3);
                }
            } else {
                i2 = i5;
            }
            i3 = i7;
            this.f2467f.setBounds(i4, i2, i6, i3);
        }
        Drawable drawable3 = this.f2462a;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i16 = thumbOffset - rect2.left;
            int i17 = thumbOffset + this.f2448C + rect2.right;
            this.f2462a.setBounds(i16, i5, i17, i7);
            Drawable background = getBackground();
            if (background != null) {
                c.setHotspotBounds(background, i16, i5, i17, i7);
            }
        }
        super.draw(canvas);
    }

    public void drawableHotspotChanged(float f2, float f3) {
        super.drawableHotspotChanged(f2, f3);
        Drawable drawable = this.f2462a;
        if (drawable != null) {
            c.setHotspot(drawable, f2, f3);
        }
        Drawable drawable2 = this.f2467f;
        if (drawable2 != null) {
            c.setHotspot(drawable2, f2, f3);
        }
    }

    public final void drawableStateChanged() {
        boolean z2;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2462a;
        if (drawable == null || !drawable.isStateful()) {
            z2 = false;
        } else {
            z2 = drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f2467f;
        if (drawable2 != null && drawable2.isStateful()) {
            z2 |= drawable2.setState(drawableState);
        }
        if (z2) {
            invalidate();
        }
    }

    public int getCompoundPaddingLeft() {
        boolean z2 = R1.f6030a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f2446A;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.f2473m;
        }
        return compoundPaddingLeft;
    }

    public int getCompoundPaddingRight() {
        boolean z2 = R1.f6030a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f2446A;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.f2473m;
        }
        return compoundPaddingRight;
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C.b(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f2479s;
    }

    public boolean getSplitTrack() {
        return this.f2474n;
    }

    public int getSwitchMinWidth() {
        return this.f2472l;
    }

    public int getSwitchPadding() {
        return this.f2473m;
    }

    public CharSequence getTextOff() {
        return this.f2477q;
    }

    public CharSequence getTextOn() {
        return this.f2475o;
    }

    public Drawable getThumbDrawable() {
        return this.f2462a;
    }

    public final float getThumbPosition() {
        return this.f2486z;
    }

    public int getThumbTextPadding() {
        return this.f2471k;
    }

    public ColorStateList getThumbTintList() {
        return this.f2463b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f2464c;
    }

    public Drawable getTrackDrawable() {
        return this.f2467f;
    }

    public ColorStateList getTrackTintList() {
        return this.f2468g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.h;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2462a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2467f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.N.end();
            this.N = null;
        }
    }

    public final int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f2445S);
        }
        return onCreateDrawableState;
    }

    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        int i2;
        super.onDraw(canvas);
        Drawable drawable = this.f2467f;
        Rect rect = this.f2461Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i3 = this.f2450E;
        int i4 = this.f2452G;
        int i5 = i3 + rect.top;
        int i6 = i4 - rect.bottom;
        Drawable drawable2 = this.f2462a;
        if (drawable != null) {
            if (!this.f2474n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect b3 = C0595z0.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b3.left;
                rect.right -= b3.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        if (getTargetCheckedState()) {
            staticLayout = this.f2456K;
        } else {
            staticLayout = this.f2457L;
        }
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f2455J;
            TextPaint textPaint = this.f2454I;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                i2 = bounds.left + bounds.right;
            } else {
                i2 = getWidth();
            }
            canvas.translate((float) ((i2 / 2) - (staticLayout.getWidth() / 2)), (float) (((i5 + i6) / 2) - (staticLayout.getHeight() / 2)));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            if (isChecked()) {
                charSequence = this.f2475o;
            } else {
                charSequence = this.f2477q;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(text);
                sb.append(' ');
                sb.append(charSequence);
                accessibilityNodeInfo.setText(sb);
            }
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        super.onLayout(z2, i2, i3, i4, i5);
        int i11 = 0;
        if (this.f2462a != null) {
            Drawable drawable = this.f2467f;
            Rect rect = this.f2461Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b3 = C0595z0.b(this.f2462a);
            i6 = Math.max(0, b3.left - rect.left);
            i11 = Math.max(0, b3.right - rect.right);
        } else {
            i6 = 0;
        }
        boolean z3 = R1.f6030a;
        if (getLayoutDirection() == 1) {
            i8 = getPaddingLeft() + i6;
            i7 = ((this.f2446A + i8) - i6) - i11;
        } else {
            i7 = (getWidth() - getPaddingRight()) - i11;
            i8 = (i7 - this.f2446A) + i6 + i11;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = getPaddingTop();
            int i12 = this.f2447B;
            int height = (((getHeight() + paddingTop) - getPaddingBottom()) / 2) - (i12 / 2);
            int i13 = height;
            i9 = i12 + height;
            i10 = i13;
        } else if (gravity != 80) {
            i10 = getPaddingTop();
            i9 = this.f2447B + i10;
        } else {
            i9 = getHeight() - getPaddingBottom();
            i10 = i9 - this.f2447B;
        }
        this.f2449D = i8;
        this.f2450E = i10;
        this.f2452G = i9;
        this.f2451F = i7;
    }

    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        if (this.f2479s) {
            StaticLayout staticLayout = this.f2456K;
            TextPaint textPaint = this.f2454I;
            if (staticLayout == null) {
                CharSequence charSequence = this.f2476p;
                if (charSequence != null) {
                    i9 = (int) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint));
                } else {
                    i9 = 0;
                }
                this.f2456K = new StaticLayout(charSequence, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f2457L == null) {
                CharSequence charSequence2 = this.f2478r;
                if (charSequence2 != null) {
                    i8 = (int) Math.ceil((double) Layout.getDesiredWidth(charSequence2, textPaint));
                } else {
                    i8 = 0;
                }
                this.f2457L = new StaticLayout(charSequence2, textPaint, i8, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f2462a;
        Rect rect = this.f2461Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            i5 = (this.f2462a.getIntrinsicWidth() - rect.left) - rect.right;
            i4 = this.f2462a.getIntrinsicHeight();
        } else {
            i5 = 0;
            i4 = 0;
        }
        if (this.f2479s) {
            i6 = (this.f2471k * 2) + Math.max(this.f2456K.getWidth(), this.f2457L.getWidth());
        } else {
            i6 = 0;
        }
        this.f2448C = Math.max(i6, i5);
        Drawable drawable2 = this.f2467f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i10 = this.f2467f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i11 = rect.left;
        int i12 = rect.right;
        Drawable drawable3 = this.f2462a;
        if (drawable3 != null) {
            Rect b3 = C0595z0.b(drawable3);
            i11 = Math.max(i11, b3.left);
            i12 = Math.max(i12, b3.right);
        }
        if (this.f2453H) {
            i7 = Math.max(this.f2472l, (this.f2448C * 2) + i11 + i12);
        } else {
            i7 = this.f2472l;
        }
        int max = Math.max(i10, i4);
        this.f2446A = i7;
        this.f2447B = max;
        super.onMeasure(i2, i3);
        if (getMeasuredHeight() < max) {
            setMeasuredDimension(getMeasuredWidthAndState(), max);
        }
    }

    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence charSequence;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (isChecked()) {
            charSequence = this.f2475o;
        } else {
            charSequence = this.f2477q;
        }
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r1 != 3) goto L_0x0147;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            android.view.VelocityTracker r0 = r9.f2484x
            r0.addMovement(r10)
            int r1 = r10.getActionMasked()
            int r2 = r9.f2481u
            r3 = 1
            if (r1 == 0) goto L_0x00fb
            r4 = 3
            r5 = 0
            r6 = 2
            if (r1 == r3) goto L_0x0091
            if (r1 == r6) goto L_0x0019
            if (r1 == r4) goto L_0x0091
            goto L_0x0147
        L_0x0019:
            int r0 = r9.f2480t
            if (r0 == r3) goto L_0x0062
            if (r0 == r6) goto L_0x0021
            goto L_0x0147
        L_0x0021:
            float r10 = r10.getX()
            int r0 = r9.getThumbScrollRange()
            float r1 = r9.f2482v
            float r1 = r10 - r1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L_0x0034
            float r0 = (float) r0
            float r1 = r1 / r0
            goto L_0x003f
        L_0x0034:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x003b
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L_0x003f
        L_0x003b:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x003f:
            boolean r0 = n.R1.f6030a
            int r0 = r9.getLayoutDirection()
            if (r0 != r3) goto L_0x0048
            float r1 = -r1
        L_0x0048:
            float r0 = r9.f2486z
            float r1 = r1 + r0
            int r4 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x0050
            goto L_0x0058
        L_0x0050:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0057
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0058
        L_0x0057:
            r5 = r1
        L_0x0058:
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0061
            r9.f2482v = r10
            r9.setThumbPosition(r5)
        L_0x0061:
            return r3
        L_0x0062:
            float r0 = r10.getX()
            float r1 = r10.getY()
            float r4 = r9.f2482v
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            float r2 = (float) r2
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x0083
            float r4 = r9.f2483w
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0147
        L_0x0083:
            r9.f2480t = r6
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r3)
            r9.f2482v = r0
            r9.f2483w = r1
            return r3
        L_0x0091:
            int r1 = r9.f2480t
            r2 = 0
            if (r1 != r6) goto L_0x00f5
            r9.f2480t = r2
            int r1 = r10.getAction()
            if (r1 != r3) goto L_0x00a6
            boolean r1 = r9.isEnabled()
            if (r1 == 0) goto L_0x00a6
            r1 = 1
            goto L_0x00a7
        L_0x00a6:
            r1 = 0
        L_0x00a7:
            boolean r6 = r9.isChecked()
            if (r1 == 0) goto L_0x00db
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r1)
            float r0 = r0.getXVelocity()
            float r1 = java.lang.Math.abs(r0)
            int r7 = r9.f2485y
            float r7 = (float) r7
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto L_0x00d6
            boolean r1 = n.R1.f6030a
            int r1 = r9.getLayoutDirection()
            if (r1 != r3) goto L_0x00d1
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x00cf
        L_0x00cd:
            r0 = 1
            goto L_0x00dc
        L_0x00cf:
            r0 = 0
            goto L_0x00dc
        L_0x00d1:
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x00cf
            goto L_0x00cd
        L_0x00d6:
            boolean r0 = r9.getTargetCheckedState()
            goto L_0x00dc
        L_0x00db:
            r0 = r6
        L_0x00dc:
            if (r0 == r6) goto L_0x00e1
            r9.playSoundEffect(r2)
        L_0x00e1:
            r9.setChecked(r0)
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r10)
            r0.setAction(r4)
            super.onTouchEvent(r0)
            r0.recycle()
            super.onTouchEvent(r10)
            return r3
        L_0x00f5:
            r9.f2480t = r2
            r0.clear()
            goto L_0x0147
        L_0x00fb:
            float r0 = r10.getX()
            float r1 = r10.getY()
            boolean r4 = r9.isEnabled()
            if (r4 == 0) goto L_0x0147
            android.graphics.drawable.Drawable r4 = r9.f2462a
            if (r4 != 0) goto L_0x010e
            goto L_0x0147
        L_0x010e:
            int r4 = r9.getThumbOffset()
            android.graphics.drawable.Drawable r5 = r9.f2462a
            android.graphics.Rect r6 = r9.f2461Q
            r5.getPadding(r6)
            int r5 = r9.f2450E
            int r5 = r5 - r2
            int r7 = r9.f2449D
            int r7 = r7 + r4
            int r7 = r7 - r2
            int r4 = r9.f2448C
            int r4 = r4 + r7
            int r8 = r6.left
            int r4 = r4 + r8
            int r6 = r6.right
            int r4 = r4 + r6
            int r4 = r4 + r2
            int r6 = r9.f2452G
            int r6 = r6 + r2
            float r2 = (float) r7
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0147
            float r2 = (float) r4
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0147
            float r2 = (float) r5
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0147
            float r2 = (float) r6
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0147
            r9.f2480t = r3
            r9.f2482v = r0
            r9.f2483w = r1
        L_0x0147:
            boolean r10 = super.onTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().c(z2);
    }

    public void setChecked(boolean z2) {
        super.setChecked(z2);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                CharSequence charSequence = this.f2475o;
                if (charSequence == null) {
                    charSequence = getResources().getString(R.string.abc_capital_on);
                }
                C0167x0.setStateDescription(this, charSequence);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f2477q;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_off);
            }
            C0167x0.setStateDescription(this, charSequence2);
        }
        float f2 = 0.0f;
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.N;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (isChecked) {
                f2 = 1.0f;
            }
            setThumbPosition(f2);
            return;
        }
        if (isChecked) {
            f2 = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f2444R, new float[]{f2});
        this.N = ofFloat;
        ofFloat.setDuration(250);
        this.N.setAutoCancel(true);
        this.N.start();
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C.c(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().d(z2);
        setTextOnInternal(this.f2475o);
        setTextOffInternal(this.f2477q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z2) {
        this.f2453H = z2;
        invalidate();
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z2) {
        if (this.f2479s != z2) {
            this.f2479s = z2;
            requestLayout();
            if (z2) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z2) {
        this.f2474n = z2;
        invalidate();
    }

    public void setSwitchMinWidth(int i2) {
        this.f2472l = i2;
        requestLayout();
    }

    public void setSwitchPadding(int i2) {
        this.f2473m = i2;
        requestLayout();
    }

    public void setSwitchTextAppearance(Context context, int i2) {
        Typeface typeface;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, C0412a.f5178y);
        A1 a12 = new A1(context, obtainStyledAttributes);
        ColorStateList a3 = a12.a(3);
        if (a3 != null) {
            this.f2455J = a3;
        } else {
            this.f2455J = getTextColors();
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        if (dimensionPixelSize != 0) {
            float f2 = (float) dimensionPixelSize;
            TextPaint textPaint = this.f2454I;
            if (f2 != textPaint.getTextSize()) {
                textPaint.setTextSize(f2);
                requestLayout();
            }
        }
        int i3 = obtainStyledAttributes.getInt(1, -1);
        int i4 = obtainStyledAttributes.getInt(2, -1);
        if (i3 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i3 == 2) {
            typeface = Typeface.SERIF;
        } else if (i3 != 3) {
            typeface = null;
        } else {
            typeface = Typeface.MONOSPACE;
        }
        setSwitchTypeface(typeface, i4);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            this.f2458M = new C0490a(getContext());
        } else {
            this.f2458M = null;
        }
        setTextOnInternal(this.f2475o);
        setTextOffInternal(this.f2477q);
        a12.recycle();
    }

    public void setSwitchTypeface(Typeface typeface, int i2) {
        Typeface typeface2;
        float f2 = 0.0f;
        boolean z2 = false;
        TextPaint textPaint = this.f2454I;
        if (i2 > 0) {
            if (typeface == null) {
                typeface2 = Typeface.defaultFromStyle(i2);
            } else {
                typeface2 = Typeface.create(typeface, i2);
            }
            setSwitchTypeface(typeface2);
            int i3 = (~(typeface2 != null ? typeface2.getStyle() : 0)) & i2;
            if ((i3 & 1) != 0) {
                z2 = true;
            }
            textPaint.setFakeBoldText(z2);
            if ((i3 & 2) != 0) {
                f2 = -0.25f;
            }
            textPaint.setTextSkewX(f2);
            return;
        }
        textPaint.setFakeBoldText(false);
        textPaint.setTextSkewX(0.0f);
        setSwitchTypeface(typeface);
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f2477q;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_off);
            }
            C0167x0.setStateDescription(this, charSequence2);
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f2475o;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_on);
            }
            C0167x0.setStateDescription(this, charSequence2);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2462a;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f2462a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f2) {
        this.f2486z = f2;
        invalidate();
    }

    public void setThumbResource(int i2) {
        setThumbDrawable(H.q(getContext(), i2));
    }

    public void setThumbTextPadding(int i2) {
        this.f2471k = i2;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f2463b = colorStateList;
        this.f2465d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f2464c = mode;
        this.f2466e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2467f;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f2467f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i2) {
        setTrackDrawable(H.q(getContext(), i2));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f2468g = colorStateList;
        this.f2469i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.h = mode;
        this.f2470j = true;
        b();
    }

    public void toggle() {
        setChecked(!isChecked());
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f2462a || drawable == this.f2467f) {
            return true;
        }
        return false;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2463b = null;
        this.f2464c = null;
        this.f2465d = false;
        this.f2466e = false;
        this.f2468g = null;
        this.h = null;
        this.f2469i = false;
        this.f2470j = false;
        this.f2484x = VelocityTracker.obtain();
        this.f2453H = true;
        this.f2461Q = new Rect();
        w1.checkAppCompatTheme(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f2454I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = C0412a.f5177x;
        A1 e2 = A1.e(context, attributeSet, iArr, i2, 0);
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        int i3 = i2;
        C0167x0.saveAttributeDataForStyleable(this, context2, iArr, attributeSet2, e2.f5931b, i3, 0);
        Drawable b3 = e2.b(2);
        this.f2462a = b3;
        if (b3 != null) {
            b3.setCallback(this);
        }
        Drawable b4 = e2.b(11);
        this.f2467f = b4;
        if (b4 != null) {
            b4.setCallback(this);
        }
        TypedArray typedArray = e2.f5931b;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f2479s = typedArray.getBoolean(3, true);
        this.f2471k = typedArray.getDimensionPixelSize(8, 0);
        this.f2472l = typedArray.getDimensionPixelSize(5, 0);
        this.f2473m = typedArray.getDimensionPixelSize(6, 0);
        this.f2474n = typedArray.getBoolean(4, false);
        ColorStateList a3 = e2.a(9);
        if (a3 != null) {
            this.f2463b = a3;
            this.f2465d = true;
        }
        PorterDuff.Mode c3 = C0595z0.c(typedArray.getInt(10, -1), (PorterDuff.Mode) null);
        if (this.f2464c != c3) {
            this.f2464c = c3;
            this.f2466e = true;
        }
        if (this.f2465d || this.f2466e) {
            a();
        }
        ColorStateList a4 = e2.a(12);
        if (a4 != null) {
            this.f2468g = a4;
            this.f2469i = true;
        }
        PorterDuff.Mode c4 = C0595z0.c(typedArray.getInt(13, -1), (PorterDuff.Mode) null);
        if (this.h != c4) {
            this.h = c4;
            this.f2470j = true;
        }
        if (this.f2469i || this.f2470j) {
            b();
        }
        int resourceId = typedArray.getResourceId(7, 0);
        if (resourceId != 0) {
            setSwitchTextAppearance(context2, resourceId);
        }
        new C0549h0(this).f(attributeSet2, i3);
        e2.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.f2481u = viewConfiguration.getScaledTouchSlop();
        this.f2485y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet2, i3);
        refreshDrawableState();
        setChecked(isChecked());
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f2454I;
        if ((textPaint.getTypeface() != null && !textPaint.getTypeface().equals(typeface)) || (textPaint.getTypeface() == null && typeface != null)) {
            textPaint.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }
}
