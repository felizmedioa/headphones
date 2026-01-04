package com.google.android.material.appbar;

import S.C0123b;
import S.C0167x0;
import S.L;
import S.Y0;
import X0.f;
import X0.g;
import X0.i;
import X0.j;
import Y1.H;
import a0.C0213b;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import k1.C0495c;
import w1.C0761h;
import w1.C0762i;

public class AppBarLayout extends LinearLayout implements androidx.coordinatorlayout.widget.a {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f4307z = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f4308a;

    /* renamed from: b  reason: collision with root package name */
    public int f4309b;

    /* renamed from: c  reason: collision with root package name */
    public int f4310c;

    /* renamed from: d  reason: collision with root package name */
    public int f4311d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4312e;

    /* renamed from: f  reason: collision with root package name */
    public int f4313f;

    /* renamed from: g  reason: collision with root package name */
    public Y0 f4314g;
    public ArrayList h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4315i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f4316j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4317k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4318l;

    /* renamed from: m  reason: collision with root package name */
    public int f4319m;

    /* renamed from: n  reason: collision with root package name */
    public WeakReference f4320n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f4321o;

    /* renamed from: p  reason: collision with root package name */
    public ValueAnimator f4322p;

    /* renamed from: q  reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f4323q;

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f4324r;

    /* renamed from: s  reason: collision with root package name */
    public final long f4325s;

    /* renamed from: t  reason: collision with root package name */
    public final TimeInterpolator f4326t;

    /* renamed from: u  reason: collision with root package name */
    public int[] f4327u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f4328v;

    /* renamed from: w  reason: collision with root package name */
    public Integer f4329w;

    /* renamed from: x  reason: collision with root package name */
    public final float f4330x;

    /* renamed from: y  reason: collision with root package name */
    public Behavior f4331y;

    public static class BaseBehavior<T extends AppBarLayout> extends f {

        /* renamed from: j  reason: collision with root package name */
        public int f4332j;

        /* renamed from: k  reason: collision with root package name */
        public int f4333k;

        /* renamed from: l  reason: collision with root package name */
        public ValueAnimator f4334l;

        /* renamed from: m  reason: collision with root package name */
        public b f4335m;

        /* renamed from: n  reason: collision with root package name */
        public WeakReference f4336n;

        /* renamed from: o  reason: collision with root package name */
        public a f4337o;

        public static abstract class a {
            public abstract boolean a();
        }

        public BaseBehavior() {
        }

        public static View u(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            baseBehavior.getClass();
            int childCount = coordinatorLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coordinatorLayout.getChildAt(i2);
                if (((CoordinatorLayout.b) childAt.getLayoutParams()).f2905a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        public static View w(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coordinatorLayout.getChildAt(i2);
                if ((childAt instanceof L) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0070  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x00ad  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x00cd  */
        /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static void z(androidx.coordinatorlayout.widget.CoordinatorLayout r8, com.google.android.material.appbar.AppBarLayout r9, int r10, int r11, boolean r12) {
            /*
                r0 = 1
                int r1 = java.lang.Math.abs(r10)
                int r2 = r9.getChildCount()
                r3 = 0
                r4 = 0
            L_0x000b:
                r5 = 0
                if (r4 >= r2) goto L_0x0021
                android.view.View r6 = r9.getChildAt(r4)
                int r7 = r6.getTop()
                if (r1 < r7) goto L_0x001f
                int r7 = r6.getBottom()
                if (r1 > r7) goto L_0x001f
                goto L_0x0022
            L_0x001f:
                int r4 = r4 + r0
                goto L_0x000b
            L_0x0021:
                r6 = r5
            L_0x0022:
                if (r6 == 0) goto L_0x005d
                android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$c r1 = (com.google.android.material.appbar.AppBarLayout.c) r1
                int r1 = r1.f4345a
                r2 = r1 & 1
                if (r2 == 0) goto L_0x005d
                java.lang.reflect.Method r2 = S.C0167x0.f1675a
                int r2 = r6.getMinimumHeight()
                if (r11 <= 0) goto L_0x004b
                r11 = r1 & 12
                if (r11 == 0) goto L_0x004b
                int r10 = -r10
                int r11 = r6.getBottom()
                int r11 = r11 - r2
                int r1 = r9.getTopInset()
                int r11 = r11 - r1
                if (r10 < r11) goto L_0x005d
            L_0x0049:
                r10 = 1
                goto L_0x005e
            L_0x004b:
                r11 = r1 & 2
                if (r11 == 0) goto L_0x005d
                int r10 = -r10
                int r11 = r6.getBottom()
                int r11 = r11 - r2
                int r1 = r9.getTopInset()
                int r11 = r11 - r1
                if (r10 < r11) goto L_0x005d
                goto L_0x0049
            L_0x005d:
                r10 = 0
            L_0x005e:
                boolean r11 = r9.f4318l
                if (r11 == 0) goto L_0x006a
                android.view.View r10 = w(r8)
                boolean r10 = r9.e(r10)
            L_0x006a:
                boolean r10 = r9.d(r10)
                if (r12 != 0) goto L_0x00a7
                if (r10 == 0) goto L_0x00d4
                F.d r10 = r8.f2888b
                s.l r10 = r10.f905b
                java.lang.Object r10 = r10.getOrDefault(r9, r5)
                java.util.List r10 = (java.util.List) r10
                java.util.ArrayList r8 = r8.f2890d
                r8.clear()
                if (r10 == 0) goto L_0x0086
                r8.addAll(r10)
            L_0x0086:
                int r10 = r8.size()
            L_0x008a:
                if (r3 >= r10) goto L_0x00d4
                java.lang.Object r11 = r8.get(r3)
                android.view.View r11 = (android.view.View) r11
                android.view.ViewGroup$LayoutParams r11 = r11.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$b r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r11
                androidx.coordinatorlayout.widget.CoordinatorLayout$a r11 = r11.f2905a
                boolean r12 = r11 instanceof com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
                if (r12 == 0) goto L_0x00a5
                com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior r11 = (com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior) r11
                int r8 = r11.f1862f
                if (r8 == 0) goto L_0x00d4
                goto L_0x00a7
            L_0x00a5:
                int r3 = r3 + r0
                goto L_0x008a
            L_0x00a7:
                android.graphics.drawable.Drawable r8 = r9.getBackground()
                if (r8 == 0) goto L_0x00b4
                android.graphics.drawable.Drawable r8 = r9.getBackground()
                r8.jumpToCurrentState()
            L_0x00b4:
                int r8 = android.os.Build.VERSION.SDK_INT
                r10 = 23
                if (r8 < r10) goto L_0x00c7
                android.graphics.drawable.Drawable r8 = r9.getForeground()
                if (r8 == 0) goto L_0x00c7
                android.graphics.drawable.Drawable r8 = r9.getForeground()
                r8.jumpToCurrentState()
            L_0x00c7:
                android.animation.StateListAnimator r8 = r9.getStateListAnimator()
                if (r8 == 0) goto L_0x00d4
                android.animation.StateListAnimator r8 = r9.getStateListAnimator()
                r8.jumpToCurrentState()
            L_0x00d4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.z(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int, int, boolean):void");
        }

        public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
            boolean z2;
            int i3;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.e(coordinatorLayout, appBarLayout, i2);
            int pendingAction = appBarLayout.getPendingAction();
            b bVar = this.f4335m;
            if (bVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    if ((pendingAction & 4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((pendingAction & 2) != 0) {
                        int i4 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z2) {
                            v(coordinatorLayout, appBarLayout, i4);
                        } else {
                            t(coordinatorLayout, appBarLayout, i4);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z2) {
                            v(coordinatorLayout, appBarLayout, 0);
                        } else {
                            t(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (bVar.f4338c) {
                t(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (bVar.f4339d) {
                t(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(bVar.f4340e);
                int i5 = -childAt.getBottom();
                if (this.f4335m.f4342g) {
                    i3 = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i5;
                } else {
                    i3 = Math.round(((float) childAt.getHeight()) * this.f4335m.f4341f) + i5;
                }
                t(coordinatorLayout, appBarLayout, i3);
            }
            appBarLayout.f4313f = 0;
            this.f4335m = null;
            int k2 = d.k(l(), -appBarLayout.getTotalScrollRange(), 0);
            i iVar = this.f1863a;
            if (iVar == null) {
                this.f1864b = k2;
            } else if (iVar.f1869e && iVar.f1868d != k2) {
                iVar.f1868d = k2;
                iVar.a();
            }
            z(coordinatorLayout, appBarLayout, l(), 0, true);
            appBarLayout.c(l());
            if (C0167x0.d(coordinatorLayout) != null) {
                return true;
            }
            C0167x0.setAccessibilityDelegate(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return true;
        }

        public final boolean f(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((CoordinatorLayout.b) appBarLayout.getLayoutParams()).height != -2) {
                return false;
            }
            coordinatorLayout.onMeasureChild(appBarLayout, i2, i3, View.MeasureSpec.makeMeasureSpec(0, 0), 0);
            return true;
        }

        public final Parcelable i(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            b x2 = x(absSavedState, (AppBarLayout) view);
            if (x2 == null) {
                return absSavedState;
            }
            return x2;
        }

        public final boolean j(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            boolean z2;
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if ((i2 & 2) == 0 || (!appBarLayout.f4318l && (appBarLayout.getTotalScrollRange() == 0 || coordinatorLayout.getHeight() - view2.getHeight() > appBarLayout.getHeight()))) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && (valueAnimator = this.f4334l) != null) {
                valueAnimator.cancel();
            }
            this.f4336n = null;
            this.f4333k = i3;
            return z2;
        }

        public final int m() {
            return l() + this.f4332j;
        }

        public final boolean o(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            a aVar = this.f4337o;
            if (aVar != null) {
                return aVar.a();
            }
            WeakReference weakReference = this.f4336n;
            if (weakReference == null) {
                return true;
            }
            View view2 = (View) weakReference.get();
            if (view2 == null || !view2.isShown() || view2.canScrollVertically(-1)) {
                return false;
            }
            return true;
        }

        public final int p(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            return appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange());
        }

        public final int q(View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        public final void r(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            y(coordinatorLayout, appBarLayout);
            if (appBarLayout.f4318l) {
                appBarLayout.d(appBarLayout.e(w(coordinatorLayout)));
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:30:0x008e  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x009f  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00aa  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x00e4  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final int s(androidx.coordinatorlayout.widget.CoordinatorLayout r9, android.view.View r10, int r11, int r12, int r13) {
            /*
                r8 = this;
                r0 = 1
                com.google.android.material.appbar.AppBarLayout r10 = (com.google.android.material.appbar.AppBarLayout) r10
                int r1 = r8.m()
                r2 = 0
                if (r12 == 0) goto L_0x00ea
                if (r1 < r12) goto L_0x00ea
                if (r1 > r13) goto L_0x00ea
                int r11 = com.bumptech.glide.d.k(r11, r12, r13)
                if (r1 == r11) goto L_0x00ec
                boolean r12 = r10.f4312e
                if (r12 == 0) goto L_0x0089
                int r12 = java.lang.Math.abs(r11)
                int r13 = r10.getChildCount()
                r3 = 0
            L_0x0021:
                if (r3 >= r13) goto L_0x0089
                android.view.View r4 = r10.getChildAt(r3)
                android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$c r5 = (com.google.android.material.appbar.AppBarLayout.c) r5
                android.view.animation.Interpolator r6 = r5.f4347c
                int r7 = r4.getTop()
                if (r12 < r7) goto L_0x0087
                int r7 = r4.getBottom()
                if (r12 > r7) goto L_0x0087
                if (r6 == 0) goto L_0x0089
                int r13 = r5.f4345a
                r3 = r13 & 1
                if (r3 == 0) goto L_0x0059
                int r3 = r4.getHeight()
                int r7 = r5.topMargin
                int r3 = r3 + r7
                int r5 = r5.bottomMargin
                int r3 = r3 + r5
                r13 = r13 & 2
                if (r13 == 0) goto L_0x005a
                java.lang.reflect.Method r13 = S.C0167x0.f1675a
                int r13 = r4.getMinimumHeight()
                int r3 = r3 - r13
                goto L_0x005a
            L_0x0059:
                r3 = 0
            L_0x005a:
                java.lang.reflect.Method r13 = S.C0167x0.f1675a
                boolean r13 = r4.getFitsSystemWindows()
                if (r13 == 0) goto L_0x0067
                int r13 = r10.getTopInset()
                int r3 = r3 - r13
            L_0x0067:
                if (r3 <= 0) goto L_0x0089
                int r13 = r4.getTop()
                int r12 = r12 - r13
                float r13 = (float) r3
                float r12 = (float) r12
                float r12 = r12 / r13
                float r12 = r6.getInterpolation(r12)
                float r12 = r12 * r13
                int r12 = java.lang.Math.round(r12)
                int r13 = java.lang.Integer.signum(r11)
                int r3 = r4.getTop()
                int r3 = r3 + r12
                int r3 = r3 * r13
                goto L_0x008a
            L_0x0087:
                int r3 = r3 + r0
                goto L_0x0021
            L_0x0089:
                r3 = r11
            L_0x008a:
                X0.i r12 = r8.f1863a
                if (r12 == 0) goto L_0x009f
                boolean r13 = r12.f1869e
                if (r13 == 0) goto L_0x009d
                int r13 = r12.f1868d
                if (r13 == r3) goto L_0x009d
                r12.f1868d = r3
                r12.a()
                r12 = 1
                goto L_0x00a2
            L_0x009d:
                r12 = 0
                goto L_0x00a2
            L_0x009f:
                r8.f1864b = r3
                goto L_0x009d
            L_0x00a2:
                int r13 = r1 - r11
                int r3 = r11 - r3
                r8.f4332j = r3
                if (r12 == 0) goto L_0x00d2
                r3 = 0
            L_0x00ab:
                int r4 = r10.getChildCount()
                if (r3 >= r4) goto L_0x00d2
                android.view.View r4 = r10.getChildAt(r3)
                android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$c r4 = (com.google.android.material.appbar.AppBarLayout.c) r4
                com.google.android.material.appbar.AppBarLayout$a r5 = r4.f4346b
                if (r5 == 0) goto L_0x00d0
                int r4 = r4.f4345a
                r4 = r4 & r0
                if (r4 == 0) goto L_0x00d0
                android.view.View r4 = r10.getChildAt(r3)
                int r6 = r8.l()
                float r6 = (float) r6
                r5.onOffsetChanged(r10, r4, r6)
            L_0x00d0:
                int r3 = r3 + r0
                goto L_0x00ab
            L_0x00d2:
                if (r12 != 0) goto L_0x00db
                boolean r12 = r10.f4312e
                if (r12 == 0) goto L_0x00db
                r9.dispatchDependentViewsChanged(r10)
            L_0x00db:
                int r12 = r8.l()
                r10.c(r12)
                if (r11 >= r1) goto L_0x00e5
                r0 = -1
            L_0x00e5:
                z(r9, r10, r11, r0, r2)
                r2 = r13
                goto L_0x00ec
            L_0x00ea:
                r8.f4332j = r2
            L_0x00ec:
                android.view.View$AccessibilityDelegate r11 = S.C0167x0.d(r9)
                if (r11 == 0) goto L_0x00f3
                return r2
            L_0x00f3:
                com.google.android.material.appbar.b r11 = new com.google.android.material.appbar.b
                r11.<init>(r9, r8, r10)
                S.C0167x0.setAccessibilityDelegate(r9, r11)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.s(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int, int, int):int");
        }

        public void setDragCallback(a aVar) {
            this.f4337o = aVar;
        }

        public final void v(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i2) {
            int i3;
            int abs = Math.abs(m() - i2);
            float abs2 = Math.abs(0.0f);
            if (abs2 > 0.0f) {
                i3 = Math.round((((float) abs) / abs2) * 1000.0f) * 3;
            } else {
                i3 = (int) (((((float) abs) / ((float) appBarLayout.getHeight())) + 1.0f) * 150.0f);
            }
            int m2 = m();
            if (m2 == i2) {
                ValueAnimator valueAnimator = this.f4334l;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f4334l.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f4334l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f4334l = valueAnimator3;
                valueAnimator3.setInterpolator(W0.a.f1807e);
                this.f4334l.addUpdateListener(new a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f4334l.setDuration((long) Math.min(i3, 600));
            this.f4334l.setIntValues(new int[]{m2, i2});
            this.f4334l.start();
        }

        public final b x(Parcelable parcelable, AppBarLayout appBarLayout) {
            boolean z2;
            boolean z3;
            boolean z4 = true;
            int l2 = l();
            int childCount = appBarLayout.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = appBarLayout.getChildAt(i2);
                int bottom = childAt.getBottom() + l2;
                if (childAt.getTop() + l2 > 0 || bottom < 0) {
                    i2++;
                } else {
                    if (parcelable == null) {
                        parcelable = C0213b.f2074b;
                    }
                    b bVar = new b(parcelable);
                    if (l2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bVar.f4339d = z2;
                    if (z2 || (-l2) < appBarLayout.getTotalScrollRange()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    bVar.f4338c = z3;
                    bVar.f4340e = i2;
                    Method method = C0167x0.f1675a;
                    if (bottom != appBarLayout.getTopInset() + childAt.getMinimumHeight()) {
                        z4 = false;
                    }
                    bVar.f4342g = z4;
                    bVar.f4341f = ((float) bottom) / ((float) childAt.getHeight());
                    return bVar;
                }
            }
            return null;
        }

        public final void y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int m2 = m() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    i2 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                c cVar = (c) childAt.getLayoutParams();
                if ((cVar.f4345a & 32) == 32) {
                    top -= cVar.topMargin;
                    bottom += cVar.bottomMargin;
                }
                int i3 = -m2;
                if (top <= i3 && bottom >= i3) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i2);
                c cVar2 = (c) childAt2.getLayoutParams();
                int i4 = cVar2.f4345a;
                if ((i4 & 17) == 17) {
                    int i5 = -childAt2.getTop();
                    int i6 = -childAt2.getBottom();
                    if (i2 == 0) {
                        Method method = C0167x0.f1675a;
                        if (appBarLayout.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            i5 -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i4 & 2) == 2) {
                        Method method2 = C0167x0.f1675a;
                        i6 += childAt2.getMinimumHeight();
                    } else if ((i4 & 5) == 5) {
                        Method method3 = C0167x0.f1675a;
                        int minimumHeight = childAt2.getMinimumHeight() + i6;
                        if (m2 < minimumHeight) {
                            i5 = minimumHeight;
                        } else {
                            i6 = minimumHeight;
                        }
                    }
                    if ((i4 & 32) == 32) {
                        i5 += cVar2.topMargin;
                        i6 -= cVar2.bottomMargin;
                    }
                    if (m2 < (i6 + i5) / 2) {
                        i5 = i6;
                    }
                    v(coordinatorLayout, appBarLayout, d.k(i5 + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r7, T r8, android.view.View r9, int r10, int r11, int[] r12, int r13) {
            /*
                r6 = this;
                if (r11 == 0) goto L_0x002c
                if (r11 >= 0) goto L_0x0011
                int r10 = r8.getTotalScrollRange()
                int r10 = -r10
                int r13 = r8.getDownNestedPreScrollRange()
                int r13 = r13 + r10
                r5 = r13
            L_0x000f:
                r4 = r10
                goto L_0x0019
            L_0x0011:
                int r10 = r8.getUpNestedPreScrollRange()
                int r10 = -r10
                r13 = 0
                r5 = 0
                goto L_0x000f
            L_0x0019:
                if (r4 == r5) goto L_0x002c
                int r10 = r6.m()
                int r3 = r10 - r11
                r0 = r6
                r1 = r7
                r2 = r8
                int r7 = r0.s(r1, r2, r3, r4, r5)
                r8 = 1
                r12[r8] = r7
                goto L_0x002d
            L_0x002c:
                r2 = r8
            L_0x002d:
                boolean r7 = r2.f4318l
                if (r7 == 0) goto L_0x0038
                boolean r7 = r2.e(r9)
                r2.d(r7)
            L_0x0038:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int, int[], int):void");
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout, T t2, View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
            T t3;
            CoordinatorLayout coordinatorLayout2;
            if (i5 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                t3 = t2;
                iArr[1] = s(coordinatorLayout2, t3, m() - i5, -t2.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                t3 = t2;
            }
            if (i5 == 0 && C0167x0.d(coordinatorLayout2) == null) {
                C0167x0.setAccessibilityDelegate(coordinatorLayout2, new b(coordinatorLayout2, this, t3));
            }
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, T t2, Parcelable parcelable) {
            if (parcelable instanceof b) {
                b bVar = (b) parcelable;
                this.f4335m = bVar;
                super.onRestoreInstanceState(coordinatorLayout, t2, bVar.f2075a);
                return;
            }
            super.onRestoreInstanceState(coordinatorLayout, t2, parcelable);
            this.f4335m = null;
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, T t2, View view, int i2) {
            if (this.f4333k == 0 || i2 == 1) {
                y(coordinatorLayout, t2);
                if (t2.f4318l) {
                    t2.d(t2.e(view));
                }
            }
            this.f4336n = new WeakReference(view);
        }

        public static class b extends C0213b {
            public static final Parcelable.Creator<b> CREATOR = new Object();

            /* renamed from: c  reason: collision with root package name */
            public boolean f4338c;

            /* renamed from: d  reason: collision with root package name */
            public boolean f4339d;

            /* renamed from: e  reason: collision with root package name */
            public int f4340e;

            /* renamed from: f  reason: collision with root package name */
            public float f4341f;

            /* renamed from: g  reason: collision with root package name */
            public boolean f4342g;

            public b(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                boolean z2 = false;
                this.f4338c = parcel.readByte() != 0;
                this.f4339d = parcel.readByte() != 0;
                this.f4340e = parcel.readInt();
                this.f4341f = parcel.readFloat();
                this.f4342g = parcel.readByte() != 0 ? true : z2;
            }

            public void writeToParcel(Parcel parcel, int i2) {
                super.writeToParcel(parcel, i2);
                parcel.writeByte(this.f4338c ? (byte) 1 : 0);
                parcel.writeByte(this.f4339d ? (byte) 1 : 0);
                parcel.writeInt(this.f4340e);
                parcel.writeFloat(this.f4341f);
                parcel.writeByte(this.f4342g ? (byte) 1 : 0);
            }

            public b(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i2, int i3, int[] iArr, int i4) {
            super.onNestedPreScroll(coordinatorLayout, appBarLayout, view, i2, i3, iArr, i4);
        }

        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, appBarLayout, view, i2, i3, i4, i5, i6, iArr);
        }

        public /* bridge */ /* synthetic */ void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.onRestoreInstanceState(coordinatorLayout, appBarLayout, parcelable);
        }

        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i2) {
            super.onStopNestedScroll(coordinatorLayout, appBarLayout, view, i2);
        }

        public /* bridge */ /* synthetic */ void setDragCallback(BaseBehavior.a aVar) {
            super.setDragCallback(aVar);
        }

        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z2) {
            super.setHorizontalOffsetEnabled(z2);
        }

        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z2) {
            super.setVerticalOffsetEnabled(z2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends g {
        public ScrollingViewBehavior() {
        }

        public final boolean b(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        public boolean c(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int i2;
            CoordinatorLayout.a aVar = ((CoordinatorLayout.b) view2.getLayoutParams()).f2905a;
            if (aVar instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) aVar).f4332j + this.f1861e;
                if (this.f1862f == 0) {
                    i2 = 0;
                } else {
                    float p2 = p(view2);
                    int i3 = this.f1862f;
                    i2 = d.k((int) (p2 * ((float) i3)), 0, i3);
                }
                C0167x0.offsetTopAndBottom(view, bottom - i2);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f4318l) {
                    appBarLayout.d(appBarLayout.e(view));
                }
            }
            return false;
        }

        public final boolean h(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z2) {
            AppBarLayout appBarLayout;
            ArrayList e2 = coordinatorLayout.e(view);
            int size = e2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    appBarLayout = null;
                    break;
                }
                View view2 = (View) e2.get(i2);
                if (view2 instanceof AppBarLayout) {
                    appBarLayout = (AppBarLayout) view2;
                    break;
                }
                i2++;
            }
            if (appBarLayout != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f1859c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayout.setExpanded(false, !z2);
                    return true;
                }
            }
            return false;
        }

        public final AppBarLayout o(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = (View) arrayList.get(i2);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C0167x0.setAccessibilityDelegate(coordinatorLayout, (C0123b) null);
            }
        }

        public final float p(View view) {
            int i2;
            int i3;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.a aVar = ((CoordinatorLayout.b) appBarLayout.getLayoutParams()).f2905a;
                if (aVar instanceof BaseBehavior) {
                    i2 = ((BaseBehavior) aVar).m();
                } else {
                    i2 = 0;
                }
                if ((downNestedPreScrollRange == 0 || totalScrollRange + i2 > downNestedPreScrollRange) && (i3 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (((float) i2) / ((float) i3)) + 1.0f;
                }
            }
            return 0.0f;
        }

        public final int q(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return view.getMeasuredHeight();
        }

        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z2) {
            super.setHorizontalOffsetEnabled(z2);
        }

        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z2) {
            super.setVerticalOffsetEnabled(z2);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1768E);
            setOverlayTop(obtainStyledAttributes.getDimensionPixelSize(0, 0));
            obtainStyledAttributes.recycle();
        }
    }

    public static abstract class a {
        public abstract void onOffsetChanged(AppBarLayout appBarLayout, View view, float f2);
    }

    public static class b extends a {

        /* renamed from: a  reason: collision with root package name */
        public final Rect f4343a = new Rect();

        /* renamed from: b  reason: collision with root package name */
        public final Rect f4344b = new Rect();

        public void onOffsetChanged(AppBarLayout appBarLayout, View view, float f2) {
            Rect rect = this.f4343a;
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
            float abs = ((float) rect.top) - Math.abs(f2);
            float f3 = 0.0f;
            if (abs <= 0.0f) {
                float abs2 = Math.abs(abs / ((float) rect.height()));
                if (abs2 >= 0.0f) {
                    if (abs2 > 1.0f) {
                        f3 = 1.0f;
                    } else {
                        f3 = abs2;
                    }
                }
                float f4 = 1.0f - f3;
                float height = (-abs) - ((((float) rect.height()) * 0.3f) * (1.0f - (f4 * f4)));
                view.setTranslationY(height);
                Rect rect2 = this.f4344b;
                view.getDrawingRect(rect2);
                rect2.offset(0, (int) (-height));
                if (height >= ((float) rect2.height())) {
                    view.setVisibility(4);
                } else {
                    view.setVisibility(0);
                }
                C0167x0.setClipBounds(view, rect2);
                return;
            }
            C0167x0.setClipBounds(view, (Rect) null);
            view.setTranslationY(0.0f);
            view.setVisibility(0);
        }
    }

    public AppBarLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public static c a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new c((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new c(layoutParams);
    }

    public void addLiftOnScrollListener(X0.c cVar) {
        this.f4324r.add(cVar);
    }

    public void addOnOffsetChangedListener(X0.b bVar) {
        if (this.h == null) {
            this.h = new ArrayList();
        }
        if (bVar != null && !this.h.contains(bVar)) {
            this.h.add(bVar);
        }
    }

    public final void b() {
        BaseBehavior.b bVar;
        Behavior behavior = this.f4331y;
        if (behavior == null || this.f4309b == -1 || this.f4313f != 0) {
            bVar = null;
        } else {
            bVar = behavior.x(C0213b.f2074b, this);
        }
        this.f4309b = -1;
        this.f4310c = -1;
        this.f4311d = -1;
        if (bVar != null) {
            Behavior behavior2 = this.f4331y;
            if (behavior2.f4335m == null) {
                behavior2.f4335m = bVar;
            }
        }
    }

    public final void c(int i2) {
        this.f4308a = i2;
        if (!willNotDraw()) {
            C0167x0.postInvalidateOnAnimation(this);
        }
        ArrayList arrayList = this.h;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                if (this.h.get(i3) == null) {
                    i3++;
                } else {
                    throw new ClassCastException();
                }
            }
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    public void clearLiftOnScrollListener() {
        this.f4324r.clear();
    }

    public final boolean d(boolean z2) {
        float f2;
        float f3;
        if (this.f4315i || this.f4317k == z2) {
            return false;
        }
        this.f4317k = z2;
        refreshDrawableState();
        if (!(getBackground() instanceof C0761h)) {
            return true;
        }
        float f4 = 0.0f;
        if (this.f4321o) {
            if (z2) {
                f3 = 0.0f;
            } else {
                f3 = 1.0f;
            }
            if (z2) {
                f4 = 1.0f;
            }
            f(f3, f4);
            return true;
        } else if (!this.f4318l) {
            return true;
        } else {
            float f5 = this.f4330x;
            if (z2) {
                f2 = 0.0f;
            } else {
                f2 = f5;
            }
            if (z2) {
                f4 = f5;
            }
            f(f2, f4);
            return true;
        }
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f4328v != null && getTopInset() > 0) {
            int save = canvas.save();
            canvas.translate(0.0f, (float) (-this.f4308a));
            this.f4328v.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f4328v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.view.View} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(android.view.View r5) {
        /*
            r4 = this;
            java.lang.ref.WeakReference r0 = r4.f4320n
            r1 = -1
            r2 = 0
            if (r0 != 0) goto L_0x0031
            int r0 = r4.f4319m
            if (r0 == r1) goto L_0x0031
            if (r5 == 0) goto L_0x0011
            android.view.View r0 = r5.findViewById(r0)
            goto L_0x0012
        L_0x0011:
            r0 = r2
        L_0x0012:
            if (r0 != 0) goto L_0x0028
            android.view.ViewParent r3 = r4.getParent()
            boolean r3 = r3 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0028
            android.view.ViewParent r0 = r4.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r3 = r4.f4319m
            android.view.View r0 = r0.findViewById(r3)
        L_0x0028:
            if (r0 == 0) goto L_0x0031
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r0)
            r4.f4320n = r3
        L_0x0031:
            java.lang.ref.WeakReference r0 = r4.f4320n
            if (r0 == 0) goto L_0x003c
            java.lang.Object r0 = r0.get()
            r2 = r0
            android.view.View r2 = (android.view.View) r2
        L_0x003c:
            if (r2 != 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r5 = r2
        L_0x0040:
            if (r5 == 0) goto L_0x0050
            boolean r0 = r5.canScrollVertically(r1)
            if (r0 != 0) goto L_0x004e
            int r5 = r5.getScrollY()
            if (r5 <= 0) goto L_0x0050
        L_0x004e:
            r5 = 1
            return r5
        L_0x0050:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.e(android.view.View):boolean");
    }

    public final void f(float f2, float f3) {
        ValueAnimator valueAnimator = this.f4322p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f2, f3});
        this.f4322p = ofFloat;
        ofFloat.setDuration(this.f4325s);
        this.f4322p.setInterpolator(this.f4326t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f4323q;
        if (animatorUpdateListener != null) {
            this.f4322p.addUpdateListener(animatorUpdateListener);
        }
        this.f4322p.start();
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c(-1, -2);
    }

    public CoordinatorLayout.a getBehavior() {
        Behavior behavior = new Behavior();
        this.f4331y = behavior;
        return behavior;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getDownNestedPreScrollRange() {
        /*
            r11 = this;
            r0 = 5
            r1 = 8
            int r2 = r11.f4310c
            r3 = -1
            if (r2 == r3) goto L_0x0009
            return r2
        L_0x0009:
            int r2 = r11.getChildCount()
            int r2 = r2 + -1
            r4 = 0
            r5 = 0
        L_0x0011:
            if (r2 < 0) goto L_0x0068
            android.view.View r6 = r11.getChildAt(r2)
            int r7 = r6.getVisibility()
            if (r7 != r1) goto L_0x001e
            goto L_0x0066
        L_0x001e:
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$c r7 = (com.google.android.material.appbar.AppBarLayout.c) r7
            int r8 = r6.getMeasuredHeight()
            int r9 = r7.f4345a
            r10 = r9 & 5
            if (r10 != r0) goto L_0x0063
            int r10 = r7.topMargin
            int r7 = r7.bottomMargin
            int r10 = r10 + r7
            r7 = r9 & 8
            if (r7 == 0) goto L_0x003f
            java.lang.reflect.Method r7 = S.C0167x0.f1675a
            int r7 = r6.getMinimumHeight()
        L_0x003d:
            int r7 = r7 + r10
            goto L_0x004e
        L_0x003f:
            r7 = r9 & 2
            if (r7 == 0) goto L_0x004c
            java.lang.reflect.Method r7 = S.C0167x0.f1675a
            int r7 = r6.getMinimumHeight()
            int r7 = r8 - r7
            goto L_0x003d
        L_0x004c:
            int r7 = r10 + r8
        L_0x004e:
            if (r2 != 0) goto L_0x0061
            java.lang.reflect.Method r9 = S.C0167x0.f1675a
            boolean r6 = r6.getFitsSystemWindows()
            if (r6 == 0) goto L_0x0061
            int r6 = r11.getTopInset()
            int r8 = r8 - r6
            int r7 = java.lang.Math.min(r7, r8)
        L_0x0061:
            int r5 = r5 + r7
            goto L_0x0066
        L_0x0063:
            if (r5 <= 0) goto L_0x0066
            goto L_0x0068
        L_0x0066:
            int r2 = r2 + r3
            goto L_0x0011
        L_0x0068:
            int r0 = java.lang.Math.max(r4, r5)
            r11.f4310c = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.getDownNestedPreScrollRange():int");
    }

    public int getDownNestedScrollRange() {
        int i2 = this.f4311d;
        if (i2 != -1) {
            return i2;
        }
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                int measuredHeight = cVar.topMargin + cVar.bottomMargin + childAt.getMeasuredHeight();
                int i5 = cVar.f4345a;
                if ((i5 & 1) == 0) {
                    break;
                }
                i4 += measuredHeight;
                if ((i5 & 2) != 0) {
                    Method method = C0167x0.f1675a;
                    i4 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i3++;
        }
        int max = Math.max(0, i4);
        this.f4311d = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f4319m;
    }

    public C0761h getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof C0761h) {
            return (C0761h) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        Method method = C0167x0.f1675a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            if (childCount >= 1) {
                minimumHeight = getChildAt(childCount - 1).getMinimumHeight();
            } else {
                minimumHeight = 0;
            }
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f4313f;
    }

    public Drawable getStatusBarForeground() {
        return this.f4328v;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        Y0 y02 = this.f4314g;
        if (y02 != null) {
            return y02.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i2 = this.f4309b;
        if (i2 != -1) {
            return i2;
        }
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i5 = cVar.f4345a;
                if ((i5 & 1) == 0) {
                    break;
                }
                int i6 = measuredHeight + cVar.topMargin + cVar.bottomMargin + i4;
                if (i3 == 0) {
                    Method method = C0167x0.f1675a;
                    if (childAt.getFitsSystemWindows()) {
                        i6 -= getTopInset();
                    }
                }
                i4 = i6;
                if ((i5 & 2) != 0) {
                    Method method2 = C0167x0.f1675a;
                    i4 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i3++;
        }
        int max = Math.max(0, i4);
        this.f4309b = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0762i.setParentAbsoluteElevation(this);
    }

    public final int[] onCreateDrawableState(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.f4327u == null) {
            this.f4327u = new int[4];
        }
        int[] iArr = this.f4327u;
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + iArr.length);
        boolean z2 = this.f4316j;
        if (z2) {
            i3 = R.attr.state_liftable;
        } else {
            i3 = -2130904060;
        }
        iArr[0] = i3;
        if (!z2 || !this.f4317k) {
            i4 = -2130904061;
        } else {
            i4 = R.attr.state_lifted;
        }
        iArr[1] = i4;
        if (z2) {
            i5 = R.attr.state_collapsible;
        } else {
            i5 = -2130904056;
        }
        iArr[2] = i5;
        if (!z2 || !this.f4317k) {
            i6 = -2130904055;
        } else {
            i6 = R.attr.state_collapsed;
        }
        iArr[3] = i6;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f4320n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f4320n = null;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3 = true;
        super.onLayout(z2, i2, i3, i4, i5);
        Method method = C0167x0.f1675a;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    C0167x0.offsetTopAndBottom(getChildAt(childCount), topInset);
                }
            }
        }
        b();
        this.f4312e = false;
        int childCount2 = getChildCount();
        int i6 = 0;
        while (true) {
            if (i6 >= childCount2) {
                break;
            } else if (((c) getChildAt(i6).getLayoutParams()).f4347c != null) {
                this.f4312e = true;
                break;
            } else {
                i6++;
            }
        }
        Drawable drawable = this.f4328v;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f4315i) {
            if (!this.f4318l) {
                int childCount3 = getChildCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount3) {
                        z3 = false;
                        break;
                    }
                    int i8 = ((c) getChildAt(i7).getLayoutParams()).f4345a;
                    if ((i8 & 1) == 1 && (i8 & 10) != 0) {
                        break;
                    }
                    i7++;
                }
            }
            if (this.f4316j != z3) {
                this.f4316j = z3;
                refreshDrawableState();
            }
        }
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i3);
        if (mode != 1073741824) {
            Method method = C0167x0.f1675a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = d.k(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i3));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        b();
    }

    public void removeOnOffsetChangedListener(X0.b bVar) {
        ArrayList arrayList = this.h;
        if (arrayList != null && bVar != null) {
            arrayList.remove(bVar);
        }
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        C0762i.setElevation(this, f2);
    }

    public void setExpanded(boolean z2) {
        Method method = C0167x0.f1675a;
        setExpanded(z2, isLaidOut());
    }

    public void setLiftOnScroll(boolean z2) {
        this.f4318l = z2;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f4319m = -1;
        if (view == null) {
            WeakReference weakReference = this.f4320n;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f4320n = null;
            return;
        }
        this.f4320n = new WeakReference(view);
    }

    public void setLiftOnScrollTargetViewId(int i2) {
        this.f4319m = i2;
        WeakReference weakReference = this.f4320n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f4320n = null;
    }

    public void setLiftableOverrideEnabled(boolean z2) {
        this.f4315i = z2;
    }

    public void setOrientation(int i2) {
        if (i2 == 1) {
            super.setOrientation(i2);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2;
        boolean z2;
        Drawable drawable3 = this.f4328v;
        if (drawable3 != drawable) {
            Integer num = null;
            if (drawable3 != null) {
                drawable3.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable2 = drawable.mutate();
            } else {
                drawable2 = null;
            }
            this.f4328v = drawable2;
            if (drawable2 instanceof C0761h) {
                num = Integer.valueOf(((C0761h) drawable2).f7338u);
            } else {
                ColorStateList b3 = C0495c.b(drawable2);
                if (b3 != null) {
                    num = Integer.valueOf(b3.getDefaultColor());
                }
            }
            this.f4329w = num;
            Drawable drawable4 = this.f4328v;
            boolean z3 = false;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f4328v.setState(getDrawableState());
                }
                Drawable drawable5 = this.f4328v;
                Method method = C0167x0.f1675a;
                L.c.b(drawable5, getLayoutDirection());
                Drawable drawable6 = this.f4328v;
                if (getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                drawable6.setVisible(z2, false);
                this.f4328v.setCallback(this);
            }
            if (this.f4328v != null && getTopInset() > 0) {
                z3 = true;
            }
            setWillNotDraw(!z3);
            C0167x0.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarForegroundColor(int i2) {
        setStatusBarForeground(new ColorDrawable(i2));
    }

    public void setStatusBarForegroundResource(int i2) {
        setStatusBarForeground(H.q(getContext(), i2));
    }

    @Deprecated
    public void setTargetElevation(float f2) {
        j.a(this, f2);
    }

    public void setVisibility(int i2) {
        boolean z2;
        super.setVisibility(i2);
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Drawable drawable = this.f4328v;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f4328v) {
            return true;
        }
        return false;
    }

    public static class c extends LinearLayout.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f4345a = 1;

        /* renamed from: b  reason: collision with root package name */
        public a f4346b;

        /* renamed from: c  reason: collision with root package name */
        public Interpolator f4347c;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1778b);
            this.f4345a = obtainStyledAttributes.getInt(1, 0);
            setScrollEffect(obtainStyledAttributes.getInt(0, 0));
            if (obtainStyledAttributes.hasValue(2)) {
                this.f4347c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(2, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public void setScrollEffect(int i2) {
            this.f4346b = i2 != 1 ? null : new b();
        }

        public void setScrollFlags(int i2) {
            this.f4345a = i2;
        }

        public void setScrollInterpolator(Interpolator interpolator) {
            this.f4347c = interpolator;
        }

        public void setScrollEffect(a aVar) {
            this.f4346b = aVar;
        }

        public c(int i2, int i3) {
            super(i2, i3);
        }

        public c(int i2, int i3, float f2) {
            super(i2, i3, f2);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f4345a = cVar.f4345a;
            this.f4346b = cVar.f4346b;
            this.f4347c = cVar.f4347c;
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    /* renamed from: generateDefaultLayoutParams  reason: collision with other method in class */
    public final LinearLayout.LayoutParams m9generateDefaultLayoutParams() {
        return new c(-1, -2);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AppBarLayout(android.content.Context r14, android.util.AttributeSet r15, int r16) {
        /*
            r13 = this;
            r5 = r16
            r0 = 2131821367(0x7f110337, float:1.9275475E38)
            android.content.Context r0 = C1.a.a(r14, r15, r5, r0)
            r13.<init>(r0, r15, r5)
            r8 = -1
            r13.f4309b = r8
            r13.f4310c = r8
            r13.f4311d = r8
            r9 = 0
            r13.f4313f = r9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r13.f4324r = r0
            android.content.Context r0 = r13.getContext()
            r10 = 1
            r13.setOrientation(r10)
            int r11 = android.os.Build.VERSION.SDK_INT
            android.view.ViewOutlineProvider r2 = r13.getOutlineProvider()
            android.view.ViewOutlineProvider r4 = android.view.ViewOutlineProvider.BACKGROUND
            if (r2 != r4) goto L_0x0034
            android.view.ViewOutlineProvider r2 = android.view.ViewOutlineProvider.BOUNDS
            r13.setOutlineProvider(r2)
        L_0x0034:
            android.content.Context r2 = r13.getContext()
            int[] r4 = X0.j.f1870a
            int[] r7 = new int[r9]
            r6 = 2131821367(0x7f110337, float:1.9275475E38)
            r3 = r15
            android.content.res.TypedArray r4 = o1.F.d(r2, r3, r4, r5, r6, r7)
            boolean r3 = r4.hasValue(r9)     // Catch:{ all -> 0x0056 }
            if (r3 == 0) goto L_0x0059
            int r3 = r4.getResourceId(r9, r9)     // Catch:{ all -> 0x0056 }
            android.animation.StateListAnimator r2 = android.animation.AnimatorInflater.loadStateListAnimator(r2, r3)     // Catch:{ all -> 0x0056 }
            r13.setStateListAnimator(r2)     // Catch:{ all -> 0x0056 }
            goto L_0x0059
        L_0x0056:
            r0 = move-exception
            goto L_0x0161
        L_0x0059:
            r4.recycle()
            int[] r4 = V0.a.f1777a
            r6 = 2131821367(0x7f110337, float:1.9275475E38)
            int[] r7 = new int[r9]
            r3 = r15
            r5 = r16
            r2 = r0
            android.content.res.TypedArray r6 = o1.F.d(r2, r3, r4, r5, r6, r7)
            r7 = r2
            android.graphics.drawable.Drawable r0 = r6.getDrawable(r9)
            S.C0167x0.setBackground(r13, r0)
            r0 = 6
            android.content.res.ColorStateList r3 = com.bumptech.glide.d.s(r7, r6, r0)
            if (r3 == 0) goto L_0x007c
            r0 = 1
            goto L_0x007d
        L_0x007c:
            r0 = 0
        L_0x007d:
            r13.f4321o = r0
            android.graphics.drawable.Drawable r0 = r13.getBackground()
            android.content.res.ColorStateList r2 = k1.C0495c.b(r0)
            if (r2 == 0) goto L_0x00cd
            w1.h r4 = new w1.h
            r4.<init>()
            r4.setFillColor(r2)
            if (r3 == 0) goto L_0x00bf
            android.content.Context r0 = r13.getContext()
            r5 = 2130903328(0x7f030120, float:1.741347E38)
            android.util.TypedValue r5 = s1.C0716c.a(r0, r5)
            if (r5 == 0) goto L_0x00b1
            int r12 = r5.resourceId
            if (r12 == 0) goto L_0x00a9
            int r0 = I.g.b(r0, r12)
            goto L_0x00ab
        L_0x00a9:
            int r0 = r5.data
        L_0x00ab:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x00af:
            r5 = r0
            goto L_0x00b3
        L_0x00b1:
            r0 = 0
            goto L_0x00af
        L_0x00b3:
            X0.a r0 = new X0.a
            r1 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r13.f4323q = r0
            S.C0167x0.setBackground(r13, r4)
            goto L_0x00cd
        L_0x00bf:
            r4.initializeElevationOverlay(r7)
            S.F0 r0 = new S.F0
            r2 = 1
            r0.<init>(r2, r13, r4)
            r13.f4323q = r0
            S.C0167x0.setBackground(r13, r4)
        L_0x00cd:
            android.content.res.Resources r0 = r13.getResources()
            r2 = 2131296258(0x7f090002, float:1.8210428E38)
            int r0 = r0.getInteger(r2)
            r2 = 2130903856(0x7f030330, float:1.7414542E38)
            int r0 = Y1.H.H(r7, r2, r0)
            long r2 = (long) r0
            r13.f4325s = r2
            android.view.animation.LinearInterpolator r0 = W0.a.f1803a
            r2 = 2130903874(0x7f030342, float:1.7414578E38)
            android.animation.TimeInterpolator r0 = Y1.H.I(r7, r2, r0)
            r13.f4326t = r0
            r0 = 4
            boolean r2 = r6.hasValue(r0)
            r3 = 2
            if (r2 == 0) goto L_0x0103
            boolean r0 = r6.getBoolean(r0, r9)
            if (r0 == 0) goto L_0x00fd
            r0 = 1
            goto L_0x00fe
        L_0x00fd:
            r0 = 2
        L_0x00fe:
            r13.f4313f = r0
            r13.requestLayout()
        L_0x0103:
            r0 = 3
            boolean r2 = r6.hasValue(r0)
            if (r2 == 0) goto L_0x0112
            int r0 = r6.getDimensionPixelSize(r0, r9)
            float r0 = (float) r0
            X0.j.a(r13, r0)
        L_0x0112:
            r0 = 26
            if (r11 < r0) goto L_0x0130
            boolean r0 = r6.hasValue(r3)
            if (r0 == 0) goto L_0x0123
            boolean r0 = r6.getBoolean(r3, r9)
            r13.setKeyboardNavigationCluster(r0)
        L_0x0123:
            boolean r0 = r6.hasValue(r10)
            if (r0 == 0) goto L_0x0130
            boolean r0 = r6.getBoolean(r10, r9)
            r13.setTouchscreenBlocksFocus(r0)
        L_0x0130:
            android.content.res.Resources r0 = r13.getResources()
            r2 = 2131099742(0x7f06005e, float:1.7811846E38)
            float r0 = r0.getDimension(r2)
            r13.f4330x = r0
            r0 = 5
            boolean r0 = r6.getBoolean(r0, r9)
            r13.f4318l = r0
            r0 = 7
            int r0 = r6.getResourceId(r0, r8)
            r13.f4319m = r0
            r0 = 8
            android.graphics.drawable.Drawable r0 = r6.getDrawable(r0)
            r13.setStatusBarForeground(r0)
            r6.recycle()
            B0.q r0 = new B0.q
            r2 = 6
            r0.<init>(r2, r13)
            S.C0167x0.setOnApplyWindowInsetsListener(r13, r0)
            return
        L_0x0161:
            r4.recycle()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public void removeOnOffsetChangedListener(X0.d dVar) {
        removeOnOffsetChangedListener((X0.b) dVar);
    }

    /* renamed from: generateLayoutParams  reason: collision with other method in class */
    public final LinearLayout.LayoutParams m10generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public void setExpanded(boolean z2, boolean z3) {
        this.f4313f = (z2 ? 1 : 2) | (z3 ? 4 : 0) | 8;
        requestLayout();
    }

    public void addOnOffsetChangedListener(X0.d dVar) {
        addOnOffsetChangedListener((X0.b) dVar);
    }
}
