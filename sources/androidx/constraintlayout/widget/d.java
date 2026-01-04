package androidx.constraintlayout.widget;

import A.b;
import A.c;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import z.C0821e;
import z.C0822f;
import z.g;
import z.h;
import z.n;
import z.p;

public final class d implements c {

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f2723a;

    /* renamed from: b  reason: collision with root package name */
    public int f2724b;

    /* renamed from: c  reason: collision with root package name */
    public int f2725c;

    /* renamed from: d  reason: collision with root package name */
    public int f2726d;

    /* renamed from: e  reason: collision with root package name */
    public int f2727e;

    /* renamed from: f  reason: collision with root package name */
    public int f2728f;

    /* renamed from: g  reason: collision with root package name */
    public int f2729g;
    public final /* synthetic */ ConstraintLayout h;

    public d(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.f2723a = constraintLayout2;
    }

    public static boolean a(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 != 1073741824) {
            return false;
        }
        if ((mode == Integer.MIN_VALUE || mode == 0) && i4 == size) {
            return true;
        }
        return false;
    }

    public void captureLayoutInfo(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f2724b = i4;
        this.f2725c = i5;
        this.f2726d = i6;
        this.f2727e = i7;
        this.f2728f = i2;
        this.f2729g = i3;
    }

    public final void didMeasures() {
        ConstraintLayout constraintLayout = this.f2723a;
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            if (childAt instanceof l) {
                ((l) childAt).updatePostMeasure(constraintLayout);
            }
        }
        int size = constraintLayout.f2630b.size();
        if (size > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                ((b) constraintLayout.f2630b.get(i3)).updatePostMeasure(constraintLayout);
            }
        }
    }

    @SuppressLint({"WrongCall"})
    public final void measure(g gVar, b.a aVar) {
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z8;
        boolean z9;
        int i8;
        boolean z10;
        boolean z11;
        int i9;
        int childMeasureSpec;
        boolean z12;
        boolean z13;
        int i10;
        g gVar2 = gVar;
        b.a aVar2 = aVar;
        if (gVar2 != null) {
            if (gVar2.f7756m0 == 8 && !gVar2.f7714H) {
                aVar2.f7e = 0;
                aVar2.f8f = 0;
                aVar2.f9g = 0;
            } else if (gVar2.f7729X != null) {
                ConstraintLayout constraintLayout = this.h;
                if (constraintLayout.f2642o != null) {
                    System.nanoTime();
                }
                C0822f fVar = aVar2.f3a;
                C0822f fVar2 = aVar2.f4b;
                int i11 = aVar2.f5c;
                int i12 = aVar2.f6d;
                int i13 = this.f2724b + this.f2725c;
                int i14 = this.f2726d;
                View view = (View) gVar2.f7754l0;
                int ordinal = fVar.ordinal();
                C0821e eVar = gVar2.N;
                C0821e eVar2 = gVar2.f7718L;
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2728f, i14, -2);
                    } else if (ordinal == 2) {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2728f, i14, -2);
                        if (gVar2.f7769t == 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        int i15 = aVar2.f11j;
                        if (i15 == 1 || i15 == 2) {
                            if (view.getMeasuredHeight() == gVar2.f()) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (aVar2.f11j == 2 || !z12 || ((z12 && z13) || (view instanceof l) || gVar2.t())) {
                                i2 = View.MeasureSpec.makeMeasureSpec(gVar2.k(), 1073741824);
                            }
                        }
                    } else if (ordinal != 3) {
                        i2 = 0;
                    } else {
                        int i16 = this.f2728f;
                        if (eVar2 != null) {
                            i10 = eVar2.f7700g;
                        } else {
                            i10 = 0;
                        }
                        if (eVar != null) {
                            i10 += eVar.f7700g;
                        }
                        i2 = ViewGroup.getChildMeasureSpec(i16, i14 + i10, -1);
                    }
                    i2 = childMeasureSpec;
                } else {
                    i2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                }
                int ordinal2 = fVar2.ordinal();
                if (ordinal2 == 0) {
                    i3 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                } else if (ordinal2 == 1) {
                    i3 = ViewGroup.getChildMeasureSpec(this.f2729g, i13, -2);
                } else if (ordinal2 == 2) {
                    i3 = ViewGroup.getChildMeasureSpec(this.f2729g, i13, -2);
                    if (gVar2.f7771u == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i17 = aVar2.f11j;
                    if (i17 == 1 || i17 == 2) {
                        if (view.getMeasuredWidth() == gVar2.k()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (aVar2.f11j == 2 || !z10 || ((z10 && z11) || (view instanceof l) || gVar2.u())) {
                            i3 = View.MeasureSpec.makeMeasureSpec(gVar2.f(), 1073741824);
                        }
                    }
                } else if (ordinal2 != 3) {
                    i3 = 0;
                } else {
                    int i18 = this.f2729g;
                    if (eVar2 != null) {
                        i9 = gVar2.f7719M.f7700g;
                    } else {
                        i9 = 0;
                    }
                    if (eVar != null) {
                        i9 += gVar2.f7720O.f7700g;
                    }
                    i3 = ViewGroup.getChildMeasureSpec(i18, i13 + i9, -1);
                }
                h hVar = (h) gVar2.f7729X;
                if (hVar == null || !n.b(constraintLayout.f2636i, 256) || view.getMeasuredWidth() != gVar2.k() || view.getMeasuredWidth() >= hVar.k() || view.getMeasuredHeight() != gVar2.f() || view.getMeasuredHeight() >= hVar.f() || view.getBaseline() != gVar2.f7745g0 || gVar2.s() || !a(gVar2.f7716J, i2, gVar2.k()) || !a(gVar2.f7717K, i3, gVar2.f())) {
                    C0822f fVar3 = C0822f.f7704c;
                    if (fVar == fVar3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (fVar2 == fVar3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    C0822f fVar4 = C0822f.f7705d;
                    C0822f fVar5 = C0822f.f7702a;
                    if (fVar2 == fVar4 || fVar2 == fVar5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (fVar == fVar4 || fVar == fVar5) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z2 || gVar2.f7733a0 <= 0.0f) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (!z3 || gVar2.f7733a0 <= 0.0f) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (view != null) {
                        ConstraintLayout.a aVar3 = (ConstraintLayout.a) view.getLayoutParams();
                        int i19 = aVar2.f11j;
                        if (i19 == 1 || i19 == 2 || !z2 || gVar2.f7769t != 0 || !z3 || gVar2.f7771u != 0) {
                            if (!(view instanceof D.n) || !(gVar2 instanceof p)) {
                                view.measure(i2, i3);
                            } else {
                                ((D.n) view).onMeasure((p) gVar2, i2, i3);
                            }
                            gVar2.setLastMeasureSpec(i2, i3);
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            i5 = view.getBaseline();
                            int i20 = gVar2.f7775w;
                            if (i20 > 0) {
                                i4 = Math.max(i20, measuredWidth);
                            } else {
                                i4 = measuredWidth;
                            }
                            int i21 = gVar2.f7777x;
                            if (i21 > 0) {
                                i4 = Math.min(i21, i4);
                            }
                            int i22 = gVar2.f7781z;
                            if (i22 > 0) {
                                i7 = Math.max(i22, measuredHeight);
                            } else {
                                i7 = measuredHeight;
                            }
                            boolean z14 = z7;
                            int i23 = gVar2.f7707A;
                            if (i23 > 0) {
                                i7 = Math.min(i23, i7);
                            }
                            int i24 = i3;
                            if (!n.b(constraintLayout.f2636i, 1)) {
                                if (z6 && z4) {
                                    i4 = (int) ((((float) i7) * gVar2.f7733a0) + 0.5f);
                                } else if (z14 && z5) {
                                    i7 = (int) ((((float) i4) / gVar2.f7733a0) + 0.5f);
                                }
                            }
                            if (!(measuredWidth == i4 && measuredHeight == i7)) {
                                if (measuredWidth != i4) {
                                    i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                                }
                                if (measuredHeight != i7) {
                                    i8 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                                } else {
                                    i8 = i24;
                                }
                                view.measure(i2, i8);
                                gVar2.setLastMeasureSpec(i2, i8);
                                i4 = view.getMeasuredWidth();
                                i7 = view.getMeasuredHeight();
                                i5 = view.getBaseline();
                            }
                            i6 = -1;
                        } else {
                            i7 = 0;
                            i6 = -1;
                            i5 = 0;
                            i4 = 0;
                        }
                        if (i5 != i6) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (i4 == aVar2.f5c && i7 == aVar2.f6d) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        aVar2.f10i = z9;
                        if (aVar3.f2675c0) {
                            z8 = true;
                        }
                        if (!(!z8 || i5 == -1 || gVar2.f7745g0 == i5)) {
                            aVar2.f10i = true;
                        }
                        aVar2.f7e = i4;
                        aVar2.f8f = i7;
                        aVar2.h = z8;
                        aVar2.f9g = i5;
                        if (constraintLayout.f2642o != null) {
                            System.nanoTime();
                            constraintLayout.f2642o.getClass();
                            return;
                        }
                        return;
                    }
                    return;
                }
                aVar2.f7e = gVar2.k();
                aVar2.f8f = gVar2.f();
                aVar2.f9g = gVar2.f7745g0;
            }
        }
    }
}
