package androidx.coordinatorlayout.widget;

import B0.q;
import F.d;
import F.e;
import R.f;
import S.C0160u;
import S.C0167x0;
import S.N;
import S.O;
import S.Q;
import S.S;
import S.Y0;
import a0.C0213b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import s.C0709l;

public class CoordinatorLayout extends ViewGroup implements N, O {

    /* renamed from: t  reason: collision with root package name */
    public static final String f2882t;

    /* renamed from: u  reason: collision with root package name */
    public static final Class[] f2883u = {Context.class, AttributeSet.class};

    /* renamed from: v  reason: collision with root package name */
    public static final ThreadLocal f2884v = new ThreadLocal();

    /* renamed from: w  reason: collision with root package name */
    public static final F.c f2885w = new F.c(0);

    /* renamed from: x  reason: collision with root package name */
    public static final f f2886x = new f(12);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2887a;

    /* renamed from: b  reason: collision with root package name */
    public final d f2888b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f2889c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f2890d;

    /* renamed from: e  reason: collision with root package name */
    public final int[] f2891e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f2892f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2893g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public final int[] f2894i;

    /* renamed from: j  reason: collision with root package name */
    public View f2895j;

    /* renamed from: k  reason: collision with root package name */
    public View f2896k;

    /* renamed from: l  reason: collision with root package name */
    public F.b f2897l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2898m;

    /* renamed from: n  reason: collision with root package name */
    public Y0 f2899n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2900o;

    /* renamed from: p  reason: collision with root package name */
    public Drawable f2901p;

    /* renamed from: q  reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f2902q;

    /* renamed from: r  reason: collision with root package name */
    public q f2903r;

    /* renamed from: s  reason: collision with root package name */
    public final Q f2904s;

    public static abstract class a {
        public a() {
        }

        public static void setTag(View view, Object obj) {
            ((b) view.getLayoutParams()).f2920q = obj;
        }

        public boolean a(View view, Rect rect) {
            return false;
        }

        public boolean b(View view, View view2) {
            return false;
        }

        public boolean c(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
            return false;
        }

        public boolean f(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
            return false;
        }

        public boolean g(View view) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z2) {
            return false;
        }

        public Parcelable i(View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean j(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            return false;
        }

        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public void onAttachedToLayoutParams(b bVar) {
        }

        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void onDetachedFromLayoutParams() {
        }

        @Deprecated
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int[] iArr) {
        }

        @Deprecated
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int i4, int i5) {
        }

        @Deprecated
        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2) {
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        @Deprecated
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public a(Context context, AttributeSet attributeSet) {
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int[] iArr, int i4) {
            if (i4 == 0) {
                onNestedPreScroll(coordinatorLayout, view, view2, i2, i3, iArr);
            }
        }

        @Deprecated
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int i4, int i5, int i6) {
            if (i6 == 0) {
                onNestedScroll(coordinatorLayout, view, view2, i2, i3, i4, i5);
            }
        }

        public void onNestedScrollAccepted(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            if (i3 == 0) {
                onNestedScrollAccepted(coordinatorLayout, view, view2, view3, i2);
            }
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i2) {
            if (i2 == 0) {
                onStopNestedScroll(coordinatorLayout, view, view2);
            }
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
            onNestedScroll(coordinatorLayout, view, view2, i2, i3, i4, i5, i6);
        }
    }

    static {
        String str;
        Package packageR = CoordinatorLayout.class.getPackage();
        if (packageR != null) {
            str = packageR.getName();
        } else {
            str = null;
        }
        f2882t = str;
    }

    public CoordinatorLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public static Rect a() {
        Rect rect = (Rect) f2886x.e();
        if (rect == null) {
            return new Rect();
        }
        return rect;
    }

    public static void f(int i2, Rect rect, Rect rect2, b bVar, int i3, int i4) {
        int i5;
        int i6;
        int i7 = bVar.f2907c;
        if (i7 == 0) {
            i7 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, i2);
        int i8 = bVar.f2908d;
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        if ((i8 & 112) == 0) {
            i8 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, i2);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int i11 = absoluteGravity2 & 7;
        int i12 = absoluteGravity2 & 112;
        if (i11 == 1) {
            i5 = rect.left + (rect.width() / 2);
        } else if (i11 != 5) {
            i5 = rect.left;
        } else {
            i5 = rect.right;
        }
        if (i12 == 16) {
            i6 = rect.top + (rect.height() / 2);
        } else if (i12 != 80) {
            i6 = rect.top;
        } else {
            i6 = rect.bottom;
        }
        if (i9 == 1) {
            i5 -= i3 / 2;
        } else if (i9 != 5) {
            i5 -= i3;
        }
        if (i10 == 16) {
            i6 -= i4 / 2;
        } else if (i10 != 80) {
            i6 -= i4;
        }
        rect2.set(i5, i6, i3 + i5, i4 + i6);
    }

    public static b h(View view) {
        b bVar = (b) view.getLayoutParams();
        if (!bVar.f2906b) {
            if (view instanceof a) {
                a behavior = ((a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                bVar.setBehavior(behavior);
                bVar.f2906b = true;
                return bVar;
            }
            b bVar2 = null;
            for (Class cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                bVar2 = (b) cls.getAnnotation(b.class);
                if (bVar2 != null) {
                    break;
                }
            }
            if (bVar2 != null) {
                try {
                    bVar.setBehavior((a) bVar2.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception e2) {
                    Log.e("CoordinatorLayout", "Default behavior class " + bVar2.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                }
            }
            bVar.f2906b = true;
        }
        return bVar;
    }

    public static void m(Rect rect) {
        rect.setEmpty();
        f2886x.a(rect);
    }

    public static void o(View view, int i2) {
        b bVar = (b) view.getLayoutParams();
        int i3 = bVar.f2912i;
        if (i3 != i2) {
            C0167x0.offsetLeftAndRight(view, i2 - i3);
            bVar.f2912i = i2;
        }
    }

    public static void p(View view, int i2) {
        b bVar = (b) view.getLayoutParams();
        int i3 = bVar.f2913j;
        if (i3 != i2) {
            C0167x0.offsetTopAndBottom(view, i2 - i3);
            bVar.f2913j = i2;
        }
    }

    public final boolean b(View view, View view2, int i2, int i3) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 8) {
                int i5 = i3;
            } else {
                b bVar = (b) childAt.getLayoutParams();
                a aVar = bVar.f2905a;
                if (aVar != null) {
                    int i6 = i3;
                    boolean j2 = aVar.j(this, childAt, view, view2, i2, i6);
                    z2 |= j2;
                    if (i6 == 0) {
                        bVar.f2916m = j2;
                    } else if (i6 == 1) {
                        bVar.f2917n = j2;
                    }
                } else {
                    int i7 = i3;
                    if (i7 == 0) {
                        bVar.f2916m = false;
                    } else if (i7 == 1) {
                        bVar.f2917n = false;
                    }
                }
            }
        }
        return z2;
    }

    public final void c(b bVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + bVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - bVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + bVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - bVar.bottomMargin));
        rect.set(max, max2, i2 + max, i3 + max2);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof b) || !super.checkLayoutParams(layoutParams)) {
            return false;
        }
        return true;
    }

    public final void d(View view, Rect rect, boolean z2) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            e.getDescendantRect(this, view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public void dispatchDependentViewsChanged(View view) {
        List list = (List) this.f2888b.f905b.getOrDefault(view, (Object) null);
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                View view2 = (View) list.get(i2);
                a aVar = ((b) view2.getLayoutParams()).f2905a;
                if (aVar != null) {
                    aVar.c(this, view2, view);
                }
            }
        }
    }

    public final boolean drawChild(Canvas canvas, View view, long j2) {
        a aVar = ((b) view.getLayoutParams()).f2905a;
        if (aVar != null) {
            aVar.getClass();
        }
        return super.drawChild(canvas, view, j2);
    }

    public final void drawableStateChanged() {
        boolean z2;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2901p;
        if (drawable == null || !drawable.isStateful()) {
            z2 = false;
        } else {
            z2 = drawable.setState(drawableState);
        }
        if (z2) {
            invalidate();
        }
    }

    public final ArrayList e(View view) {
        C0709l lVar = this.f2888b.f905b;
        int i2 = lVar.f6861c;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList2 = (ArrayList) lVar.j(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar.g(i3));
            }
        }
        ArrayList arrayList3 = this.f2890d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final int g(int i2) {
        int[] iArr = this.f2894i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i2);
            return 0;
        } else if (i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        } else {
            Log.e("CoordinatorLayout", "Keyline index " + i2 + " out of range for " + this);
            return 0;
        }
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        l();
        return Collections.unmodifiableList(this.f2887a);
    }

    public final Y0 getLastWindowInsets() {
        return this.f2899n;
    }

    public int getNestedScrollAxes() {
        Q q2 = this.f2904s;
        return q2.f1560b | q2.f1559a;
    }

    public Drawable getStatusBarBackground() {
        return this.f2901p;
    }

    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final boolean i(View view, int i2, int i3) {
        Rect a3 = a();
        e.getDescendantRect(this, view, a3);
        try {
            return a3.contains(i2, i3);
        } finally {
            m(a3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0275  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x028c A[EDGE_INSN: B:139:0x028c->B:105:0x028c ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(int r26) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            java.lang.reflect.Method r7 = S.C0167x0.f1675a
            int r8 = r0.getLayoutDirection()
            java.util.ArrayList r7 = r0.f2887a
            int r14 = r7.size()
            android.graphics.Rect r15 = a()
            android.graphics.Rect r9 = a()
            android.graphics.Rect r10 = a()
            r12 = 0
        L_0x001d:
            R.f r13 = f2886x
            if (r12 >= r14) goto L_0x02f2
            java.lang.Object r16 = r7.get(r12)
            r2 = r16
            android.view.View r2 = (android.view.View) r2
            android.view.ViewGroup$LayoutParams r16 = r2.getLayoutParams()
            r3 = r16
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r3
            if (r1 != 0) goto L_0x0047
            int r4 = r2.getVisibility()
            r5 = 8
            if (r4 != r5) goto L_0x0047
            r5 = r14
            r14 = r7
            r7 = r5
            r6 = r9
            r5 = r10
            r19 = r12
            r10 = 1
            r11 = 0
            r13 = 5
            goto L_0x02e9
        L_0x0047:
            r4 = 0
        L_0x0048:
            if (r4 >= r12) goto L_0x00f5
            java.lang.Object r5 = r7.get(r4)
            android.view.View r5 = (android.view.View) r5
            r18 = 1
            android.view.View r6 = r3.f2915l
            if (r6 != r5) goto L_0x00da
            android.view.ViewGroup$LayoutParams r5 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r5 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r5
            android.view.View r6 = r5.f2914k
            if (r6 == 0) goto L_0x00da
            r6 = r9
            android.graphics.Rect r9 = a()
            android.graphics.Rect r11 = a()
            r20 = r10
            android.graphics.Rect r10 = a()
            r21 = r4
            android.view.View r4 = r5.f2914k
            F.e.getDescendantRect(r0, r4, r9)
            r4 = 0
            r0.d(r2, r11, r4)
            r19 = r12
            int r12 = r2.getMeasuredWidth()
            r22 = r13
            int r13 = r2.getMeasuredHeight()
            r4 = r22
            r22 = r7
            r7 = r11
            r11 = r5
            r5 = r20
            f(r8, r9, r10, r11, r12, r13)
            r23 = r14
            int r14 = r10.left
            r24 = r5
            int r5 = r7.left
            if (r14 != r5) goto L_0x00a4
            int r5 = r10.top
            int r14 = r7.top
            if (r5 == r14) goto L_0x00a2
            goto L_0x00a4
        L_0x00a2:
            r5 = 0
            goto L_0x00a5
        L_0x00a4:
            r5 = 1
        L_0x00a5:
            r0.c(r11, r10, r12, r13)
            int r12 = r10.left
            int r13 = r7.left
            int r12 = r12 - r13
            int r13 = r10.top
            int r14 = r7.top
            int r13 = r13 - r14
            if (r12 == 0) goto L_0x00b7
            S.C0167x0.offsetLeftAndRight(r2, r12)
        L_0x00b7:
            if (r13 == 0) goto L_0x00bc
            S.C0167x0.offsetTopAndBottom(r2, r13)
        L_0x00bc:
            if (r5 == 0) goto L_0x00c7
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r5 = r11.f2905a
            if (r5 == 0) goto L_0x00c7
            android.view.View r11 = r11.f2914k
            r5.c(r0, r2, r11)
        L_0x00c7:
            r9.setEmpty()
            r4.a(r9)
            r7.setEmpty()
            r4.a(r7)
            r10.setEmpty()
            r4.a(r10)
            goto L_0x00e6
        L_0x00da:
            r21 = r4
            r22 = r7
            r6 = r9
            r24 = r10
            r19 = r12
            r4 = r13
            r23 = r14
        L_0x00e6:
            int r5 = r21 + 1
            r13 = r4
            r4 = r5
            r9 = r6
            r12 = r19
            r7 = r22
            r14 = r23
            r10 = r24
            goto L_0x0048
        L_0x00f5:
            r22 = r7
            r6 = r9
            r24 = r10
            r19 = r12
            r4 = r13
            r23 = r14
            r5 = 1
            r0.d(r2, r6, r5)
            int r5 = r3.f2911g
            if (r5 == 0) goto L_0x015b
            boolean r5 = r6.isEmpty()
            if (r5 != 0) goto L_0x015b
            int r5 = r3.f2911g
            int r5 = android.view.Gravity.getAbsoluteGravity(r5, r8)
            r7 = r5 & 112(0x70, float:1.57E-43)
            r9 = 48
            if (r7 == r9) goto L_0x012e
            r9 = 80
            if (r7 == r9) goto L_0x011e
            goto L_0x0138
        L_0x011e:
            int r7 = r15.bottom
            int r9 = r0.getHeight()
            int r10 = r6.top
            int r9 = r9 - r10
            int r7 = java.lang.Math.max(r7, r9)
            r15.bottom = r7
            goto L_0x0138
        L_0x012e:
            int r7 = r15.top
            int r9 = r6.bottom
            int r7 = java.lang.Math.max(r7, r9)
            r15.top = r7
        L_0x0138:
            r5 = r5 & 7
            r7 = 3
            if (r5 == r7) goto L_0x0151
            r7 = 5
            if (r5 == r7) goto L_0x0141
            goto L_0x015b
        L_0x0141:
            int r5 = r15.right
            int r7 = r0.getWidth()
            int r9 = r6.left
            int r7 = r7 - r9
            int r5 = java.lang.Math.max(r5, r7)
            r15.right = r5
            goto L_0x015b
        L_0x0151:
            int r5 = r15.left
            int r7 = r6.right
            int r5 = java.lang.Math.max(r5, r7)
            r15.left = r5
        L_0x015b:
            int r3 = r3.h
            if (r3 == 0) goto L_0x026c
            int r3 = r2.getVisibility()
            if (r3 != 0) goto L_0x026c
            java.lang.reflect.Method r3 = S.C0167x0.f1675a
            boolean r3 = r2.isLaidOut()
            if (r3 != 0) goto L_0x016f
            goto L_0x026c
        L_0x016f:
            int r3 = r2.getWidth()
            if (r3 <= 0) goto L_0x026c
            int r3 = r2.getHeight()
            if (r3 > 0) goto L_0x017d
            goto L_0x026c
        L_0x017d:
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r3
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r5 = r3.f2905a
            android.graphics.Rect r7 = a()
            android.graphics.Rect r9 = a()
            int r10 = r2.getLeft()
            int r11 = r2.getTop()
            int r12 = r2.getRight()
            int r13 = r2.getBottom()
            r9.set(r10, r11, r12, r13)
            if (r5 == 0) goto L_0x01d3
            boolean r5 = r5.a(r2, r7)
            if (r5 == 0) goto L_0x01d3
            boolean r5 = r9.contains(r7)
            if (r5 == 0) goto L_0x01af
            goto L_0x01d6
        L_0x01af:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Rect should be within the child's bounds. Rect:"
            r2.<init>(r3)
            java.lang.String r3 = r7.toShortString()
            r2.append(r3)
            java.lang.String r3 = " | Bounds:"
            r2.append(r3)
            java.lang.String r3 = r9.toShortString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01d3:
            r7.set(r9)
        L_0x01d6:
            r9.setEmpty()
            r4.a(r9)
            boolean r5 = r7.isEmpty()
            if (r5 == 0) goto L_0x01ea
            r7.setEmpty()
            r4.a(r7)
            goto L_0x026c
        L_0x01ea:
            int r5 = r3.h
            int r5 = android.view.Gravity.getAbsoluteGravity(r5, r8)
            r9 = 48
            r10 = r5 & 48
            if (r10 != r9) goto L_0x020a
            int r10 = r7.top
            int r11 = r3.topMargin
            int r10 = r10 - r11
            int r11 = r3.f2913j
            int r10 = r10 - r11
            int r11 = r15.top
            if (r10 >= r11) goto L_0x020a
            int r11 = r11 - r10
            p(r2, r11)
            r11 = 1
        L_0x0207:
            r10 = 80
            goto L_0x020c
        L_0x020a:
            r11 = 0
            goto L_0x0207
        L_0x020c:
            r12 = r5 & 80
            if (r12 != r10) goto L_0x0226
            int r12 = r0.getHeight()
            int r13 = r7.bottom
            int r12 = r12 - r13
            int r13 = r3.bottomMargin
            int r12 = r12 - r13
            int r13 = r3.f2913j
            int r12 = r12 + r13
            int r13 = r15.bottom
            if (r12 >= r13) goto L_0x0226
            int r12 = r12 - r13
            p(r2, r12)
            r11 = 1
        L_0x0226:
            if (r11 != 0) goto L_0x022c
            r11 = 0
            p(r2, r11)
        L_0x022c:
            r11 = 3
            r12 = r5 & 3
            if (r12 != r11) goto L_0x0244
            int r12 = r7.left
            int r13 = r3.leftMargin
            int r12 = r12 - r13
            int r13 = r3.f2912i
            int r12 = r12 - r13
            int r13 = r15.left
            if (r12 >= r13) goto L_0x0244
            int r13 = r13 - r12
            o(r2, r13)
            r12 = 1
        L_0x0242:
            r13 = 5
            goto L_0x0246
        L_0x0244:
            r12 = 0
            goto L_0x0242
        L_0x0246:
            r5 = r5 & r13
            if (r5 != r13) goto L_0x025f
            int r5 = r0.getWidth()
            int r14 = r7.right
            int r5 = r5 - r14
            int r14 = r3.rightMargin
            int r5 = r5 - r14
            int r3 = r3.f2912i
            int r5 = r5 + r3
            int r3 = r15.right
            if (r5 >= r3) goto L_0x025f
            int r5 = r5 - r3
            o(r2, r5)
            r12 = 1
        L_0x025f:
            if (r12 != 0) goto L_0x0265
            r3 = 0
            o(r2, r3)
        L_0x0265:
            r7.setEmpty()
            r4.a(r7)
            goto L_0x0272
        L_0x026c:
            r9 = 48
            r10 = 80
            r11 = 3
            r13 = 5
        L_0x0272:
            r3 = 2
            if (r1 == r3) goto L_0x029d
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r4
            android.graphics.Rect r4 = r4.f2919p
            r5 = r24
            r5.set(r4)
            boolean r4 = r5.equals(r6)
            if (r4 == 0) goto L_0x028f
            r14 = r22
            r7 = r23
        L_0x028c:
            r10 = 1
            r11 = 0
            goto L_0x02e9
        L_0x028f:
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r4
            android.graphics.Rect r4 = r4.f2919p
            r4.set(r6)
        L_0x029a:
            r18 = 1
            goto L_0x02a0
        L_0x029d:
            r5 = r24
            goto L_0x029a
        L_0x02a0:
            int r12 = r19 + 1
            r7 = r23
        L_0x02a4:
            r14 = r22
            if (r12 >= r7) goto L_0x028c
            java.lang.Object r4 = r14.get(r12)
            android.view.View r4 = (android.view.View) r4
            android.view.ViewGroup$LayoutParams r16 = r4.getLayoutParams()
            r9 = r16
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r9 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r9
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r10 = r9.f2905a
            if (r10 == 0) goto L_0x02de
            boolean r17 = r10.b(r4, r2)
            if (r17 == 0) goto L_0x02de
            if (r1 != 0) goto L_0x02cb
            boolean r11 = r9.f2918o
            if (r11 == 0) goto L_0x02cb
            r11 = 0
            r9.f2918o = r11
            r10 = 1
            goto L_0x02e0
        L_0x02cb:
            r11 = 0
            if (r1 == r3) goto L_0x02d4
            boolean r4 = r10.c(r0, r4, r2)
        L_0x02d2:
            r10 = 1
            goto L_0x02d9
        L_0x02d4:
            r10.onDependentViewRemoved(r0, r4, r2)
            r4 = 1
            goto L_0x02d2
        L_0x02d9:
            if (r1 != r10) goto L_0x02e0
            r9.f2918o = r4
            goto L_0x02e0
        L_0x02de:
            r10 = 1
            r11 = 0
        L_0x02e0:
            int r12 = r12 + r10
            r22 = r14
            r9 = 48
            r10 = 80
            r11 = 3
            goto L_0x02a4
        L_0x02e9:
            int r12 = r19 + 1
            r9 = r14
            r14 = r7
            r7 = r9
            r10 = r5
            r9 = r6
            goto L_0x001d
        L_0x02f2:
            r6 = r9
            r5 = r10
            r4 = r13
            r15.setEmpty()
            r4.a(r15)
            r6.setEmpty()
            r4.a(r6)
            r5.setEmpty()
            r4.a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.j(int):void");
    }

    public final boolean k(MotionEvent motionEvent, int i2) {
        int i3;
        MotionEvent motionEvent2 = motionEvent;
        int i4 = i2;
        int actionMasked = motionEvent2.getActionMasked();
        ArrayList arrayList = this.f2889c;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            if (isChildrenDrawingOrderEnabled) {
                i3 = getChildDrawingOrder(childCount, i5);
            } else {
                i3 = i5;
            }
            arrayList.add(getChildAt(i3));
        }
        F.c cVar = f2885w;
        if (cVar != null) {
            Collections.sort(arrayList, cVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent3 = null;
        boolean z2 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
            a aVar = ((b) view.getLayoutParams()).f2905a;
            if (z2 && actionMasked != 0) {
                if (aVar != null) {
                    if (motionEvent3 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent3 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i4 == 0) {
                        aVar.d(this, view, motionEvent3);
                    } else if (i4 == 1) {
                        aVar.k(this, view, motionEvent3);
                    }
                }
            } else if (!z2 && aVar != null) {
                if (i4 == 0) {
                    z2 = aVar.d(this, view, motionEvent2);
                } else if (i4 == 1) {
                    z2 = aVar.k(this, view, motionEvent2);
                }
                if (z2) {
                    this.f2895j = view;
                }
            }
        }
        arrayList.clear();
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00d7, code lost:
        if ((android.view.Gravity.getAbsoluteGravity(r7.h, r10) & r11) == r11) goto L_0x00e4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l() {
        /*
            r13 = this;
            java.util.ArrayList r0 = r13.f2887a
            r0.clear()
            F.d r1 = r13.f2888b
            r1.clear()
            int r2 = r13.getChildCount()
            r3 = 0
            r4 = 0
        L_0x0010:
            s.l r5 = r1.f905b
            if (r4 >= r2) goto L_0x011d
            android.view.View r6 = r13.getChildAt(r4)
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r7 = h(r6)
            int r8 = r7.f2910f
            r9 = -1
            r10 = 0
            if (r8 != r9) goto L_0x0028
            r7.f2915l = r10
            r7.f2914k = r10
            goto L_0x00ab
        L_0x0028:
            android.view.View r8 = r7.f2914k
            if (r8 == 0) goto L_0x0056
            int r8 = r8.getId()
            int r9 = r7.f2910f
            if (r8 == r9) goto L_0x0035
            goto L_0x0056
        L_0x0035:
            android.view.View r8 = r7.f2914k
            android.view.ViewParent r9 = r8.getParent()
        L_0x003b:
            if (r9 == r13) goto L_0x0053
            if (r9 == 0) goto L_0x004e
            if (r9 != r6) goto L_0x0042
            goto L_0x004e
        L_0x0042:
            boolean r11 = r9 instanceof android.view.View
            if (r11 == 0) goto L_0x0049
            r8 = r9
            android.view.View r8 = (android.view.View) r8
        L_0x0049:
            android.view.ViewParent r9 = r9.getParent()
            goto L_0x003b
        L_0x004e:
            r7.f2915l = r10
            r7.f2914k = r10
            goto L_0x0056
        L_0x0053:
            r7.f2915l = r8
            goto L_0x00ab
        L_0x0056:
            int r8 = r7.f2910f
            android.view.View r8 = r13.findViewById(r8)
            r7.f2914k = r8
            if (r8 == 0) goto L_0x00a1
            if (r8 != r13) goto L_0x0075
            boolean r8 = r13.isInEditMode()
            if (r8 == 0) goto L_0x006d
            r7.f2915l = r10
            r7.f2914k = r10
            goto L_0x00ab
        L_0x006d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "View can not be anchored to the the parent CoordinatorLayout"
            r0.<init>(r1)
            throw r0
        L_0x0075:
            android.view.ViewParent r9 = r8.getParent()
        L_0x0079:
            if (r9 == r13) goto L_0x009e
            if (r9 == 0) goto L_0x009e
            if (r9 != r6) goto L_0x0092
            boolean r8 = r13.isInEditMode()
            if (r8 == 0) goto L_0x008a
            r7.f2915l = r10
            r7.f2914k = r10
            goto L_0x00ab
        L_0x008a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Anchor must not be a descendant of the anchored view"
            r0.<init>(r1)
            throw r0
        L_0x0092:
            boolean r11 = r9 instanceof android.view.View
            if (r11 == 0) goto L_0x0099
            r8 = r9
            android.view.View r8 = (android.view.View) r8
        L_0x0099:
            android.view.ViewParent r9 = r9.getParent()
            goto L_0x0079
        L_0x009e:
            r7.f2915l = r8
            goto L_0x00ab
        L_0x00a1:
            boolean r8 = r13.isInEditMode()
            if (r8 == 0) goto L_0x00f7
            r7.f2915l = r10
            r7.f2914k = r10
        L_0x00ab:
            r1.addNode(r6)
            r8 = 0
        L_0x00af:
            if (r8 >= r2) goto L_0x00f3
            if (r8 != r4) goto L_0x00b4
            goto L_0x00f0
        L_0x00b4:
            android.view.View r9 = r13.getChildAt(r8)
            android.view.View r10 = r7.f2915l
            if (r9 == r10) goto L_0x00e4
            java.lang.reflect.Method r10 = S.C0167x0.f1675a
            int r10 = r13.getLayoutDirection()
            android.view.ViewGroup$LayoutParams r11 = r9.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r11
            int r11 = r11.f2911g
            int r11 = android.view.Gravity.getAbsoluteGravity(r11, r10)
            if (r11 == 0) goto L_0x00da
            int r12 = r7.h
            int r10 = android.view.Gravity.getAbsoluteGravity(r12, r10)
            r10 = r10 & r11
            if (r10 != r11) goto L_0x00da
            goto L_0x00e4
        L_0x00da:
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r10 = r7.f2905a
            if (r10 == 0) goto L_0x00f0
            boolean r10 = r10.b(r6, r9)
            if (r10 == 0) goto L_0x00f0
        L_0x00e4:
            boolean r10 = r5.containsKey(r9)
            if (r10 != 0) goto L_0x00ed
            r1.addNode(r9)
        L_0x00ed:
            r1.addEdge(r9, r6)
        L_0x00f0:
            int r8 = r8 + 1
            goto L_0x00af
        L_0x00f3:
            int r4 = r4 + 1
            goto L_0x0010
        L_0x00f7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find CoordinatorLayout descendant view with id "
            r1.<init>(r2)
            android.content.res.Resources r2 = r13.getResources()
            int r3 = r7.f2910f
            java.lang.String r2 = r2.getResourceName(r3)
            r1.append(r2)
            java.lang.String r2 = " to anchor view "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x011d:
            java.util.ArrayList r2 = r1.f906c
            r2.clear()
            java.util.HashSet r4 = r1.f907d
            r4.clear()
            int r6 = r5.f6861c
        L_0x0129:
            if (r3 >= r6) goto L_0x0135
            java.lang.Object r7 = r5.g(r3)
            r1.a(r7, r2, r4)
            int r3 = r3 + 1
            goto L_0x0129
        L_0x0135:
            r0.addAll(r2)
            java.util.Collections.reverse(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.l():void");
    }

    public final void n(boolean z2) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            a aVar = ((b) childAt.getLayoutParams()).f2905a;
            if (aVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z2) {
                    aVar.d(this, childAt, obtain);
                } else {
                    aVar.k(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            ((b) getChildAt(i3).getLayoutParams()).getClass();
        }
        this.f2895j = null;
        this.f2893g = false;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        n(false);
        if (this.f2898m) {
            if (this.f2897l == null) {
                this.f2897l = new F.b(0, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2897l);
        }
        if (this.f2899n == null) {
            Method method = C0167x0.f1675a;
            if (getFitsSystemWindows()) {
                C0167x0.requestApplyInsets(this);
            }
        }
        this.h = true;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n(false);
        if (this.f2898m && this.f2897l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2897l);
        }
        View view = this.f2896k;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.h = false;
    }

    public void onDraw(Canvas canvas) {
        int i2;
        super.onDraw(canvas);
        if (this.f2900o && this.f2901p != null) {
            Y0 y02 = this.f2899n;
            if (y02 != null) {
                i2 = y02.d();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                this.f2901p.setBounds(0, 0, getWidth(), i2);
                this.f2901p.draw(canvas);
            }
        }
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            n(true);
        }
        boolean k2 = k(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return k2;
        }
        n(true);
        return k2;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        a aVar;
        Method method = C0167x0.f1675a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f2887a;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
            if (view.getVisibility() != 8 && ((aVar = ((b) view.getLayoutParams()).f2905a) == null || !aVar.e(this, view, layoutDirection))) {
                onLayoutChild(view, layoutDirection);
            }
        }
    }

    public void onLayoutChild(View view, int i2) {
        int i3;
        b bVar = (b) view.getLayoutParams();
        View view2 = bVar.f2914k;
        if (view2 != null || bVar.f2910f == -1) {
            f fVar = f2886x;
            if (view2 != null) {
                Rect a3 = a();
                Rect a4 = a();
                try {
                    e.getDescendantRect(this, view2, a3);
                    b bVar2 = (b) view.getLayoutParams();
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    f(i2, a3, a4, bVar2, measuredWidth, measuredHeight);
                    c(bVar2, a4, measuredWidth, measuredHeight);
                    view.layout(a4.left, a4.top, a4.right, a4.bottom);
                    a3.setEmpty();
                    fVar.a(a3);
                    a4.setEmpty();
                    fVar.a(a4);
                } catch (Throwable th) {
                    Throwable th2 = th;
                    a3.setEmpty();
                    fVar.a(a3);
                    a4.setEmpty();
                    fVar.a(a4);
                    throw th2;
                }
            } else {
                int i4 = i2;
                int i5 = bVar.f2909e;
                if (i5 >= 0) {
                    b bVar3 = (b) view.getLayoutParams();
                    int i6 = bVar3.f2907c;
                    if (i6 == 0) {
                        i6 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i6, i4);
                    int i7 = absoluteGravity & 7;
                    int i8 = absoluteGravity & 112;
                    int width = getWidth();
                    int height = getHeight();
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    if (i4 == 1) {
                        i5 = width - i5;
                    }
                    int g2 = g(i5) - measuredWidth2;
                    if (i7 == 1) {
                        g2 += measuredWidth2 / 2;
                    } else if (i7 == 5) {
                        g2 += measuredWidth2;
                    }
                    if (i8 == 16) {
                        i3 = measuredHeight2 / 2;
                    } else if (i8 != 80) {
                        i3 = 0;
                    } else {
                        i3 = measuredHeight2;
                    }
                    int max = Math.max(getPaddingLeft() + bVar3.leftMargin, Math.min(g2, ((width - getPaddingRight()) - measuredWidth2) - bVar3.rightMargin));
                    int max2 = Math.max(getPaddingTop() + bVar3.topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight2) - bVar3.bottomMargin));
                    view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
                    return;
                }
                b bVar4 = (b) view.getLayoutParams();
                Rect a5 = a();
                a5.set(getPaddingLeft() + bVar4.leftMargin, getPaddingTop() + bVar4.topMargin, (getWidth() - getPaddingRight()) - bVar4.rightMargin, (getHeight() - getPaddingBottom()) - bVar4.bottomMargin);
                if (this.f2899n != null) {
                    Method method = C0167x0.f1675a;
                    if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                        a5.left = this.f2899n.b() + a5.left;
                        a5.top = this.f2899n.d() + a5.top;
                        a5.right -= this.f2899n.c();
                        a5.bottom -= this.f2899n.a();
                    }
                }
                Rect a6 = a();
                int i9 = bVar4.f2907c;
                if ((i9 & 7) == 0) {
                    i9 |= 8388611;
                }
                if ((i9 & 112) == 0) {
                    i9 |= 48;
                }
                C0160u.apply(i9, view.getMeasuredWidth(), view.getMeasuredHeight(), a5, a6, i4);
                view.layout(a6.left, a6.top, a6.right, a6.bottom);
                a5.setEmpty();
                fVar.a(a5);
                a6.setEmpty();
                fVar.a(a6);
            }
        } else {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:69:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x018e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r28, int r29) {
        /*
            r27 = this;
            r0 = r27
            r6 = 0
            r7 = 1
            r0.l()
            int r1 = r0.getChildCount()
            r2 = 0
        L_0x000c:
            if (r2 >= r1) goto L_0x002f
            android.view.View r3 = r0.getChildAt(r2)
            F.d r4 = r0.f2888b
            s.l r4 = r4.f905b
            int r5 = r4.f6861c
            r8 = 0
        L_0x0019:
            if (r8 >= r5) goto L_0x002d
            java.lang.Object r9 = r4.j(r8)
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            if (r9 == 0) goto L_0x002b
            boolean r9 = r9.contains(r3)
            if (r9 == 0) goto L_0x002b
            r1 = 1
            goto L_0x0030
        L_0x002b:
            int r8 = r8 + r7
            goto L_0x0019
        L_0x002d:
            int r2 = r2 + r7
            goto L_0x000c
        L_0x002f:
            r1 = 0
        L_0x0030:
            boolean r2 = r0.f2898m
            if (r1 == r2) goto L_0x0064
            if (r1 == 0) goto L_0x0051
            boolean r1 = r0.h
            if (r1 == 0) goto L_0x004e
            F.b r1 = r0.f2897l
            if (r1 != 0) goto L_0x0045
            F.b r1 = new F.b
            r1.<init>(r6, r0)
            r0.f2897l = r1
        L_0x0045:
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            F.b r2 = r0.f2897l
            r1.addOnPreDrawListener(r2)
        L_0x004e:
            r0.f2898m = r7
            goto L_0x0064
        L_0x0051:
            boolean r1 = r0.h
            if (r1 == 0) goto L_0x0062
            F.b r1 = r0.f2897l
            if (r1 == 0) goto L_0x0062
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            F.b r2 = r0.f2897l
            r1.removeOnPreDrawListener(r2)
        L_0x0062:
            r0.f2898m = r6
        L_0x0064:
            int r8 = r0.getPaddingLeft()
            int r1 = r0.getPaddingTop()
            int r9 = r0.getPaddingRight()
            int r2 = r0.getPaddingBottom()
            java.lang.reflect.Method r3 = S.C0167x0.f1675a
            int r10 = r0.getLayoutDirection()
            if (r10 != r7) goto L_0x007e
            r11 = 1
            goto L_0x007f
        L_0x007e:
            r11 = 0
        L_0x007f:
            int r12 = android.view.View.MeasureSpec.getMode(r28)
            int r13 = android.view.View.MeasureSpec.getSize(r28)
            int r14 = android.view.View.MeasureSpec.getMode(r29)
            int r15 = android.view.View.MeasureSpec.getSize(r29)
            int r16 = r8 + r9
            int r17 = r1 + r2
            int r1 = r0.getSuggestedMinimumWidth()
            int r2 = r0.getSuggestedMinimumHeight()
            S.Y0 r3 = r0.f2899n
            if (r3 == 0) goto L_0x00a8
            boolean r3 = r0.getFitsSystemWindows()
            if (r3 == 0) goto L_0x00a8
            r18 = 1
            goto L_0x00aa
        L_0x00a8:
            r18 = 0
        L_0x00aa:
            java.util.ArrayList r3 = r0.f2887a
            int r4 = r3.size()
            r5 = 0
            r7 = 0
            r19 = 1
        L_0x00b4:
            if (r5 >= r4) goto L_0x01e4
            java.lang.Object r20 = r3.get(r5)
            android.view.View r20 = (android.view.View) r20
            int r6 = r20.getVisibility()
            r22 = r1
            r1 = 8
            if (r6 != r1) goto L_0x00d6
            r20 = r3
            r23 = r4
            r21 = r5
            r24 = r9
            r1 = r22
            r25 = 0
            r22 = r8
            goto L_0x01d7
        L_0x00d6:
            android.view.ViewGroup$LayoutParams r1 = r20.getLayoutParams()
            r6 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r6
            int r1 = r6.f2909e
            if (r1 < 0) goto L_0x0124
            if (r12 == 0) goto L_0x0124
            int r1 = r0.g(r1)
            r23 = r1
            int r1 = r6.f2907c
            if (r1 != 0) goto L_0x00f0
            r1 = 8388661(0x800035, float:1.1755018E-38)
        L_0x00f0:
            int r1 = android.view.Gravity.getAbsoluteGravity(r1, r10)
            r1 = r1 & 7
            r24 = r2
            r2 = 3
            if (r1 != r2) goto L_0x00fd
            if (r11 == 0) goto L_0x0102
        L_0x00fd:
            r2 = 5
            if (r1 != r2) goto L_0x0111
            if (r11 == 0) goto L_0x0111
        L_0x0102:
            int r1 = r13 - r9
            int r1 = r1 - r23
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
        L_0x010b:
            r26 = r4
            r4 = r1
            r1 = r26
            goto L_0x0129
        L_0x0111:
            if (r1 != r2) goto L_0x0115
            if (r11 == 0) goto L_0x011a
        L_0x0115:
            r2 = 3
            if (r1 != r2) goto L_0x0122
            if (r11 == 0) goto L_0x0122
        L_0x011a:
            int r1 = r23 - r8
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            goto L_0x010b
        L_0x0122:
            r2 = 0
            goto L_0x0127
        L_0x0124:
            r24 = r2
            goto L_0x0122
        L_0x0127:
            r1 = r4
            r4 = 0
        L_0x0129:
            if (r18 == 0) goto L_0x015c
            boolean r21 = r20.getFitsSystemWindows()
            if (r21 != 0) goto L_0x015c
            S.Y0 r2 = r0.f2899n
            int r2 = r2.b()
            r23 = r1
            S.Y0 r1 = r0.f2899n
            int r1 = r1.c()
            int r1 = r1 + r2
            S.Y0 r2 = r0.f2899n
            int r2 = r2.d()
            r25 = r1
            S.Y0 r1 = r0.f2899n
            int r1 = r1.a()
            int r1 = r1 + r2
            int r2 = r13 - r25
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r12)
            int r1 = r15 - r1
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r14)
            goto L_0x0162
        L_0x015c:
            r23 = r1
            r2 = r28
            r1 = r29
        L_0x0162:
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r0 = r6.f2905a
            if (r0 == 0) goto L_0x018e
            r21 = r3
            r3 = r2
            r2 = r20
            r20 = r21
            r21 = r22
            r22 = r8
            r8 = r21
            r21 = r24
            r24 = r9
            r9 = r21
            r25 = 0
            r21 = r5
            r5 = r1
            r1 = r27
            boolean r0 = r0.f(r1, r2, r3, r4, r5)
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            if (r0 != 0) goto L_0x018b
            goto L_0x01a7
        L_0x018b:
            r0 = r27
            goto L_0x01ad
        L_0x018e:
            r21 = r4
            r4 = r1
            r1 = r20
            r20 = r3
            r3 = r21
            r21 = r22
            r22 = r8
            r8 = r21
            r21 = r24
            r24 = r9
            r9 = r21
            r21 = r5
            r25 = 0
        L_0x01a7:
            r5 = 0
            r0 = r27
            r0.onMeasureChild(r1, r2, r3, r4, r5)
        L_0x01ad:
            int r2 = r1.getMeasuredWidth()
            int r2 = r2 + r16
            int r3 = r6.leftMargin
            int r2 = r2 + r3
            int r3 = r6.rightMargin
            int r2 = r2 + r3
            int r2 = java.lang.Math.max(r8, r2)
            int r3 = r1.getMeasuredHeight()
            int r3 = r3 + r17
            int r4 = r6.topMargin
            int r3 = r3 + r4
            int r4 = r6.bottomMargin
            int r3 = r3 + r4
            int r3 = java.lang.Math.max(r9, r3)
            int r1 = r1.getMeasuredState()
            int r7 = android.view.View.combineMeasuredStates(r7, r1)
            r1 = r2
            r2 = r3
        L_0x01d7:
            int r5 = r21 + 1
            r3 = r20
            r8 = r22
            r4 = r23
            r9 = r24
            r6 = 0
            goto L_0x00b4
        L_0x01e4:
            r8 = r1
            r9 = r2
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 & r7
            r2 = r28
            int r1 = android.view.View.resolveSizeAndState(r8, r2, r1)
            int r2 = r7 << 16
            r3 = r29
            int r2 = android.view.View.resolveSizeAndState(r9, r3, r2)
            r0.setMeasuredDimension(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    public void onMeasureChild(View view, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                b bVar = (b) childAt.getLayoutParams();
                if (bVar.a(0)) {
                    a aVar = bVar.f2905a;
                }
            }
        }
        return false;
    }

    public final boolean onNestedPreFling(View view, float f2, float f3) {
        a aVar;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                b bVar = (b) childAt.getLayoutParams();
                if (bVar.a(0) && (aVar = bVar.f2905a) != null) {
                    z2 |= aVar.g(view);
                }
            }
        }
        return z2;
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        onNestedPreScroll(view, i2, i3, iArr, 0);
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        onNestedScroll(view, i2, i3, i4, i5, 0);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2) {
        onNestedScrollAccepted(view, view2, i2, 0);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f2075a);
        SparseArray sparseArray = cVar.f2921c;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            a aVar = h(childAt).f2905a;
            if (!(id == -1 || aVar == null || (parcelable2 = (Parcelable) sparseArray.get(id)) == null)) {
                aVar.onRestoreInstanceState(this, childAt, parcelable2);
            }
        }
    }

    public final Parcelable onSaveInstanceState() {
        Parcelable i2;
        c cVar = new c(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            a aVar = ((b) childAt.getLayoutParams()).f2905a;
            if (!(id == -1 || aVar == null || (i2 = aVar.i(childAt)) == null)) {
                sparseArray.append(id, i2);
            }
        }
        cVar.f2921c = sparseArray;
        return cVar;
    }

    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return b(view, view2, i2, 0);
    }

    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r3 != false) goto L_0x0018;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0053 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f2895j
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            boolean r3 = r0.k(r1, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            r6 = 0
            goto L_0x002a
        L_0x0017:
            r3 = 0
        L_0x0018:
            android.view.View r6 = r0.f2895j
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r6 = r6.f2905a
            if (r6 == 0) goto L_0x0015
            android.view.View r7 = r0.f2895j
            boolean r6 = r6.k(r0, r7, r1)
        L_0x002a:
            android.view.View r7 = r0.f2895j
            r8 = 0
            if (r7 != 0) goto L_0x0035
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L_0x0048
        L_0x0035:
            if (r3 == 0) goto L_0x0048
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L_0x0048:
            if (r8 == 0) goto L_0x004d
            r8.recycle()
        L_0x004d:
            if (r2 == r4) goto L_0x0054
            r1 = 3
            if (r2 != r1) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            return r6
        L_0x0054:
            r0.n(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void q() {
        Method method = C0167x0.f1675a;
        if (getFitsSystemWindows()) {
            if (this.f2903r == null) {
                this.f2903r = new q(1, this);
            }
            C0167x0.setOnApplyWindowInsetsListener(this, this.f2903r);
            setSystemUiVisibility(1280);
            return;
        }
        C0167x0.setOnApplyWindowInsetsListener(this, (S) null);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        a aVar = ((b) view.getLayoutParams()).f2905a;
        if (aVar == null || !aVar.h(this, view, rect, z2)) {
            return super.requestChildRectangleOnScreen(view, rect, z2);
        }
        return true;
    }

    public void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (z2 && !this.f2893g) {
            n(false);
            this.f2893g = true;
        }
    }

    public void setFitsSystemWindows(boolean z2) {
        super.setFitsSystemWindows(z2);
        q();
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f2902q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        boolean z2;
        Drawable drawable2 = this.f2901p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f2901p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f2901p.setState(getDrawableState());
                }
                Drawable drawable4 = this.f2901p;
                Method method = C0167x0.f1675a;
                L.c.b(drawable4, getLayoutDirection());
                Drawable drawable5 = this.f2901p;
                if (getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                drawable5.setVisible(z2, false);
                this.f2901p.setCallback(this);
            }
            C0167x0.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarBackgroundColor(int i2) {
        setStatusBarBackground(new ColorDrawable(i2));
    }

    public void setStatusBarBackgroundResource(int i2) {
        Drawable drawable;
        if (i2 != 0) {
            drawable = I.a.b(getContext(), i2);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    public void setVisibility(int i2) {
        boolean z2;
        super.setVisibility(i2);
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Drawable drawable = this.f2901p;
        if (drawable != null && drawable.isVisible() != z2) {
            this.f2901p.setVisible(z2, false);
        }
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f2901p) {
            return true;
        }
        return false;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof b) {
            return new b((b) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new b(layoutParams);
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        a aVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                b bVar = (b) childAt.getLayoutParams();
                int i8 = i4;
                if (bVar.a(i8) && (aVar = bVar.f2905a) != null) {
                    int[] iArr2 = this.f2891e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    aVar.onNestedPreScroll(this, childAt, view, i2, i3, iArr2, i8);
                    int[] iArr3 = this.f2891e;
                    if (i2 > 0) {
                        min = Math.max(i5, iArr3[0]);
                    } else {
                        min = Math.min(i5, iArr3[0]);
                    }
                    i5 = min;
                    if (i3 > 0) {
                        min2 = Math.max(i6, iArr3[1]);
                    } else {
                        min2 = Math.min(i6, iArr3[1]);
                    }
                    i6 = min2;
                    z2 = true;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
        if (z2) {
            j(1);
        }
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        onNestedScroll(view, i2, i3, i4, i5, 0, this.f2892f);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        int i4;
        int i5;
        View view3;
        View view4;
        a aVar;
        this.f2904s.onNestedScrollAccepted(view, view2, i2, i3);
        this.f2896k = view2;
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = getChildAt(i6);
            b bVar = (b) childAt.getLayoutParams();
            if (bVar.a(i3) && (aVar = bVar.f2905a) != null) {
                view4 = view;
                view3 = view2;
                i5 = i2;
                i4 = i3;
                aVar.onNestedScrollAccepted(this, childAt, view4, view3, i5, i4);
            } else {
                view4 = view;
                view3 = view2;
                i5 = i2;
                i4 = i3;
            }
            i6++;
            view = view4;
            view2 = view3;
            i2 = i5;
            i3 = i4;
        }
    }

    public void onStopNestedScroll(View view, int i2) {
        this.f2904s.onStopNestedScroll(view, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            b bVar = (b) childAt.getLayoutParams();
            if (bVar.a(i2)) {
                a aVar = bVar.f2905a;
                if (aVar != null) {
                    aVar.onStopNestedScroll(this, childAt, view, i2);
                }
                if (i2 == 0) {
                    bVar.f2916m = false;
                } else if (i2 == 1) {
                    bVar.f2917n = false;
                }
                bVar.f2918o = false;
            }
        }
        this.f2896k = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CoordinatorLayout(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            r0 = 1
            r8.<init>(r9, r10, r11)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r8.f2887a = r1
            F.d r1 = new F.d
            r1.<init>()
            r8.f2888b = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r8.f2889c = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r8.f2890d = r1
            r1 = 2
            int[] r2 = new int[r1]
            r8.f2891e = r2
            int[] r1 = new int[r1]
            r8.f2892f = r1
            S.Q r1 = new S.Q
            r1.<init>(r8)
            r8.f2904s = r1
            int[] r4 = E.a.f805a
            r1 = 0
            if (r11 != 0) goto L_0x003e
            r2 = 2131821675(0x7f11046b, float:1.92761E38)
            android.content.res.TypedArray r2 = r9.obtainStyledAttributes(r10, r4, r1, r2)
        L_0x003c:
            r6 = r2
            goto L_0x0043
        L_0x003e:
            android.content.res.TypedArray r2 = r9.obtainStyledAttributes(r10, r4, r11, r1)
            goto L_0x003c
        L_0x0043:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 < r3) goto L_0x004e
            if (r11 != 0) goto L_0x0051
            r8.saveAttributeDataForStyleable(r9, r4, r10, r6, 0, 2131821675)
        L_0x004e:
            r2 = r8
            r3 = r9
            goto L_0x0058
        L_0x0051:
            r2 = r8
            r3 = r9
            r5 = r10
            r7 = r11
            r2.saveAttributeDataForStyleable(r3, r4, r5, r6, r7, 0)
        L_0x0058:
            int r9 = r6.getResourceId(r1, r1)
            if (r9 == 0) goto L_0x007d
            android.content.res.Resources r10 = r3.getResources()
            int[] r9 = r10.getIntArray(r9)
            r2.f2894i = r9
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            float r10 = r10.density
            int r9 = r9.length
        L_0x006f:
            if (r1 >= r9) goto L_0x007d
            int[] r11 = r2.f2894i
            r3 = r11[r1]
            float r3 = (float) r3
            float r3 = r3 * r10
            int r3 = (int) r3
            r11[r1] = r3
            int r1 = r1 + r0
            goto L_0x006f
        L_0x007d:
            android.graphics.drawable.Drawable r9 = r6.getDrawable(r0)
            r2.f2901p = r9
            r6.recycle()
            r8.q()
            F.a r9 = new F.a
            r9.<init>(r8)
            super.setOnHierarchyChangeListener(r9)
            java.lang.reflect.Method r9 = S.C0167x0.f1675a
            int r9 = r8.getImportantForAccessibility()
            if (r9 != 0) goto L_0x009c
            S.C0167x0.setImportantForAccessibility(r8, r0)
        L_0x009c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        a aVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z2 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                b bVar = (b) childAt.getLayoutParams();
                int i10 = i6;
                if (bVar.a(i10) && (aVar = bVar.f2905a) != null) {
                    int[] iArr2 = this.f2891e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    aVar.onNestedScroll(this, childAt, view, i2, i3, i4, i5, i10, iArr2);
                    int[] iArr3 = this.f2891e;
                    if (i4 > 0) {
                        min = Math.max(i7, iArr3[0]);
                    } else {
                        min = Math.min(i7, iArr3[0]);
                    }
                    i7 = min;
                    if (i5 > 0) {
                        min2 = Math.max(i8, iArr3[1]);
                    } else {
                        min2 = Math.min(i8, iArr3[1]);
                    }
                    i8 = min2;
                    z2 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i7;
        iArr[1] = iArr[1] + i8;
        if (z2) {
            j(1);
        }
    }

    public static class c extends C0213b {
        public static final Parcelable.Creator<c> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public SparseArray f2921c;

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f2921c = new SparseArray(readInt);
            for (int i2 = 0; i2 < readInt; i2++) {
                this.f2921c.append(iArr[i2], readParcelableArray[i2]);
            }
        }

        public void writeToParcel(Parcel parcel, int i2) {
            int i3;
            super.writeToParcel(parcel, i2);
            SparseArray sparseArray = this.f2921c;
            if (sparseArray != null) {
                i3 = sparseArray.size();
            } else {
                i3 = 0;
            }
            parcel.writeInt(i3);
            int[] iArr = new int[i3];
            Parcelable[] parcelableArr = new Parcelable[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = this.f2921c.keyAt(i4);
                parcelableArr[i4] = (Parcelable) this.f2921c.valueAt(i4);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i2);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public a f2905a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2906b = false;

        /* renamed from: c  reason: collision with root package name */
        public final int f2907c = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f2908d = 0;

        /* renamed from: e  reason: collision with root package name */
        public final int f2909e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f2910f = -1;

        /* renamed from: g  reason: collision with root package name */
        public final int f2911g = 0;
        public int h = 0;

        /* renamed from: i  reason: collision with root package name */
        public int f2912i;

        /* renamed from: j  reason: collision with root package name */
        public int f2913j;

        /* renamed from: k  reason: collision with root package name */
        public View f2914k;

        /* renamed from: l  reason: collision with root package name */
        public View f2915l;

        /* renamed from: m  reason: collision with root package name */
        public boolean f2916m;

        /* renamed from: n  reason: collision with root package name */
        public boolean f2917n;

        /* renamed from: o  reason: collision with root package name */
        public boolean f2918o;

        /* renamed from: p  reason: collision with root package name */
        public final Rect f2919p = new Rect();

        /* renamed from: q  reason: collision with root package name */
        public Object f2920q;

        public b(int i2, int i3) {
            super(i2, i3);
        }

        public final boolean a(int i2) {
            if (i2 == 0) {
                return this.f2916m;
            }
            if (i2 != 1) {
                return false;
            }
            return this.f2917n;
        }

        public void setAnchorId(int i2) {
            this.f2915l = null;
            this.f2914k = null;
            this.f2910f = i2;
        }

        public void setBehavior(a aVar) {
            a aVar2 = this.f2905a;
            if (aVar2 != aVar) {
                if (aVar2 != null) {
                    aVar2.onDetachedFromLayoutParams();
                }
                this.f2905a = aVar;
                this.f2906b = true;
                if (aVar != null) {
                    aVar.onAttachedToLayoutParams(this);
                }
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            a aVar;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E.a.f806b);
            this.f2907c = obtainStyledAttributes.getInteger(0, 0);
            this.f2910f = obtainStyledAttributes.getResourceId(1, -1);
            this.f2908d = obtainStyledAttributes.getInteger(2, 0);
            this.f2909e = obtainStyledAttributes.getInteger(6, -1);
            this.f2911g = obtainStyledAttributes.getInt(5, 0);
            this.h = obtainStyledAttributes.getInt(4, 0);
            boolean hasValue = obtainStyledAttributes.hasValue(3);
            this.f2906b = hasValue;
            if (hasValue) {
                String string = obtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.f2882t;
                if (TextUtils.isEmpty(string)) {
                    aVar = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.f2882t;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal threadLocal = CoordinatorLayout.f2884v;
                        Map map = (Map) threadLocal.get();
                        if (map == null) {
                            map = new HashMap();
                            threadLocal.set(map);
                        }
                        Constructor<?> constructor = (Constructor) map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f2883u);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        aVar = (a) constructor.newInstance(new Object[]{context, attributeSet});
                    } catch (Exception e2) {
                        throw new RuntimeException("Could not inflate Behavior subclass " + string, e2);
                    }
                }
                this.f2905a = aVar;
            }
            obtainStyledAttributes.recycle();
            a aVar2 = this.f2905a;
            if (aVar2 != null) {
                aVar2.onAttachedToLayoutParams(this);
            }
        }

        public b(b bVar) {
            super(bVar);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }
}
