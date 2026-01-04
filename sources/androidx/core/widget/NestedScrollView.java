package androidx.core.widget;

import S.C0123b;
import S.C0149o;
import S.C0167x0;
import S.K;
import S.M;
import S.O;
import S.Q;
import Y.j;
import Y.k;
import Y.o;
import Y.p;
import Y.q;
import Y.r;
import Y.t;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;

public class NestedScrollView extends FrameLayout implements O, K {

    /* renamed from: C  reason: collision with root package name */
    public static final float f2938C = ((float) (Math.log(0.78d) / Math.log(0.9d)));

    /* renamed from: D  reason: collision with root package name */
    public static final o f2939D = new C0123b();

    /* renamed from: E  reason: collision with root package name */
    public static final int[] f2940E = {16843130};

    /* renamed from: A  reason: collision with root package name */
    public r f2941A;

    /* renamed from: B  reason: collision with root package name */
    public final C0149o f2942B;

    /* renamed from: a  reason: collision with root package name */
    public final float f2943a;

    /* renamed from: b  reason: collision with root package name */
    public long f2944b;

    /* renamed from: c  reason: collision with root package name */
    public final Rect f2945c;

    /* renamed from: d  reason: collision with root package name */
    public final OverScroller f2946d;

    /* renamed from: e  reason: collision with root package name */
    public final EdgeEffect f2947e;

    /* renamed from: f  reason: collision with root package name */
    public final EdgeEffect f2948f;

    /* renamed from: g  reason: collision with root package name */
    public int f2949g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2950i;

    /* renamed from: j  reason: collision with root package name */
    public View f2951j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2952k;

    /* renamed from: l  reason: collision with root package name */
    public VelocityTracker f2953l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2954m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2955n;

    /* renamed from: o  reason: collision with root package name */
    public final int f2956o;

    /* renamed from: p  reason: collision with root package name */
    public final int f2957p;

    /* renamed from: q  reason: collision with root package name */
    public final int f2958q;

    /* renamed from: r  reason: collision with root package name */
    public int f2959r;

    /* renamed from: s  reason: collision with root package name */
    public final int[] f2960s;

    /* renamed from: t  reason: collision with root package name */
    public final int[] f2961t;

    /* renamed from: u  reason: collision with root package name */
    public int f2962u;

    /* renamed from: v  reason: collision with root package name */
    public int f2963v;

    /* renamed from: w  reason: collision with root package name */
    public t f2964w;

    /* renamed from: x  reason: collision with root package name */
    public final Q f2965x;

    /* renamed from: y  reason: collision with root package name */
    public final M f2966y;

    /* renamed from: z  reason: collision with root package name */
    public float f2967z;

    public NestedScrollView(Context context) {
        this(context, (AttributeSet) null);
    }

    public static boolean g(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup) || !g((View) parent, nestedScrollView)) {
            return false;
        }
        return true;
    }

    public final boolean a(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return this.f2966y.d(i2, i3, i4, i5, iArr, i6, (int[]) null);
    }

    public void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final boolean b(View view, View view2, int i2, int i3) {
        return (i2 & 2) != 0;
    }

    public final boolean c(int i2) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i2);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !h(findNextFocus, maxScrollAmount, getHeight())) {
            if (i2 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i2 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i2 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            n(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f2945c;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            n(d(rect), 0, 1, true);
            findNextFocus.requestFocus(i2);
        }
        if (findFocus != null && findFocus.isFocused() && !h(findFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void computeScroll() {
        /*
            r16 = this;
            r0 = r16
            android.widget.OverScroller r1 = r0.f2946d
            boolean r1 = r1.isFinished()
            if (r1 == 0) goto L_0x000b
            return
        L_0x000b:
            android.widget.OverScroller r1 = r0.f2946d
            r1.computeScrollOffset()
            android.widget.OverScroller r1 = r0.f2946d
            int r1 = r1.getCurrY()
            int r2 = r0.f2963v
            int r2 = r1 - r2
            int r3 = r0.getHeight()
            android.widget.EdgeEffect r8 = r0.f2948f
            android.widget.EdgeEffect r9 = r0.f2947e
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 0
            r6 = 1082130432(0x40800000, float:4.0)
            if (r2 <= 0) goto L_0x004c
            float r7 = Y.k.a(r9)
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x004c
            int r5 = -r2
            float r5 = (float) r5
            float r5 = r5 * r6
            float r7 = (float) r3
            float r5 = r5 / r7
            int r3 = -r3
            float r3 = (float) r3
            float r3 = r3 / r6
            float r4 = Y.k.b(r9, r5, r4)
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            if (r3 == r2) goto L_0x0049
            r9.finish()
        L_0x0049:
            int r2 = r2 - r3
        L_0x004a:
            r12 = r2
            goto L_0x006c
        L_0x004c:
            if (r2 >= 0) goto L_0x004a
            float r7 = Y.k.a(r8)
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x004a
            float r5 = (float) r2
            float r5 = r5 * r6
            float r3 = (float) r3
            float r5 = r5 / r3
            float r3 = r3 / r6
            float r4 = Y.k.b(r8, r5, r4)
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            if (r3 == r2) goto L_0x0049
            r8.finish()
            goto L_0x0049
        L_0x006c:
            r0.f2963v = r1
            int[] r7 = r0.f2961t
            r1 = 1
            r2 = 0
            r7[r1] = r2
            r14 = 0
            S.M r10 = r0.f2966y
            r11 = 0
            r15 = 1
            r13 = r7
            r10.c(r11, r12, r13, r14, r15)
            r3 = r7[r1]
            int r12 = r12 - r3
            int r10 = r0.getScrollRange()
            if (r12 == 0) goto L_0x00aa
            int r3 = r0.getScrollY()
            int r4 = r0.getScrollX()
            r0.k(r12, r4, r3, r10)
            int r4 = r0.getScrollY()
            int r4 = r4 - r3
            int r12 = r12 - r4
            r7[r1] = r2
            r2 = 1
            r1 = 0
            r3 = 0
            int[] r5 = r0.f2960s
            r6 = 1
            r2 = r4
            r4 = r12
            r11 = 1
            r0.dispatchNestedScroll(r1, r2, r3, r4, r5, r6, r7)
            r1 = r7[r11]
            int r12 = r4 - r1
            goto L_0x00ab
        L_0x00aa:
            r11 = 1
        L_0x00ab:
            if (r12 == 0) goto L_0x00e2
            int r1 = r0.getOverScrollMode()
            if (r1 == 0) goto L_0x00b7
            if (r1 != r11) goto L_0x00da
            if (r10 <= 0) goto L_0x00da
        L_0x00b7:
            if (r12 >= 0) goto L_0x00ca
            boolean r1 = r9.isFinished()
            if (r1 == 0) goto L_0x00da
            android.widget.OverScroller r1 = r0.f2946d
            float r1 = r1.getCurrVelocity()
            int r1 = (int) r1
            r9.onAbsorb(r1)
            goto L_0x00da
        L_0x00ca:
            boolean r1 = r8.isFinished()
            if (r1 == 0) goto L_0x00da
            android.widget.OverScroller r1 = r0.f2946d
            float r1 = r1.getCurrVelocity()
            int r1 = (int) r1
            r8.onAbsorb(r1)
        L_0x00da:
            android.widget.OverScroller r1 = r0.f2946d
            r1.abortAnimation()
            r0.stopNestedScroll(r11)
        L_0x00e2:
            android.widget.OverScroller r1 = r0.f2946d
            boolean r1 = r1.isFinished()
            if (r1 != 0) goto L_0x00ee
            r0.postInvalidateOnAnimation()
            return
        L_0x00ee:
            r0.stopNestedScroll(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY > max) {
            return (scrollY - max) + bottom;
        }
        return bottom;
    }

    public final int d(Rect rect) {
        int i2;
        int i3;
        int i4;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i2 = i5 - verticalFadingEdgeLength;
        } else {
            i2 = i5;
        }
        int i6 = rect.bottom;
        if (i6 > i2 && rect.top > scrollY) {
            if (rect.height() > height) {
                i4 = rect.top - scrollY;
            } else {
                i4 = rect.bottom - i2;
            }
            return Math.min(i4, (childAt.getBottom() + layoutParams.bottomMargin) - i5);
        } else if (rect.top >= scrollY || i6 >= i2) {
            return 0;
        } else {
            if (rect.height() > height) {
                i3 = 0 - (i2 - rect.bottom);
            } else {
                i3 = 0 - (scrollY - rect.top);
            }
            return Math.max(i3, -getScrollY());
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent) || e(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return this.f2966y.a(f2, f3, z2);
    }

    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return this.f2966y.b(f2, f3);
    }

    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.f2966y.c(i2, i3, iArr, iArr2, 0);
    }

    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.f2966y.d(i2, i3, i4, i5, iArr, 0, (int[]) null);
    }

    public void draw(Canvas canvas) {
        int i2;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f2947e;
        int i3 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (p.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                i2 = getPaddingLeft();
            } else {
                i2 = 0;
            }
            if (p.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate((float) i2, (float) min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f2948f;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (p.a(this)) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i3 = getPaddingLeft();
            }
            if (p.a(this)) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate((float) (i3 - width2), (float) max);
            canvas.rotate(180.0f, (float) width2, 0.0f);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    public final boolean e(KeyEvent keyEvent) {
        this.f2945c.setEmpty();
        int i2 = 130;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode != 19) {
                        if (keyCode != 20) {
                            if (keyCode == 62) {
                                if (keyEvent.isShiftPressed()) {
                                    i2 = 33;
                                }
                                l(i2);
                                return false;
                            } else if (keyCode == 92) {
                                return f(33);
                            } else {
                                if (keyCode == 93) {
                                    return f(130);
                                }
                                if (keyCode == 122) {
                                    l(33);
                                    return false;
                                } else if (keyCode == 123) {
                                    l(130);
                                    return false;
                                }
                            }
                        } else if (keyEvent.isAltPressed()) {
                            return f(130);
                        } else {
                            return c(130);
                        }
                    } else if (keyEvent.isAltPressed()) {
                        return f(33);
                    } else {
                        return c(33);
                    }
                }
                return false;
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            if (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean f(int i2) {
        boolean z2;
        int childCount;
        if (i2 == 130) {
            z2 = true;
        } else {
            z2 = false;
        }
        int height = getHeight();
        Rect rect = this.f2945c;
        rect.top = 0;
        rect.bottom = height;
        if (z2 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m(i2, rect.top, rect.bottom);
    }

    public void fling(int i2) {
        if (getChildCount() > 0) {
            this.f2946d.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.f2966y.g(2, 1);
            this.f2963v = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return ((float) bottom) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getHeight()) * 0.5f);
    }

    public int getNestedScrollAxes() {
        Q q2 = this.f2965x;
        return q2.f1560b | q2.f1559a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return ((float) scrollY) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f2967z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f2967z = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f2967z;
    }

    public final boolean h(View view, int i2, int i3) {
        Rect rect = this.f2945c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.bottom + i2 < getScrollY() || rect.top - i2 > getScrollY() + i3) {
            return false;
        }
        return true;
    }

    public final boolean hasNestedScrollingParent() {
        return this.f2966y.f(0);
    }

    public final void i(int[] iArr, int i2, int i3) {
        int scrollY = getScrollY();
        scrollBy(0, i2);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f2966y.dispatchNestedScroll(0, scrollY2, 0, i2 - scrollY2, (int[]) null, i3, iArr);
    }

    public final boolean isNestedScrollingEnabled() {
        return this.f2966y.f1545d;
    }

    public final void j(MotionEvent motionEvent) {
        int i2;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2959r) {
            if (actionIndex == 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            this.f2949g = (int) motionEvent.getY(i2);
            this.f2959r = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.f2953l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean k(int i2, int i3, int i4, int i5) {
        boolean z2;
        int i6;
        boolean z3;
        int i7;
        int overScrollMode = getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i8 = i4 + i2;
        if (i3 <= 0 && i3 >= 0) {
            i6 = i3;
            z2 = false;
        } else {
            z2 = true;
            i6 = 0;
        }
        if (i8 > i5) {
            i7 = i5;
            z3 = true;
        } else if (i8 < 0) {
            z3 = true;
            i7 = 0;
        } else {
            i7 = i8;
            z3 = false;
        }
        if (z3 && !this.f2966y.f(1)) {
            this.f2946d.springBack(i6, i7, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i6, i7);
        if (z2 || z3) {
            return true;
        }
        return false;
    }

    public final void l(int i2) {
        boolean z2;
        if (i2 == 130) {
            z2 = true;
        } else {
            z2 = false;
        }
        int height = getHeight();
        Rect rect = this.f2945c;
        if (z2) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i3 = rect.top;
        int i4 = height + i3;
        rect.bottom = i4;
        m(i2, i3, i4);
    }

    public final boolean m(int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = height + scrollY;
        if (i6 == 33) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z6 = false;
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = focusables.get(i10);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i7 < bottom && top < i8) {
                if (i7 >= top || bottom >= i8) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (view == null) {
                    view = view2;
                    z6 = z4;
                } else {
                    if ((!z2 || top >= view.getTop()) && (z2 || bottom <= view.getBottom())) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z6) {
                        if (z4) {
                            if (!z5) {
                            }
                        }
                    } else if (z4) {
                        view = view2;
                        z6 = true;
                    } else if (!z5) {
                    }
                    view = view2;
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i7 < scrollY || i8 > i9) {
            if (z2) {
                i5 = i7 - scrollY;
            } else {
                i5 = i8 - i9;
            }
            n(i5, 0, 1, true);
            z3 = true;
        } else {
            z3 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i6);
        }
        return z3;
    }

    public final void measureChild(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public final void measureChildWithMargins(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final int n(int i2, int i3, int i4, boolean z2) {
        int i5;
        int i6;
        boolean z3;
        boolean z4;
        VelocityTracker velocityTracker;
        int i7 = i3;
        int i8 = i4;
        M m2 = this.f2966y;
        if (i8 == 1) {
            m2.g(2, i8);
        }
        boolean c3 = this.f2966y.c(0, i2, this.f2961t, this.f2960s, i8);
        boolean z5 = false;
        int[] iArr = this.f2961t;
        int[] iArr2 = this.f2960s;
        if (c3) {
            i6 = i2 - iArr[1];
            i5 = iArr2[1];
        } else {
            i6 = i2;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        if ((overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!k(i6, 0, scrollY, scrollRange) || m2.f(i8)) {
            z4 = false;
        } else {
            z4 = true;
        }
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        int[] iArr3 = iArr;
        dispatchNestedScroll(0, scrollY2, 0, i6 - scrollY2, this.f2960s, i8, iArr3);
        int i9 = i5 + iArr2[1];
        int i10 = i6 - iArr3[1];
        int i11 = scrollY + i10;
        EdgeEffect edgeEffect = this.f2948f;
        EdgeEffect edgeEffect2 = this.f2947e;
        if (i11 < 0) {
            if (z3) {
                k.b(edgeEffect2, ((float) (-i10)) / ((float) getHeight()), ((float) i7) / ((float) getWidth()));
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i11 > scrollRange && z3) {
            k.b(edgeEffect, ((float) i10) / ((float) getHeight()), 1.0f - (((float) i7) / ((float) getWidth())));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (!edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            z5 = z4;
        }
        if (z5 && i8 == 0 && (velocityTracker = this.f2953l) != null) {
            velocityTracker.clear();
        }
        if (i8 == 1) {
            stopNestedScroll(i8);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i9;
    }

    public final boolean o(EdgeEffect edgeEffect, int i2) {
        if (i2 > 0) {
            return true;
        }
        float a3 = k.a(edgeEffect) * ((float) getHeight());
        float f2 = this.f2943a * 0.015f;
        double log = Math.log((double) ((((float) Math.abs(-i2)) * 0.35f) / f2));
        double d3 = (double) f2938C;
        if (((float) (Math.exp((d3 / (d3 - 1.0d)) * log) * ((double) f2))) < a3) {
            return true;
        }
        return false;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2950i = false;
    }

    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z2;
        int i2;
        float f2;
        int i3;
        boolean z3 = false;
        if (motionEvent.getAction() == 8 && !this.f2952k) {
            if ((motionEvent.getSource() & 2) == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i3 = 9;
                f2 = motionEvent.getAxisValue(9);
                i2 = (int) motionEvent.getX();
            } else if ((motionEvent.getSource() & 4194304) == 4194304) {
                i3 = 26;
                float axisValue = motionEvent.getAxisValue(26);
                i2 = getWidth() / 2;
                f2 = axisValue;
            } else {
                i3 = 0;
                f2 = 0.0f;
                i2 = 0;
            }
            if (f2 != 0.0f) {
                int verticalScrollFactorCompat = (int) (getVerticalScrollFactorCompat() * f2);
                if ((motionEvent.getSource() & 8194) == 8194) {
                    z3 = true;
                }
                n(-verticalScrollFactorCompat, i2, 1, z3);
                if (i3 != 0) {
                    this.f2942B.onMotionEvent(motionEvent, i3);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action == 2 && this.f2952k) {
            return true;
        }
        int i2 = action & 255;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    int i3 = this.f2959r;
                    if (i3 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i3);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i3 + " in onInterceptTouchEvent");
                        } else {
                            int y2 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y2 - this.f2949g) > this.f2956o && (2 & getNestedScrollAxes()) == 0) {
                                this.f2952k = true;
                                this.f2949g = y2;
                                if (this.f2953l == null) {
                                    this.f2953l = VelocityTracker.obtain();
                                }
                                this.f2953l.addMovement(motionEvent);
                                this.f2962u = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i2 != 3) {
                    if (i2 == 6) {
                        j(motionEvent);
                    }
                }
            }
            this.f2952k = false;
            this.f2959r = -1;
            VelocityTracker velocityTracker = this.f2953l;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2953l = null;
            }
            if (this.f2946d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll(0);
        } else {
            int y3 = (int) motionEvent.getY();
            int x2 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y3 >= childAt.getTop() - scrollY && y3 < childAt.getBottom() - scrollY && x2 >= childAt.getLeft() && x2 < childAt.getRight()) {
                    this.f2949g = y3;
                    this.f2959r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f2953l;
                    if (velocityTracker2 == null) {
                        this.f2953l = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f2953l.addMovement(motionEvent);
                    this.f2946d.computeScrollOffset();
                    if (!q(motionEvent) && this.f2946d.isFinished()) {
                        z2 = false;
                    }
                    this.f2952k = z2;
                    this.f2966y.g(2, 0);
                }
            }
            if (!q(motionEvent) && this.f2946d.isFinished()) {
                z2 = false;
            }
            this.f2952k = z2;
            VelocityTracker velocityTracker3 = this.f2953l;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f2953l = null;
            }
        }
        return this.f2952k;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        super.onLayout(z2, i2, i3, i4, i5);
        int i7 = 0;
        this.h = false;
        View view = this.f2951j;
        if (view != null && g(view, this)) {
            View view2 = this.f2951j;
            Rect rect = this.f2945c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int d3 = d(rect);
            if (d3 != 0) {
                scrollBy(0, d3);
            }
        }
        this.f2951j = null;
        if (!this.f2950i) {
            if (this.f2964w != null) {
                scrollTo(getScrollX(), this.f2964w.f1910a);
                this.f2964w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i6 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i6 = 0;
            }
            int paddingTop = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i6 && scrollY >= 0) {
                i7 = paddingTop + scrollY > i6 ? i6 - paddingTop : scrollY;
            }
            if (i7 != scrollY) {
                scrollTo(getScrollX(), i7);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f2950i = true;
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f2954m && View.MeasureSpec.getMode(i3) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (z2) {
            return false;
        }
        dispatchNestedFling(0.0f, f3, true);
        fling((int) f3);
        return true;
    }

    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return this.f2966y.b(f2, f3);
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        this.f2966y.c(i2, i3, iArr, (int[]) null, i4);
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        i(iArr, i5, i6);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        this.f2965x.onNestedScrollAccepted(view, view2, i2, i3);
        this.f2966y.g(2, i3);
    }

    public final void onOverScrolled(int i2, int i3, boolean z2, boolean z3) {
        super.scrollTo(i2, i3);
    }

    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        View view;
        if (i2 == 2) {
            i2 = 130;
        } else if (i2 == 1) {
            i2 = 33;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, (View) null, i2);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i2);
        }
        if (view != null && h(view, 0, getHeight())) {
            return view.requestFocus(i2, rect);
        }
        return false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof t)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        t tVar = (t) parcelable;
        super.onRestoreInstanceState(tVar.getSuperState());
        this.f2964w = tVar;
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, Y.t] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1910a = getScrollY();
        return baseSavedState;
    }

    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        r rVar = this.f2941A;
        if (rVar != null) {
            rVar.onScrollChange(this, i2, i3, i4, i5);
        }
    }

    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && h(findFocus, 0, i5)) {
            Rect rect = this.f2945c;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            int d3 = d(rect);
            if (d3 == 0) {
                return;
            }
            if (this.f2955n) {
                smoothScrollBy(0, d3);
            } else {
                scrollBy(0, d3);
            }
        }
    }

    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return b(view, view2, i2, 0);
    }

    public void onStopNestedScroll(View view, int i2) {
        this.f2965x.onStopNestedScroll(view, i2);
        stopNestedScroll(i2);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        MotionEvent motionEvent2 = motionEvent;
        if (this.f2953l == null) {
            this.f2953l = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent2.getActionMasked();
        if (actionMasked == 0) {
            this.f2962u = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent2);
        float f2 = 0.0f;
        obtain.offsetLocation(0.0f, (float) this.f2962u);
        M m2 = this.f2966y;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f2948f;
            EdgeEffect edgeEffect2 = this.f2947e;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f2953l;
                velocityTracker.computeCurrentVelocity(1000, (float) this.f2958q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f2959r);
                if (Math.abs(yVelocity) >= this.f2957p) {
                    if (k.a(edgeEffect2) != 0.0f) {
                        if (o(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            fling(-yVelocity);
                        }
                    } else if (k.a(edgeEffect) != 0.0f) {
                        int i2 = -yVelocity;
                        if (o(edgeEffect, i2)) {
                            edgeEffect.onAbsorb(i2);
                        } else {
                            fling(i2);
                        }
                    } else {
                        int i3 = -yVelocity;
                        float f3 = (float) i3;
                        if (!m2.b(0.0f, f3)) {
                            dispatchNestedFling(0.0f, f3, true);
                            fling(i3);
                        }
                    }
                } else if (this.f2946d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f2959r = -1;
                this.f2952k = false;
                VelocityTracker velocityTracker2 = this.f2953l;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f2953l = null;
                }
                stopNestedScroll(0);
                this.f2947e.onRelease();
                this.f2948f.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent2.findPointerIndex(this.f2959r);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f2959r + " in onTouchEvent");
                } else {
                    int y2 = (int) motionEvent2.getY(findPointerIndex);
                    int i4 = this.f2949g - y2;
                    float x2 = motionEvent2.getX(findPointerIndex) / ((float) getWidth());
                    float height = ((float) i4) / ((float) getHeight());
                    if (k.a(edgeEffect2) != 0.0f) {
                        float f4 = -k.b(edgeEffect2, -height, x2);
                        if (k.a(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f2 = f4;
                    } else if (k.a(edgeEffect) != 0.0f) {
                        float b3 = k.b(edgeEffect, height, 1.0f - x2);
                        if (k.a(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f2 = b3;
                    }
                    int round = Math.round(f2 * ((float) getHeight()));
                    if (round != 0) {
                        invalidate();
                    }
                    int i5 = i4 - round;
                    if (!this.f2952k && Math.abs(i5) > this.f2956o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f2952k = true;
                        i5 = i5 > 0 ? i5 - this.f2956o : i5 + this.f2956o;
                    }
                    if (this.f2952k) {
                        int n2 = n(i5, (int) motionEvent2.getX(findPointerIndex), 0, false);
                        this.f2949g = y2 - n2;
                        this.f2962u += n2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f2952k && getChildCount() > 0 && this.f2946d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f2959r = -1;
                this.f2952k = false;
                VelocityTracker velocityTracker3 = this.f2953l;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f2953l = null;
                }
                stopNestedScroll(0);
                this.f2947e.onRelease();
                this.f2948f.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent2.getActionIndex();
                this.f2949g = (int) motionEvent2.getY(actionIndex);
                this.f2959r = motionEvent2.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                j(motionEvent);
                this.f2949g = (int) motionEvent2.getY(motionEvent2.findPointerIndex(this.f2959r));
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            if (this.f2952k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f2946d.isFinished()) {
                this.f2946d.abortAnimation();
                stopNestedScroll(1);
            }
            int pointerId = motionEvent2.getPointerId(0);
            this.f2949g = (int) motionEvent2.getY();
            this.f2959r = pointerId;
            m2.g(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f2953l;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void p(int i2, int i3, int i4, boolean z2) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f2944b > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f2946d;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i3 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i4);
                if (z2) {
                    this.f2966y.g(2, 1);
                } else {
                    stopNestedScroll(1);
                }
                this.f2963v = getScrollY();
                postInvalidateOnAnimation();
            } else {
                if (!this.f2946d.isFinished()) {
                    this.f2946d.abortAnimation();
                    stopNestedScroll(1);
                }
                scrollBy(i2, i3);
            }
            this.f2944b = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    public final boolean q(MotionEvent motionEvent) {
        boolean z2;
        EdgeEffect edgeEffect = this.f2947e;
        if (k.a(edgeEffect) != 0.0f) {
            k.b(edgeEffect, 0.0f, motionEvent.getX() / ((float) getWidth()));
            z2 = true;
        } else {
            z2 = false;
        }
        EdgeEffect edgeEffect2 = this.f2948f;
        if (k.a(edgeEffect2) == 0.0f) {
            return z2;
        }
        k.b(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    public void requestChildFocus(View view, View view2) {
        if (!this.h) {
            Rect rect = this.f2945c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int d3 = d(rect);
            if (d3 != 0) {
                scrollBy(0, d3);
            }
        } else {
            this.f2951j = view2;
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        boolean z3;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int d3 = d(rect);
        if (d3 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (z2) {
                scrollBy(0, d3);
                return z3;
            }
            smoothScrollBy(0, d3);
        }
        return z3;
    }

    public void requestDisallowInterceptTouchEvent(boolean z2) {
        VelocityTracker velocityTracker;
        if (z2 && (velocityTracker = this.f2953l) != null) {
            velocityTracker.recycle();
            this.f2953l = null;
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public void requestLayout() {
        this.h = true;
        super.requestLayout();
    }

    public void scrollTo(int i2, int i3) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i2 < 0) {
                i2 = 0;
            } else if (width + i2 > width2) {
                i2 = width2 - width;
            }
            if (height >= height2 || i3 < 0) {
                i3 = 0;
            } else if (height + i3 > height2) {
                i3 = height2 - height;
            }
            if (i2 != getScrollX() || i3 != getScrollY()) {
                super.scrollTo(i2, i3);
            }
        }
    }

    public void setFillViewport(boolean z2) {
        if (z2 != this.f2954m) {
            this.f2954m = z2;
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z2) {
        this.f2966y.setNestedScrollingEnabled(z2);
    }

    public void setOnScrollChangeListener(r rVar) {
        this.f2941A = rVar;
    }

    public void setSmoothScrollingEnabled(boolean z2) {
        this.f2955n = z2;
    }

    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void smoothScrollBy(int i2, int i3) {
        p(i2, i3, 250, false);
    }

    public final void smoothScrollTo(int i2, int i3) {
        p(i2 - getScrollX(), i3 - getScrollY(), 250, false);
    }

    public final boolean startNestedScroll(int i2) {
        return this.f2966y.g(i2, 0);
    }

    public void stopNestedScroll(int i2) {
        this.f2966y.stopNestedScroll(i2);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.nestedScrollViewStyle);
    }

    public void dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        this.f2966y.dispatchNestedScroll(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        onNestedPreScroll(view, i2, i3, iArr, 0);
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        i((int[]) null, i5, i6);
    }

    public final void smoothScrollBy(int i2, int i3, int i4) {
        p(i2, i3, i4, false);
    }

    public final void smoothScrollTo(int i2, int i3, int i4) {
        p(i2 - getScrollX(), i3 - getScrollY(), i4, false);
    }

    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        this.f2945c = new Rect();
        this.h = true;
        this.f2950i = false;
        this.f2951j = null;
        this.f2952k = false;
        this.f2955n = true;
        this.f2959r = -1;
        this.f2960s = new int[2];
        this.f2961t = new int[2];
        this.f2942B = new C0149o(getContext(), new q(this));
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            edgeEffect = j.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f2947e = edgeEffect;
        if (i3 >= 31) {
            edgeEffect2 = j.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f2948f = edgeEffect2;
        this.f2943a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f2946d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f2956o = viewConfiguration.getScaledTouchSlop();
        this.f2957p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2958q = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2940E, i2, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f2965x = new Q(this);
        this.f2966y = new M(this);
        setNestedScrollingEnabled(true);
        C0167x0.setAccessibilityDelegate(this, f2939D);
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        i((int[]) null, i5, 0);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2) {
        onNestedScrollAccepted(view, view2, i2, 0);
    }

    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    public void addView(View view, int i2) {
        if (getChildCount() <= 0) {
            super.addView(view, i2);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i2, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
