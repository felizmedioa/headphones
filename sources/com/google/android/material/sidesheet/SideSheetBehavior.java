package com.google.android.material.sidesheet;

import I.c;
import J.n;
import S.C0167x0;
import T.h;
import a0.C0213b;
import a1.C0220g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.C0231b;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.C0347i;
import com.bumptech.glide.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import q1.C0687m;
import w1.C0761h;
import w1.C0765l;
import x1.C0794b;
import x1.C0795c;
import x1.C0796d;
import x1.C0797e;
import x1.C0798f;
import x1.C0799g;
import x1.C0800h;

public class SideSheetBehavior<V extends View> extends CoordinatorLayout.a implements C0794b {

    /* renamed from: a  reason: collision with root package name */
    public d f4770a;

    /* renamed from: b  reason: collision with root package name */
    public final C0761h f4771b;

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f4772c;

    /* renamed from: d  reason: collision with root package name */
    public final C0765l f4773d;

    /* renamed from: e  reason: collision with root package name */
    public final C0220g f4774e = new C0220g(this);

    /* renamed from: f  reason: collision with root package name */
    public final float f4775f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4776g = true;
    public int h = 5;

    /* renamed from: i  reason: collision with root package name */
    public C0347i f4777i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f4778j;

    /* renamed from: k  reason: collision with root package name */
    public float f4779k = 0.1f;

    /* renamed from: l  reason: collision with root package name */
    public int f4780l;

    /* renamed from: m  reason: collision with root package name */
    public int f4781m;

    /* renamed from: n  reason: collision with root package name */
    public int f4782n;

    /* renamed from: o  reason: collision with root package name */
    public int f4783o;

    /* renamed from: p  reason: collision with root package name */
    public WeakReference f4784p;

    /* renamed from: q  reason: collision with root package name */
    public WeakReference f4785q;

    /* renamed from: r  reason: collision with root package name */
    public int f4786r = -1;

    /* renamed from: s  reason: collision with root package name */
    public VelocityTracker f4787s;

    /* renamed from: t  reason: collision with root package name */
    public C0687m f4788t;

    /* renamed from: u  reason: collision with root package name */
    public int f4789u;

    /* renamed from: v  reason: collision with root package name */
    public final LinkedHashSet f4790v = new LinkedHashSet();

    /* renamed from: w  reason: collision with root package name */
    public final C0798f f4791w = new C0798f(this);

    public static class a extends C0213b {
        public static final Parcelable.Creator<a> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public final int f4792c;

        public a(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f4792c);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4792c = parcel.readInt();
        }

        public a(Parcelable parcelable, SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f4792c = sideSheetBehavior.h;
        }
    }

    public SideSheetBehavior() {
    }

    public void cancelBackProgress() {
        C0687m mVar = this.f4788t;
        if (mVar != null) {
            mVar.cancelBackProgress();
        }
    }

    public final boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C0347i iVar;
        VelocityTracker velocityTracker;
        if ((view.isShown() || C0167x0.e(view) != null) && this.f4776g) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0 && (velocityTracker = this.f4787s) != null) {
                velocityTracker.recycle();
                this.f4787s = null;
            }
            if (this.f4787s == null) {
                this.f4787s = VelocityTracker.obtain();
            }
            this.f4787s.addMovement(motionEvent);
            if (actionMasked == 0) {
                this.f4789u = (int) motionEvent.getX();
            } else if ((actionMasked == 1 || actionMasked == 3) && this.f4778j) {
                this.f4778j = false;
                return false;
            }
            if (this.f4778j || (iVar = this.f4777i) == null || !iVar.o(motionEvent)) {
                return false;
            }
            return true;
        }
        this.f4778j = true;
        return false;
    }

    /* JADX WARNING: type inference failed for: r3v18, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r3v26, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(androidx.coordinatorlayout.widget.CoordinatorLayout r11, android.view.View r12, int r13) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            w1.h r2 = r10.f4771b
            java.lang.reflect.Method r3 = S.C0167x0.f1675a
            boolean r3 = r11.getFitsSystemWindows()
            if (r3 == 0) goto L_0x0015
            boolean r3 = r12.getFitsSystemWindows()
            if (r3 != 0) goto L_0x0015
            r12.setFitsSystemWindows(r1)
        L_0x0015:
            java.lang.ref.WeakReference r3 = r10.f4784p
            r4 = 5
            if (r3 != 0) goto L_0x0074
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r12)
            r10.f4784p = r3
            q1.m r3 = new q1.m
            r3.<init>(r12)
            r10.f4788t = r3
            if (r2 == 0) goto L_0x003d
            S.C0167x0.setBackground(r12, r2)
            float r3 = r10.f4775f
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x0039
            float r3 = S.C0144l0.i(r12)
        L_0x0039:
            r2.setElevation(r3)
            goto L_0x0044
        L_0x003d:
            android.content.res.ColorStateList r3 = r10.f4772c
            if (r3 == 0) goto L_0x0044
            S.C0167x0.setBackgroundTintList(r12, r3)
        L_0x0044:
            int r3 = r10.h
            if (r3 != r4) goto L_0x004a
            r3 = 4
            goto L_0x004b
        L_0x004a:
            r3 = 0
        L_0x004b:
            int r5 = r12.getVisibility()
            if (r5 == r3) goto L_0x0054
            r12.setVisibility(r3)
        L_0x0054:
            r10.o()
            int r3 = r12.getImportantForAccessibility()
            if (r3 != 0) goto L_0x0060
            S.C0167x0.setImportantForAccessibility(r12, r1)
        L_0x0060:
            java.lang.CharSequence r3 = S.C0167x0.e(r12)
            if (r3 != 0) goto L_0x0074
            android.content.res.Resources r3 = r12.getResources()
            r5 = 2131755180(0x7f1000ac, float:1.9141232E38)
            java.lang.String r3 = r3.getString(r5)
            S.C0167x0.setAccessibilityPaneTitle(r12, r3)
        L_0x0074:
            android.view.ViewGroup$LayoutParams r3 = r12.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r3
            int r3 = r3.f2907c
            int r3 = android.view.Gravity.getAbsoluteGravity(r3, r13)
            r5 = 3
            if (r3 != r5) goto L_0x0085
            r3 = 1
            goto L_0x0086
        L_0x0085:
            r3 = 0
        L_0x0086:
            com.bumptech.glide.d r6 = r10.f4770a
            if (r6 == 0) goto L_0x0090
            int r6 = r6.D()
            if (r6 == r3) goto L_0x0117
        L_0x0090:
            w1.l r6 = r10.f4773d
            r7 = 0
            r8 = 0
            if (r3 != 0) goto L_0x00d6
            x1.a r3 = new x1.a
            r3.<init>(r10, r1)
            r10.f4770a = r3
            if (r6 == 0) goto L_0x0117
            java.lang.ref.WeakReference r3 = r10.f4784p
            if (r3 == 0) goto L_0x00ba
            java.lang.Object r3 = r3.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L_0x00ba
            android.view.ViewGroup$LayoutParams r9 = r3.getLayoutParams()
            boolean r9 = r9 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.b
            if (r9 == 0) goto L_0x00ba
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            r7 = r3
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r7
        L_0x00ba:
            if (r7 == 0) goto L_0x00c1
            int r3 = r7.rightMargin
            if (r3 <= 0) goto L_0x00c1
            goto L_0x0117
        L_0x00c1:
            w1.l$a r3 = new w1.l$a
            r3.<init>(r6)
            r3.f(r8)
            r3.d(r8)
            w1.l r3 = r3.a()
            if (r2 == 0) goto L_0x0117
            r2.setShapeAppearanceModel(r3)
            goto L_0x0117
        L_0x00d6:
            if (r3 != r1) goto L_0x01bd
            x1.a r3 = new x1.a
            r3.<init>(r10, r0)
            r10.f4770a = r3
            if (r6 == 0) goto L_0x0117
            java.lang.ref.WeakReference r3 = r10.f4784p
            if (r3 == 0) goto L_0x00fc
            java.lang.Object r3 = r3.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L_0x00fc
            android.view.ViewGroup$LayoutParams r9 = r3.getLayoutParams()
            boolean r9 = r9 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.b
            if (r9 == 0) goto L_0x00fc
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            r7 = r3
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r7
        L_0x00fc:
            if (r7 == 0) goto L_0x0103
            int r3 = r7.leftMargin
            if (r3 <= 0) goto L_0x0103
            goto L_0x0117
        L_0x0103:
            w1.l$a r3 = new w1.l$a
            r3.<init>(r6)
            r3.e(r8)
            r3.c(r8)
            w1.l r3 = r3.a()
            if (r2 == 0) goto L_0x0117
            r2.setShapeAppearanceModel(r3)
        L_0x0117:
            b0.i r2 = r10.f4777i
            if (r2 != 0) goto L_0x0128
            b0.i r2 = new b0.i
            android.content.Context r3 = r11.getContext()
            x1.f r6 = r10.f4791w
            r2.<init>(r3, r11, r6)
            r10.f4777i = r2
        L_0x0128:
            com.bumptech.glide.d r2 = r10.f4770a
            int r2 = r2.B(r12)
            r11.onLayoutChild(r12, r13)
            int r13 = r11.getWidth()
            r10.f4781m = r13
            com.bumptech.glide.d r13 = r10.f4770a
            int r13 = r13.C(r11)
            r10.f4782n = r13
            int r13 = r12.getWidth()
            r10.f4780l = r13
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
            if (r13 == 0) goto L_0x0154
            com.bumptech.glide.d r3 = r10.f4770a
            int r13 = r3.f(r13)
            goto L_0x0155
        L_0x0154:
            r13 = 0
        L_0x0155:
            r10.f4783o = r13
            int r13 = r10.h
            if (r13 == r1) goto L_0x017f
            r3 = 2
            if (r13 == r3) goto L_0x017f
            if (r13 == r5) goto L_0x0187
            if (r13 != r4) goto L_0x0169
            com.bumptech.glide.d r13 = r10.f4770a
            int r0 = r13.y()
            goto L_0x0187
        L_0x0169:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Unexpected value: "
            r12.<init>(r13)
            int r13 = r10.h
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x017f:
            com.bumptech.glide.d r13 = r10.f4770a
            int r13 = r13.B(r12)
            int r0 = r2 - r13
        L_0x0187:
            S.C0167x0.offsetLeftAndRight(r12, r0)
            java.lang.ref.WeakReference r12 = r10.f4785q
            if (r12 != 0) goto L_0x01a0
            int r12 = r10.f4786r
            r13 = -1
            if (r12 == r13) goto L_0x01a0
            android.view.View r11 = r11.findViewById(r12)
            if (r11 == 0) goto L_0x01a0
            java.lang.ref.WeakReference r12 = new java.lang.ref.WeakReference
            r12.<init>(r11)
            r10.f4785q = r12
        L_0x01a0:
            java.util.LinkedHashSet r11 = r10.f4790v
            java.util.Iterator r11 = r11.iterator()
        L_0x01a6:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x01bc
            java.lang.Object r12 = r11.next()
            x1.c r12 = (x1.C0795c) r12
            boolean r13 = r12 instanceof x1.C0800h
            if (r13 == 0) goto L_0x01a6
            x1.h r12 = (x1.C0800h) r12
            r12.getClass()
            goto L_0x01a6
        L_0x01bc:
            return r1
        L_0x01bd:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Invalid sheet edge position value: "
            r12.<init>(r13)
            r12.append(r3)
            java.lang.String r13 = ". Must be 0 or 1."
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.e(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    public void expand() {
        setState(3);
    }

    public final boolean f(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    public void handleBackInvoked() {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0687m mVar = this.f4788t;
        if (mVar != null) {
            C0231b bVar = mVar.f6695f;
            C0797e eVar = null;
            mVar.f6695f = null;
            int i2 = 5;
            if (bVar == null || Build.VERSION.SDK_INT < 34) {
                setState(5);
                return;
            }
            d dVar = this.f4770a;
            if (!(dVar == null || dVar.D() == 0)) {
                i2 = 3;
            }
            C0799g gVar = new C0799g(this);
            WeakReference weakReference = this.f4785q;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (!(view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null)) {
                eVar = new C0797e(this, marginLayoutParams, this.f4770a.u(marginLayoutParams), view);
            }
            mVar.finishBackProgress(bVar, i2, gVar, eVar);
        }
    }

    public void hide() {
        setState(5);
    }

    public final Parcelable i(View view) {
        return new a((Parcelable) View.BaseSavedState.EMPTY_STATE, (SideSheetBehavior<?>) this);
    }

    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (m()) {
            this.f4777i.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f4787s) != null) {
            velocityTracker.recycle();
            this.f4787s = null;
        }
        if (this.f4787s == null) {
            this.f4787s = VelocityTracker.obtain();
        }
        this.f4787s.addMovement(motionEvent);
        if (m() && actionMasked == 2 && !this.f4778j && m()) {
            float abs = Math.abs(((float) this.f4789u) - motionEvent.getX());
            C0347i iVar = this.f4777i;
            if (abs > ((float) iVar.f3976b)) {
                iVar.captureChildView(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f4778j;
    }

    public final void l(int i2) {
        View view;
        int i3;
        if (this.h != i2) {
            this.h = i2;
            WeakReference weakReference = this.f4784p;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                if (this.h == 5) {
                    i3 = 4;
                } else {
                    i3 = 0;
                }
                if (view.getVisibility() != i3) {
                    view.setVisibility(i3);
                }
                for (C0795c onStateChanged : this.f4790v) {
                    onStateChanged.onStateChanged(view, i2);
                }
                o();
            }
        }
    }

    public final boolean m() {
        if (this.f4777i == null) {
            return false;
        }
        if (this.f4776g || this.h == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r1.n(r0, r3.getTop()) != false) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        if (r3 != false) goto L_0x004d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L_0x0019
            r0 = 5
            if (r4 != r0) goto L_0x000d
            com.bumptech.glide.d r0 = r2.f4770a
            int r0 = r0.y()
            goto L_0x001f
        L_0x000d:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Invalid state to get outer edge offset: "
            java.lang.String r4 = I.c.h(r4, r5)
            r3.<init>(r4)
            throw r3
        L_0x0019:
            com.bumptech.glide.d r0 = r2.f4770a
            int r0 = r0.x()
        L_0x001f:
            b0.i r1 = r2.f4777i
            if (r1 == 0) goto L_0x0057
            if (r5 == 0) goto L_0x0030
            int r3 = r3.getTop()
            boolean r3 = r1.n(r0, r3)
            if (r3 == 0) goto L_0x0057
            goto L_0x004d
        L_0x0030:
            int r5 = r3.getTop()
            r1.f3992s = r3
            r3 = -1
            r1.f3977c = r3
            r3 = 0
            boolean r3 = r1.g(r0, r5, r3, r3)
            if (r3 != 0) goto L_0x004b
            int r5 = r1.f3975a
            if (r5 != 0) goto L_0x004b
            android.view.View r5 = r1.f3992s
            if (r5 == 0) goto L_0x004b
            r5 = 0
            r1.f3992s = r5
        L_0x004b:
            if (r3 == 0) goto L_0x0057
        L_0x004d:
            r3 = 2
            r2.l(r3)
            a1.g r3 = r2.f4774e
            r3.a(r4)
            return
        L_0x0057:
            r2.l(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.n(android.view.View, int, boolean):void");
    }

    public final void o() {
        View view;
        WeakReference weakReference = this.f4784p;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            C0167x0.removeAccessibilityAction(view, 262144);
            C0167x0.removeAccessibilityAction(view, 1048576);
            if (this.h != 5) {
                C0167x0.replaceAccessibilityAction(view, h.a.f1705j, (CharSequence) null, new C0796d(this, 5));
            }
            if (this.h != 3) {
                C0167x0.replaceAccessibilityAction(view, h.a.h, (CharSequence) null, new C0796d(this, 3));
            }
        }
    }

    public void onAttachedToLayoutParams(CoordinatorLayout.b bVar) {
        super.onAttachedToLayoutParams(bVar);
        this.f4784p = null;
        this.f4777i = null;
        this.f4788t = null;
    }

    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f4784p = null;
        this.f4777i = null;
        this.f4788t = null;
    }

    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v2, Parcelable parcelable) {
        a aVar = (a) parcelable;
        Parcelable parcelable2 = aVar.f2075a;
        if (parcelable2 != null) {
            super.onRestoreInstanceState(coordinatorLayout, v2, parcelable2);
        }
        int i2 = aVar.f4792c;
        if (i2 == 1 || i2 == 2) {
            i2 = 5;
        }
        this.h = i2;
    }

    public void setCoplanarSiblingView(View view) {
        this.f4786r = -1;
        if (view == null) {
            WeakReference weakReference = this.f4785q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f4785q = null;
            return;
        }
        this.f4785q = new WeakReference(view);
        WeakReference weakReference2 = this.f4784p;
        if (weakReference2 != null) {
            View view2 = (View) weakReference2.get();
            Method method = C0167x0.f1675a;
            if (view2.isLaidOut()) {
                view2.requestLayout();
            }
        }
    }

    public void setCoplanarSiblingViewId(int i2) {
        this.f4786r = i2;
        WeakReference weakReference = this.f4785q;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f4785q = null;
        WeakReference weakReference2 = this.f4784p;
        if (weakReference2 != null) {
            View view = (View) weakReference2.get();
            if (i2 != -1) {
                Method method = C0167x0.f1675a;
                if (view.isLaidOut()) {
                    view.requestLayout();
                }
            }
        }
    }

    public void setDraggable(boolean z2) {
        this.f4776g = z2;
    }

    public void setHideFriction(float f2) {
        this.f4779k = f2;
    }

    public void setState(int i2) {
        String str;
        if (i2 == 1 || i2 == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            if (i2 == 1) {
                str = "DRAGGING";
            } else {
                str = "SETTLING";
            }
            throw new IllegalArgumentException(c.m(sb, str, " should not be set externally."));
        }
        WeakReference weakReference = this.f4784p;
        if (weakReference == null || weakReference.get() == null) {
            l(i2);
            return;
        }
        View view = (View) this.f4784p.get();
        n nVar = new n(i2, 1, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            Method method = C0167x0.f1675a;
            if (view.isAttachedToWindow()) {
                view.post(nVar);
                return;
            }
        }
        nVar.run();
    }

    public void startBackProgress(C0231b bVar) {
        C0687m mVar = this.f4788t;
        if (mVar != null) {
            mVar.startBackProgress(bVar);
        }
    }

    public void updateBackProgress(C0231b bVar) {
        int i2;
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0687m mVar = this.f4788t;
        if (mVar != null) {
            d dVar = this.f4770a;
            if (dVar == null || dVar.D() == 0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            mVar.updateBackProgress(bVar, i2);
            WeakReference weakReference = this.f4784p;
            if (weakReference != null && weakReference.get() != null) {
                View view2 = (View) this.f4784p.get();
                WeakReference weakReference2 = this.f4785q;
                if (weakReference2 != null) {
                    view = (View) weakReference2.get();
                } else {
                    view = null;
                }
                if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
                    float scaleX = view2.getScaleX();
                    this.f4770a.Z(marginLayoutParams, (int) ((scaleX * ((float) this.f4780l)) + ((float) this.f4783o)));
                    view.requestLayout();
                }
            }
        }
    }

    public void addCallback(C0800h hVar) {
        this.f4790v.add(hVar);
    }

    public void removeCallback(C0800h hVar) {
        this.f4790v.remove(hVar);
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1772I);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f4772c = d.s(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f4773d = C0765l.b(context, attributeSet, 0, 2131821519).a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            setCoplanarSiblingViewId(obtainStyledAttributes.getResourceId(5, -1));
        }
        C0765l lVar = this.f4773d;
        if (lVar != null) {
            C0761h hVar = new C0761h(lVar);
            this.f4771b = hVar;
            hVar.initializeElevationOverlay(context);
            ColorStateList colorStateList = this.f4772c;
            if (colorStateList != null) {
                this.f4771b.setFillColor(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.f4771b.setTint(typedValue.data);
            }
        }
        this.f4775f = obtainStyledAttributes.getDimension(2, -1.0f);
        setDraggable(obtainStyledAttributes.getBoolean(4, true));
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
