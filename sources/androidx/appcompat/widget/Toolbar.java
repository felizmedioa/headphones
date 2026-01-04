package androidx.appcompat.widget;

import B0.q;
import S.A;
import S.C0167x0;
import S.E;
import S.I;
import Y1.H;
import a0.C0213b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0308x;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import g.C0427a;
import java.util.ArrayList;
import java.util.Iterator;
import l.C0502g;
import m.j;
import m.l;
import m.p;
import m.y;
import n.A1;
import n.B1;
import n.C;
import n.C0544f1;
import n.C0564m0;
import n.C0589w0;
import n.C1;
import n.D1;
import n.E1;
import n.F1;
import n.G1;
import n.K1;
import n.R1;

public class Toolbar extends ViewGroup implements A {

    /* renamed from: A  reason: collision with root package name */
    public ColorStateList f2487A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f2488B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f2489C;

    /* renamed from: D  reason: collision with root package name */
    public final ArrayList f2490D;

    /* renamed from: E  reason: collision with root package name */
    public final ArrayList f2491E;

    /* renamed from: F  reason: collision with root package name */
    public final int[] f2492F;

    /* renamed from: G  reason: collision with root package name */
    public final E f2493G;

    /* renamed from: H  reason: collision with root package name */
    public ArrayList f2494H;

    /* renamed from: I  reason: collision with root package name */
    public G1 f2495I;

    /* renamed from: J  reason: collision with root package name */
    public final q f2496J;

    /* renamed from: K  reason: collision with root package name */
    public o f2497K;

    /* renamed from: L  reason: collision with root package name */
    public a f2498L;

    /* renamed from: M  reason: collision with root package name */
    public m f2499M;
    public y N;

    /* renamed from: O  reason: collision with root package name */
    public j f2500O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f2501P;

    /* renamed from: Q  reason: collision with root package name */
    public OnBackInvokedCallback f2502Q;

    /* renamed from: R  reason: collision with root package name */
    public OnBackInvokedDispatcher f2503R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f2504S;

    /* renamed from: T  reason: collision with root package name */
    public final C1 f2505T;

    /* renamed from: a  reason: collision with root package name */
    public ActionMenuView f2506a;

    /* renamed from: b  reason: collision with root package name */
    public C0564m0 f2507b;

    /* renamed from: c  reason: collision with root package name */
    public C0564m0 f2508c;

    /* renamed from: d  reason: collision with root package name */
    public C f2509d;

    /* renamed from: e  reason: collision with root package name */
    public n.E f2510e;

    /* renamed from: f  reason: collision with root package name */
    public final Drawable f2511f;

    /* renamed from: g  reason: collision with root package name */
    public final CharSequence f2512g;
    public C h;

    /* renamed from: i  reason: collision with root package name */
    public View f2513i;

    /* renamed from: j  reason: collision with root package name */
    public Context f2514j;

    /* renamed from: k  reason: collision with root package name */
    public int f2515k;

    /* renamed from: l  reason: collision with root package name */
    public int f2516l;

    /* renamed from: m  reason: collision with root package name */
    public int f2517m;

    /* renamed from: n  reason: collision with root package name */
    public final int f2518n;

    /* renamed from: o  reason: collision with root package name */
    public final int f2519o;

    /* renamed from: p  reason: collision with root package name */
    public int f2520p;

    /* renamed from: q  reason: collision with root package name */
    public int f2521q;

    /* renamed from: r  reason: collision with root package name */
    public int f2522r;

    /* renamed from: s  reason: collision with root package name */
    public int f2523s;

    /* renamed from: t  reason: collision with root package name */
    public C0544f1 f2524t;

    /* renamed from: u  reason: collision with root package name */
    public int f2525u;

    /* renamed from: v  reason: collision with root package name */
    public int f2526v;

    /* renamed from: w  reason: collision with root package name */
    public final int f2527w;

    /* renamed from: x  reason: collision with root package name */
    public CharSequence f2528x;

    /* renamed from: y  reason: collision with root package name */
    public CharSequence f2529y;

    /* renamed from: z  reason: collision with root package name */
    public ColorStateList f2530z;

    public static class b extends C0213b {
        public static final Parcelable.Creator<b> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public int f2532c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f2533d;

        public b(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f2532c);
            parcel.writeInt(this.f2533d ? 1 : 0);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2532c = parcel.readInt();
            this.f2533d = parcel.readInt() != 0;
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(Context context) {
        this(context, (AttributeSet) null);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i2 = 0; i2 < menu.size(); i2++) {
            arrayList.add(menu.getItem(i2));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C0502g(getContext());
    }

    public static a h() {
        return new a(-2, -2);
    }

    public static a i(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((a) layoutParams);
        }
        if (layoutParams instanceof C0427a.C0014a) {
            return new a((C0427a.C0014a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new a(layoutParams);
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i2) {
        boolean z2;
        if (getLayoutDirection() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        arrayList.clear();
        if (z2) {
            for (int i3 = childCount - 1; i3 >= 0; i3--) {
                View childAt = getChildAt(i3);
                a aVar = (a) childAt.getLayoutParams();
                if (aVar.f2531b == 0 && s(childAt)) {
                    int i4 = aVar.f5371a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i4, layoutDirection) & 7;
                    if (!(absoluteGravity2 == 1 || absoluteGravity2 == 3 || absoluteGravity2 == 5)) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt2 = getChildAt(i5);
            a aVar2 = (a) childAt2.getLayoutParams();
            if (aVar2.f2531b == 0 && s(childAt2)) {
                int i6 = aVar2.f5371a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i6, layoutDirection2) & 7;
                if (!(absoluteGravity3 == 1 || absoluteGravity3 == 3 || absoluteGravity3 == 5)) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public void addMenuProvider(I i2) {
        this.f2493G.addMenuProvider(i2);
    }

    public final void b(View view, boolean z2) {
        a aVar;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            aVar = h();
        } else if (!checkLayoutParams(layoutParams)) {
            aVar = i(layoutParams);
        } else {
            aVar = (a) layoutParams;
        }
        aVar.f2531b = 1;
        if (!z2 || this.f2513i == null) {
            addView(view, aVar);
            return;
        }
        view.setLayoutParams(aVar);
        this.f2491E.add(view);
    }

    public final void c() {
        if (this.h == null) {
            C c3 = new C(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            this.h = c3;
            c3.setImageDrawable(this.f2511f);
            this.h.setContentDescription(this.f2512g);
            a h2 = h();
            h2.f5371a = (this.f2518n & 112) | 8388611;
            h2.f2531b = 2;
            this.h.setLayoutParams(h2);
            this.h.setOnClickListener(new E1(this));
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!super.checkLayoutParams(layoutParams) || !(layoutParams instanceof a)) {
            return false;
        }
        return true;
    }

    public void collapseActionView() {
        p pVar;
        m mVar = this.f2499M;
        if (mVar == null) {
            pVar = null;
        } else {
            pVar = mVar.f2600b;
        }
        if (pVar != null) {
            pVar.collapseActionView();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [n.f1, java.lang.Object] */
    public final void d() {
        if (this.f2524t == null) {
            ? obj = new Object();
            obj.f6132a = 0;
            obj.f6133b = 0;
            obj.f6134c = Integer.MIN_VALUE;
            obj.f6135d = Integer.MIN_VALUE;
            obj.f6136e = 0;
            obj.f6137f = 0;
            obj.f6138g = false;
            obj.h = false;
            this.f2524t = obj;
        }
    }

    public void dismissPopupMenus() {
        ActionMenuView actionMenuView = this.f2506a;
        if (actionMenuView != null) {
            actionMenuView.dismissPopupMenus();
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f2506a;
        if (actionMenuView.f2363p == null) {
            l lVar = (l) actionMenuView.getMenu();
            if (this.f2499M == null) {
                this.f2499M = new m(this);
            }
            this.f2506a.setExpandedActionViewsExclusive(true);
            lVar.addMenuPresenter(this.f2499M, this.f2514j);
            u();
        }
    }

    public final void f() {
        if (this.f2506a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f2506a = actionMenuView;
            actionMenuView.setPopupTheme(this.f2515k);
            this.f2506a.setOnMenuItemClickListener(this.f2496J);
            this.f2506a.setMenuCallbacks(this.N, new D1(this));
            a h2 = h();
            h2.f5371a = (this.f2518n & 112) | 8388613;
            this.f2506a.setLayoutParams(h2);
            b(this.f2506a, false);
        }
    }

    public final void g() {
        if (this.f2509d == null) {
            this.f2509d = new C(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            a h2 = h();
            h2.f5371a = (this.f2518n & 112) | 8388611;
            this.f2509d.setLayoutParams(h2);
        }
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C c3 = this.h;
        if (c3 != null) {
            return c3.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C c3 = this.h;
        if (c3 != null) {
            return c3.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0544f1 f1Var = this.f2524t;
        if (f1Var == null) {
            return 0;
        }
        if (f1Var.f6138g) {
            return f1Var.f6132a;
        }
        return f1Var.f6133b;
    }

    public int getContentInsetEndWithActions() {
        int i2 = this.f2526v;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0544f1 f1Var = this.f2524t;
        if (f1Var != null) {
            return f1Var.f6132a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0544f1 f1Var = this.f2524t;
        if (f1Var != null) {
            return f1Var.f6133b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0544f1 f1Var = this.f2524t;
        if (f1Var == null) {
            return 0;
        }
        if (f1Var.f6138g) {
            return f1Var.f6133b;
        }
        return f1Var.f6132a;
    }

    public int getContentInsetStartWithNavigation() {
        int i2 = this.f2525u;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        l lVar;
        ActionMenuView actionMenuView = this.f2506a;
        if (actionMenuView == null || (lVar = actionMenuView.f2363p) == null || !lVar.hasVisibleItems()) {
            return getContentInsetEnd();
        }
        return Math.max(getContentInsetEnd(), Math.max(this.f2526v, 0));
    }

    public int getCurrentContentInsetLeft() {
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f2525u, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        n.E e2 = this.f2510e;
        if (e2 != null) {
            return e2.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        n.E e2 = this.f2510e;
        if (e2 != null) {
            return e2.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f2506a.getMenu();
    }

    public View getNavButtonView() {
        return this.f2509d;
    }

    public CharSequence getNavigationContentDescription() {
        C c3 = this.f2509d;
        if (c3 != null) {
            return c3.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C c3 = this.f2509d;
        if (c3 != null) {
            return c3.getDrawable();
        }
        return null;
    }

    public a getOuterActionMenuPresenter() {
        return this.f2498L;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f2506a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f2514j;
    }

    public int getPopupTheme() {
        return this.f2515k;
    }

    public CharSequence getSubtitle() {
        return this.f2529y;
    }

    public final TextView getSubtitleTextView() {
        return this.f2508c;
    }

    public CharSequence getTitle() {
        return this.f2528x;
    }

    public int getTitleMarginBottom() {
        return this.f2523s;
    }

    public int getTitleMarginEnd() {
        return this.f2521q;
    }

    public int getTitleMarginStart() {
        return this.f2520p;
    }

    public int getTitleMarginTop() {
        return this.f2522r;
    }

    public final TextView getTitleTextView() {
        return this.f2507b;
    }

    public C0589w0 getWrapper() {
        if (this.f2497K == null) {
            this.f2497K = new o(this, true);
        }
        return this.f2497K;
    }

    public void inflateMenu(int i2) {
        getMenuInflater().inflate(i2, getMenu());
    }

    public void invalidateMenu() {
        Iterator it = this.f2494H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f2493G.onCreateMenu(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f2494H = currentMenuItems2;
    }

    public final int j(View view, int i2) {
        int i3;
        a aVar = (a) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 > 0) {
            i3 = (measuredHeight - i2) / 2;
        } else {
            i3 = 0;
        }
        int i4 = aVar.f5371a & 112;
        if (!(i4 == 16 || i4 == 48 || i4 == 80)) {
            i4 = this.f2527w & 112;
        }
        if (i4 == 48) {
            return getPaddingTop() - i3;
        }
        if (i4 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - aVar.bottomMargin) - i3;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i5 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i6 = aVar.topMargin;
        if (i5 < i6) {
            i5 = i6;
        } else {
            int i7 = (((height - paddingBottom) - measuredHeight) - i5) - paddingTop;
            int i8 = aVar.bottomMargin;
            if (i7 < i8) {
                i5 = Math.max(0, i5 - (i8 - i7));
            }
        }
        return paddingTop + i5;
    }

    public final boolean m(View view) {
        if (view.getParent() == this || this.f2491E.contains(view)) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        a aVar;
        ActionMenuView actionMenuView = this.f2506a;
        if (actionMenuView == null || (aVar = actionMenuView.f2367t) == null || !aVar.j()) {
            return false;
        }
        return true;
    }

    public final int o(View view, int i2, int i3, int[] iArr) {
        a aVar = (a) view.getLayoutParams();
        int i4 = aVar.leftMargin - iArr[0];
        int max = Math.max(0, i4) + i2;
        iArr[0] = Math.max(0, -i4);
        int j2 = j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j2, max + measuredWidth, view.getMeasuredHeight() + j2);
        return measuredWidth + aVar.rightMargin + max;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2505T);
        u();
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2489C = false;
        }
        if (!this.f2489C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f2489C = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f2489C = false;
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x028f A[LOOP:0: B:100:0x028d->B:101:0x028f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02a7 A[LOOP:1: B:103:0x02a5->B:104:0x02a7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02c7 A[LOOP:2: B:106:0x02c5->B:107:0x02c7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x030a  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0317 A[LOOP:3: B:114:0x0315->B:115:0x0317, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01aa  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0218  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r0.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            int r4 = r0.getWidth()
            int r5 = r0.getHeight()
            int r6 = r0.getPaddingLeft()
            int r7 = r0.getPaddingRight()
            int r8 = r0.getPaddingTop()
            int r9 = r0.getPaddingBottom()
            int r10 = r4 - r7
            int[] r11 = r0.f2492F
            r11[r3] = r2
            r11[r2] = r2
            java.lang.reflect.Method r12 = S.C0167x0.f1675a
            int r12 = r0.getMinimumHeight()
            if (r12 < 0) goto L_0x003c
            int r13 = r23 - r21
            int r12 = java.lang.Math.min(r12, r13)
            goto L_0x003d
        L_0x003c:
            r12 = 0
        L_0x003d:
            n.C r13 = r0.f2509d
            boolean r13 = r0.s(r13)
            if (r13 == 0) goto L_0x0058
            if (r1 == 0) goto L_0x0050
            n.C r13 = r0.f2509d
            int r13 = r0.p(r13, r10, r12, r11)
            r14 = r13
            r13 = r6
            goto L_0x005a
        L_0x0050:
            n.C r13 = r0.f2509d
            int r13 = r0.o(r13, r6, r12, r11)
        L_0x0056:
            r14 = r10
            goto L_0x005a
        L_0x0058:
            r13 = r6
            goto L_0x0056
        L_0x005a:
            n.C r15 = r0.h
            boolean r15 = r0.s(r15)
            if (r15 == 0) goto L_0x0071
            if (r1 == 0) goto L_0x006b
            n.C r15 = r0.h
            int r14 = r0.p(r15, r14, r12, r11)
            goto L_0x0071
        L_0x006b:
            n.C r15 = r0.h
            int r13 = r0.o(r15, r13, r12, r11)
        L_0x0071:
            androidx.appcompat.widget.ActionMenuView r15 = r0.f2506a
            boolean r15 = r0.s(r15)
            if (r15 == 0) goto L_0x0088
            if (r1 == 0) goto L_0x0082
            androidx.appcompat.widget.ActionMenuView r15 = r0.f2506a
            int r13 = r0.o(r15, r13, r12, r11)
            goto L_0x0088
        L_0x0082:
            androidx.appcompat.widget.ActionMenuView r15 = r0.f2506a
            int r14 = r0.p(r15, r14, r12, r11)
        L_0x0088:
            int r15 = r0.getCurrentContentInsetLeft()
            int r16 = r0.getCurrentContentInsetRight()
            r19 = 1
            int r3 = r15 - r13
            int r3 = java.lang.Math.max(r2, r3)
            r11[r2] = r3
            int r3 = r10 - r14
            int r3 = r16 - r3
            int r3 = java.lang.Math.max(r2, r3)
            r11[r19] = r3
            int r3 = java.lang.Math.max(r13, r15)
            int r10 = r10 - r16
            int r10 = java.lang.Math.min(r14, r10)
            android.view.View r13 = r0.f2513i
            boolean r13 = r0.s(r13)
            if (r13 == 0) goto L_0x00c5
            if (r1 == 0) goto L_0x00bf
            android.view.View r13 = r0.f2513i
            int r10 = r0.p(r13, r10, r12, r11)
            goto L_0x00c5
        L_0x00bf:
            android.view.View r13 = r0.f2513i
            int r3 = r0.o(r13, r3, r12, r11)
        L_0x00c5:
            n.E r13 = r0.f2510e
            boolean r13 = r0.s(r13)
            if (r13 == 0) goto L_0x00dc
            if (r1 == 0) goto L_0x00d6
            n.E r13 = r0.f2510e
            int r10 = r0.p(r13, r10, r12, r11)
            goto L_0x00dc
        L_0x00d6:
            n.E r13 = r0.f2510e
            int r3 = r0.o(r13, r3, r12, r11)
        L_0x00dc:
            n.m0 r13 = r0.f2507b
            boolean r13 = r0.s(r13)
            n.m0 r14 = r0.f2508c
            boolean r14 = r0.s(r14)
            if (r13 == 0) goto L_0x0101
            n.m0 r15 = r0.f2507b
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r15 = (androidx.appcompat.widget.Toolbar.a) r15
            int r2 = r15.topMargin
            r22 = r1
            n.m0 r1 = r0.f2507b
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r2
            int r2 = r15.bottomMargin
            int r1 = r1 + r2
            goto L_0x0104
        L_0x0101:
            r22 = r1
            r1 = 0
        L_0x0104:
            if (r14 == 0) goto L_0x011f
            n.m0 r2 = r0.f2508c
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r2 = (androidx.appcompat.widget.Toolbar.a) r2
            int r15 = r2.topMargin
            r21 = r1
            n.m0 r1 = r0.f2508c
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r15
            int r2 = r2.bottomMargin
            int r1 = r1 + r2
            int r1 = r1 + r21
            goto L_0x0121
        L_0x011f:
            r21 = r1
        L_0x0121:
            if (r13 != 0) goto L_0x0125
            if (r14 == 0) goto L_0x0281
        L_0x0125:
            if (r13 == 0) goto L_0x012a
            n.m0 r2 = r0.f2507b
            goto L_0x012c
        L_0x012a:
            n.m0 r2 = r0.f2508c
        L_0x012c:
            if (r14 == 0) goto L_0x0131
            n.m0 r15 = r0.f2508c
            goto L_0x0133
        L_0x0131:
            n.m0 r15 = r0.f2507b
        L_0x0133:
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r2 = (androidx.appcompat.widget.Toolbar.a) r2
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r15 = (androidx.appcompat.widget.Toolbar.a) r15
            r21 = r1
            if (r13 == 0) goto L_0x014b
            n.m0 r1 = r0.f2507b
            int r1 = r1.getMeasuredWidth()
            if (r1 > 0) goto L_0x0155
        L_0x014b:
            if (r14 == 0) goto L_0x0158
            n.m0 r1 = r0.f2508c
            int r1 = r1.getMeasuredWidth()
            if (r1 <= 0) goto L_0x0158
        L_0x0155:
            r23 = 1
            goto L_0x015a
        L_0x0158:
            r23 = 0
        L_0x015a:
            int r1 = r0.f2527w
            r1 = r1 & 112(0x70, float:1.57E-43)
            r16 = r3
            r3 = 48
            if (r1 == r3) goto L_0x019d
            r3 = 80
            if (r1 == r3) goto L_0x0193
            int r1 = r5 - r8
            int r1 = r1 - r9
            int r1 = r1 - r21
            int r1 = r1 / 2
            int r3 = r2.topMargin
            r17 = r3
            int r3 = r0.f2522r
            int r3 = r17 + r3
            if (r1 >= r3) goto L_0x017b
            r1 = r3
            goto L_0x0191
        L_0x017b:
            int r5 = r5 - r9
            int r5 = r5 - r21
            int r5 = r5 - r1
            int r5 = r5 - r8
            int r2 = r2.bottomMargin
            int r3 = r0.f2523s
            int r2 = r2 + r3
            if (r5 >= r2) goto L_0x0191
            int r2 = r15.bottomMargin
            int r2 = r2 + r3
            int r2 = r2 - r5
            int r1 = r1 - r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
        L_0x0191:
            int r8 = r8 + r1
            goto L_0x01a8
        L_0x0193:
            int r5 = r5 - r9
            int r1 = r15.bottomMargin
            int r5 = r5 - r1
            int r1 = r0.f2523s
            int r5 = r5 - r1
            int r8 = r5 - r21
            goto L_0x01a8
        L_0x019d:
            int r1 = r0.getPaddingTop()
            int r2 = r2.topMargin
            int r1 = r1 + r2
            int r2 = r0.f2522r
            int r8 = r1 + r2
        L_0x01a8:
            if (r22 == 0) goto L_0x0218
            if (r23 == 0) goto L_0x01af
            int r1 = r0.f2520p
            goto L_0x01b0
        L_0x01af:
            r1 = 0
        L_0x01b0:
            r2 = r11[r19]
            int r1 = r1 - r2
            r2 = 0
            int r3 = java.lang.Math.max(r2, r1)
            int r10 = r10 - r3
            int r1 = -r1
            int r1 = java.lang.Math.max(r2, r1)
            r11[r19] = r1
            if (r13 == 0) goto L_0x01e6
            n.m0 r1 = r0.f2507b
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r1 = (androidx.appcompat.widget.Toolbar.a) r1
            n.m0 r2 = r0.f2507b
            int r2 = r2.getMeasuredWidth()
            int r2 = r10 - r2
            n.m0 r3 = r0.f2507b
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            n.m0 r5 = r0.f2507b
            r5.layout(r2, r8, r10, r3)
            int r5 = r0.f2521q
            int r2 = r2 - r5
            int r1 = r1.bottomMargin
            int r8 = r3 + r1
            goto L_0x01e7
        L_0x01e6:
            r2 = r10
        L_0x01e7:
            if (r14 == 0) goto L_0x020d
            n.m0 r1 = r0.f2508c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r1 = (androidx.appcompat.widget.Toolbar.a) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            n.m0 r1 = r0.f2508c
            int r1 = r1.getMeasuredWidth()
            int r1 = r10 - r1
            n.m0 r3 = r0.f2508c
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            n.m0 r5 = r0.f2508c
            r5.layout(r1, r8, r10, r3)
            int r1 = r0.f2521q
            int r1 = r10 - r1
            goto L_0x020e
        L_0x020d:
            r1 = r10
        L_0x020e:
            if (r23 == 0) goto L_0x0215
            int r1 = java.lang.Math.min(r2, r1)
            r10 = r1
        L_0x0215:
            r3 = r16
            goto L_0x0281
        L_0x0218:
            if (r23 == 0) goto L_0x021e
            int r1 = r0.f2520p
        L_0x021c:
            r2 = 0
            goto L_0x0220
        L_0x021e:
            r1 = 0
            goto L_0x021c
        L_0x0220:
            r3 = r11[r2]
            int r1 = r1 - r3
            int r3 = java.lang.Math.max(r2, r1)
            int r3 = r3 + r16
            int r1 = -r1
            int r1 = java.lang.Math.max(r2, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x0255
            n.m0 r1 = r0.f2507b
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r1 = (androidx.appcompat.widget.Toolbar.a) r1
            n.m0 r2 = r0.f2507b
            int r2 = r2.getMeasuredWidth()
            int r2 = r2 + r3
            n.m0 r5 = r0.f2507b
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 + r8
            n.m0 r9 = r0.f2507b
            r9.layout(r3, r8, r2, r5)
            int r8 = r0.f2521q
            int r2 = r2 + r8
            int r1 = r1.bottomMargin
            int r8 = r5 + r1
            goto L_0x0256
        L_0x0255:
            r2 = r3
        L_0x0256:
            if (r14 == 0) goto L_0x027a
            n.m0 r1 = r0.f2508c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r1 = (androidx.appcompat.widget.Toolbar.a) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            n.m0 r1 = r0.f2508c
            int r1 = r1.getMeasuredWidth()
            int r1 = r1 + r3
            n.m0 r5 = r0.f2508c
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 + r8
            n.m0 r9 = r0.f2508c
            r9.layout(r3, r8, r1, r5)
            int r5 = r0.f2521q
            int r1 = r1 + r5
            goto L_0x027b
        L_0x027a:
            r1 = r3
        L_0x027b:
            if (r23 == 0) goto L_0x0281
            int r3 = java.lang.Math.max(r2, r1)
        L_0x0281:
            java.util.ArrayList r1 = r0.f2490D
            r2 = 3
            r0.a(r1, r2)
            int r2 = r1.size()
            r5 = r3
            r3 = 0
        L_0x028d:
            if (r3 >= r2) goto L_0x029c
            java.lang.Object r8 = r1.get(r3)
            android.view.View r8 = (android.view.View) r8
            int r5 = r0.o(r8, r5, r12, r11)
            int r3 = r3 + 1
            goto L_0x028d
        L_0x029c:
            r2 = 5
            r0.a(r1, r2)
            int r2 = r1.size()
            r3 = 0
        L_0x02a5:
            if (r3 >= r2) goto L_0x02b4
            java.lang.Object r8 = r1.get(r3)
            android.view.View r8 = (android.view.View) r8
            int r10 = r0.p(r8, r10, r12, r11)
            int r3 = r3 + 1
            goto L_0x02a5
        L_0x02b4:
            r3 = 1
            r0.a(r1, r3)
            r2 = 0
            r8 = r11[r2]
            r2 = r11[r3]
            int r3 = r1.size()
            r9 = r2
            r13 = r8
            r2 = 0
            r8 = 0
        L_0x02c5:
            if (r2 >= r3) goto L_0x02fd
            java.lang.Object r14 = r1.get(r2)
            android.view.View r14 = (android.view.View) r14
            android.view.ViewGroup$LayoutParams r15 = r14.getLayoutParams()
            androidx.appcompat.widget.Toolbar$a r15 = (androidx.appcompat.widget.Toolbar.a) r15
            r16 = r2
            int r2 = r15.leftMargin
            int r2 = r2 - r13
            int r13 = r15.rightMargin
            int r13 = r13 - r9
            r9 = 0
            int r15 = java.lang.Math.max(r9, r2)
            int r17 = java.lang.Math.max(r9, r13)
            int r2 = -r2
            int r2 = java.lang.Math.max(r9, r2)
            int r13 = -r13
            int r13 = java.lang.Math.max(r9, r13)
            int r14 = r14.getMeasuredWidth()
            int r14 = r14 + r15
            int r14 = r14 + r17
            int r8 = r8 + r14
            r14 = 1
            int r15 = r16 + 1
            r9 = r13
            r13 = r2
            r2 = r15
            goto L_0x02c5
        L_0x02fd:
            r9 = 0
            int r4 = r4 - r6
            int r4 = r4 - r7
            int r4 = r4 / 2
            int r4 = r4 + r6
            int r2 = r8 / 2
            int r4 = r4 - r2
            int r8 = r8 + r4
            if (r4 >= r5) goto L_0x030a
            goto L_0x0311
        L_0x030a:
            if (r8 <= r10) goto L_0x0310
            int r8 = r8 - r10
            int r5 = r4 - r8
            goto L_0x0311
        L_0x0310:
            r5 = r4
        L_0x0311:
            int r2 = r1.size()
        L_0x0315:
            if (r9 >= r2) goto L_0x0324
            java.lang.Object r3 = r1.get(r9)
            android.view.View r3 = (android.view.View) r3
            int r5 = r0.o(r3, r5, r12, r11)
            r14 = 1
            int r9 = r9 + r14
            goto L_0x0315
        L_0x0324:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    public void onMeasure(int i2, int i3) {
        char c3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3 = R1.f6030a;
        int i12 = 0;
        if (getLayoutDirection() == 1) {
            z2 = true;
            c3 = 0;
        } else {
            z2 = false;
            c3 = 1;
        }
        if (s(this.f2509d)) {
            r(this.f2509d, i2, 0, i3, this.f2519o);
            i6 = k(this.f2509d) + this.f2509d.getMeasuredWidth();
            i5 = Math.max(0, l(this.f2509d) + this.f2509d.getMeasuredHeight());
            i4 = View.combineMeasuredStates(0, this.f2509d.getMeasuredState());
        } else {
            i6 = 0;
            i5 = 0;
            i4 = 0;
        }
        if (s(this.h)) {
            r(this.h, i2, 0, i3, this.f2519o);
            i6 = k(this.h) + this.h.getMeasuredWidth();
            i5 = Math.max(i5, l(this.h) + this.h.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i6);
        int max2 = Math.max(0, currentContentInsetStart - i6);
        char c4 = z2;
        int[] iArr = this.f2492F;
        iArr[c4] = max2;
        if (s(this.f2506a)) {
            r(this.f2506a, i2, max, i3, this.f2519o);
            i7 = k(this.f2506a) + this.f2506a.getMeasuredWidth();
            i5 = Math.max(i5, l(this.f2506a) + this.f2506a.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.f2506a.getMeasuredState());
        } else {
            i7 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i7);
        iArr[c3] = Math.max(0, currentContentInsetEnd - i7);
        if (s(this.f2513i)) {
            max3 += q(this.f2513i, i2, max3, i3, 0, iArr);
            i5 = Math.max(i5, l(this.f2513i) + this.f2513i.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.f2513i.getMeasuredState());
        }
        if (s(this.f2510e)) {
            max3 += q(this.f2510e, i2, max3, i3, 0, iArr);
            i5 = Math.max(i5, l(this.f2510e) + this.f2510e.getMeasuredHeight());
            i4 = View.combineMeasuredStates(i4, this.f2510e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((a) childAt.getLayoutParams()).f2531b != 0 || !s(childAt)) {
                i8 = i8;
            } else {
                i8 += q(childAt, i2, i8, i3, 0, iArr);
                int max4 = Math.max(i5, l(childAt) + childAt.getMeasuredHeight());
                i4 = View.combineMeasuredStates(i4, childAt.getMeasuredState());
                i5 = max4;
            }
        }
        int i14 = i8;
        int i15 = this.f2522r + this.f2523s;
        int i16 = this.f2520p + this.f2521q;
        if (s(this.f2507b)) {
            q(this.f2507b, i2, i14 + i16, i3, i15, iArr);
            int k2 = k(this.f2507b) + this.f2507b.getMeasuredWidth();
            i10 = l(this.f2507b) + this.f2507b.getMeasuredHeight();
            i9 = View.combineMeasuredStates(i4, this.f2507b.getMeasuredState());
            i11 = k2;
        } else {
            i9 = i4;
            i11 = 0;
            i10 = 0;
        }
        if (s(this.f2508c)) {
            i11 = Math.max(i11, q(this.f2508c, i2, i14 + i16, i3, i15 + i10, iArr));
            i10 += l(this.f2508c) + this.f2508c.getMeasuredHeight();
            i9 = View.combineMeasuredStates(i9, this.f2508c.getMeasuredState());
        }
        int max5 = Math.max(i5, i10);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i14 + i11;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, -16777216 & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, i9 << 16);
        if (this.f2501P) {
            int childCount2 = getChildCount();
            int i17 = 0;
            while (true) {
                if (i17 >= childCount2) {
                    break;
                }
                View childAt2 = getChildAt(i17);
                if (s(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                    break;
                }
                i17++;
            }
        }
        i12 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i12);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        l lVar;
        MenuItem findItem;
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f2075a);
        ActionMenuView actionMenuView = this.f2506a;
        if (actionMenuView != null) {
            lVar = actionMenuView.f2363p;
        } else {
            lVar = null;
        }
        int i2 = bVar.f2532c;
        if (!(i2 == 0 || this.f2499M == null || lVar == null || (findItem = lVar.findItem(i2)) == null)) {
            findItem.expandActionView();
        }
        if (bVar.f2533d) {
            C1 c12 = this.f2505T;
            removeCallbacks(c12);
            post(c12);
        }
    }

    public void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        d();
        C0544f1 f1Var = this.f2524t;
        boolean z2 = true;
        if (i2 != 1) {
            z2 = false;
        }
        f1Var.setDirection(z2);
    }

    public Parcelable onSaveInstanceState() {
        p pVar;
        b bVar = new b(super.onSaveInstanceState());
        m mVar = this.f2499M;
        if (!(mVar == null || (pVar = mVar.f2600b) == null)) {
            bVar.f2532c = pVar.f5834a;
        }
        bVar.f2533d = n();
        return bVar;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2488B = false;
        }
        if (!this.f2488B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f2488B = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f2488B = false;
        return true;
    }

    public final int p(View view, int i2, int i3, int[] iArr) {
        a aVar = (a) view.getLayoutParams();
        int i4 = aVar.rightMargin - iArr[1];
        int max = i2 - Math.max(0, i4);
        iArr[1] = Math.max(0, -i4);
        int j2 = j(view, i3);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j2, max, view.getMeasuredHeight() + j2);
        return max - (measuredWidth + aVar.leftMargin);
    }

    public final int q(View view, int i2, int i3, int i4, int i5, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i6 = marginLayoutParams.leftMargin - iArr[0];
        int i7 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i7) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i6);
        iArr[1] = Math.max(0, -i7);
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + max + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void r(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i4, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void removeMenuProvider(I i2) {
        this.f2493G.removeMenuProvider(i2);
    }

    public final boolean s(View view) {
        if (view == null || view.getParent() != this || view.getVisibility() == 8) {
            return false;
        }
        return true;
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f2504S != z2) {
            this.f2504S = z2;
            u();
        }
    }

    public void setCollapseContentDescription(int i2) {
        setCollapseContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setCollapseIcon(int i2) {
        setCollapseIcon(H.q(getContext(), i2));
    }

    public void setCollapsible(boolean z2) {
        this.f2501P = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.f2526v) {
            this.f2526v = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i2) {
        if (i2 < 0) {
            i2 = Integer.MIN_VALUE;
        }
        if (i2 != this.f2525u) {
            this.f2525u = i2;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i2, int i3) {
        d();
        this.f2524t.setAbsolute(i2, i3);
    }

    public void setContentInsetsRelative(int i2, int i3) {
        d();
        this.f2524t.setRelative(i2, i3);
    }

    public void setLogo(int i2) {
        setLogo(H.q(getContext(), i2));
    }

    public void setLogoDescription(int i2) {
        setLogoDescription(getContext().getText(i2));
    }

    public void setMenu(l lVar, a aVar) {
        if (lVar != null || this.f2506a != null) {
            f();
            l lVar2 = this.f2506a.f2363p;
            if (lVar2 != lVar) {
                if (lVar2 != null) {
                    lVar2.removeMenuPresenter(this.f2498L);
                    lVar2.removeMenuPresenter(this.f2499M);
                }
                if (this.f2499M == null) {
                    this.f2499M = new m(this);
                }
                aVar.setExpandedActionViewsExclusive(true);
                if (lVar != null) {
                    lVar.addMenuPresenter(aVar, this.f2514j);
                    lVar.addMenuPresenter(this.f2499M, this.f2514j);
                } else {
                    aVar.initForMenu(this.f2514j, (l) null);
                    this.f2499M.initForMenu(this.f2514j, (l) null);
                    aVar.updateMenuView(true);
                    this.f2499M.updateMenuView(true);
                }
                this.f2506a.setPopupTheme(this.f2515k);
                this.f2506a.setPresenter(aVar);
                this.f2498L = aVar;
                u();
            }
        }
    }

    public void setMenuCallbacks(y yVar, j jVar) {
        this.N = yVar;
        this.f2500O = jVar;
        ActionMenuView actionMenuView = this.f2506a;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(yVar, jVar);
        }
    }

    public void setNavigationContentDescription(int i2) {
        setNavigationContentDescription(i2 != 0 ? getContext().getText(i2) : null);
    }

    public void setNavigationIcon(int i2) {
        setNavigationIcon(H.q(getContext(), i2));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f2509d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(G1 g12) {
        this.f2495I = g12;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f2506a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i2) {
        if (this.f2515k != i2) {
            this.f2515k = i2;
            if (i2 == 0) {
                this.f2514j = getContext();
            } else {
                this.f2514j = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    public void setSubtitle(int i2) {
        setSubtitle(getContext().getText(i2));
    }

    public void setSubtitleTextAppearance(Context context, int i2) {
        this.f2517m = i2;
        C0564m0 m0Var = this.f2508c;
        if (m0Var != null) {
            m0Var.setTextAppearance(context, i2);
        }
    }

    public void setSubtitleTextColor(int i2) {
        setSubtitleTextColor(ColorStateList.valueOf(i2));
    }

    public void setTitle(int i2) {
        setTitle(getContext().getText(i2));
    }

    public void setTitleMargin(int i2, int i3, int i4, int i5) {
        this.f2520p = i2;
        this.f2522r = i3;
        this.f2521q = i4;
        this.f2523s = i5;
        requestLayout();
    }

    public void setTitleMarginBottom(int i2) {
        this.f2523s = i2;
        requestLayout();
    }

    public void setTitleMarginEnd(int i2) {
        this.f2521q = i2;
        requestLayout();
    }

    public void setTitleMarginStart(int i2) {
        this.f2520p = i2;
        requestLayout();
    }

    public void setTitleMarginTop(int i2) {
        this.f2522r = i2;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, int i2) {
        this.f2516l = i2;
        C0564m0 m0Var = this.f2507b;
        if (m0Var != null) {
            m0Var.setTextAppearance(context, i2);
        }
    }

    public void setTitleTextColor(int i2) {
        setTitleTextColor(ColorStateList.valueOf(i2));
    }

    public final boolean t() {
        a aVar;
        ActionMenuView actionMenuView = this.f2506a;
        if (actionMenuView == null || (aVar = actionMenuView.f2367t) == null || !aVar.k()) {
            return false;
        }
        return true;
    }

    public final void u() {
        boolean z2;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a3 = F1.a(this);
            m mVar = this.f2499M;
            if (mVar == null || mVar.f2600b == null || a3 == null || !isAttachedToWindow() || !this.f2504S) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && this.f2503R == null) {
                if (this.f2502Q == null) {
                    this.f2502Q = F1.b(new B1(this, 0));
                }
                F1.c(a3, this.f2502Q);
                this.f2503R = a3;
            } else if (!z2 && (onBackInvokedDispatcher = this.f2503R) != null) {
                F1.d(onBackInvokedDispatcher, this.f2502Q);
                this.f2503R = null;
            }
        }
    }

    public static class a extends C0427a.C0014a {

        /* renamed from: b  reason: collision with root package name */
        public int f2531b;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2531b = 0;
        }

        public a(int i2, int i3) {
            super(i2, i3);
            this.f2531b = 0;
            this.f5371a = 8388627;
        }

        public a(int i2, int i3, int i4) {
            super(i2, i3);
            this.f2531b = 0;
            this.f5371a = i4;
        }

        public a(int i2) {
            this(-2, -1, i2);
        }

        public a(a aVar) {
            super((C0427a.C0014a) aVar);
            this.f2531b = 0;
            this.f2531b = aVar.f2531b;
        }

        public a(C0427a.C0014a aVar) {
            super(aVar);
            this.f2531b = 0;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super((ViewGroup.LayoutParams) marginLayoutParams);
            this.f2531b = 0;
            this.leftMargin = marginLayoutParams.leftMargin;
            this.topMargin = marginLayoutParams.topMargin;
            this.rightMargin = marginLayoutParams.rightMargin;
            this.bottomMargin = marginLayoutParams.bottomMargin;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2531b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public void addMenuProvider(I i2, C0308x xVar) {
        this.f2493G.addMenuProvider(i2, xVar);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C c3 = this.h;
        if (c3 != null) {
            c3.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.h.setImageDrawable(drawable);
            return;
        }
        C c3 = this.h;
        if (c3 != null) {
            c3.setImageDrawable(this.f2511f);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f2510e == null) {
                this.f2510e = new n.E(getContext());
            }
            if (!m(this.f2510e)) {
                b(this.f2510e, true);
            }
        } else {
            n.E e2 = this.f2510e;
            if (e2 != null && m(e2)) {
                removeView(this.f2510e);
                this.f2491E.remove(this.f2510e);
            }
        }
        n.E e3 = this.f2510e;
        if (e3 != null) {
            e3.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f2510e == null) {
            this.f2510e = new n.E(getContext());
        }
        n.E e2 = this.f2510e;
        if (e2 != null) {
            e2.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C c3 = this.f2509d;
        if (c3 != null) {
            c3.setContentDescription(charSequence);
            K1.setTooltipText(this.f2509d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!m(this.f2509d)) {
                b(this.f2509d, true);
            }
        } else {
            C c3 = this.f2509d;
            if (c3 != null && m(c3)) {
                removeView(this.f2509d);
                this.f2491E.remove(this.f2509d);
            }
        }
        C c4 = this.f2509d;
        if (c4 != null) {
            c4.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f2508c == null) {
                Context context = getContext();
                C0564m0 m0Var = new C0564m0(context);
                this.f2508c = m0Var;
                m0Var.setSingleLine();
                this.f2508c.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f2517m;
                if (i2 != 0) {
                    this.f2508c.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.f2487A;
                if (colorStateList != null) {
                    this.f2508c.setTextColor(colorStateList);
                }
            }
            if (!m(this.f2508c)) {
                b(this.f2508c, true);
            }
        } else {
            C0564m0 m0Var2 = this.f2508c;
            if (m0Var2 != null && m(m0Var2)) {
                removeView(this.f2508c);
                this.f2491E.remove(this.f2508c);
            }
        }
        C0564m0 m0Var3 = this.f2508c;
        if (m0Var3 != null) {
            m0Var3.setText(charSequence);
        }
        this.f2529y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f2487A = colorStateList;
        C0564m0 m0Var = this.f2508c;
        if (m0Var != null) {
            m0Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f2507b == null) {
                Context context = getContext();
                C0564m0 m0Var = new C0564m0(context);
                this.f2507b = m0Var;
                m0Var.setSingleLine();
                this.f2507b.setEllipsize(TextUtils.TruncateAt.END);
                int i2 = this.f2516l;
                if (i2 != 0) {
                    this.f2507b.setTextAppearance(context, i2);
                }
                ColorStateList colorStateList = this.f2530z;
                if (colorStateList != null) {
                    this.f2507b.setTextColor(colorStateList);
                }
            }
            if (!m(this.f2507b)) {
                b(this.f2507b, true);
            }
        } else {
            C0564m0 m0Var2 = this.f2507b;
            if (m0Var2 != null && m(m0Var2)) {
                removeView(this.f2507b);
                this.f2491E.remove(this.f2507b);
            }
        }
        C0564m0 m0Var3 = this.f2507b;
        if (m0Var3 != null) {
            m0Var3.setText(charSequence);
        }
        this.f2528x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f2530z = colorStateList;
        C0564m0 m0Var = this.f2507b;
        if (m0Var != null) {
            m0Var.setTextColor(colorStateList);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2527w = 8388627;
        this.f2490D = new ArrayList();
        this.f2491E = new ArrayList();
        this.f2492F = new int[2];
        this.f2493G = new E(new B1(this, 1));
        this.f2494H = new ArrayList();
        this.f2496J = new q(11, this);
        this.f2505T = new C1(this);
        Context context2 = getContext();
        int[] iArr = C0412a.f5179z;
        A1 e2 = A1.e(context2, attributeSet, iArr, i2, 0);
        C0167x0.saveAttributeDataForStyleable(this, context, iArr, attributeSet, e2.f5931b, i2, 0);
        TypedArray typedArray = e2.f5931b;
        this.f2516l = typedArray.getResourceId(28, 0);
        this.f2517m = typedArray.getResourceId(19, 0);
        this.f2527w = typedArray.getInteger(0, 8388627);
        this.f2518n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f2523s = dimensionPixelOffset;
        this.f2522r = dimensionPixelOffset;
        this.f2521q = dimensionPixelOffset;
        this.f2520p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f2520p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f2521q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f2522r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f2523s = dimensionPixelOffset5;
        }
        this.f2519o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        this.f2524t.setAbsolute(dimensionPixelSize, dimensionPixelSize2);
        if (!(dimensionPixelOffset6 == Integer.MIN_VALUE && dimensionPixelOffset7 == Integer.MIN_VALUE)) {
            this.f2524t.setRelative(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f2525u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f2526v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f2511f = e2.b(4);
        this.f2512g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f2514j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable b3 = e2.b(16);
        if (b3 != null) {
            setNavigationIcon(b3);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable b4 = e2.b(11);
        if (b4 != null) {
            setLogo(b4);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(e2.a(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(e2.a(20));
        }
        if (typedArray.hasValue(14)) {
            inflateMenu(typedArray.getResourceId(14, 0));
        }
        e2.recycle();
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(I i2, C0308x xVar, C0301p pVar) {
        this.f2493G.addMenuProvider(i2, xVar, pVar);
    }
}
