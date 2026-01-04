package com.google.android.material.bottomsheet;

import I.c;
import Q.j;
import S.C0121a;
import S.C0123b;
import S.C0144l0;
import S.C0167x0;
import T.h;
import a0.C0213b;
import a1.C0214a;
import a1.C0215b;
import a1.C0216c;
import a1.C0217d;
import a1.C0218e;
import a1.C0220g;
import a1.C0223j;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.activity.C0231b;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.C0347i;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import o1.M;
import q1.C0676b;
import q1.C0683i;
import w1.C0761h;
import w1.C0765l;

public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.a implements C0676b {

    /* renamed from: A  reason: collision with root package name */
    public boolean f4409A;

    /* renamed from: B  reason: collision with root package name */
    public final C0220g f4410B = new C0220g(this);

    /* renamed from: C  reason: collision with root package name */
    public ValueAnimator f4411C;

    /* renamed from: D  reason: collision with root package name */
    public int f4412D;

    /* renamed from: E  reason: collision with root package name */
    public int f4413E;

    /* renamed from: F  reason: collision with root package name */
    public int f4414F;

    /* renamed from: G  reason: collision with root package name */
    public float f4415G = 0.5f;

    /* renamed from: H  reason: collision with root package name */
    public int f4416H;

    /* renamed from: I  reason: collision with root package name */
    public final float f4417I = -1.0f;

    /* renamed from: J  reason: collision with root package name */
    public boolean f4418J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f4419K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f4420L = true;

    /* renamed from: M  reason: collision with root package name */
    public int f4421M = 4;
    public C0347i N;

    /* renamed from: O  reason: collision with root package name */
    public boolean f4422O;

    /* renamed from: P  reason: collision with root package name */
    public int f4423P;

    /* renamed from: Q  reason: collision with root package name */
    public boolean f4424Q;

    /* renamed from: R  reason: collision with root package name */
    public float f4425R = 0.1f;

    /* renamed from: S  reason: collision with root package name */
    public int f4426S;

    /* renamed from: T  reason: collision with root package name */
    public int f4427T;

    /* renamed from: U  reason: collision with root package name */
    public int f4428U;

    /* renamed from: V  reason: collision with root package name */
    public WeakReference f4429V;

    /* renamed from: W  reason: collision with root package name */
    public WeakReference f4430W;

    /* renamed from: X  reason: collision with root package name */
    public final ArrayList f4431X = new ArrayList();

    /* renamed from: Y  reason: collision with root package name */
    public VelocityTracker f4432Y;

    /* renamed from: Z  reason: collision with root package name */
    public C0683i f4433Z;

    /* renamed from: a  reason: collision with root package name */
    public int f4434a = 0;

    /* renamed from: a0  reason: collision with root package name */
    public int f4435a0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4436b = true;

    /* renamed from: b0  reason: collision with root package name */
    public int f4437b0 = -1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4438c = false;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f4439c0;

    /* renamed from: d  reason: collision with root package name */
    public final float f4440d;

    /* renamed from: d0  reason: collision with root package name */
    public HashMap f4441d0;

    /* renamed from: e  reason: collision with root package name */
    public int f4442e;

    /* renamed from: e0  reason: collision with root package name */
    public final SparseIntArray f4443e0 = new SparseIntArray();

    /* renamed from: f  reason: collision with root package name */
    public int f4444f;

    /* renamed from: f0  reason: collision with root package name */
    public final C0217d f4445f0 = new C0217d(this);

    /* renamed from: g  reason: collision with root package name */
    public boolean f4446g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public final int f4447i;

    /* renamed from: j  reason: collision with root package name */
    public final C0761h f4448j;

    /* renamed from: k  reason: collision with root package name */
    public final ColorStateList f4449k;

    /* renamed from: l  reason: collision with root package name */
    public int f4450l = -1;

    /* renamed from: m  reason: collision with root package name */
    public int f4451m = -1;

    /* renamed from: n  reason: collision with root package name */
    public int f4452n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4453o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f4454p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f4455q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f4456r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f4457s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f4458t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f4459u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f4460v;

    /* renamed from: w  reason: collision with root package name */
    public int f4461w;

    /* renamed from: x  reason: collision with root package name */
    public int f4462x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f4463y;

    /* renamed from: z  reason: collision with root package name */
    public final C0765l f4464z;

    public static abstract class a {
        public void a(View view) {
        }

        public abstract void onSlide(View view, float f2);

        public abstract void onStateChanged(View view, int i2);
    }

    public static class b extends C0213b {
        public static final Parcelable.Creator<b> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public final int f4465c;

        /* renamed from: d  reason: collision with root package name */
        public final int f4466d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f4467e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f4468f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f4469g;

        public b(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f4465c);
            parcel.writeInt(this.f4466d);
            parcel.writeInt(this.f4467e ? 1 : 0);
            parcel.writeInt(this.f4468f ? 1 : 0);
            parcel.writeInt(this.f4469g ? 1 : 0);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4465c = parcel.readInt();
            this.f4466d = parcel.readInt();
            boolean z2 = false;
            this.f4467e = parcel.readInt() == 1;
            this.f4468f = parcel.readInt() == 1;
            this.f4469g = parcel.readInt() == 1 ? true : z2;
        }

        public b(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f4465c = bottomSheetBehavior.f4421M;
            this.f4466d = bottomSheetBehavior.f4444f;
            this.f4467e = bottomSheetBehavior.f4436b;
            this.f4468f = bottomSheetBehavior.f4418J;
            this.f4469g = bottomSheetBehavior.f4419K;
        }

        @Deprecated
        public b(Parcelable parcelable, int i2) {
            super(parcelable);
            this.f4465c = i2;
        }
    }

    public BottomSheetBehavior() {
    }

    public static View p(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        Method method = C0167x0.f1675a;
        if (C0144l0.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View p2 = p(viewGroup.getChildAt(i2));
            if (p2 != null) {
                return p2;
            }
        }
        return null;
    }

    public static BottomSheetBehavior q(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.b) {
            CoordinatorLayout.a aVar = ((CoordinatorLayout.b) layoutParams).f2905a;
            if (aVar instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) aVar;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public static int r(int i2, int i3, int i4, int i5) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, i3, i5);
        if (i4 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i4), 1073741824);
        }
        if (size != 0) {
            i4 = Math.min(size, i4);
        }
        return View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
    }

    public final void A(boolean z2) {
        HashMap hashMap;
        WeakReference weakReference = this.f4429V;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z2) {
                    if (this.f4441d0 == null) {
                        this.f4441d0 = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = coordinatorLayout.getChildAt(i2);
                    if (childAt != this.f4429V.get()) {
                        if (z2) {
                            this.f4441d0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            if (this.f4438c) {
                                C0167x0.setImportantForAccessibility(childAt, 4);
                            }
                        } else if (this.f4438c && (hashMap = this.f4441d0) != null && hashMap.containsKey(childAt)) {
                            C0167x0.setImportantForAccessibility(childAt, ((Integer) this.f4441d0.get(childAt)).intValue());
                        }
                    }
                }
                if (!z2) {
                    this.f4441d0 = null;
                } else if (this.f4438c) {
                    ((View) this.f4429V.get()).sendAccessibilityEvent(8);
                }
            }
        }
    }

    public final void B(boolean z2) {
        View view;
        if (this.f4429V != null) {
            l();
            if (this.f4421M == 4 && (view = (View) this.f4429V.get()) != null) {
                if (z2) {
                    setState(4);
                } else {
                    view.requestLayout();
                }
            }
        }
    }

    public void addBottomSheetCallback(a aVar) {
        ArrayList arrayList = this.f4431X;
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
        }
    }

    public void cancelBackProgress() {
        C0683i iVar = this.f4433Z;
        if (iVar != null) {
            iVar.cancelBackProgress();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: android.view.View} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
        /*
            r9 = this;
            boolean r0 = r11.isShown()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00dc
            boolean r0 = r9.f4420L
            if (r0 != 0) goto L_0x000e
            goto L_0x00dc
        L_0x000e:
            int r0 = r12.getActionMasked()
            r3 = 0
            r4 = -1
            if (r0 != 0) goto L_0x0023
            r9.f4435a0 = r4
            r9.f4437b0 = r4
            android.view.VelocityTracker r5 = r9.f4432Y
            if (r5 == 0) goto L_0x0023
            r5.recycle()
            r9.f4432Y = r3
        L_0x0023:
            android.view.VelocityTracker r5 = r9.f4432Y
            if (r5 != 0) goto L_0x002d
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r9.f4432Y = r5
        L_0x002d:
            android.view.VelocityTracker r5 = r9.f4432Y
            r5.addMovement(r12)
            r5 = 2
            if (r0 == 0) goto L_0x0046
            if (r0 == r2) goto L_0x003b
            r11 = 3
            if (r0 == r11) goto L_0x003b
            goto L_0x0089
        L_0x003b:
            r9.f4439c0 = r1
            r9.f4435a0 = r4
            boolean r11 = r9.f4422O
            if (r11 == 0) goto L_0x0089
            r9.f4422O = r1
            return r1
        L_0x0046:
            float r6 = r12.getX()
            int r6 = (int) r6
            float r7 = r12.getY()
            int r7 = (int) r7
            r9.f4437b0 = r7
            int r7 = r9.f4421M
            if (r7 == r5) goto L_0x0078
            java.lang.ref.WeakReference r7 = r9.f4430W
            if (r7 == 0) goto L_0x0061
            java.lang.Object r7 = r7.get()
            android.view.View r7 = (android.view.View) r7
            goto L_0x0062
        L_0x0061:
            r7 = r3
        L_0x0062:
            if (r7 == 0) goto L_0x0078
            int r8 = r9.f4437b0
            boolean r7 = r10.i(r7, r6, r8)
            if (r7 == 0) goto L_0x0078
            int r7 = r12.getActionIndex()
            int r7 = r12.getPointerId(r7)
            r9.f4435a0 = r7
            r9.f4439c0 = r2
        L_0x0078:
            int r7 = r9.f4435a0
            if (r7 != r4) goto L_0x0086
            int r7 = r9.f4437b0
            boolean r11 = r10.i(r11, r6, r7)
            if (r11 != 0) goto L_0x0086
            r11 = 1
            goto L_0x0087
        L_0x0086:
            r11 = 0
        L_0x0087:
            r9.f4422O = r11
        L_0x0089:
            boolean r11 = r9.f4422O
            if (r11 != 0) goto L_0x0098
            b0.i r11 = r9.N
            if (r11 == 0) goto L_0x0098
            boolean r11 = r11.o(r12)
            if (r11 == 0) goto L_0x0098
            goto L_0x00da
        L_0x0098:
            java.lang.ref.WeakReference r11 = r9.f4430W
            if (r11 == 0) goto L_0x00a3
            java.lang.Object r11 = r11.get()
            r3 = r11
            android.view.View r3 = (android.view.View) r3
        L_0x00a3:
            if (r0 != r5) goto L_0x00db
            if (r3 == 0) goto L_0x00db
            boolean r11 = r9.f4422O
            if (r11 != 0) goto L_0x00db
            int r11 = r9.f4421M
            if (r11 == r2) goto L_0x00db
            float r11 = r12.getX()
            int r11 = (int) r11
            float r0 = r12.getY()
            int r0 = (int) r0
            boolean r10 = r10.i(r3, r11, r0)
            if (r10 != 0) goto L_0x00db
            b0.i r10 = r9.N
            if (r10 == 0) goto L_0x00db
            int r10 = r9.f4437b0
            if (r10 == r4) goto L_0x00db
            float r10 = (float) r10
            float r11 = r12.getY()
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            b0.i r11 = r9.N
            int r11 = r11.f3976b
            float r11 = (float) r11
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L_0x00db
        L_0x00da:
            return r2
        L_0x00db:
            return r1
        L_0x00dc:
            r9.f4422O = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.d(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public void disableShapeAnimations() {
        this.f4411C = null;
    }

    public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
        boolean z2;
        C0761h hVar = this.f4448j;
        Method method = C0167x0.f1675a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i3 = 0;
        if (this.f4429V == null) {
            this.h = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (Build.VERSION.SDK_INT < 29 || this.f4453o || this.f4446g) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.f4454p || this.f4455q || this.f4456r || this.f4458t || this.f4459u || this.f4460v || z2) {
                M.doOnApplyWindowInsets(view, new j(this, z2));
            }
            C0167x0.setWindowInsetsAnimationCallback(view, new C0223j(view));
            this.f4429V = new WeakReference(view);
            this.f4433Z = new C0683i(view);
            if (hVar != null) {
                C0167x0.setBackground(view, hVar);
                float f2 = this.f4417I;
                if (f2 == -1.0f) {
                    f2 = C0144l0.i(view);
                }
                hVar.setElevation(f2);
            } else {
                ColorStateList colorStateList = this.f4449k;
                if (colorStateList != null) {
                    C0167x0.setBackgroundTintList(view, colorStateList);
                }
            }
            y();
            if (view.getImportantForAccessibility() == 0) {
                C0167x0.setImportantForAccessibility(view, 1);
            }
        }
        if (this.N == null) {
            this.N = new C0347i(coordinatorLayout.getContext(), coordinatorLayout, this.f4445f0);
        }
        int top = view.getTop();
        coordinatorLayout.onLayoutChild(view, i2);
        this.f4427T = coordinatorLayout.getWidth();
        this.f4428U = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f4426S = height;
        int i4 = this.f4428U;
        int i5 = i4 - height;
        int i6 = this.f4462x;
        if (i5 < i6) {
            if (this.f4457s) {
                int i7 = this.f4451m;
                if (i7 != -1) {
                    i4 = Math.min(i4, i7);
                }
                this.f4426S = i4;
            } else {
                int i8 = i4 - i6;
                int i9 = this.f4451m;
                if (i9 != -1) {
                    i8 = Math.min(i8, i9);
                }
                this.f4426S = i8;
            }
        }
        this.f4413E = Math.max(0, this.f4428U - this.f4426S);
        this.f4414F = (int) ((1.0f - this.f4415G) * ((float) this.f4428U));
        l();
        int i10 = this.f4421M;
        if (i10 == 3) {
            C0167x0.offsetTopAndBottom(view, s());
        } else if (i10 == 6) {
            C0167x0.offsetTopAndBottom(view, this.f4414F);
        } else if (this.f4418J && i10 == 5) {
            C0167x0.offsetTopAndBottom(view, this.f4428U);
        } else if (i10 == 4) {
            C0167x0.offsetTopAndBottom(view, this.f4416H);
        } else if (i10 == 1 || i10 == 2) {
            C0167x0.offsetTopAndBottom(view, top - view.getTop());
        }
        z(this.f4421M, false);
        this.f4430W = new WeakReference(p(view));
        while (true) {
            ArrayList arrayList = this.f4431X;
            if (i3 >= arrayList.size()) {
                return true;
            }
            ((a) arrayList.get(i3)).a(view);
            i3++;
        }
    }

    public final boolean f(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(r(i2, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, this.f4450l, marginLayoutParams.width), r(i4, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f4451m, marginLayoutParams.height));
        return true;
    }

    public final boolean g(View view) {
        WeakReference weakReference = this.f4430W;
        if (weakReference == null || view != weakReference.get() || this.f4421M == 3) {
            return false;
        }
        return true;
    }

    public void handleBackInvoked() {
        C0683i iVar = this.f4433Z;
        if (iVar != null) {
            C0231b bVar = iVar.f6695f;
            iVar.f6695f = null;
            int i2 = 4;
            if (bVar == null || Build.VERSION.SDK_INT < 34) {
                if (this.f4418J) {
                    i2 = 5;
                }
                setState(i2);
            } else if (this.f4418J) {
                iVar.finishBackProgressNotPersistent(bVar, new C0215b(this));
            } else {
                iVar.finishBackProgressPersistent(bVar, (Animator.AnimatorListener) null);
                setState(4);
            }
        }
    }

    public final Parcelable i(View view) {
        return new b((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    public final boolean j(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
        this.f4423P = 0;
        this.f4424Q = false;
        if ((i2 & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i2 = this.f4421M;
        if (i2 == 1 && actionMasked == 0) {
            return true;
        }
        C0347i iVar = this.N;
        if (iVar != null && (this.f4420L || i2 == 1)) {
            iVar.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.f4435a0 = -1;
            this.f4437b0 = -1;
            VelocityTracker velocityTracker = this.f4432Y;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f4432Y = null;
            }
        }
        if (this.f4432Y == null) {
            this.f4432Y = VelocityTracker.obtain();
        }
        this.f4432Y.addMovement(motionEvent);
        if (this.N != null && ((this.f4420L || this.f4421M == 1) && actionMasked == 2 && !this.f4422O)) {
            float abs = Math.abs(((float) this.f4437b0) - motionEvent.getY());
            C0347i iVar2 = this.N;
            if (abs > ((float) iVar2.f3976b)) {
                iVar2.captureChildView(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f4422O;
    }

    public final void l() {
        int n2 = n();
        if (this.f4436b) {
            this.f4416H = Math.max(this.f4428U - n2, this.f4413E);
        } else {
            this.f4416H = this.f4428U - n2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float m() {
        /*
            r5 = this;
            w1.h r0 = r5.f4448j
            r1 = 0
            if (r0 == 0) goto L_0x006f
            java.lang.ref.WeakReference r0 = r5.f4429V
            if (r0 == 0) goto L_0x006f
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L_0x006f
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L_0x006f
            java.lang.ref.WeakReference r0 = r5.f4429V
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.u()
            if (r2 == 0) goto L_0x006f
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L_0x006f
            w1.h r2 = r5.f4448j
            float r2 = r2.i()
            android.view.RoundedCorner r3 = r0.getRoundedCorner(0)
            if (r3 == 0) goto L_0x0044
            int r3 = r3.getRadius()
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0044
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0044
            float r3 = r3 / r2
            goto L_0x0045
        L_0x0044:
            r3 = 0
        L_0x0045:
            w1.h r2 = r5.f4448j
            w1.h$a r4 = r2.f7319a
            w1.l r4 = r4.f7341a
            w1.c r4 = r4.f7369f
            android.graphics.RectF r2 = r2.g()
            float r2 = r4.a(r2)
            android.view.RoundedCorner r0 = r0.getRoundedCorner(1)
            if (r0 == 0) goto L_0x006a
            int r0 = r0.getRadius()
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x006a
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x006a
            float r1 = r0 / r2
        L_0x006a:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L_0x006f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.m():float");
    }

    public final int n() {
        int i2;
        if (this.f4446g) {
            return Math.min(Math.max(this.h, this.f4428U - ((this.f4427T * 9) / 16)), this.f4426S) + this.f4461w;
        }
        if (this.f4453o || this.f4454p || (i2 = this.f4452n) <= 0) {
            return this.f4444f + this.f4461w;
        }
        return Math.max(this.f4444f, i2 + this.f4447i);
    }

    public final void o(int i2) {
        float f2;
        float f3;
        View view = (View) this.f4429V.get();
        if (view != null) {
            ArrayList arrayList = this.f4431X;
            if (!arrayList.isEmpty()) {
                int i3 = this.f4416H;
                if (i2 > i3 || i3 == s()) {
                    int i4 = this.f4416H;
                    f2 = (float) (i4 - i2);
                    f3 = (float) (this.f4428U - i4);
                } else {
                    int i5 = this.f4416H;
                    f2 = (float) (i5 - i2);
                    f3 = (float) (i5 - s());
                }
                float f4 = f2 / f3;
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    ((a) arrayList.get(i6)).onSlide(view, f4);
                }
            }
        }
    }

    public void onAttachedToLayoutParams(CoordinatorLayout.b bVar) {
        super.onAttachedToLayoutParams(bVar);
        this.f4429V = null;
        this.N = null;
        this.f4433Z = null;
    }

    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f4429V = null;
        this.N = null;
        this.f4433Z = null;
    }

    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v2, View view, int i2, int i3, int[] iArr, int i4) {
        View view2;
        if (i4 != 1) {
            WeakReference weakReference = this.f4430W;
            if (weakReference != null) {
                view2 = (View) weakReference.get();
            } else {
                view2 = null;
            }
            if (view == view2) {
                int top = v2.getTop();
                int i5 = top - i3;
                if (i3 > 0) {
                    if (i5 < s()) {
                        int s2 = top - s();
                        iArr[1] = s2;
                        C0167x0.offsetTopAndBottom(v2, -s2);
                        v(3);
                    } else if (this.f4420L) {
                        iArr[1] = i3;
                        C0167x0.offsetTopAndBottom(v2, -i3);
                        v(1);
                    } else {
                        return;
                    }
                } else if (i3 < 0 && !view.canScrollVertically(-1)) {
                    int i6 = this.f4416H;
                    if (i5 > i6 && !this.f4418J) {
                        int i7 = top - i6;
                        iArr[1] = i7;
                        C0167x0.offsetTopAndBottom(v2, -i7);
                        v(4);
                    } else if (this.f4420L) {
                        iArr[1] = i3;
                        C0167x0.offsetTopAndBottom(v2, -i3);
                        v(1);
                    } else {
                        return;
                    }
                }
                o(v2.getTop());
                this.f4423P = i3;
                this.f4424Q = true;
            }
        }
    }

    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v2, View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
    }

    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v2, Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v2, bVar.f2075a);
        int i2 = this.f4434a;
        if (i2 != 0) {
            if (i2 == -1 || (i2 & 1) == 1) {
                this.f4444f = bVar.f4466d;
            }
            if (i2 == -1 || (i2 & 2) == 2) {
                this.f4436b = bVar.f4467e;
            }
            if (i2 == -1 || (i2 & 4) == 4) {
                this.f4418J = bVar.f4468f;
            }
            if (i2 == -1 || (i2 & 8) == 8) {
                this.f4419K = bVar.f4469g;
            }
        }
        int i3 = bVar.f4465c;
        if (i3 == 1 || i3 == 2) {
            this.f4421M = 4;
        } else {
            this.f4421M = i3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0030, code lost:
        if (r4.getTop() <= r2.f4414F) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0071, code lost:
        if (java.lang.Math.abs(r3 - r2.f4413E) < java.lang.Math.abs(r3 - r2.f4416H)) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        if (r3 < java.lang.Math.abs(r3 - r2.f4416H)) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0090, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f4416H)) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ac, code lost:
        if (java.lang.Math.abs(r3 - r2.f4414F) < java.lang.Math.abs(r3 - r2.f4416H)) goto L_0x00ae;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.s()
            r0 = 3
            if (r3 != r6) goto L_0x000f
            r2.v(r0)
            return
        L_0x000f:
            java.lang.ref.WeakReference r3 = r2.f4430W
            if (r3 == 0) goto L_0x00b5
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L_0x00b5
            boolean r3 = r2.f4424Q
            if (r3 != 0) goto L_0x001f
            goto L_0x00b5
        L_0x001f:
            int r3 = r2.f4423P
            r5 = 6
            if (r3 <= 0) goto L_0x0034
            boolean r3 = r2.f4436b
            if (r3 == 0) goto L_0x002a
            goto L_0x00af
        L_0x002a:
            int r3 = r4.getTop()
            int r6 = r2.f4414F
            if (r3 <= r6) goto L_0x00af
            goto L_0x00ae
        L_0x0034:
            boolean r3 = r2.f4418J
            if (r3 == 0) goto L_0x0055
            android.view.VelocityTracker r3 = r2.f4432Y
            if (r3 != 0) goto L_0x003e
            r3 = 0
            goto L_0x004d
        L_0x003e:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.f4440d
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.f4432Y
            int r6 = r2.f4435a0
            float r3 = r3.getYVelocity(r6)
        L_0x004d:
            boolean r3 = r2.w(r4, r3)
            if (r3 == 0) goto L_0x0055
            r0 = 5
            goto L_0x00af
        L_0x0055:
            int r3 = r2.f4423P
            r6 = 4
            if (r3 != 0) goto L_0x0093
            int r3 = r4.getTop()
            boolean r1 = r2.f4436b
            if (r1 == 0) goto L_0x0074
            int r5 = r2.f4413E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f4416H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L_0x0097
            goto L_0x00af
        L_0x0074:
            int r1 = r2.f4414F
            if (r3 >= r1) goto L_0x0083
            int r6 = r2.f4416H
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto L_0x00ae
            goto L_0x00af
        L_0x0083:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f4416H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L_0x0097
            goto L_0x00ae
        L_0x0093:
            boolean r3 = r2.f4436b
            if (r3 == 0) goto L_0x0099
        L_0x0097:
            r0 = 4
            goto L_0x00af
        L_0x0099:
            int r3 = r4.getTop()
            int r0 = r2.f4414F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f4416H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L_0x0097
        L_0x00ae:
            r0 = 6
        L_0x00af:
            r3 = 0
            r2.x(r4, r0, r3)
            r2.f4424Q = r3
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    public void removeBottomSheetCallback(a aVar) {
        this.f4431X.remove(aVar);
    }

    public final int s() {
        int i2;
        if (this.f4436b) {
            return this.f4413E;
        }
        int i3 = this.f4412D;
        if (this.f4457s) {
            i2 = 0;
        } else {
            i2 = this.f4462x;
        }
        return Math.max(i3, i2);
    }

    @Deprecated
    public void setBottomSheetCallback(a aVar) {
        Log.w("BottomSheetBehavior", "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        ArrayList arrayList = this.f4431X;
        arrayList.clear();
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    public void setDraggable(boolean z2) {
        this.f4420L = z2;
    }

    public void setExpandedOffset(int i2) {
        if (i2 >= 0) {
            this.f4412D = i2;
            z(this.f4421M, true);
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    public void setFitToContents(boolean z2) {
        int i2;
        if (this.f4436b != z2) {
            this.f4436b = z2;
            if (this.f4429V != null) {
                l();
            }
            if (!this.f4436b || this.f4421M != 6) {
                i2 = this.f4421M;
            } else {
                i2 = 3;
            }
            v(i2);
            z(this.f4421M, true);
            y();
        }
    }

    public void setGestureInsetBottomIgnored(boolean z2) {
        this.f4453o = z2;
    }

    public void setHalfExpandedRatio(float f2) {
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f4415G = f2;
        if (this.f4429V != null) {
            this.f4414F = (int) ((1.0f - f2) * ((float) this.f4428U));
        }
    }

    public void setHideFriction(float f2) {
        this.f4425R = f2;
    }

    public void setHideable(boolean z2) {
        if (this.f4418J != z2) {
            this.f4418J = z2;
            if (!z2 && this.f4421M == 5) {
                setState(4);
            }
            y();
        }
    }

    public void setHideableInternal(boolean z2) {
        this.f4418J = z2;
    }

    public void setMaxHeight(int i2) {
        this.f4451m = i2;
    }

    public void setMaxWidth(int i2) {
        this.f4450l = i2;
    }

    public void setPeekHeight(int i2) {
        setPeekHeight(i2, false);
    }

    public void setSaveFlags(int i2) {
        this.f4434a = i2;
    }

    public void setShouldRemoveExpandedCorners(boolean z2) {
        if (this.f4463y != z2) {
            this.f4463y = z2;
            z(this.f4421M, true);
        }
    }

    public void setSignificantVelocityThreshold(int i2) {
        this.f4442e = i2;
    }

    public void setSkipCollapsed(boolean z2) {
        this.f4419K = z2;
    }

    public void setState(int i2) {
        String str;
        int i3;
        if (i2 == 1 || i2 == 2) {
            StringBuilder sb = new StringBuilder("STATE_");
            if (i2 == 1) {
                str = "DRAGGING";
            } else {
                str = "SETTLING";
            }
            throw new IllegalArgumentException(c.m(sb, str, " should not be set externally."));
        } else if (this.f4418J || i2 != 5) {
            if (i2 != 6 || !this.f4436b || t(i2) > this.f4413E) {
                i3 = i2;
            } else {
                i3 = 3;
            }
            WeakReference weakReference = this.f4429V;
            if (weakReference == null || weakReference.get() == null) {
                v(i2);
                return;
            }
            View view = (View) this.f4429V.get();
            C0214a aVar = new C0214a(this, view, i3);
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                Method method = C0167x0.f1675a;
                if (view.isAttachedToWindow()) {
                    view.post(aVar);
                    return;
                }
            }
            aVar.run();
        } else {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i2);
        }
    }

    public void setUpdateImportantForAccessibilityOnSiblings(boolean z2) {
        this.f4438c = z2;
    }

    public void startBackProgress(C0231b bVar) {
        C0683i iVar = this.f4433Z;
        if (iVar != null) {
            iVar.startBackProgress(bVar);
        }
    }

    public final int t(int i2) {
        if (i2 == 3) {
            return s();
        }
        if (i2 == 4) {
            return this.f4416H;
        }
        if (i2 == 5) {
            return this.f4428U;
        }
        if (i2 == 6) {
            return this.f4414F;
        }
        throw new IllegalArgumentException(c.h(i2, "Invalid state to get top offset: "));
    }

    public final boolean u() {
        WeakReference weakReference = this.f4429V;
        if (!(weakReference == null || weakReference.get() == null)) {
            int[] iArr = new int[2];
            ((View) this.f4429V.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void updateBackProgress(C0231b bVar) {
        C0683i iVar = this.f4433Z;
        if (iVar != null) {
            iVar.updateBackProgress(bVar);
        }
    }

    public final void v(int i2) {
        View view;
        if (this.f4421M != i2) {
            this.f4421M = i2;
            if (!(i2 == 4 || i2 == 3 || i2 == 6)) {
                boolean z2 = this.f4418J;
            }
            WeakReference weakReference = this.f4429V;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                int i3 = 0;
                if (i2 == 3) {
                    A(true);
                } else if (i2 == 6 || i2 == 5 || i2 == 4) {
                    A(false);
                }
                z(i2, true);
                while (true) {
                    ArrayList arrayList = this.f4431X;
                    if (i3 < arrayList.size()) {
                        ((a) arrayList.get(i3)).onStateChanged(view, i2);
                        i3++;
                    } else {
                        y();
                        return;
                    }
                }
            }
        }
    }

    public final boolean w(View view, float f2) {
        if (this.f4419K) {
            return true;
        }
        if (view.getTop() < this.f4416H) {
            return false;
        }
        int n2 = n();
        if (Math.abs(((f2 * this.f4425R) + ((float) view.getTop())) - ((float) this.f4416H)) / ((float) n2) > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0030, code lost:
        if (r3 != false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0012, code lost:
        if (r1.n(r3.getLeft(), r0) != false) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            int r0 = r2.t(r4)
            b0.i r1 = r2.N
            if (r1 == 0) goto L_0x0040
            if (r5 == 0) goto L_0x0015
            int r3 = r3.getLeft()
            boolean r3 = r1.n(r3, r0)
            if (r3 == 0) goto L_0x0040
            goto L_0x0032
        L_0x0015:
            int r5 = r3.getLeft()
            r1.f3992s = r3
            r3 = -1
            r1.f3977c = r3
            r3 = 0
            boolean r3 = r1.g(r5, r0, r3, r3)
            if (r3 != 0) goto L_0x0030
            int r5 = r1.f3975a
            if (r5 != 0) goto L_0x0030
            android.view.View r5 = r1.f3992s
            if (r5 == 0) goto L_0x0030
            r5 = 0
            r1.f3992s = r5
        L_0x0030:
            if (r3 == 0) goto L_0x0040
        L_0x0032:
            r3 = 2
            r2.v(r3)
            r3 = 1
            r2.z(r4, r3)
            a1.g r3 = r2.f4410B
            r3.a(r4)
            return
        L_0x0040:
            r2.v(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.x(android.view.View, int, boolean):void");
    }

    public final void y() {
        View view;
        int i2;
        boolean z2;
        C0123b bVar;
        WeakReference weakReference = this.f4429V;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            C0167x0.removeAccessibilityAction(view, 524288);
            C0167x0.removeAccessibilityAction(view, 262144);
            C0167x0.removeAccessibilityAction(view, 1048576);
            SparseIntArray sparseIntArray = this.f4443e0;
            int i3 = sparseIntArray.get(0, -1);
            if (i3 != -1) {
                C0167x0.removeAccessibilityAction(view, i3);
                sparseIntArray.delete(0);
            }
            int i4 = 6;
            if (!this.f4436b && this.f4421M != 6) {
                String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
                C0218e eVar = new C0218e(this, 6);
                ArrayList f2 = C0167x0.f(view);
                int i5 = 0;
                while (true) {
                    if (i5 >= f2.size()) {
                        int i6 = -1;
                        for (int i7 = 0; i7 < 32 && i6 == -1; i7++) {
                            int i8 = C0167x0.f1682i[i7];
                            boolean z3 = true;
                            for (int i9 = 0; i9 < f2.size(); i9++) {
                                if (((h.a) f2.get(i9)).a() != i8) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                z3 &= z2;
                            }
                            if (z3) {
                                i6 = i8;
                            }
                        }
                        i2 = i6;
                    } else if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((h.a) f2.get(i5)).f1708a).getLabel())) {
                        i2 = ((h.a) f2.get(i5)).a();
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i2 != -1) {
                    h.a aVar = new h.a(i2, string, eVar);
                    View.AccessibilityDelegate d3 = C0167x0.d(view);
                    if (d3 == null) {
                        bVar = null;
                    } else if (d3 instanceof C0121a) {
                        bVar = ((C0121a) d3).f1598a;
                    } else {
                        bVar = new C0123b(d3);
                    }
                    if (bVar == null) {
                        bVar = new C0123b();
                    }
                    C0167x0.setAccessibilityDelegate(view, bVar);
                    C0167x0.m(view, aVar.a());
                    C0167x0.f(view).add(aVar);
                    C0167x0.k(view, 0);
                }
                sparseIntArray.put(0, i2);
            }
            if (this.f4418J && this.f4421M != 5) {
                C0167x0.replaceAccessibilityAction(view, h.a.f1705j, (CharSequence) null, new C0218e(this, 5));
            }
            int i10 = this.f4421M;
            if (i10 == 3) {
                if (this.f4436b) {
                    i4 = 4;
                }
                C0167x0.replaceAccessibilityAction(view, h.a.f1704i, (CharSequence) null, new C0218e(this, i4));
            } else if (i10 == 4) {
                if (this.f4436b) {
                    i4 = 3;
                }
                C0167x0.replaceAccessibilityAction(view, h.a.h, (CharSequence) null, new C0218e(this, i4));
            } else if (i10 == 6) {
                C0167x0.replaceAccessibilityAction(view, h.a.f1704i, (CharSequence) null, new C0218e(this, 4));
                C0167x0.replaceAccessibilityAction(view, h.a.h, (CharSequence) null, new C0218e(this, 3));
            }
        }
    }

    public final void z(int i2, boolean z2) {
        boolean z3;
        ValueAnimator valueAnimator;
        C0761h hVar = this.f4448j;
        if (i2 != 2) {
            if (this.f4421M != 3 || (!this.f4463y && !u())) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (this.f4409A != z3 && hVar != null) {
                this.f4409A = z3;
                float f2 = 1.0f;
                if (!z2 || (valueAnimator = this.f4411C) == null) {
                    ValueAnimator valueAnimator2 = this.f4411C;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        this.f4411C.cancel();
                    }
                    if (this.f4409A) {
                        f2 = m();
                    }
                    hVar.setInterpolation(f2);
                } else if (valueAnimator.isRunning()) {
                    this.f4411C.reverse();
                } else {
                    float f3 = hVar.f7319a.f7349j;
                    if (z3) {
                        f2 = m();
                    }
                    this.f4411C.setFloatValues(new float[]{f3, f2});
                    this.f4411C.start();
                }
            }
        }
    }

    public final void setPeekHeight(int i2, boolean z2) {
        if (i2 == -1) {
            if (!this.f4446g) {
                this.f4446g = true;
            } else {
                return;
            }
        } else if (this.f4446g || this.f4444f != i2) {
            this.f4446g = false;
            this.f4444f = Math.max(0, i2);
        } else {
            return;
        }
        B(z2);
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i2;
        this.f4447i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V0.a.f1780d);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f4449k = d.s(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.f4464z = C0765l.b(context, attributeSet, R.attr.bottomSheetStyle, 2131821369).a();
        }
        C0765l lVar = this.f4464z;
        if (lVar != null) {
            C0761h hVar = new C0761h(lVar);
            this.f4448j = hVar;
            hVar.initializeElevationOverlay(context);
            ColorStateList colorStateList = this.f4449k;
            if (colorStateList != null) {
                this.f4448j.setFillColor(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.f4448j.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{m(), 1.0f});
        this.f4411C = ofFloat;
        ofFloat.setDuration(500);
        this.f4411C.addUpdateListener(new C0216c(this));
        this.f4417I = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            setMaxWidth(obtainStyledAttributes.getDimensionPixelSize(0, -1));
        }
        if (obtainStyledAttributes.hasValue(1)) {
            setMaxHeight(obtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue == null || (i2 = peekValue.data) != -1) {
            setPeekHeight(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            setPeekHeight(i2);
        }
        setHideable(obtainStyledAttributes.getBoolean(8, false));
        setGestureInsetBottomIgnored(obtainStyledAttributes.getBoolean(13, false));
        setFitToContents(obtainStyledAttributes.getBoolean(6, true));
        setSkipCollapsed(obtainStyledAttributes.getBoolean(12, false));
        setDraggable(obtainStyledAttributes.getBoolean(4, true));
        setSaveFlags(obtainStyledAttributes.getInt(10, 0));
        setHalfExpandedRatio(obtainStyledAttributes.getFloat(7, 0.5f));
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
        if (peekValue2 == null || peekValue2.type != 16) {
            setExpandedOffset(obtainStyledAttributes.getDimensionPixelOffset(5, 0));
        } else {
            setExpandedOffset(peekValue2.data);
        }
        setSignificantVelocityThreshold(obtainStyledAttributes.getInt(11, 500));
        this.f4454p = obtainStyledAttributes.getBoolean(17, false);
        this.f4455q = obtainStyledAttributes.getBoolean(18, false);
        this.f4456r = obtainStyledAttributes.getBoolean(19, false);
        this.f4457s = obtainStyledAttributes.getBoolean(20, true);
        this.f4458t = obtainStyledAttributes.getBoolean(14, false);
        this.f4459u = obtainStyledAttributes.getBoolean(15, false);
        this.f4460v = obtainStyledAttributes.getBoolean(16, false);
        this.f4463y = obtainStyledAttributes.getBoolean(23, true);
        obtainStyledAttributes.recycle();
        this.f4440d = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
