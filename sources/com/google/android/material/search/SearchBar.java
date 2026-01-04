package com.google.android.material.search;

import A1.C0019d;
import A1.C0030o;
import L.c;
import S.C0144l0;
import S.C0167x0;
import a0.C0213b;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.d;
import com.google.android.material.appbar.AppBarLayout;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import m.l;
import o1.G;
import w1.C0761h;
import w1.C0762i;

public class SearchBar extends Toolbar {

    /* renamed from: m0  reason: collision with root package name */
    public static final /* synthetic */ int f4714m0 = 0;

    /* renamed from: U  reason: collision with root package name */
    public final TextView f4715U;

    /* renamed from: V  reason: collision with root package name */
    public final boolean f4716V;

    /* renamed from: W  reason: collision with root package name */
    public final boolean f4717W;

    /* renamed from: a0  reason: collision with root package name */
    public final c f4718a0;

    /* renamed from: b0  reason: collision with root package name */
    public final Drawable f4719b0;

    /* renamed from: c0  reason: collision with root package name */
    public final boolean f4720c0;

    /* renamed from: d0  reason: collision with root package name */
    public final boolean f4721d0;

    /* renamed from: e0  reason: collision with root package name */
    public View f4722e0;

    /* renamed from: f0  reason: collision with root package name */
    public final Integer f4723f0;

    /* renamed from: g0  reason: collision with root package name */
    public Drawable f4724g0;

    /* renamed from: h0  reason: collision with root package name */
    public int f4725h0;

    /* renamed from: i0  reason: collision with root package name */
    public boolean f4726i0;

    /* renamed from: j0  reason: collision with root package name */
    public final C0761h f4727j0;

    /* renamed from: k0  reason: collision with root package name */
    public final AccessibilityManager f4728k0;

    /* renamed from: l0  reason: collision with root package name */
    public final C0030o f4729l0;

    public static abstract class a {
        public void onAnimationEnd() {
        }

        public void onAnimationStart() {
        }
    }

    public static class b extends C0213b {
        public static final Parcelable.Creator<b> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public String f4731c;

        public b(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.f4731c);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4731c = parcel.readString();
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchBar(Context context) {
        this(context, (AttributeSet) null);
    }

    private void setNavigationIconDecorative(boolean z2) {
        Drawable drawable;
        ImageButton c3 = G.c(this);
        if (c3 != null) {
            c3.setClickable(!z2);
            c3.setFocusable(!z2);
            Drawable background = c3.getBackground();
            if (background != null) {
                this.f4724g0 = background;
            }
            if (z2) {
                drawable = null;
            } else {
                drawable = this.f4724g0;
            }
            c3.setBackgroundDrawable(drawable);
            v();
        }
    }

    public void addCollapseAnimationListener(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f4718a0.f4766c.add(animatorListenerAdapter);
    }

    public void addExpandAnimationListener(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f4718a0.f4765b.add(animatorListenerAdapter);
    }

    public void addOnLoadAnimationCallback(a aVar) {
        this.f4718a0.f4764a.add(aVar);
    }

    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.f4716V && this.f4722e0 == null && !(view instanceof ActionMenuView)) {
            this.f4722e0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i2, layoutParams);
    }

    public void clearText() {
        this.f4715U.setText("");
    }

    public View getCenterView() {
        return this.f4722e0;
    }

    public float getCompatElevation() {
        C0761h hVar = this.f4727j0;
        if (hVar != null) {
            return hVar.f7319a.f7353n;
        }
        Method method = C0167x0.f1675a;
        return C0144l0.i(this);
    }

    public float getCornerSize() {
        return this.f4727j0.i();
    }

    public int getDefaultMarginVerticalResource() {
        return R.dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.f4715U.getHint();
    }

    public int getMenuResId() {
        return this.f4725h0;
    }

    public int getStrokeColor() {
        return this.f4727j0.f7319a.f7344d.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f4727j0.f7319a.f7350k;
    }

    public CharSequence getText() {
        return this.f4715U.getText();
    }

    public TextView getTextView() {
        return this.f4715U;
    }

    public void inflateMenu(int i2) {
        Menu menu = getMenu();
        boolean z2 = menu instanceof l;
        if (z2) {
            ((l) menu).stopDispatchingItemsChanged();
        }
        super.inflateMenu(i2);
        this.f4725h0 = i2;
        if (z2) {
            ((l) menu).startDispatchingItemsChanged();
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0762i.setParentAbsoluteElevation(this, this.f4727j0);
        if (this.f4717W && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i2 = marginLayoutParams.leftMargin;
            if (i2 == 0) {
                i2 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i2;
            int i3 = marginLayoutParams.topMargin;
            if (i3 == 0) {
                i3 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i3;
            int i4 = marginLayoutParams.rightMargin;
            if (i4 != 0) {
                dimensionPixelSize = i4;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i5 = marginLayoutParams.bottomMargin;
            if (i5 != 0) {
                dimensionPixelSize2 = i5;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        w();
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        int i2 = Build.VERSION.SDK_INT;
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        if (i2 >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(isEmpty);
        }
        if (isEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        View view = this.f4722e0;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
            int i6 = measuredWidth + measuredWidth2;
            int measuredHeight = this.f4722e0.getMeasuredHeight();
            int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
            int i7 = measuredHeight + measuredHeight2;
            View view2 = this.f4722e0;
            Method method = C0167x0.f1675a;
            if (getLayoutDirection() == 1) {
                view2.layout(getMeasuredWidth() - i6, measuredHeight2, getMeasuredWidth() - measuredWidth2, i7);
            } else {
                view2.layout(measuredWidth2, measuredHeight2, i6, i7);
            }
        }
        v();
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        View view = this.f4722e0;
        if (view != null) {
            view.measure(i2, i3);
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f2075a);
        setText((CharSequence) bVar.f4731c);
    }

    public final Parcelable onSaveInstanceState() {
        String str;
        b bVar = new b(super.onSaveInstanceState());
        CharSequence text = getText();
        if (text == null) {
            str = null;
        } else {
            str = text.toString();
        }
        bVar.f4731c = str;
        return bVar;
    }

    public void setCenterView(View view) {
        View view2 = this.f4722e0;
        if (view2 != null) {
            removeView(view2);
            this.f4722e0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z2) {
        this.f4726i0 = z2;
        w();
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        C0761h hVar = this.f4727j0;
        if (hVar != null) {
            hVar.setElevation(f2);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f4715U.setHint(charSequence);
    }

    public void setNavigationIcon(Drawable drawable) {
        int i2;
        int i3;
        if (this.f4720c0 && drawable != null) {
            Integer num = this.f4723f0;
            if (num != null) {
                i2 = num.intValue();
            } else {
                if (drawable == this.f4719b0) {
                    i3 = R.attr.colorOnSurfaceVariant;
                } else {
                    i3 = R.attr.colorOnSurface;
                }
                i2 = d.r(this, i3);
            }
            drawable = c.d(drawable.mutate());
            c.setTint(drawable, i2);
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        boolean z2;
        if (!this.f4721d0) {
            super.setNavigationOnClickListener(onClickListener);
            if (onClickListener == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            setNavigationIconDecorative(z2);
        }
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z2) {
        this.f4718a0.f4769f = z2;
    }

    public void setStrokeColor(int i2) {
        if (getStrokeColor() != i2) {
            this.f4727j0.setStrokeColor(ColorStateList.valueOf(i2));
        }
    }

    public void setStrokeWidth(float f2) {
        if (getStrokeWidth() != f2) {
            this.f4727j0.setStrokeWidth(f2);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(CharSequence charSequence) {
        this.f4715U.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
    }

    public void startOnLoadAnimation() {
        post(new C0019d(10, this));
    }

    public void stopOnLoadAnimation() {
        c cVar = this.f4718a0;
        AnimatorSet animatorSet = cVar.f4767d;
        if (animatorSet != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet2 = cVar.f4768e;
        if (animatorSet2 != null) {
            animatorSet2.end();
        }
        View centerView = getCenterView();
        if (centerView != null) {
            centerView.setAlpha(0.0f);
        }
    }

    public final void v() {
        int i2;
        int i3;
        if (Build.VERSION.SDK_INT >= 34) {
            boolean z2 = true;
            int i4 = 0;
            if (getLayoutDirection() != 1) {
                z2 = false;
            }
            ImageButton c3 = G.c(this);
            if (c3 == null || !c3.isClickable()) {
                i2 = 0;
            } else if (z2) {
                i2 = getWidth() - c3.getLeft();
            } else {
                i2 = c3.getRight();
            }
            ActionMenuView b3 = G.b(this);
            if (b3 != null) {
                if (z2) {
                    i4 = b3.getRight();
                } else {
                    i4 = getWidth() - b3.getLeft();
                }
            }
            if (z2) {
                i3 = i4;
            } else {
                i3 = i2;
            }
            float f2 = (float) (-i3);
            if (!z2) {
                i2 = i4;
            }
            setHandwritingBoundsOffsets(f2, 0.0f, (float) (-i2), 0.0f);
        }
    }

    public final void w() {
        if (getLayoutParams() instanceof AppBarLayout.c) {
            AppBarLayout.c cVar = (AppBarLayout.c) getLayoutParams();
            if (this.f4726i0) {
                if (cVar.f4345a == 0) {
                    cVar.setScrollFlags(53);
                }
            } else if (cVar.f4345a == 53) {
                cVar.setScrollFlags(0);
            }
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* renamed from: g  reason: collision with root package name */
        public boolean f4730g = false;

        public ScrollingViewBehavior() {
        }

        public final boolean c(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.c(coordinatorLayout, view, view2);
            if (!this.f4730g && (view2 instanceof AppBarLayout)) {
                this.f4730g = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                if (Build.VERSION.SDK_INT == 21) {
                    appBarLayout.setOutlineProvider((ViewOutlineProvider) null);
                    return false;
                }
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    public void setHint(int i2) {
        this.f4715U.setHint(i2);
    }

    public void setText(int i2) {
        this.f4715U.setText(i2);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SearchBar(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r2 = r18
            r4 = r19
            r7 = 2131821514(0x7f1103ca, float:1.9275773E38)
            r1 = r17
            android.content.Context r1 = C1.a.a(r1, r2, r4, r7)
            r0.<init>(r1, r2, r4)
            r8 = -1
            r0.f4725h0 = r8
            A1.o r1 = new A1.o
            r3 = 3
            r1.<init>(r3, r0)
            r0.f4729l0 = r1
            android.content.Context r1 = r0.getContext()
            if (r2 != 0) goto L_0x0024
            goto L_0x0036
        L_0x0024:
            java.lang.String r3 = "title"
            java.lang.String r5 = "http://schemas.android.com/apk/res-auto"
            java.lang.String r3 = r2.getAttributeValue(r5, r3)
            if (r3 != 0) goto L_0x017e
            java.lang.String r3 = "subtitle"
            java.lang.String r3 = r2.getAttributeValue(r5, r3)
            if (r3 != 0) goto L_0x0176
        L_0x0036:
            int r3 = r0.getDefaultNavigationIconResource()
            android.graphics.drawable.Drawable r9 = Y1.H.q(r1, r3)
            r0.f4719b0 = r9
            com.google.android.material.search.c r3 = new com.google.android.material.search.c
            r3.<init>()
            r0.f4718a0 = r3
            int[] r3 = V0.a.f1769F
            r10 = 0
            int[] r6 = new int[r10]
            r5 = 2131821514(0x7f1103ca, float:1.9275773E38)
            android.content.res.TypedArray r3 = o1.F.d(r1, r2, r3, r4, r5, r6)
            w1.l$a r2 = w1.C0765l.b(r1, r2, r4, r7)
            w1.l r2 = r2.a()
            r4 = 3
            int r4 = r3.getColor(r4, r10)
            r5 = 6
            r6 = 0
            float r5 = r3.getDimension(r5, r6)
            r7 = 4
            r11 = 1
            boolean r7 = r3.getBoolean(r7, r11)
            r0.f4717W = r7
            r7 = 5
            boolean r7 = r3.getBoolean(r7, r11)
            r0.f4726i0 = r7
            r7 = 8
            boolean r7 = r3.getBoolean(r7, r10)
            r12 = 7
            boolean r12 = r3.getBoolean(r12, r10)
            r0.f4721d0 = r12
            r12 = 12
            boolean r12 = r3.getBoolean(r12, r11)
            r0.f4720c0 = r12
            r12 = 9
            boolean r13 = r3.hasValue(r12)
            if (r13 == 0) goto L_0x009c
            int r12 = r3.getColor(r12, r8)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r0.f4723f0 = r12
        L_0x009c:
            int r12 = r3.getResourceId(r10, r8)
            java.lang.String r13 = r3.getString(r11)
            r14 = 2
            java.lang.String r14 = r3.getString(r14)
            r15 = 11
            r17 = 0
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = r3.getDimension(r15, r6)
            r15 = 10
            int r10 = r3.getColor(r15, r10)
            r3.recycle()
            if (r7 != 0) goto L_0x00cf
            android.graphics.drawable.Drawable r3 = r0.getNavigationIcon()
            if (r3 != 0) goto L_0x00c5
            goto L_0x00c9
        L_0x00c5:
            android.graphics.drawable.Drawable r9 = r0.getNavigationIcon()
        L_0x00c9:
            r0.setNavigationIcon(r9)
            r0.setNavigationIconDecorative(r11)
        L_0x00cf:
            r0.setClickable(r11)
            r0.setFocusable(r11)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r3 = 2131427430(0x7f0b0066, float:1.8476476E38)
            r1.inflate(r3, r0)
            r0.f4716V = r11
            r1 = 2131231074(0x7f080162, float:1.8078219E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0.f4715U = r1
            S.C0167x0.setElevation(r0, r5)
            if (r12 == r8) goto L_0x00f4
            Y.C.setTextAppearance(r1, r12)
        L_0x00f4:
            r0.setText((java.lang.CharSequence) r13)
            r0.setHint((java.lang.CharSequence) r14)
            android.graphics.drawable.Drawable r3 = r0.getNavigationIcon()
            if (r3 != 0) goto L_0x0114
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            android.content.res.Resources r3 = r0.getResources()
            r7 = 2131100128(0x7f0601e0, float:1.7812629E38)
            int r3 = r3.getDimensionPixelSize(r7)
            S.C0170z.setMarginStart(r1, r3)
        L_0x0114:
            w1.h r1 = new w1.h
            r1.<init>((w1.C0765l) r2)
            r0.f4727j0 = r1
            android.content.Context r2 = r0.getContext()
            r1.initializeElevationOverlay(r2)
            w1.h r1 = r0.f4727j0
            r1.setElevation(r5)
            int r1 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r1 < 0) goto L_0x0130
            w1.h r1 = r0.f4727j0
            r1.setStroke((float) r6, (int) r10)
        L_0x0130:
            r1 = 2130903288(0x7f0300f8, float:1.741339E38)
            int r1 = com.bumptech.glide.d.r(r0, r1)
            w1.h r2 = r0.f4727j0
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r4)
            r2.setFillColor(r3)
            android.graphics.drawable.RippleDrawable r2 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            w1.h r3 = r0.f4727j0
            r2.<init>(r1, r3, r3)
            S.C0167x0.setBackground(r0, r2)
            android.content.Context r1 = r0.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            r0.f4728k0 = r1
            if (r1 == 0) goto L_0x0175
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L_0x016d
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L_0x016d
            r0.setFocusableInTouchMode(r11)
        L_0x016d:
            u1.b r1 = new u1.b
            r1.<init>(r0)
            r0.addOnAttachStateChangeListener(r1)
        L_0x0175:
            return
        L_0x0176:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "SearchBar does not support subtitle. Use hint or text instead."
            r1.<init>(r2)
            throw r1
        L_0x017e:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "SearchBar does not support title. Use hint or text instead."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
