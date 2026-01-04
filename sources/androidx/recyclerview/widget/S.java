package androidx.recyclerview.widget;

import S.C0167x0;
import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import b0.C0344f;
import java.util.Arrays;

public final class S implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public int f3717a;

    /* renamed from: b  reason: collision with root package name */
    public int f3718b;

    /* renamed from: c  reason: collision with root package name */
    public OverScroller f3719c;

    /* renamed from: d  reason: collision with root package name */
    public Interpolator f3720d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3721e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3722f = false;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3723g;

    public S(RecyclerView recyclerView) {
        this.f3723g = recyclerView;
        C0344f fVar = RecyclerView.f3554A0;
        this.f3720d = fVar;
        this.f3719c = new OverScroller(recyclerView.getContext(), fVar);
    }

    public final void a() {
        if (this.f3721e) {
            this.f3722f = true;
            return;
        }
        RecyclerView recyclerView = this.f3723g;
        recyclerView.removeCallbacks(this);
        C0167x0.postOnAnimation(recyclerView, this);
    }

    public void fling(int i2, int i3) {
        RecyclerView recyclerView = this.f3723g;
        recyclerView.setScrollState(2);
        this.f3718b = 0;
        this.f3717a = 0;
        Interpolator interpolator = this.f3720d;
        C0344f fVar = RecyclerView.f3554A0;
        if (interpolator != fVar) {
            this.f3720d = fVar;
            this.f3719c = new OverScroller(recyclerView.getContext(), fVar);
        }
        this.f3719c.fling(0, 0, i2, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        a();
    }

    public void run() {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        RecyclerView recyclerView = this.f3723g;
        if (recyclerView.f3605m == null) {
            stop();
            return;
        }
        this.f3722f = false;
        this.f3721e = true;
        recyclerView.k();
        OverScroller overScroller = this.f3719c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            this.f3717a = currX;
            this.f3718b = currY;
            int i7 = currX - this.f3717a;
            int[] iArr = recyclerView.f3616r0;
            iArr[0] = 0;
            iArr[1] = 0;
            int i8 = currY - this.f3718b;
            boolean q2 = recyclerView.q(i7, i8, iArr, (int[]) null, 1);
            int[] iArr2 = recyclerView.f3616r0;
            if (q2) {
                i3 = i7 - iArr2[0];
                i2 = i8 - iArr2[1];
            } else {
                i3 = i7;
                i2 = i8;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.j(i3, i2);
            }
            if (recyclerView.f3603l != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.Y(iArr2, i3, i2);
                i5 = iArr2[0];
                i4 = iArr2[1];
                i3 -= i5;
                i2 -= i4;
                RecyclerView.l lVar = recyclerView.f3605m.f3642e;
                if (lVar != null && !lVar.f3674d && lVar.f3675e) {
                    int b3 = recyclerView.f3593f0.b();
                    if (b3 == 0) {
                        lVar.f();
                    } else if (lVar.f3671a >= b3) {
                        lVar.setTargetPosition(b3 - 1);
                        lVar.b(i5, i4);
                    } else {
                        lVar.b(i5, i4);
                    }
                }
            } else {
                i5 = 0;
                i4 = 0;
            }
            if (!recyclerView.f3607n.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f3616r0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.dispatchNestedScroll(i5, i4, i3, i2, (int[]) null, 1, iArr3);
            int i9 = i3 - iArr2[0];
            int i10 = i2 - iArr2[1];
            if (!(i5 == 0 && i4 == 0)) {
                recyclerView.r(i5, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            if (overScroller.getCurrX() == overScroller.getFinalX()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (overScroller.getCurrY() == overScroller.getFinalY()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (overScroller.isFinished() || ((z2 || i9 != 0) && (z3 || i10 != 0))) {
                z4 = true;
            } else {
                z4 = false;
            }
            RecyclerView.l lVar2 = recyclerView.f3605m.f3642e;
            if ((lVar2 == null || !lVar2.f3674d) && z4) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i9 < 0) {
                        i6 = -currVelocity;
                    } else if (i9 > 0) {
                        i6 = currVelocity;
                    } else {
                        i6 = 0;
                    }
                    if (i10 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i10 <= 0) {
                        currVelocity = 0;
                    }
                    if (i6 < 0) {
                        recyclerView.t();
                        if (recyclerView.f3566G.isFinished()) {
                            recyclerView.f3566G.onAbsorb(-i6);
                        }
                    } else if (i6 > 0) {
                        recyclerView.u();
                        if (recyclerView.f3568I.isFinished()) {
                            recyclerView.f3568I.onAbsorb(i6);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.v();
                        if (recyclerView.f3567H.isFinished()) {
                            recyclerView.f3567H.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.s();
                        if (recyclerView.f3569J.isFinished()) {
                            recyclerView.f3569J.onAbsorb(currVelocity);
                        }
                    }
                    if (!(i6 == 0 && currVelocity == 0)) {
                        C0167x0.postInvalidateOnAnimation(recyclerView);
                    }
                }
                if (RecyclerView.f3558y0) {
                    C0327q qVar = recyclerView.f3591e0;
                    int[] iArr4 = qVar.f3872c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    qVar.f3873d = 0;
                }
            } else {
                a();
                r rVar = recyclerView.f3589d0;
                if (rVar != null) {
                    rVar.a(recyclerView, i5, i4);
                }
            }
        }
        RecyclerView.l lVar3 = recyclerView.f3605m.f3642e;
        if (lVar3 != null && lVar3.f3674d) {
            lVar3.b(0, 0);
        }
        this.f3721e = false;
        if (this.f3722f) {
            recyclerView.removeCallbacks(this);
            C0167x0.postOnAnimation(recyclerView, this);
            return;
        }
        recyclerView.setScrollState(0);
        recyclerView.stopNestedScroll(1);
    }

    public void smoothScrollBy(int i2, int i3, int i4, Interpolator interpolator) {
        boolean z2;
        int i5;
        int i6;
        RecyclerView recyclerView = this.f3723g;
        if (i4 == Integer.MIN_VALUE) {
            int abs = Math.abs(i2);
            int abs2 = Math.abs(i3);
            if (abs > abs2) {
                z2 = true;
            } else {
                z2 = false;
            }
            int sqrt = (int) Math.sqrt((double) 0);
            int sqrt2 = (int) Math.sqrt((double) ((i3 * i3) + (i2 * i2)));
            if (z2) {
                i5 = recyclerView.getWidth();
            } else {
                i5 = recyclerView.getHeight();
            }
            int i7 = i5 / 2;
            float f2 = (float) i5;
            float f3 = (float) i7;
            float sin = (((float) Math.sin((double) ((Math.min(1.0f, (((float) sqrt2) * 1.0f) / f2) - 0.5f) * 0.47123894f))) * f3) + f3;
            if (sqrt > 0) {
                i6 = Math.round(Math.abs(sin / ((float) sqrt)) * 1000.0f) * 4;
            } else {
                if (!z2) {
                    abs = abs2;
                }
                i6 = (int) (((((float) abs) / f2) + 1.0f) * 300.0f);
            }
            i4 = Math.min(i6, 2000);
        }
        int i8 = i4;
        if (interpolator == null) {
            interpolator = RecyclerView.f3554A0;
        }
        if (this.f3720d != interpolator) {
            this.f3720d = interpolator;
            this.f3719c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f3718b = 0;
        this.f3717a = 0;
        recyclerView.setScrollState(2);
        this.f3719c.startScroll(0, 0, i2, i3, i8);
        if (Build.VERSION.SDK_INT < 23) {
            this.f3719c.computeScrollOffset();
        }
        a();
    }

    public void stop() {
        this.f3723g.removeCallbacks(this);
        this.f3719c.abortAnimation();
    }
}
