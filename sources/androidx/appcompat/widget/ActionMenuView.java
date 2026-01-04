package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.a;
import androidx.appcompat.widget.d;
import m.C0508B;
import m.j;
import m.k;
import m.l;
import m.p;
import m.y;
import m.z;
import n.C0569o;
import n.R1;
import n.r;

public class ActionMenuView extends d implements k, C0508B {

    /* renamed from: A  reason: collision with root package name */
    public r f2362A;

    /* renamed from: p  reason: collision with root package name */
    public l f2363p;

    /* renamed from: q  reason: collision with root package name */
    public Context f2364q;

    /* renamed from: r  reason: collision with root package name */
    public int f2365r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2366s;

    /* renamed from: t  reason: collision with root package name */
    public a f2367t;

    /* renamed from: u  reason: collision with root package name */
    public y f2368u;

    /* renamed from: v  reason: collision with root package name */
    public j f2369v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f2370w;

    /* renamed from: x  reason: collision with root package name */
    public int f2371x;

    /* renamed from: y  reason: collision with root package name */
    public final int f2372y;

    /* renamed from: z  reason: collision with root package name */
    public final int f2373z;

    public static class a extends d.a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2374a;

        /* renamed from: b  reason: collision with root package name */
        public int f2375b;

        /* renamed from: c  reason: collision with root package name */
        public int f2376c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f2377d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f2378e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f2379f;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(a aVar) {
            super((ViewGroup.LayoutParams) aVar);
            this.f2374a = aVar.f2374a;
        }

        public a(int i2, int i3) {
            super(i2, i3);
            this.f2374a = false;
        }
    }

    public ActionMenuView(Context context) {
        this(context, (AttributeSet) null);
    }

    public static a h(ViewGroup.LayoutParams layoutParams) {
        a aVar;
        if (layoutParams != null) {
            if (layoutParams instanceof a) {
                aVar = new a((a) layoutParams);
            } else {
                aVar = new a(layoutParams);
            }
            if (aVar.gravity <= 0) {
                aVar.gravity = 16;
            }
            return aVar;
        }
        a aVar2 = new a(-2, -2);
        aVar2.gravity = 16;
        return aVar2;
    }

    public static int j(View view, int i2, int i3, int i4, int i5) {
        ActionMenuItemView actionMenuItemView;
        boolean z2;
        int i6;
        a aVar = (a) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i4) - i5, View.MeasureSpec.getMode(i4));
        if (view instanceof ActionMenuItemView) {
            actionMenuItemView = (ActionMenuItemView) view;
        } else {
            actionMenuItemView = null;
        }
        boolean z3 = true;
        if (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (i3 > 0) {
            i6 = 2;
            if (!z2 || i3 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i3 * i2, Integer.MIN_VALUE), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i7 = measuredWidth / i2;
                if (measuredWidth % i2 != 0) {
                    i7++;
                }
                if (!z2 || i7 >= 2) {
                    i6 = i7;
                }
                if (aVar.f2374a || !z2) {
                    z3 = false;
                }
                aVar.f2377d = z3;
                aVar.f2375b = i6;
                view.measure(View.MeasureSpec.makeMeasureSpec(i2 * i6, 1073741824), makeMeasureSpec);
                return i6;
            }
        }
        i6 = 0;
        z3 = false;
        aVar.f2377d = z3;
        aVar.f2375b = i6;
        view.measure(View.MeasureSpec.makeMeasureSpec(i2 * i6, 1073741824), makeMeasureSpec);
        return i6;
    }

    public final boolean a(p pVar) {
        return this.f2363p.m(pVar, (z) null, 0);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final d.a d() {
        a aVar = new a(-2, -2);
        aVar.gravity = 16;
        return aVar;
    }

    public void dismissPopupMenus() {
        a aVar = this.f2367t;
        if (aVar != null) {
            aVar.i();
            a.C0006a aVar2 = aVar.f2556y;
            if (aVar2 != null) {
                aVar2.dismiss();
            }
        }
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public final d.a e(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public final /* bridge */ /* synthetic */ d.a f(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        a aVar = new a(-2, -2);
        aVar.gravity = 16;
        return aVar;
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: m.y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: m.y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: m.y} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.Menu getMenu() {
        /*
            r3 = this;
            m.l r0 = r3.f2363p
            if (r0 != 0) goto L_0x003f
            android.content.Context r0 = r3.getContext()
            m.l r1 = new m.l
            r1.<init>(r0)
            r3.f2363p = r1
            n.q r2 = new n.q
            r2.<init>(r3)
            r1.setCallback(r2)
            androidx.appcompat.widget.a r1 = new androidx.appcompat.widget.a
            r1.<init>(r0)
            r3.f2367t = r1
            r0 = 1
            r1.setReserveOverflow(r0)
            androidx.appcompat.widget.a r0 = r3.f2367t
            m.y r1 = r3.f2368u
            if (r1 == 0) goto L_0x0029
            goto L_0x002e
        L_0x0029:
            n.p r1 = new n.p
            r1.<init>()
        L_0x002e:
            r0.setCallback(r1)
            m.l r0 = r3.f2363p
            androidx.appcompat.widget.a r1 = r3.f2367t
            android.content.Context r2 = r3.f2364q
            r0.addMenuPresenter(r1, r2)
            androidx.appcompat.widget.a r0 = r3.f2367t
            r0.setMenuView(r3)
        L_0x003f:
            m.l r0 = r3.f2363p
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.getMenu():android.view.Menu");
    }

    public Drawable getOverflowIcon() {
        getMenu();
        a aVar = this.f2367t;
        a.c cVar = aVar.f2541j;
        if (cVar != null) {
            return cVar.getDrawable();
        }
        if (aVar.f2543l) {
            return aVar.f2542k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f2365r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean i(int i2) {
        boolean z2 = false;
        if (i2 == 0) {
            return false;
        }
        View childAt = getChildAt(i2 - 1);
        View childAt2 = getChildAt(i2);
        if (i2 < getChildCount() && (childAt instanceof C0569o)) {
            z2 = ((C0569o) childAt).a();
        }
        if (i2 <= 0 || !(childAt2 instanceof C0569o)) {
            return z2;
        }
        return ((C0569o) childAt2).b() | z2;
    }

    public void initialize(l lVar) {
        this.f2363p = lVar;
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a aVar = this.f2367t;
        if (aVar != null) {
            aVar.updateMenuView(false);
            if (this.f2367t.j()) {
                this.f2367t.i();
                this.f2367t.k();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dismissPopupMenus();
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        if (!this.f2370w) {
            super.onLayout(z2, i2, i3, i4, i5);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i5 - i3) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i4 - i2;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean z4 = R1.f6030a;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                if (aVar.f2374a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (i(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z3) {
                        i7 = getPaddingLeft() + aVar.leftMargin;
                        i8 = i7 + measuredWidth;
                    } else {
                        i8 = (getWidth() - getPaddingRight()) - aVar.rightMargin;
                        i7 = i8 - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(i7, i14, i8, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + aVar.leftMargin) + aVar.rightMargin;
                    i(i13);
                    i12++;
                }
            }
        }
        if (childCount == 1 && i11 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i15 = (i10 / 2) - (measuredWidth2 / 2);
            int i16 = i9 - (measuredHeight2 / 2);
            childAt2.layout(i15, i16, measuredWidth2 + i15, measuredHeight2 + i16);
            return;
        }
        int i17 = i12 - (i11 ^ 1);
        if (i17 > 0) {
            i6 = paddingRight / i17;
        } else {
            i6 = 0;
        }
        int max = Math.max(0, i6);
        if (z3) {
            int width = getWidth() - getPaddingRight();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt3 = getChildAt(i18);
                a aVar2 = (a) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !aVar2.f2374a) {
                    int i19 = width - aVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i20 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i19 - measuredWidth3, i20, i19, measuredHeight3 + i20);
                    width = i19 - ((measuredWidth3 + aVar2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt4 = getChildAt(i21);
            a aVar3 = (a) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !aVar3.f2374a) {
                int i22 = paddingLeft + aVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i23 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i22, i23, i22 + measuredWidth4, measuredHeight4 + i23);
                paddingLeft = measuredWidth4 + aVar3.rightMargin + max + i22;
            }
        }
    }

    public final void onMeasure(int i2, int i3) {
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        boolean z6;
        int i9;
        l lVar;
        boolean z7 = this.f2370w;
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f2370w = z2;
        if (z7 != z2) {
            this.f2371x = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        if (!(!this.f2370w || (lVar = this.f2363p) == null || size == this.f2371x)) {
            this.f2371x = size;
            lVar.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (!this.f2370w || childCount <= 0) {
            int i10 = i3;
            for (int i11 = 0; i11 < childCount; i11++) {
                a aVar = (a) getChildAt(i11).getLayoutParams();
                aVar.rightMargin = 0;
                aVar.leftMargin = 0;
            }
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i2);
        int size3 = View.MeasureSpec.getSize(i3);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, paddingBottom, -2);
        int i12 = size2 - paddingRight;
        int i13 = this.f2372y;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = (i15 / i14) + i13;
        int childCount2 = getChildCount();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        boolean z8 = false;
        int i21 = 0;
        long j2 = 0;
        while (true) {
            i4 = this.f2373z;
            if (i20 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i20);
            int i22 = size3;
            int i23 = i14;
            if (childAt.getVisibility() == 8) {
                i14 = i23;
            } else {
                boolean z9 = childAt instanceof ActionMenuItemView;
                i18++;
                if (z9) {
                    childAt.setPadding(i4, 0, i4, 0);
                }
                a aVar2 = (a) childAt.getLayoutParams();
                aVar2.f2379f = false;
                aVar2.f2376c = 0;
                aVar2.f2375b = 0;
                aVar2.f2377d = false;
                aVar2.leftMargin = 0;
                aVar2.rightMargin = 0;
                if (!z9 || TextUtils.isEmpty(((ActionMenuItemView) childAt).getText())) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                aVar2.f2378e = z6;
                if (aVar2.f2374a) {
                    i9 = 1;
                } else {
                    i9 = i23;
                }
                int j3 = j(childAt, i16, i9, childMeasureSpec, paddingBottom);
                i19 = Math.max(i19, j3);
                if (aVar2.f2377d) {
                    i21++;
                }
                if (aVar2.f2374a) {
                    z8 = true;
                }
                i14 = i23 - j3;
                i17 = Math.max(i17, childAt.getMeasuredHeight());
                if (j3 == 1) {
                    j2 |= (long) (1 << i20);
                }
            }
            i20++;
            size3 = i22;
        }
        int i24 = size3;
        int i25 = i14;
        if (!z8 || i18 != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        int i26 = i25;
        boolean z10 = false;
        while (true) {
            if (i21 <= 0 || i26 <= 0) {
                i5 = i12;
                i6 = i17;
            } else {
                int i27 = Integer.MAX_VALUE;
                long j4 = 0;
                i6 = i17;
                int i28 = 0;
                int i29 = 0;
                while (i29 < childCount2) {
                    int i30 = i29;
                    a aVar3 = (a) getChildAt(i29).getLayoutParams();
                    boolean z11 = z3;
                    if (aVar3.f2377d) {
                        int i31 = aVar3.f2375b;
                        if (i31 < i27) {
                            j4 = 1 << i30;
                            i27 = i31;
                            i28 = 1;
                        } else if (i31 == i27) {
                            j4 |= 1 << i30;
                            i28++;
                        }
                    }
                    i29 = i30 + 1;
                    z3 = z11;
                }
                boolean z12 = z3;
                j2 |= j4;
                if (i28 > i26) {
                    i5 = i12;
                    break;
                }
                int i32 = i27 + 1;
                int i33 = 0;
                while (i33 < childCount2) {
                    View childAt2 = getChildAt(i33);
                    a aVar4 = (a) childAt2.getLayoutParams();
                    int i34 = i12;
                    int i35 = i33;
                    long j5 = (long) (1 << i33);
                    if ((j4 & j5) != 0) {
                        if (!z12 || !aVar4.f2378e) {
                            z5 = true;
                        } else {
                            z5 = true;
                            if (i26 == 1) {
                                childAt2.setPadding(i4 + i16, 0, i4, 0);
                            }
                        }
                        aVar4.f2375b += z5 ? 1 : 0;
                        aVar4.f2379f = z5;
                        i26--;
                    } else if (aVar4.f2375b == i32) {
                        j2 |= j5;
                    }
                    i33 = i35 + 1;
                    i12 = i34;
                }
                i17 = i6;
                z3 = z12;
                z10 = true;
            }
        }
        i5 = i12;
        i6 = i17;
        if (z8 || i18 != 1) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (i26 > 0 && j2 != 0 && (i26 < i18 - 1 || z4 || i19 > 1)) {
            float bitCount = (float) Long.bitCount(j2);
            if (!z4) {
                if ((j2 & 1) != 0 && !((a) getChildAt(0).getLayoutParams()).f2378e) {
                    bitCount -= 0.5f;
                }
                int i36 = childCount2 - 1;
                if ((j2 & ((long) (1 << i36))) != 0 && !((a) getChildAt(i36).getLayoutParams()).f2378e) {
                    bitCount -= 0.5f;
                }
            }
            if (bitCount > 0.0f) {
                i8 = (int) (((float) (i26 * i16)) / bitCount);
            } else {
                i8 = 0;
            }
            boolean z13 = z10;
            for (int i37 = 0; i37 < childCount2; i37++) {
                if ((j2 & ((long) (1 << i37))) != 0) {
                    View childAt3 = getChildAt(i37);
                    a aVar5 = (a) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        aVar5.f2376c = i8;
                        aVar5.f2379f = true;
                        if (i37 == 0 && !aVar5.f2378e) {
                            aVar5.leftMargin = (-i8) / 2;
                        }
                        z13 = true;
                    } else {
                        if (aVar5.f2374a) {
                            aVar5.f2376c = i8;
                            aVar5.f2379f = true;
                            aVar5.rightMargin = (-i8) / 2;
                            z13 = true;
                        } else {
                            if (i37 != 0) {
                                aVar5.leftMargin = i8 / 2;
                            }
                            if (i37 != childCount2 - 1) {
                                aVar5.rightMargin = i8 / 2;
                            }
                        }
                    }
                }
            }
            z10 = z13;
        }
        if (z10) {
            for (int i38 = 0; i38 < childCount2; i38++) {
                View childAt4 = getChildAt(i38);
                a aVar6 = (a) childAt4.getLayoutParams();
                if (aVar6.f2379f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((aVar6.f2375b * i16) + aVar6.f2376c, 1073741824), childMeasureSpec);
                }
            }
        }
        if (mode != 1073741824) {
            i7 = i6;
        } else {
            i7 = i24;
        }
        setMeasuredDimension(i5, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f2367t.setExpandedActionViewsExclusive(z2);
    }

    public void setMenuCallbacks(y yVar, j jVar) {
        this.f2368u = yVar;
        this.f2369v = jVar;
    }

    public void setOnMenuItemClickListener(r rVar) {
        this.f2362A = rVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f2367t.setOverflowIcon(drawable);
    }

    public void setOverflowReserved(boolean z2) {
        this.f2366s = z2;
    }

    public void setPopupTheme(int i2) {
        if (this.f2365r != i2) {
            this.f2365r = i2;
            if (i2 == 0) {
                this.f2364q = getContext();
            } else {
                this.f2364q = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    public void setPresenter(a aVar) {
        this.f2367t = aVar;
        aVar.setMenuView(this);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f2372y = (int) (56.0f * f2);
        this.f2373z = (int) (f2 * 4.0f);
        this.f2364q = context;
        this.f2365r = 0;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }
}
