package b0;

import S.C0167x0;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Arrays;

/* renamed from: b0.i  reason: case insensitive filesystem */
public final class C0347i {

    /* renamed from: w  reason: collision with root package name */
    public static final C0344f f3974w = new C0344f(0);

    /* renamed from: a  reason: collision with root package name */
    public int f3975a;

    /* renamed from: b  reason: collision with root package name */
    public int f3976b;

    /* renamed from: c  reason: collision with root package name */
    public int f3977c = -1;

    /* renamed from: d  reason: collision with root package name */
    public float[] f3978d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f3979e;

    /* renamed from: f  reason: collision with root package name */
    public float[] f3980f;

    /* renamed from: g  reason: collision with root package name */
    public float[] f3981g;
    public int[] h;

    /* renamed from: i  reason: collision with root package name */
    public int[] f3982i;

    /* renamed from: j  reason: collision with root package name */
    public int[] f3983j;

    /* renamed from: k  reason: collision with root package name */
    public int f3984k;

    /* renamed from: l  reason: collision with root package name */
    public VelocityTracker f3985l;

    /* renamed from: m  reason: collision with root package name */
    public final float f3986m;

    /* renamed from: n  reason: collision with root package name */
    public float f3987n;

    /* renamed from: o  reason: collision with root package name */
    public int f3988o;

    /* renamed from: p  reason: collision with root package name */
    public int f3989p;

    /* renamed from: q  reason: collision with root package name */
    public final OverScroller f3990q;

    /* renamed from: r  reason: collision with root package name */
    public final C0346h f3991r;

    /* renamed from: s  reason: collision with root package name */
    public View f3992s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f3993t;

    /* renamed from: u  reason: collision with root package name */
    public final CoordinatorLayout f3994u;

    /* renamed from: v  reason: collision with root package name */
    public final C0345g f3995v = new C0345g(this);

    public C0347i(Context context, CoordinatorLayout coordinatorLayout, C0346h hVar) {
        if (coordinatorLayout == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (hVar != null) {
            this.f3994u = coordinatorLayout;
            this.f3991r = hVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f3988o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f3976b = viewConfiguration.getScaledTouchSlop();
            this.f3986m = (float) viewConfiguration.getScaledMaximumFlingVelocity();
            this.f3987n = (float) viewConfiguration.getScaledMinimumFlingVelocity();
            this.f3990q = new OverScroller(context, f3974w);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    public final boolean a(float f2, float f3, int i2, int i3) {
        float abs = Math.abs(f2);
        float abs2 = Math.abs(f3);
        if ((this.h[i2] & i3) != i3 || (this.f3989p & i3) == 0 || (this.f3983j[i2] & i3) == i3 || (this.f3982i[i2] & i3) == i3) {
            return false;
        }
        float f4 = (float) this.f3976b;
        if (abs <= f4 && abs2 <= f4) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            this.f3991r.getClass();
        }
        if ((this.f3982i[i2] & i3) != 0 || abs <= ((float) this.f3976b)) {
            return false;
        }
        return true;
    }

    public void abort() {
        cancel();
        if (this.f3975a == 2) {
            OverScroller overScroller = this.f3990q;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            overScroller.abortAnimation();
            int currX2 = overScroller.getCurrX();
            int currY2 = overScroller.getCurrY();
            this.f3991r.onViewPositionChanged(this.f3992s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m(0);
    }

    public final boolean b(View view, float f2, float f3) {
        boolean z2;
        boolean z3;
        if (view != null) {
            C0346h hVar = this.f3991r;
            if (hVar.c(view) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (hVar.d() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 && z3) {
                float f4 = f3 * f3;
                int i2 = this.f3976b;
                if (f4 + (f2 * f2) > ((float) (i2 * i2))) {
                    return true;
                }
            } else if (!z2 ? !z3 || Math.abs(f3) <= ((float) this.f3976b) : Math.abs(f2) <= ((float) this.f3976b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(int i2) {
        float[] fArr = this.f3978d;
        if (fArr != null) {
            int i3 = this.f3984k;
            int i4 = 1 << i2;
            if ((i3 & i4) != 0) {
                fArr[i2] = 0.0f;
                this.f3979e[i2] = 0.0f;
                this.f3980f[i2] = 0.0f;
                this.f3981g[i2] = 0.0f;
                this.h[i2] = 0;
                this.f3982i[i2] = 0;
                this.f3983j[i2] = 0;
                this.f3984k = (~i4) & i3;
            }
        }
    }

    public void cancel() {
        this.f3977c = -1;
        float[] fArr = this.f3978d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f3979e, 0.0f);
            Arrays.fill(this.f3980f, 0.0f);
            Arrays.fill(this.f3981g, 0.0f);
            Arrays.fill(this.h, 0);
            Arrays.fill(this.f3982i, 0);
            Arrays.fill(this.f3983j, 0);
            this.f3984k = 0;
        }
        VelocityTracker velocityTracker = this.f3985l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3985l = null;
        }
    }

    public void captureChildView(View view, int i2) {
        ViewParent parent = view.getParent();
        CoordinatorLayout coordinatorLayout = this.f3994u;
        if (parent == coordinatorLayout) {
            this.f3992s = view;
            this.f3977c = i2;
            this.f3991r.onViewCaptured(view, i2);
            m(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + coordinatorLayout + ")");
    }

    public final int d(int i2, int i3, int i4) {
        int i5;
        if (i2 == 0) {
            return 0;
        }
        int width = this.f3994u.getWidth();
        float f2 = (float) (width / 2);
        float sin = (((float) Math.sin((double) ((Math.min(1.0f, ((float) Math.abs(i2)) / ((float) width)) - 0.5f) * 0.47123894f))) * f2) + f2;
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(sin / ((float) abs)) * 1000.0f) * 4;
        } else {
            i5 = (int) (((((float) Math.abs(i2)) / ((float) i4)) + 1.0f) * 256.0f);
        }
        return Math.min(i5, 600);
    }

    public final boolean e() {
        if (this.f3975a == 2) {
            OverScroller overScroller = this.f3990q;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f3992s.getLeft();
            int top = currY - this.f3992s.getTop();
            if (left != 0) {
                C0167x0.offsetLeftAndRight(this.f3992s, left);
            }
            if (top != 0) {
                C0167x0.offsetTopAndBottom(this.f3992s, top);
            }
            if (!(left == 0 && top == 0)) {
                this.f3991r.onViewPositionChanged(this.f3992s, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f3994u.post(this.f3995v);
            }
        }
        if (this.f3975a == 2) {
            return true;
        }
        return false;
    }

    public final View f(int i2, int i3) {
        CoordinatorLayout coordinatorLayout = this.f3994u;
        for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f3991r.getClass();
            View childAt = coordinatorLayout.getChildAt(childCount);
            if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && i3 >= childAt.getTop() && i3 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void flingCapturedView(int i2, int i3, int i4, int i5) {
        if (this.f3993t) {
            this.f3990q.fling(this.f3992s.getLeft(), this.f3992s.getTop(), (int) this.f3985l.getXVelocity(this.f3977c), (int) this.f3985l.getYVelocity(this.f3977c), i2, i4, i3, i5);
            m(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    public final boolean g(int i2, int i3, int i4, int i5) {
        float f2;
        float f3;
        float f4;
        float f5;
        int left = this.f3992s.getLeft();
        int top = this.f3992s.getTop();
        int i6 = i2 - left;
        int i7 = i3 - top;
        OverScroller overScroller = this.f3990q;
        if (i6 == 0 && i7 == 0) {
            overScroller.abortAnimation();
            m(0);
            return false;
        }
        View view = this.f3992s;
        int i8 = (int) this.f3987n;
        int i9 = (int) this.f3986m;
        int abs = Math.abs(i4);
        if (abs < i8) {
            i4 = 0;
        } else if (abs > i9) {
            if (i4 > 0) {
                i4 = i9;
            } else {
                i4 = -i9;
            }
        }
        int i10 = (int) this.f3987n;
        int abs2 = Math.abs(i5);
        if (abs2 < i10) {
            i5 = 0;
        } else if (abs2 > i9) {
            if (i5 > 0) {
                i5 = i9;
            } else {
                i5 = -i9;
            }
        }
        int abs3 = Math.abs(i6);
        int abs4 = Math.abs(i7);
        int abs5 = Math.abs(i4);
        int abs6 = Math.abs(i5);
        int i11 = abs5 + abs6;
        int i12 = abs3 + abs4;
        if (i4 != 0) {
            f2 = (float) abs5;
            f3 = (float) i11;
        } else {
            f2 = (float) abs3;
            f3 = (float) i12;
        }
        float f6 = f2 / f3;
        if (i5 != 0) {
            f4 = (float) abs6;
            f5 = (float) i11;
        } else {
            f4 = (float) abs4;
            f5 = (float) i12;
        }
        float f7 = f4 / f5;
        C0346h hVar = this.f3991r;
        overScroller.startScroll(left, top, i6, i7, (int) ((((float) d(i7, i5, hVar.d())) * f7) + (((float) d(i6, i4, hVar.c(view))) * f6)));
        m(2);
        return true;
    }

    public final boolean h(int i2) {
        if ((this.f3984k & (1 << i2)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i2 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void i() {
        VelocityTracker velocityTracker = this.f3985l;
        float f2 = this.f3986m;
        velocityTracker.computeCurrentVelocity(1000, f2);
        float xVelocity = this.f3985l.getXVelocity(this.f3977c);
        float f3 = this.f3987n;
        float abs = Math.abs(xVelocity);
        if (abs < f3) {
            xVelocity = 0.0f;
        } else if (abs > f2) {
            if (xVelocity > 0.0f) {
                xVelocity = f2;
            } else {
                xVelocity = -f2;
            }
        }
        float yVelocity = this.f3985l.getYVelocity(this.f3977c);
        float f4 = this.f3987n;
        float abs2 = Math.abs(yVelocity);
        if (abs2 < f4) {
            f2 = 0.0f;
        } else if (abs2 <= f2) {
            f2 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f2 = -f2;
        }
        this.f3993t = true;
        this.f3991r.onViewReleased(this.f3992s, xVelocity, f2);
        this.f3993t = false;
        if (this.f3975a == 1) {
            m(0);
        }
    }

    public final void j(int i2, float f2, float f3) {
        boolean a3 = a(f2, f3, i2, 1);
        if (a(f3, f2, i2, 4)) {
            a3 |= true;
        }
        if (a(f2, f3, i2, 2)) {
            a3 |= true;
        }
        if (a(f3, f2, i2, 8)) {
            a3 |= true;
        }
        if (a3) {
            int[] iArr = this.f3982i;
            iArr[i2] = iArr[i2] | a3;
            this.f3991r.onEdgeDragStarted(a3 ? 1 : 0, i2);
        }
    }

    public final void k(int i2, float f2, float f3) {
        float[] fArr = this.f3978d;
        int i3 = 0;
        if (fArr == null || fArr.length <= i2) {
            int i4 = i2 + 1;
            float[] fArr2 = new float[i4];
            float[] fArr3 = new float[i4];
            float[] fArr4 = new float[i4];
            float[] fArr5 = new float[i4];
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f3979e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f3980f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f3981g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3982i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3983j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3978d = fArr2;
            this.f3979e = fArr3;
            this.f3980f = fArr4;
            this.f3981g = fArr5;
            this.h = iArr;
            this.f3982i = iArr2;
            this.f3983j = iArr3;
        }
        float[] fArr9 = this.f3978d;
        this.f3980f[i2] = f2;
        fArr9[i2] = f2;
        float[] fArr10 = this.f3979e;
        this.f3981g[i2] = f3;
        fArr10[i2] = f3;
        int[] iArr7 = this.h;
        int i5 = (int) f2;
        int i6 = (int) f3;
        CoordinatorLayout coordinatorLayout = this.f3994u;
        if (i5 < coordinatorLayout.getLeft() + this.f3988o) {
            i3 = 1;
        }
        if (i6 < coordinatorLayout.getTop() + this.f3988o) {
            i3 |= 4;
        }
        if (i5 > coordinatorLayout.getRight() - this.f3988o) {
            i3 |= 2;
        }
        if (i6 > coordinatorLayout.getBottom() - this.f3988o) {
            i3 |= 8;
        }
        iArr7[i2] = i3;
        this.f3984k = (1 << i2) | this.f3984k;
    }

    public final void l(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            int pointerId = motionEvent.getPointerId(i2);
            if (h(pointerId)) {
                float x2 = motionEvent.getX(i2);
                float y2 = motionEvent.getY(i2);
                this.f3980f[pointerId] = x2;
                this.f3981g[pointerId] = y2;
            }
        }
    }

    public final void m(int i2) {
        this.f3994u.removeCallbacks(this.f3995v);
        if (this.f3975a != i2) {
            this.f3975a = i2;
            this.f3991r.onViewDragStateChanged(i2);
            if (this.f3975a == 0) {
                this.f3992s = null;
            }
        }
    }

    public final boolean n(int i2, int i3) {
        if (this.f3993t) {
            return g(i2, i3, (int) this.f3985l.getXVelocity(this.f3977c), (int) this.f3985l.getYVelocity(this.f3977c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00d4, code lost:
        if (r13 != r12) goto L_0x00dd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o(android.view.MotionEvent r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            int r2 = r1.getActionMasked()
            int r3 = r1.getActionIndex()
            if (r2 != 0) goto L_0x0011
            r0.cancel()
        L_0x0011:
            android.view.VelocityTracker r4 = r0.f3985l
            if (r4 != 0) goto L_0x001b
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r0.f3985l = r4
        L_0x001b:
            android.view.VelocityTracker r4 = r0.f3985l
            r4.addMovement(r1)
            r4 = 1
            r5 = 2
            r6 = 0
            b0.h r7 = r0.f3991r
            if (r2 == 0) goto L_0x00f9
            if (r2 == r4) goto L_0x00f5
            if (r2 == r5) goto L_0x0071
            r8 = 3
            if (r2 == r8) goto L_0x00f5
            r8 = 5
            if (r2 == r8) goto L_0x003f
            r5 = 6
            if (r2 == r5) goto L_0x0036
            goto L_0x0125
        L_0x0036:
            int r1 = r1.getPointerId(r3)
            r0.c(r1)
            goto L_0x0125
        L_0x003f:
            int r2 = r1.getPointerId(r3)
            float r8 = r1.getX(r3)
            float r1 = r1.getY(r3)
            r0.k(r2, r8, r1)
            int r3 = r0.f3975a
            if (r3 != 0) goto L_0x0060
            int[] r1 = r0.h
            r1 = r1[r2]
            int r3 = r0.f3989p
            r1 = r1 & r3
            if (r1 == 0) goto L_0x0125
            r7.onEdgeTouched(r1, r2)
            goto L_0x0125
        L_0x0060:
            if (r3 != r5) goto L_0x0125
            int r3 = (int) r8
            int r1 = (int) r1
            android.view.View r1 = r0.f(r3, r1)
            android.view.View r3 = r0.f3992s
            if (r1 != r3) goto L_0x0125
            r0.p(r1, r2)
            goto L_0x0125
        L_0x0071:
            float[] r2 = r0.f3978d
            if (r2 == 0) goto L_0x0125
            float[] r2 = r0.f3979e
            if (r2 != 0) goto L_0x007b
            goto L_0x0125
        L_0x007b:
            int r2 = r1.getPointerCount()
            r3 = 0
        L_0x0080:
            if (r3 >= r2) goto L_0x00f1
            int r5 = r1.getPointerId(r3)
            boolean r8 = r0.h(r5)
            if (r8 != 0) goto L_0x008d
            goto L_0x00ee
        L_0x008d:
            float r8 = r1.getX(r3)
            float r9 = r1.getY(r3)
            float[] r10 = r0.f3978d
            r10 = r10[r5]
            float r10 = r8 - r10
            float[] r11 = r0.f3979e
            r11 = r11[r5]
            float r11 = r9 - r11
            int r8 = (int) r8
            int r9 = (int) r9
            android.view.View r8 = r0.f(r8, r9)
            if (r8 == 0) goto L_0x00b1
            boolean r9 = r0.b(r8, r10, r11)
            if (r9 == 0) goto L_0x00b1
            r9 = 1
            goto L_0x00b2
        L_0x00b1:
            r9 = 0
        L_0x00b2:
            if (r9 == 0) goto L_0x00dd
            int r12 = r8.getLeft()
            int r13 = (int) r10
            int r13 = r13 + r12
            int r13 = r7.a(r8, r13)
            int r14 = r8.getTop()
            int r15 = (int) r11
            int r15 = r15 + r14
            int r15 = r7.b(r8, r15)
            int r16 = r7.c(r8)
            int r17 = r7.d()
            if (r16 == 0) goto L_0x00d6
            if (r16 <= 0) goto L_0x00dd
            if (r13 != r12) goto L_0x00dd
        L_0x00d6:
            if (r17 == 0) goto L_0x00f1
            if (r17 <= 0) goto L_0x00dd
            if (r15 != r14) goto L_0x00dd
            goto L_0x00f1
        L_0x00dd:
            r0.j(r5, r10, r11)
            int r10 = r0.f3975a
            if (r10 != r4) goto L_0x00e5
            goto L_0x00f1
        L_0x00e5:
            if (r9 == 0) goto L_0x00ee
            boolean r5 = r0.p(r8, r5)
            if (r5 == 0) goto L_0x00ee
            goto L_0x00f1
        L_0x00ee:
            int r3 = r3 + 1
            goto L_0x0080
        L_0x00f1:
            r18.l(r19)
            goto L_0x0125
        L_0x00f5:
            r0.cancel()
            goto L_0x0125
        L_0x00f9:
            float r2 = r1.getX()
            float r3 = r1.getY()
            int r1 = r1.getPointerId(r6)
            r0.k(r1, r2, r3)
            int r2 = (int) r2
            int r3 = (int) r3
            android.view.View r2 = r0.f(r2, r3)
            android.view.View r3 = r0.f3992s
            if (r2 != r3) goto L_0x0119
            int r3 = r0.f3975a
            if (r3 != r5) goto L_0x0119
            r0.p(r2, r1)
        L_0x0119:
            int[] r2 = r0.h
            r2 = r2[r1]
            int r3 = r0.f3989p
            r2 = r2 & r3
            if (r2 == 0) goto L_0x0125
            r7.onEdgeTouched(r2, r1)
        L_0x0125:
            int r1 = r0.f3975a
            if (r1 != r4) goto L_0x012a
            return r4
        L_0x012a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.C0347i.o(android.view.MotionEvent):boolean");
    }

    public final boolean p(View view, int i2) {
        if (view == this.f3992s && this.f3977c == i2) {
            return true;
        }
        if (view == null || !this.f3991r.e(view, i2)) {
            return false;
        }
        this.f3977c = i2;
        captureChildView(view, i2);
        return true;
    }

    public void processTouchEvent(MotionEvent motionEvent) {
        int i2;
        MotionEvent motionEvent2 = motionEvent;
        int actionMasked = motionEvent2.getActionMasked();
        int actionIndex = motionEvent2.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.f3985l == null) {
            this.f3985l = VelocityTracker.obtain();
        }
        this.f3985l.addMovement(motionEvent2);
        int i3 = 0;
        C0346h hVar = this.f3991r;
        if (actionMasked == 0) {
            float x2 = motionEvent2.getX();
            float y2 = motionEvent2.getY();
            int pointerId = motionEvent2.getPointerId(0);
            View f2 = f((int) x2, (int) y2);
            k(pointerId, x2, y2);
            p(f2, pointerId);
            int i4 = this.h[pointerId] & this.f3989p;
            if (i4 != 0) {
                hVar.onEdgeTouched(i4, pointerId);
            }
        } else if (actionMasked == 1) {
            if (this.f3975a == 1) {
                i();
            }
            cancel();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f3975a == 1) {
                    this.f3993t = true;
                    hVar.onViewReleased(this.f3992s, 0.0f, 0.0f);
                    this.f3993t = false;
                    if (this.f3975a == 1) {
                        m(0);
                    }
                }
                cancel();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent2.getPointerId(actionIndex);
                float x3 = motionEvent2.getX(actionIndex);
                float y3 = motionEvent2.getY(actionIndex);
                k(pointerId2, x3, y3);
                if (this.f3975a == 0) {
                    p(f((int) x3, (int) y3), pointerId2);
                    int i5 = this.h[pointerId2] & this.f3989p;
                    if (i5 != 0) {
                        hVar.onEdgeTouched(i5, pointerId2);
                        return;
                    }
                    return;
                }
                int i6 = (int) x3;
                int i7 = (int) y3;
                View view = this.f3992s;
                if (view != null && i6 >= view.getLeft() && i6 < view.getRight() && i7 >= view.getTop() && i7 < view.getBottom()) {
                    i3 = 1;
                }
                if (i3 != 0) {
                    p(this.f3992s, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent2.getPointerId(actionIndex);
                if (this.f3975a == 1 && pointerId3 == this.f3977c) {
                    int pointerCount = motionEvent2.getPointerCount();
                    while (true) {
                        if (i3 >= pointerCount) {
                            i2 = -1;
                            break;
                        }
                        int pointerId4 = motionEvent2.getPointerId(i3);
                        if (pointerId4 != this.f3977c) {
                            View f3 = f((int) motionEvent2.getX(i3), (int) motionEvent2.getY(i3));
                            View view2 = this.f3992s;
                            if (f3 == view2 && p(view2, pointerId4)) {
                                i2 = this.f3977c;
                                break;
                            }
                        }
                        i3++;
                    }
                    if (i2 == -1) {
                        i();
                    }
                }
                c(pointerId3);
            }
        } else if (this.f3975a != 1) {
            int pointerCount2 = motionEvent2.getPointerCount();
            while (i3 < pointerCount2) {
                int pointerId5 = motionEvent2.getPointerId(i3);
                if (h(pointerId5)) {
                    float x4 = motionEvent2.getX(i3);
                    float y4 = motionEvent2.getY(i3);
                    float f4 = x4 - this.f3978d[pointerId5];
                    float f5 = y4 - this.f3979e[pointerId5];
                    j(pointerId5, f4, f5);
                    if (this.f3975a != 1) {
                        View f6 = f((int) x4, (int) y4);
                        if (b(f6, f4, f5) && p(f6, pointerId5)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i3++;
            }
            l(motionEvent);
        } else if (h(this.f3977c)) {
            int findPointerIndex = motionEvent2.findPointerIndex(this.f3977c);
            float x5 = motionEvent2.getX(findPointerIndex);
            float y5 = motionEvent2.getY(findPointerIndex);
            float[] fArr = this.f3980f;
            int i8 = this.f3977c;
            int i9 = (int) (x5 - fArr[i8]);
            int i10 = (int) (y5 - this.f3981g[i8]);
            int left = this.f3992s.getLeft() + i9;
            int top = this.f3992s.getTop() + i10;
            int left2 = this.f3992s.getLeft();
            int top2 = this.f3992s.getTop();
            if (i9 != 0) {
                left = hVar.a(this.f3992s, left);
                C0167x0.offsetLeftAndRight(this.f3992s, left - left2);
            }
            int i11 = left;
            if (i10 != 0) {
                top = hVar.b(this.f3992s, top);
                C0167x0.offsetTopAndBottom(this.f3992s, top - top2);
            }
            int i12 = top;
            if (!(i9 == 0 && i10 == 0)) {
                this.f3991r.onViewPositionChanged(this.f3992s, i11, i12, i11 - left2, i12 - top2);
            }
            l(motionEvent);
        }
    }

    public void setEdgeSize(int i2) {
        this.f3988o = i2;
    }

    public void setEdgeTrackingEnabled(int i2) {
        this.f3989p = i2;
    }

    public void setMinVelocity(float f2) {
        this.f3987n = f2;
    }
}
