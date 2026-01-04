package androidx.appcompat.widget;

import K.c;
import S.C0144l0;
import S.C0167x0;
import S.N;
import S.O;
import S.P;
import S.Q;
import S.Y0;
import S.c1;
import S.j1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import m.y;
import n.C0548h;
import n.C0551i;
import n.C0554j;
import n.C0557k;
import n.C0560l;
import n.C0587v0;
import n.C0589w0;

@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements C0587v0, P, N, O {

    /* renamed from: C  reason: collision with root package name */
    public static final int[] f2332C = {R.attr.actionBarSize, 16842841};

    /* renamed from: D  reason: collision with root package name */
    public static final Y0 f2333D;

    /* renamed from: E  reason: collision with root package name */
    public static final Rect f2334E = new Rect();

    /* renamed from: A  reason: collision with root package name */
    public final Q f2335A;

    /* renamed from: B  reason: collision with root package name */
    public final C0560l f2336B;

    /* renamed from: a  reason: collision with root package name */
    public int f2337a;

    /* renamed from: b  reason: collision with root package name */
    public int f2338b;

    /* renamed from: c  reason: collision with root package name */
    public ContentFrameLayout f2339c;

    /* renamed from: d  reason: collision with root package name */
    public ActionBarContainer f2340d;

    /* renamed from: e  reason: collision with root package name */
    public C0589w0 f2341e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f2342f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2343g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2344i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f2345j;

    /* renamed from: k  reason: collision with root package name */
    public int f2346k;

    /* renamed from: l  reason: collision with root package name */
    public int f2347l;

    /* renamed from: m  reason: collision with root package name */
    public final Rect f2348m;

    /* renamed from: n  reason: collision with root package name */
    public final Rect f2349n;

    /* renamed from: o  reason: collision with root package name */
    public final Rect f2350o;

    /* renamed from: p  reason: collision with root package name */
    public final Rect f2351p;

    /* renamed from: q  reason: collision with root package name */
    public Y0 f2352q;

    /* renamed from: r  reason: collision with root package name */
    public Y0 f2353r;

    /* renamed from: s  reason: collision with root package name */
    public Y0 f2354s;

    /* renamed from: t  reason: collision with root package name */
    public Y0 f2355t;

    /* renamed from: u  reason: collision with root package name */
    public C0557k f2356u;

    /* renamed from: v  reason: collision with root package name */
    public OverScroller f2357v;

    /* renamed from: w  reason: collision with root package name */
    public ViewPropertyAnimator f2358w;

    /* renamed from: x  reason: collision with root package name */
    public final C0548h f2359x;

    /* renamed from: y  reason: collision with root package name */
    public final C0551i f2360y;

    /* renamed from: z  reason: collision with root package name */
    public final C0554j f2361z;

    public static class a extends ViewGroup.MarginLayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i2, int i3) {
            super(i2, i3);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    static {
        Y0.a aVar = new Y0.a();
        c b3 = c.b(0, 1, 0, 1);
        c1 c1Var = aVar.f1590a;
        c1Var.g(b3);
        f2333D = c1Var.b();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public static boolean a(View view, Rect rect, boolean z2) {
        boolean z3;
        int i2;
        a aVar = (a) view.getLayoutParams();
        int i3 = aVar.leftMargin;
        int i4 = rect.left;
        if (i3 != i4) {
            aVar.leftMargin = i4;
            z3 = true;
        } else {
            z3 = false;
        }
        int i5 = aVar.topMargin;
        int i6 = rect.top;
        if (i5 != i6) {
            aVar.topMargin = i6;
            z3 = true;
        }
        int i7 = aVar.rightMargin;
        int i8 = rect.right;
        if (i7 != i8) {
            aVar.rightMargin = i8;
            z3 = true;
        }
        if (!z2 || aVar.bottomMargin == (i2 = rect.bottom)) {
            return z3;
        }
        aVar.bottomMargin = i2;
        return true;
    }

    public final boolean b(View view, View view2, int i2, int i3) {
        if (i3 != 0 || !onStartNestedScroll(view, view2, i2)) {
            return false;
        }
        return true;
    }

    public final void c() {
        removeCallbacks(this.f2360y);
        removeCallbacks(this.f2361z);
        ViewPropertyAnimator viewPropertyAnimator = this.f2358w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void d(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f2332C);
        boolean z2 = false;
        this.f2337a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f2342f = drawable;
        if (drawable == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        obtainStyledAttributes.recycle();
        this.f2357v = new OverScroller(context);
    }

    public void dismissPopups() {
        e();
        this.f2341e.dismissPopupMenus();
    }

    public void draw(Canvas canvas) {
        int i2;
        super.draw(canvas);
        if (this.f2342f != null) {
            if (this.f2340d.getVisibility() == 0) {
                i2 = (int) (this.f2340d.getTranslationY() + ((float) this.f2340d.getBottom()) + 0.5f);
            } else {
                i2 = 0;
            }
            this.f2342f.setBounds(0, i2, getWidth(), this.f2342f.getIntrinsicHeight() + i2);
            this.f2342f.draw(canvas);
        }
    }

    public final void e() {
        C0589w0 w0Var;
        if (this.f2339c == null) {
            this.f2339c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f2340d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof C0589w0) {
                w0Var = (C0589w0) findViewById;
            } else if (findViewById instanceof Toolbar) {
                w0Var = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.f2341e = w0Var;
        }
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -1);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f2340d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        Q q2 = this.f2335A;
        return q2.f1560b | q2.f1559a;
    }

    public CharSequence getTitle() {
        e();
        return ((o) this.f2341e).f2602a.getTitle();
    }

    public void initFeature(int i2) {
        e();
        if (i2 == 2) {
            this.f2341e.initProgress();
        } else if (i2 == 5) {
            this.f2341e.initIndeterminateProgress();
        } else if (i2 == 109) {
            setOverlayMode(true);
        }
    }

    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        e();
        Y0 g2 = Y0.g(this, windowInsets);
        boolean a3 = a(this.f2340d, new Rect(g2.b(), g2.d(), g2.c(), g2.a()), false);
        Method method = C0167x0.f1675a;
        Rect rect = this.f2348m;
        C0144l0.b(this, g2, rect);
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        j1 j1Var = g2.f1589a;
        Y0 m2 = j1Var.m(i2, i3, i4, i5);
        this.f2352q = m2;
        boolean z2 = true;
        if (!this.f2353r.equals(m2)) {
            this.f2353r = this.f2352q;
            a3 = true;
        }
        Rect rect2 = this.f2349n;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        } else {
            z2 = a3;
        }
        if (z2) {
            requestLayout();
        }
        return j1Var.a().f1589a.c().f1589a.b().f();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d(getContext());
        C0167x0.requestApplyInsets(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = aVar.leftMargin + paddingLeft;
                int i8 = aVar.topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r13, int r14) {
        /*
            r12 = this;
            r12.e()
            androidx.appcompat.widget.ActionBarContainer r1 = r12.f2340d
            r3 = 0
            r5 = 0
            r0 = r12
            r2 = r13
            r4 = r14
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            androidx.appcompat.widget.ActionBarContainer r13 = r0.f2340d
            android.view.ViewGroup$LayoutParams r13 = r13.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$a r13 = (androidx.appcompat.widget.ActionBarOverlayLayout.a) r13
            androidx.appcompat.widget.ActionBarContainer r14 = r0.f2340d
            int r14 = r14.getMeasuredWidth()
            int r1 = r13.leftMargin
            int r14 = r14 + r1
            int r1 = r13.rightMargin
            int r14 = r14 + r1
            r1 = 0
            int r14 = java.lang.Math.max(r1, r14)
            androidx.appcompat.widget.ActionBarContainer r3 = r0.f2340d
            int r3 = r3.getMeasuredHeight()
            int r5 = r13.topMargin
            int r3 = r3 + r5
            int r13 = r13.bottomMargin
            int r3 = r3 + r13
            int r13 = java.lang.Math.max(r1, r3)
            androidx.appcompat.widget.ActionBarContainer r3 = r0.f2340d
            int r3 = r3.getMeasuredState()
            int r3 = android.view.View.combineMeasuredStates(r1, r3)
            java.lang.reflect.Method r5 = S.C0167x0.f1675a
            int r5 = r12.getWindowSystemUiVisibility()
            r5 = r5 & 256(0x100, float:3.59E-43)
            r6 = 1
            if (r5 == 0) goto L_0x004d
            r5 = 1
            goto L_0x004e
        L_0x004d:
            r5 = 0
        L_0x004e:
            if (r5 == 0) goto L_0x0062
            int r7 = r0.f2337a
            boolean r8 = r0.h
            if (r8 == 0) goto L_0x0074
            androidx.appcompat.widget.ActionBarContainer r8 = r0.f2340d
            android.view.View r8 = r8.getTabContainer()
            if (r8 == 0) goto L_0x0074
            int r8 = r0.f2337a
            int r7 = r7 + r8
            goto L_0x0074
        L_0x0062:
            androidx.appcompat.widget.ActionBarContainer r7 = r0.f2340d
            int r7 = r7.getVisibility()
            r8 = 8
            if (r7 == r8) goto L_0x0073
            androidx.appcompat.widget.ActionBarContainer r7 = r0.f2340d
            int r7 = r7.getMeasuredHeight()
            goto L_0x0074
        L_0x0073:
            r7 = 0
        L_0x0074:
            android.graphics.Rect r8 = r0.f2348m
            android.graphics.Rect r9 = r0.f2350o
            r9.set(r8)
            S.Y0 r8 = r0.f2352q
            r0.f2354s = r8
            boolean r8 = r0.f2343g
            if (r8 != 0) goto L_0x00aa
            if (r5 != 0) goto L_0x00aa
            n.l r5 = r0.f2336B
            S.Y0 r8 = f2333D
            android.graphics.Rect r10 = r0.f2351p
            S.C0144l0.b(r5, r8, r10)
            android.graphics.Rect r5 = f2334E
            boolean r5 = r10.equals(r5)
            if (r5 != 0) goto L_0x00aa
            int r5 = r9.top
            int r5 = r5 + r7
            r9.top = r5
            int r5 = r9.bottom
            r9.bottom = r5
            S.Y0 r5 = r0.f2354s
            S.j1 r5 = r5.f1589a
            S.Y0 r1 = r5.m(r1, r7, r1, r1)
            r0.f2354s = r1
            goto L_0x00d9
        L_0x00aa:
            S.Y0 r1 = r0.f2354s
            int r1 = r1.b()
            S.Y0 r5 = r0.f2354s
            int r5 = r5.d()
            int r5 = r5 + r7
            S.Y0 r7 = r0.f2354s
            int r7 = r7.c()
            S.Y0 r8 = r0.f2354s
            int r8 = r8.a()
            K.c r1 = K.c.b(r1, r5, r7, r8)
            S.Y0$a r5 = new S.Y0$a
            S.Y0 r7 = r0.f2354s
            r5.<init>(r7)
            S.c1 r5 = r5.f1590a
            r5.g(r1)
            S.Y0 r1 = r5.b()
            r0.f2354s = r1
        L_0x00d9:
            androidx.appcompat.widget.ContentFrameLayout r1 = r0.f2339c
            a(r1, r9, r6)
            S.Y0 r1 = r0.f2355t
            S.Y0 r5 = r0.f2354s
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x0101
            S.Y0 r1 = r0.f2354s
            r0.f2355t = r1
            androidx.appcompat.widget.ContentFrameLayout r5 = r0.f2339c
            android.view.WindowInsets r1 = r1.f()
            if (r1 == 0) goto L_0x0101
            android.view.WindowInsets r6 = S.C0140j0.a(r5, r1)
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L_0x0101
            S.Y0.g(r5, r6)
        L_0x0101:
            androidx.appcompat.widget.ContentFrameLayout r7 = r0.f2339c
            r9 = 0
            r11 = 0
            r6 = r0
            r8 = r2
            r10 = r4
            r6.measureChildWithMargins(r7, r8, r9, r10, r11)
            androidx.appcompat.widget.ContentFrameLayout r1 = r0.f2339c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$a r1 = (androidx.appcompat.widget.ActionBarOverlayLayout.a) r1
            androidx.appcompat.widget.ContentFrameLayout r5 = r0.f2339c
            int r5 = r5.getMeasuredWidth()
            int r6 = r1.leftMargin
            int r5 = r5 + r6
            int r6 = r1.rightMargin
            int r5 = r5 + r6
            int r14 = java.lang.Math.max(r14, r5)
            androidx.appcompat.widget.ContentFrameLayout r5 = r0.f2339c
            int r5 = r5.getMeasuredHeight()
            int r6 = r1.topMargin
            int r5 = r5 + r6
            int r1 = r1.bottomMargin
            int r5 = r5 + r1
            int r13 = java.lang.Math.max(r13, r5)
            androidx.appcompat.widget.ContentFrameLayout r1 = r0.f2339c
            int r1 = r1.getMeasuredState()
            int r1 = android.view.View.combineMeasuredStates(r3, r1)
            int r3 = r12.getPaddingLeft()
            int r5 = r12.getPaddingRight()
            int r5 = r5 + r3
            int r5 = r5 + r14
            int r14 = r12.getPaddingTop()
            int r3 = r12.getPaddingBottom()
            int r3 = r3 + r14
            int r3 = r3 + r13
            int r13 = r12.getSuggestedMinimumHeight()
            int r13 = java.lang.Math.max(r3, r13)
            int r14 = r12.getSuggestedMinimumWidth()
            int r14 = java.lang.Math.max(r5, r14)
            int r14 = android.view.View.resolveSizeAndState(r14, r2, r1)
            int r1 = r1 << 16
            int r13 = android.view.View.resolveSizeAndState(r13, r4, r1)
            r12.setMeasuredDimension(r14, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (!this.f2344i || !z2) {
            return false;
        }
        this.f2357v.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f2357v.getFinalY() > this.f2340d.getHeight()) {
            c();
            this.f2361z.run();
        } else {
            c();
            this.f2360y.run();
        }
        this.f2345j = true;
        return true;
    }

    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        onNestedScroll(view, i2, i3, i4, i5, i6);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        if ((i2 & 2) == 0 || this.f2340d.getVisibility() != 0) {
            return false;
        }
        return this.f2344i;
    }

    public void onStopNestedScroll(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i2) {
        boolean z2;
        super.onWindowSystemUiVisibilityChanged(i2);
        e();
        int i3 = this.f2347l ^ i2;
        this.f2347l = i2;
        boolean z3 = false;
        if ((i2 & 4) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 256) != 0) {
            z3 = true;
        }
        C0557k kVar = this.f2356u;
        if (kVar != null) {
            kVar.enableContentAnimations(!z3);
            if (z2 || !z3) {
                this.f2356u.showForSystem();
            } else {
                this.f2356u.hideForSystem();
            }
        }
        if ((i3 & 256) != 0 && this.f2356u != null) {
            C0167x0.requestApplyInsets(this);
        }
    }

    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.f2338b = i2;
        C0557k kVar = this.f2356u;
        if (kVar != null) {
            kVar.onWindowVisibilityChanged(i2);
        }
    }

    public void restoreToolbarHierarchyState(SparseArray<Parcelable> sparseArray) {
        e();
        this.f2341e.restoreHierarchyState(sparseArray);
    }

    public void saveToolbarHierarchyState(SparseArray<Parcelable> sparseArray) {
        e();
        this.f2341e.saveHierarchyState(sparseArray);
    }

    public void setActionBarHideOffset(int i2) {
        c();
        this.f2340d.setTranslationY((float) (-Math.max(0, Math.min(i2, this.f2340d.getHeight()))));
    }

    public void setActionBarVisibilityCallback(C0557k kVar) {
        this.f2356u = kVar;
        if (getWindowToken() != null) {
            this.f2356u.onWindowVisibilityChanged(this.f2338b);
            int i2 = this.f2347l;
            if (i2 != 0) {
                onWindowSystemUiVisibilityChanged(i2);
                C0167x0.requestApplyInsets(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.h = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.f2344i) {
            this.f2344i = z2;
            if (!z2) {
                c();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i2) {
        e();
        this.f2341e.setIcon(i2);
    }

    public void setLogo(int i2) {
        e();
        this.f2341e.setLogo(i2);
    }

    public void setMenu(Menu menu, y yVar) {
        e();
        this.f2341e.setMenu(menu, yVar);
    }

    public void setMenuPrepared() {
        e();
        this.f2341e.setMenuPrepared();
    }

    public void setOverlayMode(boolean z2) {
        this.f2343g = z2;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i2) {
    }

    public void setWindowCallback(Window.Callback callback) {
        e();
        this.f2341e.setWindowCallback(callback);
    }

    public void setWindowTitle(CharSequence charSequence) {
        e();
        this.f2341e.setWindowTitle(charSequence);
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARNING: type inference failed for: r2v15, types: [android.view.View, n.l] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2338b = 0;
        this.f2348m = new Rect();
        this.f2349n = new Rect();
        this.f2350o = new Rect();
        this.f2351p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        Y0 y02 = Y0.f1588b;
        this.f2352q = y02;
        this.f2353r = y02;
        this.f2354s = y02;
        this.f2355t = y02;
        this.f2359x = new C0548h(this);
        this.f2360y = new C0551i(this);
        this.f2361z = new C0554j(this);
        d(context);
        this.f2335A = new Q(this);
        ? view = new View(context);
        view.setWillNotDraw(true);
        this.f2336B = view;
        addView(view);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        if (i4 == 0) {
            onNestedPreScroll(view, i2, i3, iArr);
        }
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.f2335A.onNestedScrollAccepted(view, view2, i2);
        this.f2346k = getActionBarHideOffset();
        c();
        C0557k kVar = this.f2356u;
        if (kVar != null) {
            kVar.onContentScrollStarted();
        }
    }

    public void onStopNestedScroll(View view) {
        if (this.f2344i && !this.f2345j) {
            if (this.f2346k <= this.f2340d.getHeight()) {
                c();
                postDelayed(this.f2360y, 600);
            } else {
                c();
                postDelayed(this.f2361z, 600);
            }
        }
        C0557k kVar = this.f2356u;
        if (kVar != null) {
            kVar.onContentScrollStopped();
        }
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6 = this.f2346k + i3;
        this.f2346k = i6;
        setActionBarHideOffset(i6);
    }

    public void setIcon(Drawable drawable) {
        e();
        this.f2341e.setIcon(drawable);
    }
}
