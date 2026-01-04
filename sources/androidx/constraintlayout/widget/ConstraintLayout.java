package androidx.constraintlayout.widget;

import D.e;
import D.f;
import D.j;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import u.g;
import z.C0820d;
import z.h;
import z.k;

public class ConstraintLayout extends ViewGroup {

    /* renamed from: r  reason: collision with root package name */
    public static j f2628r;

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray f2629a = new SparseArray();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f2630b = new ArrayList(4);

    /* renamed from: c  reason: collision with root package name */
    public final h f2631c = new h();

    /* renamed from: d  reason: collision with root package name */
    public int f2632d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f2633e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f2634f = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    public int f2635g = Integer.MAX_VALUE;
    public boolean h = true;

    /* renamed from: i  reason: collision with root package name */
    public int f2636i = 257;

    /* renamed from: j  reason: collision with root package name */
    public g f2637j = null;

    /* renamed from: k  reason: collision with root package name */
    public e f2638k = null;

    /* renamed from: l  reason: collision with root package name */
    public int f2639l = -1;

    /* renamed from: m  reason: collision with root package name */
    public HashMap f2640m = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    public final SparseArray f2641n = new SparseArray();

    /* renamed from: o  reason: collision with root package name */
    public g f2642o;

    /* renamed from: p  reason: collision with root package name */
    public final d f2643p = new d(this, this);

    /* renamed from: q  reason: collision with root package name */
    public ArrayList f2644q;

    public ConstraintLayout(Context context) {
        super(context);
        e((AttributeSet) null, 0, 0);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    public static j getSharedValues() {
        if (f2628r == null) {
            f2628r = new j();
        }
        return f2628r;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0198  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r19, android.view.View r20, z.g r21, androidx.constraintlayout.widget.ConstraintLayout.a r22, android.util.SparseArray r23) {
        /*
            r18 = this;
            r0 = r20
            r1 = r21
            r6 = r22
            r7 = r23
            r6.validate()
            int r2 = r0.getVisibility()
            r1.setVisibility(r2)
            boolean r2 = r6.f2681f0
            if (r2 == 0) goto L_0x001f
            r2 = 1
            r1.setInPlaceholder(r2)
            r2 = 8
            r1.setVisibility(r2)
        L_0x001f:
            r1.setCompanionWidget(r0)
            boolean r2 = r0 instanceof androidx.constraintlayout.widget.b
            if (r2 == 0) goto L_0x0032
            androidx.constraintlayout.widget.b r0 = (androidx.constraintlayout.widget.b) r0
            r8 = r18
            z.h r2 = r8.f2631c
            boolean r2 = r2.f7786E0
            r0.resolveRtl(r1, r2)
            goto L_0x0034
        L_0x0032:
            r8 = r18
        L_0x0034:
            boolean r0 = r6.f2677d0
            r9 = -1
            if (r0 == 0) goto L_0x0058
            r0 = r1
            z.k r0 = (z.k) r0
            int r1 = r6.f2696n0
            int r2 = r6.f2698o0
            float r3 = r6.f2700p0
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x004c
            r0.setGuidePercent((float) r3)
            return
        L_0x004c:
            if (r1 == r9) goto L_0x0052
            r0.setGuideBegin(r1)
            return
        L_0x0052:
            if (r2 == r9) goto L_0x0057
            r0.setGuideEnd(r2)
        L_0x0057:
            return
        L_0x0058:
            int r0 = r6.f2683g0
            int r2 = r6.f2684h0
            int r10 = r6.f2686i0
            int r11 = r6.f2688j0
            int r5 = r6.f2690k0
            int r12 = r6.f2692l0
            float r13 = r6.f2694m0
            int r3 = r6.f2699p
            z.d r14 = z.C0820d.f7688c
            z.d r4 = z.C0820d.f7686a
            z.d r15 = z.C0820d.f7689d
            z.d r16 = z.C0820d.f7687b
            if (r3 == r9) goto L_0x008a
            java.lang.Object r0 = r7.get(r3)
            z.g r0 = (z.g) r0
            if (r0 == 0) goto L_0x0081
            float r2 = r6.f2703r
            int r3 = r6.f2701q
            r1.connectCircularConstraint(r0, r2, r3)
        L_0x0081:
            r0 = r1
            r10 = r4
            r2 = r6
            r11 = r14
            r1 = r15
            r12 = r16
            goto L_0x019b
        L_0x008a:
            if (r0 == r9) goto L_0x00a3
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x009f
            r3 = r4
            int r4 = r6.leftMargin
            r1 = r3
            r0 = r21
            r0.immediateConnect(r1, r2, r3, r4, r5)
            goto L_0x00a0
        L_0x009f:
            r1 = r4
        L_0x00a0:
            r3 = r1
            r1 = r14
            goto L_0x00bc
        L_0x00a3:
            r1 = r4
            if (r2 == r9) goto L_0x00a0
            java.lang.Object r0 = r7.get(r2)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x00a0
            int r4 = r6.leftMargin
            r0 = r21
            r3 = r14
            r0.immediateConnect(r1, r2, r3, r4, r5)
            r17 = r3
            r3 = r1
            r1 = r17
        L_0x00bc:
            if (r10 == r9) goto L_0x00d2
            java.lang.Object r0 = r7.get(r10)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x00cf
            int r4 = r6.rightMargin
            r0 = r21
            r5 = r12
            r0.immediateConnect(r1, r2, r3, r4, r5)
        L_0x00cf:
            r10 = r3
        L_0x00d0:
            r11 = r1
            goto L_0x00e8
        L_0x00d2:
            r10 = r3
            r5 = r12
            if (r11 == r9) goto L_0x00d0
            java.lang.Object r0 = r7.get(r11)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x00d0
            int r4 = r6.rightMargin
            r3 = r1
            r0 = r21
            r0.immediateConnect(r1, r2, r3, r4, r5)
            goto L_0x00d0
        L_0x00e8:
            int r0 = r6.f2685i
            if (r0 == r9) goto L_0x0108
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x0103
            int r4 = r6.topMargin
            int r5 = r6.f2709x
            r3 = r16
            r0 = r21
            r1 = r16
            r0.immediateConnect(r1, r2, r3, r4, r5)
            goto L_0x0105
        L_0x0103:
            r1 = r16
        L_0x0105:
            r3 = r1
            r1 = r15
            goto L_0x0126
        L_0x0108:
            r1 = r16
            int r0 = r6.f2687j
            if (r0 == r9) goto L_0x0105
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x0105
            int r4 = r6.topMargin
            int r5 = r6.f2709x
            r0 = r21
            r3 = r15
            r0.immediateConnect(r1, r2, r3, r4, r5)
            r17 = r3
            r3 = r1
            r1 = r17
        L_0x0126:
            int r0 = r6.f2689k
            if (r0 == r9) goto L_0x013f
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x013c
            int r4 = r6.bottomMargin
            int r5 = r6.f2711z
            r0 = r21
            r0.immediateConnect(r1, r2, r3, r4, r5)
        L_0x013c:
            r12 = r3
        L_0x013d:
            r14 = r1
            goto L_0x0158
        L_0x013f:
            r12 = r3
            int r0 = r6.f2691l
            if (r0 == r9) goto L_0x013d
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            z.g r2 = (z.g) r2
            if (r2 == 0) goto L_0x013d
            int r4 = r6.bottomMargin
            int r5 = r6.f2711z
            r3 = r1
            r0 = r21
            r0.immediateConnect(r1, r2, r3, r4, r5)
            goto L_0x013d
        L_0x0158:
            int r4 = r6.f2693m
            if (r4 == r9) goto L_0x016a
            z.d r5 = z.C0820d.f7690e
            r1 = r21
            r2 = r6
            r3 = r7
            r0 = r8
            r0.j(r1, r2, r3, r4, r5)
        L_0x0166:
            r0 = r21
            r1 = r14
            goto L_0x018a
        L_0x016a:
            r2 = r6
            int r4 = r2.f2695n
            if (r4 == r9) goto L_0x017a
            r0 = r18
            r1 = r21
            r3 = r23
            r5 = r12
            r0.j(r1, r2, r3, r4, r5)
            goto L_0x0166
        L_0x017a:
            int r4 = r2.f2697o
            if (r4 == r9) goto L_0x0166
            r0 = r18
            r1 = r21
            r3 = r23
            r5 = r14
            r0.j(r1, r2, r3, r4, r5)
            r0 = r1
            r1 = r5
        L_0x018a:
            r3 = 0
            int r4 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r4 < 0) goto L_0x0192
            r0.setHorizontalBiasPercent(r13)
        L_0x0192:
            float r4 = r2.f2650F
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x019b
            r0.setVerticalBiasPercent(r4)
        L_0x019b:
            if (r19 == 0) goto L_0x01aa
            int r3 = r2.f2663T
            if (r3 != r9) goto L_0x01a5
            int r4 = r2.f2664U
            if (r4 == r9) goto L_0x01aa
        L_0x01a5:
            int r4 = r2.f2664U
            r0.setOrigin(r3, r4)
        L_0x01aa:
            boolean r3 = r2.f2671a0
            z.f r4 = z.C0822f.f7703b
            z.f r5 = z.C0822f.f7702a
            z.f r6 = z.C0822f.f7705d
            z.f r7 = z.C0822f.f7704c
            r8 = -2
            r13 = 0
            if (r3 != 0) goto L_0x01df
            int r3 = r2.width
            if (r3 != r9) goto L_0x01d8
            boolean r3 = r2.f2666W
            if (r3 == 0) goto L_0x01c4
            r0.setHorizontalDimensionBehaviour(r7)
            goto L_0x01c7
        L_0x01c4:
            r0.setHorizontalDimensionBehaviour(r6)
        L_0x01c7:
            z.e r3 = r0.d(r10)
            int r10 = r2.leftMargin
            r3.f7700g = r10
            z.e r3 = r0.d(r11)
            int r10 = r2.rightMargin
            r3.f7700g = r10
            goto L_0x01ee
        L_0x01d8:
            r0.setHorizontalDimensionBehaviour(r7)
            r0.setWidth(r13)
            goto L_0x01ee
        L_0x01df:
            r0.setHorizontalDimensionBehaviour(r5)
            int r3 = r2.width
            r0.setWidth(r3)
            int r3 = r2.width
            if (r3 != r8) goto L_0x01ee
            r0.setHorizontalDimensionBehaviour(r4)
        L_0x01ee:
            boolean r3 = r2.f2673b0
            if (r3 != 0) goto L_0x0219
            int r3 = r2.height
            if (r3 != r9) goto L_0x0212
            boolean r3 = r2.f2667X
            if (r3 == 0) goto L_0x01fe
            r0.setVerticalDimensionBehaviour(r7)
            goto L_0x0201
        L_0x01fe:
            r0.setVerticalDimensionBehaviour(r6)
        L_0x0201:
            z.e r3 = r0.d(r12)
            int r4 = r2.topMargin
            r3.f7700g = r4
            z.e r1 = r0.d(r1)
            int r3 = r2.bottomMargin
            r1.f7700g = r3
            goto L_0x0228
        L_0x0212:
            r0.setVerticalDimensionBehaviour(r7)
            r0.setHeight(r13)
            goto L_0x0228
        L_0x0219:
            r0.setVerticalDimensionBehaviour(r5)
            int r1 = r2.height
            r0.setHeight(r1)
            int r1 = r2.height
            if (r1 != r8) goto L_0x0228
            r0.setVerticalDimensionBehaviour(r4)
        L_0x0228:
            java.lang.String r1 = r2.f2651G
            r0.setDimensionRatio(r1)
            float r1 = r2.f2652H
            r0.setHorizontalWeight(r1)
            float r1 = r2.f2653I
            r0.setVerticalWeight(r1)
            int r1 = r2.f2654J
            r0.setHorizontalChainStyle(r1)
            int r1 = r2.f2655K
            r0.setVerticalChainStyle(r1)
            int r1 = r2.f2669Z
            r0.setWrapBehaviorInParent(r1)
            int r1 = r2.f2656L
            int r3 = r2.N
            int r4 = r2.f2659P
            float r5 = r2.f2661R
            r0.setHorizontalMatchStyle(r1, r3, r4, r5)
            int r1 = r2.f2657M
            int r3 = r2.f2658O
            int r4 = r2.f2660Q
            float r2 = r2.f2662S
            r0.setVerticalMatchStyle(r1, r3, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a(boolean, android.view.View, z.g, androidx.constraintlayout.widget.ConstraintLayout$a, android.util.SparseArray):void");
    }

    public void addValueModifier(e eVar) {
        if (this.f2644q == null) {
            this.f2644q = new ArrayList();
        }
        this.f2644q.add(eVar);
    }

    public final View c(int i2) {
        return (View) this.f2629a.get(i2);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final z.g d(View view) {
        if (view == this) {
            return this.f2631c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof a) {
            return ((a) view.getLayoutParams()).f2702q0;
        }
        view.setLayoutParams(new a(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof a) {
            return ((a) view.getLayoutParams()).f2702q0;
        }
        return null;
    }

    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f2630b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                ((b) arrayList.get(i2)).updatePreDraw(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i4 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i5 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = (float) i4;
                        float f3 = (float) i5;
                        float f4 = (float) (i4 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        Canvas canvas2 = canvas;
                        canvas2.drawLine(f2, f3, f4, f3, paint);
                        float f5 = f2;
                        float parseInt4 = (float) (i5 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        float f6 = f4;
                        canvas2.drawLine(f6, f3, f4, parseInt4, paint);
                        float f7 = f3;
                        float f8 = parseInt4;
                        float f9 = f5;
                        canvas2.drawLine(f6, f8, f9, parseInt4, paint);
                        float f10 = f6;
                        float f11 = f9;
                        float f12 = f7;
                        canvas2.drawLine(f11, f8, f9, f12, paint);
                        float f13 = f12;
                        float f14 = f8;
                        float f15 = f13;
                        paint.setColor(-16711936);
                        float f16 = f10;
                        canvas2.drawLine(f11, f15, f16, f14, paint);
                        canvas2.drawLine(f11, f14, f16, f15, paint);
                    }
                }
            }
        }
    }

    public final void e(AttributeSet attributeSet, int i2, int i3) {
        h hVar = this.f2631c;
        hVar.setCompanionWidget(this);
        hVar.setMeasurer(this.f2643p);
        this.f2629a.put(getId(), this);
        this.f2637j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, D.h.f728b, i2, i3);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == 16) {
                    this.f2632d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2632d);
                } else if (index == 17) {
                    this.f2633e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2633e);
                } else if (index == 14) {
                    this.f2634f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2634f);
                } else if (index == 15) {
                    this.f2635g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2635g);
                } else if (index == 113) {
                    this.f2636i = obtainStyledAttributes.getInt(index, this.f2636i);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            g(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f2638k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        g gVar = new g();
                        this.f2637j = gVar;
                        gVar.load(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f2637j = null;
                    }
                    this.f2639l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        hVar.setOptimizationLevel(this.f2636i);
    }

    public final boolean f() {
        if ((getContext().getApplicationInfo().flags & 4194304) == 0 || 1 != getLayoutDirection()) {
            return false;
        }
        return true;
    }

    public void fillMetrics(g gVar) {
        this.f2642o = gVar;
        this.f2631c.fillMetrics(gVar);
    }

    public void forceLayout() {
        this.h = true;
        super.forceLayout();
    }

    public void g(int i2) {
        this.f2638k = new e(getContext(), this, i2);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f2635g;
    }

    public int getMaxWidth() {
        return this.f2634f;
    }

    public int getMinHeight() {
        return this.f2633e;
    }

    public int getMinWidth() {
        return this.f2632d;
    }

    public int getOptimizationLevel() {
        return this.f2631c.f7795N0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        h hVar = this.f2631c;
        if (hVar.f7753l == null) {
            int id2 = getId();
            if (id2 != -1) {
                hVar.f7753l = getContext().getResources().getResourceEntryName(id2);
            } else {
                hVar.f7753l = "parent";
            }
        }
        if (hVar.f7760o0 == null) {
            hVar.setDebugName(hVar.f7753l);
            Log.v("ConstraintLayout", " setDebugName " + hVar.f7760o0);
        }
        Iterator it = hVar.f7865z0.iterator();
        while (it.hasNext()) {
            z.g gVar = (z.g) it.next();
            View view = (View) gVar.f7754l0;
            if (view != null) {
                if (gVar.f7753l == null && (id = view.getId()) != -1) {
                    gVar.f7753l = getContext().getResources().getResourceEntryName(id);
                }
                if (gVar.f7760o0 == null) {
                    gVar.setDebugName(gVar.f7753l);
                    Log.v("ConstraintLayout", " setDebugName " + gVar.f7760o0);
                }
            }
        }
        hVar.getSceneString(sb);
        return sb.toString();
    }

    public final void h(int i2, int i3, int i4, int i5, boolean z2, boolean z3) {
        d dVar = this.f2643p;
        int i6 = dVar.f2727e;
        int resolveSizeAndState = View.resolveSizeAndState(i4 + dVar.f2726d, i2, 0);
        int min = Math.min(this.f2634f, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f2635g, View.resolveSizeAndState(i5 + i6, i3, 0) & 16777215);
        if (z2) {
            min |= 16777216;
        }
        if (z3) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:199:0x0441  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x0450  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x04f4  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x0505  */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x050a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x06c0  */
    /* JADX WARNING: Removed duplicated region for block: B:392:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0162  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01d7  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01de A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(z.h r26, int r27, int r28, int r29) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            int r3 = android.view.View.MeasureSpec.getMode(r28)
            int r4 = android.view.View.MeasureSpec.getSize(r28)
            int r5 = android.view.View.MeasureSpec.getMode(r29)
            int r6 = android.view.View.MeasureSpec.getSize(r29)
            int r7 = r0.getPaddingTop()
            r8 = 0
            int r12 = java.lang.Math.max(r8, r7)
            int r7 = r0.getPaddingBottom()
            int r13 = java.lang.Math.max(r8, r7)
            int r15 = r12 + r13
            int r14 = r0.getPaddingWidth()
            androidx.constraintlayout.widget.d r9 = r0.f2643p
            r10 = r28
            r11 = r29
            r9.captureLayoutInfo(r10, r11, r12, r13, r14, r15)
            int r7 = r0.getPaddingStart()
            int r7 = java.lang.Math.max(r8, r7)
            int r9 = r0.getPaddingEnd()
            int r9 = java.lang.Math.max(r8, r9)
            if (r7 > 0) goto L_0x0054
            if (r9 <= 0) goto L_0x004b
            goto L_0x0054
        L_0x004b:
            int r7 = r0.getPaddingLeft()
            int r7 = java.lang.Math.max(r8, r7)
            goto L_0x005b
        L_0x0054:
            boolean r10 = r0.f()
            if (r10 == 0) goto L_0x005b
            r7 = r9
        L_0x005b:
            int r4 = r4 - r14
            int r6 = r6 - r15
            androidx.constraintlayout.widget.d r9 = r0.f2643p
            int r10 = r9.f2727e
            int r9 = r9.f2726d
            z.f r11 = z.C0822f.f7702a
            int r13 = r0.getChildCount()
            z.f r14 = z.C0822f.f7703b
            r15 = 1073741824(0x40000000, float:2.0)
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r8) goto L_0x009d
            if (r3 == 0) goto L_0x0085
            if (r3 == r15) goto L_0x007a
            r29 = r9
            r9 = r11
        L_0x0078:
            r15 = 0
            goto L_0x00ac
        L_0x007a:
            int r15 = r0.f2634f
            int r15 = r15 - r9
            int r15 = java.lang.Math.min(r15, r4)
            r29 = r9
            r9 = r11
            goto L_0x00ac
        L_0x0085:
            if (r13 != 0) goto L_0x0096
            int r15 = r0.f2632d
            r8 = 0
            int r16 = java.lang.Math.max(r8, r15)
            r29 = r9
            r9 = r14
            r15 = r16
        L_0x0093:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x00ac
        L_0x0096:
            r8 = 0
            r29 = r9
            r9 = r14
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x0078
        L_0x009d:
            r8 = 0
            if (r13 != 0) goto L_0x00aa
            int r15 = r0.f2632d
            int r15 = java.lang.Math.max(r8, r15)
        L_0x00a6:
            r29 = r9
            r9 = r14
            goto L_0x0093
        L_0x00aa:
            r15 = r4
            goto L_0x00a6
        L_0x00ac:
            if (r5 == r8) goto L_0x00d9
            if (r5 == 0) goto L_0x00c5
            r8 = 1073741824(0x40000000, float:2.0)
            if (r5 == r8) goto L_0x00b9
            r17 = r10
            r8 = r11
            r13 = 0
            goto L_0x00e5
        L_0x00b9:
            int r8 = r0.f2635g
            int r8 = r8 - r10
            int r8 = java.lang.Math.min(r8, r6)
            r13 = r8
            r17 = r10
            r8 = r11
            goto L_0x00e5
        L_0x00c5:
            if (r13 != 0) goto L_0x00d4
            int r8 = r0.f2633e
            r13 = 0
            int r16 = java.lang.Math.max(r13, r8)
            r17 = r10
            r8 = r14
            r13 = r16
            goto L_0x00e5
        L_0x00d4:
            r13 = 0
        L_0x00d5:
            r17 = r10
            r8 = r14
            goto L_0x00e5
        L_0x00d9:
            r8 = 0
            if (r13 != 0) goto L_0x00e3
            int r13 = r0.f2633e
            int r13 = java.lang.Math.max(r8, r13)
            goto L_0x00d5
        L_0x00e3:
            r13 = r6
            goto L_0x00d5
        L_0x00e5:
            int r10 = r1.k()
            if (r15 != r10) goto L_0x00f4
            int r10 = r1.f()
            if (r13 == r10) goto L_0x00f2
            goto L_0x00f4
        L_0x00f2:
            r10 = 0
            goto L_0x00f8
        L_0x00f4:
            r1.invalidateMeasures()
            goto L_0x00f2
        L_0x00f8:
            r1.setX(r10)
            r1.setY(r10)
            int r10 = r0.f2634f
            int r10 = r10 - r29
            r1.setMaxWidth(r10)
            int r10 = r0.f2635g
            int r10 = r10 - r17
            r1.setMaxHeight(r10)
            r10 = 0
            r1.setMinWidth(r10)
            r1.setMinHeight(r10)
            r1.setHorizontalDimensionBehaviour(r9)
            r1.setWidth(r15)
            r1.setVerticalDimensionBehaviour(r8)
            r1.setHeight(r13)
            int r8 = r0.f2632d
            int r8 = r8 - r29
            r1.setMinWidth(r8)
            int r8 = r0.f2633e
            int r8 = r8 - r17
            r1.setMinHeight(r8)
            r1.f7789H0 = r7
            r1.f7790I0 = r12
            A.b r7 = r1.f7782A0
            r7.getClass()
            A.c r8 = r1.f7785D0
            java.util.ArrayList r9 = r1.f7865z0
            int r9 = r9.size()
            int r10 = r1.k()
            int r12 = r1.f()
            r13 = 128(0x80, float:1.794E-43)
            boolean r13 = z.n.b(r2, r13)
            r29 = 1
            r15 = 64
            if (r13 != 0) goto L_0x015b
            boolean r2 = z.n.b(r2, r15)
            if (r2 == 0) goto L_0x0159
            goto L_0x015b
        L_0x0159:
            r2 = 0
            goto L_0x015c
        L_0x015b:
            r2 = 1
        L_0x015c:
            z.f r15 = z.C0822f.f7704c
            r18 = 0
            if (r2 == 0) goto L_0x01be
            r0 = 0
        L_0x0163:
            if (r0 >= r9) goto L_0x01be
            r27 = r2
            java.util.ArrayList r2 = r1.f7865z0
            java.lang.Object r2 = r2.get(r0)
            z.g r2 = (z.g) r2
            r19 = r0
            z.f[] r0 = r2.f7728W
            r20 = r0
            r16 = 0
            r0 = r20[r16]
            if (r0 != r15) goto L_0x017e
            r21 = 1
            goto L_0x0180
        L_0x017e:
            r21 = 0
        L_0x0180:
            r0 = r20[r29]
            if (r0 != r15) goto L_0x0186
            r0 = 1
            goto L_0x0187
        L_0x0186:
            r0 = 0
        L_0x0187:
            if (r21 == 0) goto L_0x0193
            if (r0 == 0) goto L_0x0193
            float r0 = r2.f7733a0
            int r0 = (r0 > r18 ? 1 : (r0 == r18 ? 0 : -1))
            if (r0 <= 0) goto L_0x0193
            r0 = 1
            goto L_0x0194
        L_0x0193:
            r0 = 0
        L_0x0194:
            boolean r20 = r2.q()
            if (r20 == 0) goto L_0x019e
            if (r0 == 0) goto L_0x019e
        L_0x019c:
            r0 = 0
            goto L_0x01c2
        L_0x019e:
            boolean r20 = r2.r()
            if (r20 == 0) goto L_0x01a7
            if (r0 == 0) goto L_0x01a7
            goto L_0x019c
        L_0x01a7:
            boolean r0 = r2 instanceof z.p
            if (r0 == 0) goto L_0x01ac
            goto L_0x019c
        L_0x01ac:
            boolean r0 = r2.q()
            if (r0 != 0) goto L_0x019c
            boolean r0 = r2.r()
            if (r0 == 0) goto L_0x01b9
            goto L_0x019c
        L_0x01b9:
            int r0 = r19 + 1
            r2 = r27
            goto L_0x0163
        L_0x01be:
            r27 = r2
            r0 = r27
        L_0x01c2:
            if (r0 == 0) goto L_0x01d7
            u.g r2 = u.f.f6946r
            if (r2 == 0) goto L_0x01d7
            r19 = r8
            r20 = r9
            long r8 = r2.f6962a
            r21 = 1
            long r8 = r8 + r21
            r2.f6962a = r8
        L_0x01d4:
            r8 = 1073741824(0x40000000, float:2.0)
            goto L_0x01dc
        L_0x01d7:
            r19 = r8
            r20 = r9
            goto L_0x01d4
        L_0x01dc:
            if (r3 != r8) goto L_0x01e0
            if (r5 == r8) goto L_0x01e2
        L_0x01e0:
            if (r13 == 0) goto L_0x01e4
        L_0x01e2:
            r2 = 1
            goto L_0x01e5
        L_0x01e4:
            r2 = 0
        L_0x01e5:
            r0 = r0 & r2
            if (r0 == 0) goto L_0x0441
            int[] r8 = r1.f7711E
            r16 = 0
            r8 = r8[r16]
            int r4 = java.lang.Math.min(r8, r4)
            int[] r8 = r1.f7711E
            r8 = r8[r29]
            int r6 = java.lang.Math.min(r8, r6)
            r8 = 1073741824(0x40000000, float:2.0)
            if (r3 != r8) goto L_0x020a
            int r9 = r1.k()
            if (r9 == r4) goto L_0x020a
            r1.setWidth(r4)
            r1.invalidateGraph()
        L_0x020a:
            if (r5 != r8) goto L_0x0218
            int r4 = r1.f()
            if (r4 == r6) goto L_0x0218
            r1.setHeight(r6)
            r1.invalidateGraph()
        L_0x0218:
            A.f r4 = r1.f7783B0
            if (r3 != r8) goto L_0x03a8
            if (r5 != r8) goto L_0x03a8
            boolean r6 = r4.f15b
            z.h r8 = r4.f14a
            if (r6 != 0) goto L_0x022b
            boolean r6 = r4.f16c
            if (r6 == 0) goto L_0x0229
            goto L_0x022b
        L_0x0229:
            r2 = 0
            goto L_0x0260
        L_0x022b:
            java.util.ArrayList r6 = r8.f7865z0
            java.util.Iterator r6 = r6.iterator()
        L_0x0231:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x024e
            java.lang.Object r9 = r6.next()
            z.g r9 = (z.g) r9
            r9.ensureWidgetRuns()
            r2 = 0
            r9.f7732a = r2
            A.n r2 = r9.f7738d
            r2.l()
            A.p r2 = r9.f7740e
            r2.k()
            goto L_0x0231
        L_0x024e:
            r8.ensureWidgetRuns()
            r2 = 0
            r8.f7732a = r2
            A.n r6 = r8.f7738d
            r6.l()
            A.p r6 = r8.f7740e
            r6.k()
            r4.f16c = r2
        L_0x0260:
            z.h r6 = r4.f17d
            r4.b(r6)
            r8.setX(r2)
            r8.setY(r2)
            z.f r6 = r8.e(r2)
            r2 = 1
            z.f r9 = r8.e(r2)
            boolean r2 = r4.f15b
            if (r2 == 0) goto L_0x027b
            r4.buildGraph()
        L_0x027b:
            int r2 = r8.l()
            r21 = r0
            int r0 = r8.m()
            r22 = r10
            A.n r10 = r8.f7738d
            A.h r10 = r10.h
            r10.resolve(r2)
            A.p r10 = r8.f7740e
            A.h r10 = r10.h
            r10.resolve(r0)
            r4.measureWidgets()
            java.util.ArrayList r10 = r4.f18e
            if (r6 == r14) goto L_0x02a4
            if (r9 != r14) goto L_0x029f
            goto L_0x02a4
        L_0x029f:
            r23 = r0
            r24 = r2
            goto L_0x02fa
        L_0x02a4:
            if (r13 == 0) goto L_0x02bd
            java.util.Iterator r23 = r10.iterator()
        L_0x02aa:
            boolean r24 = r23.hasNext()
            if (r24 == 0) goto L_0x02bd
            java.lang.Object r24 = r23.next()
            A.s r24 = (A.s) r24
            boolean r24 = r24.i()
            if (r24 != 0) goto L_0x02aa
            r13 = 0
        L_0x02bd:
            if (r13 == 0) goto L_0x02dc
            if (r6 != r14) goto L_0x02dc
            r8.setHorizontalDimensionBehaviour(r11)
            r23 = r0
            r24 = r2
            r0 = 0
            int r2 = r4.c(r8, r0)
            r8.setWidth(r2)
            A.n r0 = r8.f7738d
            A.i r0 = r0.f57e
            int r2 = r8.k()
            r0.resolve(r2)
            goto L_0x02e0
        L_0x02dc:
            r23 = r0
            r24 = r2
        L_0x02e0:
            if (r13 == 0) goto L_0x02fa
            if (r9 != r14) goto L_0x02fa
            r8.setVerticalDimensionBehaviour(r11)
            r2 = 1
            int r0 = r4.c(r8, r2)
            r8.setHeight(r0)
            A.p r0 = r8.f7740e
            A.i r0 = r0.f57e
            int r2 = r8.f()
            r0.resolve(r2)
        L_0x02fa:
            z.f[] r0 = r8.f7728W
            r16 = 0
            r0 = r0[r16]
            z.f r2 = z.C0822f.f7705d
            if (r0 == r11) goto L_0x0309
            if (r0 != r2) goto L_0x0307
            goto L_0x0309
        L_0x0307:
            r0 = 0
            goto L_0x0345
        L_0x0309:
            int r0 = r8.k()
            int r0 = r0 + r24
            A.n r13 = r8.f7738d
            A.h r13 = r13.f60i
            r13.resolve(r0)
            A.n r13 = r8.f7738d
            A.i r13 = r13.f57e
            int r0 = r0 - r24
            r13.resolve(r0)
            r4.measureWidgets()
            z.f[] r0 = r8.f7728W
            r13 = 1
            r0 = r0[r13]
            if (r0 == r11) goto L_0x032b
            if (r0 != r2) goto L_0x0341
        L_0x032b:
            int r0 = r8.f()
            int r0 = r0 + r23
            A.p r2 = r8.f7740e
            A.h r2 = r2.f60i
            r2.resolve(r0)
            A.p r2 = r8.f7740e
            A.i r2 = r2.f57e
            int r0 = r0 - r23
            r2.resolve(r0)
        L_0x0341:
            r4.measureWidgets()
            r0 = 1
        L_0x0345:
            java.util.Iterator r2 = r10.iterator()
        L_0x0349:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0362
            java.lang.Object r4 = r2.next()
            A.s r4 = (A.s) r4
            z.g r11 = r4.f54b
            if (r11 != r8) goto L_0x035e
            boolean r11 = r4.f59g
            if (r11 != 0) goto L_0x035e
            goto L_0x0349
        L_0x035e:
            r4.applyToWidget()
            goto L_0x0349
        L_0x0362:
            java.util.Iterator r2 = r10.iterator()
        L_0x0366:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x039b
            java.lang.Object r4 = r2.next()
            A.s r4 = (A.s) r4
            if (r0 != 0) goto L_0x0379
            z.g r10 = r4.f54b
            if (r10 != r8) goto L_0x0379
            goto L_0x0366
        L_0x0379:
            A.h r10 = r4.h
            boolean r10 = r10.f29j
            if (r10 != 0) goto L_0x0381
        L_0x037f:
            r0 = 0
            goto L_0x039c
        L_0x0381:
            A.h r10 = r4.f60i
            boolean r10 = r10.f29j
            if (r10 != 0) goto L_0x038c
            boolean r10 = r4 instanceof A.l
            if (r10 != 0) goto L_0x038c
            goto L_0x037f
        L_0x038c:
            A.i r10 = r4.f57e
            boolean r10 = r10.f29j
            if (r10 != 0) goto L_0x0366
            boolean r10 = r4 instanceof A.d
            if (r10 != 0) goto L_0x0366
            boolean r4 = r4 instanceof A.l
            if (r4 != 0) goto L_0x0366
            goto L_0x037f
        L_0x039b:
            r0 = 1
        L_0x039c:
            r8.setHorizontalDimensionBehaviour(r6)
            r8.setVerticalDimensionBehaviour(r9)
            r2 = r0
            r0 = 1073741824(0x40000000, float:2.0)
            r4 = 2
            goto L_0x0431
        L_0x03a8:
            r21 = r0
            r22 = r10
            boolean r0 = r4.f15b
            z.h r2 = r4.f14a
            if (r0 == 0) goto L_0x0401
            java.util.ArrayList r0 = r2.f7865z0
            java.util.Iterator r0 = r0.iterator()
        L_0x03b8:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x03e1
            java.lang.Object r6 = r0.next()
            z.g r6 = (z.g) r6
            r6.ensureWidgetRuns()
            r8 = 0
            r6.f7732a = r8
            A.n r9 = r6.f7738d
            A.i r10 = r9.f57e
            r10.f29j = r8
            r9.f59g = r8
            r9.l()
            A.p r6 = r6.f7740e
            A.i r9 = r6.f57e
            r9.f29j = r8
            r6.f59g = r8
            r6.k()
            goto L_0x03b8
        L_0x03e1:
            r8 = 0
            r2.ensureWidgetRuns()
            r2.f7732a = r8
            A.n r0 = r2.f7738d
            A.i r6 = r0.f57e
            r6.f29j = r8
            r0.f59g = r8
            r0.l()
            A.p r0 = r2.f7740e
            A.i r6 = r0.f57e
            r6.f29j = r8
            r0.f59g = r8
            r0.k()
            r4.buildGraph()
            goto L_0x0402
        L_0x0401:
            r8 = 0
        L_0x0402:
            z.h r0 = r4.f17d
            r4.b(r0)
            r2.setX(r8)
            r2.setY(r8)
            A.n r0 = r2.f7738d
            A.h r0 = r0.h
            r0.resolve(r8)
            A.p r0 = r2.f7740e
            A.h r0 = r0.h
            r0.resolve(r8)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r3 != r0) goto L_0x0425
            boolean r2 = r1.z(r8, r13)
            r4 = 1
            goto L_0x0427
        L_0x0425:
            r2 = 1
            r4 = 0
        L_0x0427:
            if (r5 != r0) goto L_0x0431
            r6 = 1
            boolean r8 = r1.z(r6, r13)
            r2 = r2 & r8
            int r4 = r4 + 1
        L_0x0431:
            if (r2 == 0) goto L_0x0447
            if (r3 != r0) goto L_0x0437
            r3 = 1
            goto L_0x0438
        L_0x0437:
            r3 = 0
        L_0x0438:
            if (r5 != r0) goto L_0x043c
            r0 = 1
            goto L_0x043d
        L_0x043c:
            r0 = 0
        L_0x043d:
            r1.updateFromRuns(r3, r0)
            goto L_0x0447
        L_0x0441:
            r21 = r0
            r22 = r10
            r2 = 0
            r4 = 0
        L_0x0447:
            if (r2 == 0) goto L_0x044c
            r0 = 2
            if (r4 == r0) goto L_0x06bc
        L_0x044c:
            int r0 = r1.f7795N0
            if (r20 <= 0) goto L_0x04f0
            java.util.ArrayList r2 = r1.f7865z0
            int r2 = r2.size()
            r3 = 64
            boolean r3 = r1.B(r3)
            A.c r4 = r1.f7785D0
            r8 = 0
        L_0x045f:
            if (r8 >= r2) goto L_0x04eb
            java.util.ArrayList r5 = r1.f7865z0
            java.lang.Object r5 = r5.get(r8)
            z.g r5 = (z.g) r5
            boolean r6 = r5 instanceof z.k
            if (r6 == 0) goto L_0x046f
            goto L_0x04e7
        L_0x046f:
            boolean r6 = r5 instanceof z.C0817a
            if (r6 == 0) goto L_0x0475
            goto L_0x04e7
        L_0x0475:
            boolean r6 = r5.f7715I
            if (r6 == 0) goto L_0x047b
            goto L_0x04e7
        L_0x047b:
            if (r3 == 0) goto L_0x0492
            A.n r6 = r5.f7738d
            if (r6 == 0) goto L_0x0492
            A.p r9 = r5.f7740e
            if (r9 == 0) goto L_0x0492
            A.i r6 = r6.f57e
            boolean r6 = r6.f29j
            if (r6 == 0) goto L_0x0492
            A.i r6 = r9.f57e
            boolean r6 = r6.f29j
            if (r6 == 0) goto L_0x0492
            goto L_0x04e7
        L_0x0492:
            r10 = 0
            z.f r6 = r5.e(r10)
            r13 = 1
            z.f r9 = r5.e(r13)
            if (r6 != r15) goto L_0x04aa
            int r10 = r5.f7769t
            if (r10 == r13) goto L_0x04aa
            if (r9 != r15) goto L_0x04aa
            int r10 = r5.f7771u
            if (r10 == r13) goto L_0x04aa
            r10 = 1
            goto L_0x04ab
        L_0x04aa:
            r10 = 0
        L_0x04ab:
            if (r10 != 0) goto L_0x04e0
            boolean r11 = r1.B(r13)
            if (r11 == 0) goto L_0x04e0
            boolean r11 = r5 instanceof z.p
            if (r11 != 0) goto L_0x04e0
            if (r6 != r15) goto L_0x04c6
            int r11 = r5.f7769t
            if (r11 != 0) goto L_0x04c6
            if (r9 == r15) goto L_0x04c6
            boolean r11 = r5.q()
            if (r11 != 0) goto L_0x04c6
            r10 = 1
        L_0x04c6:
            if (r9 != r15) goto L_0x04d5
            int r11 = r5.f7771u
            if (r11 != 0) goto L_0x04d5
            if (r6 == r15) goto L_0x04d5
            boolean r11 = r5.q()
            if (r11 != 0) goto L_0x04d5
            r10 = 1
        L_0x04d5:
            if (r6 == r15) goto L_0x04d9
            if (r9 != r15) goto L_0x04e0
        L_0x04d9:
            float r6 = r5.f7733a0
            int r6 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r6 <= 0) goto L_0x04e0
            r10 = 1
        L_0x04e0:
            if (r10 == 0) goto L_0x04e3
            goto L_0x04e7
        L_0x04e3:
            r10 = 0
            r7.a(r10, r4, r5)
        L_0x04e7:
            int r8 = r8 + 1
            goto L_0x045f
        L_0x04eb:
            androidx.constraintlayout.widget.d r4 = (androidx.constraintlayout.widget.d) r4
            r4.didMeasures()
        L_0x04f0:
            u.g r2 = r1.f7787F0
            if (r2 == 0) goto L_0x04f7
            java.lang.System.nanoTime()
        L_0x04f7:
            r7.updateHierarchy(r1)
            java.util.ArrayList r2 = r7.f0a
            int r3 = r2.size()
            r4 = r22
            r10 = 0
            if (r20 <= 0) goto L_0x0508
            r7.b(r1, r10, r4, r12)
        L_0x0508:
            if (r3 <= 0) goto L_0x06b9
            z.f[] r5 = r1.f7728W
            r6 = r5[r10]
            if (r6 != r14) goto L_0x0513
            r8 = 1
        L_0x0511:
            r13 = 1
            goto L_0x0515
        L_0x0513:
            r8 = 0
            goto L_0x0511
        L_0x0515:
            r5 = r5[r13]
            if (r5 != r14) goto L_0x051b
            r5 = 1
            goto L_0x051c
        L_0x051b:
            r5 = 0
        L_0x051c:
            int r6 = r1.k()
            z.h r9 = r7.f2c
            int r11 = r9.f7746h0
            int r6 = java.lang.Math.max(r6, r11)
            int r11 = r1.f()
            int r9 = r9.f7748i0
            int r9 = java.lang.Math.max(r11, r9)
            r13 = r9
            r9 = 0
            r11 = 0
        L_0x0535:
            z.d r14 = z.C0820d.f7689d
            z.d r15 = z.C0820d.f7688c
            if (r9 >= r3) goto L_0x05d7
            java.lang.Object r16 = r2.get(r9)
            r10 = r16
            z.g r10 = (z.g) r10
            r28 = r5
            boolean r5 = r10 instanceof z.p
            if (r5 != 0) goto L_0x0553
            r20 = r0
            r16 = r8
            r18 = r9
            r9 = r19
            goto L_0x05c9
        L_0x0553:
            int r5 = r10.k()
            r16 = r8
            int r8 = r10.f()
            r18 = r9
            r9 = r19
            r19 = r11
            r11 = 1
            boolean r20 = r7.a(r11, r9, r10)
            r11 = r19 | r20
            r19 = r11
            int r11 = r10.k()
            r20 = r0
            int r0 = r10.f()
            if (r11 == r5) goto L_0x059c
            r10.setWidth(r11)
            if (r16 == 0) goto L_0x059a
            int r5 = r10.l()
            int r11 = r10.f7730Y
            int r5 = r5 + r11
            if (r5 <= r6) goto L_0x059a
            int r5 = r10.l()
            int r11 = r10.f7730Y
            int r5 = r5 + r11
            z.e r11 = r10.d(r15)
            int r11 = r11.d()
            int r11 = r11 + r5
            int r6 = java.lang.Math.max(r6, r11)
        L_0x059a:
            r19 = 1
        L_0x059c:
            if (r0 == r8) goto L_0x05c2
            r10.setHeight(r0)
            if (r28 == 0) goto L_0x05c0
            int r0 = r10.m()
            int r5 = r10.f7731Z
            int r0 = r0 + r5
            if (r0 <= r13) goto L_0x05c0
            int r0 = r10.m()
            int r5 = r10.f7731Z
            int r0 = r0 + r5
            z.e r5 = r10.d(r14)
            int r5 = r5.d()
            int r5 = r5 + r0
            int r13 = java.lang.Math.max(r13, r5)
        L_0x05c0:
            r19 = 1
        L_0x05c2:
            z.p r10 = (z.p) r10
            boolean r0 = r10.f7860H0
            r0 = r19 | r0
            r11 = r0
        L_0x05c9:
            int r0 = r18 + 1
            r5 = r28
            r19 = r9
            r8 = r16
            r10 = 0
            r9 = r0
            r0 = r20
            goto L_0x0535
        L_0x05d7:
            r20 = r0
            r28 = r5
            r16 = r8
            r9 = r19
            r19 = r11
            r8 = 0
        L_0x05e2:
            r0 = 2
            if (r8 >= r0) goto L_0x06b7
            r5 = 0
        L_0x05e6:
            if (r5 >= r3) goto L_0x06a4
            java.lang.Object r10 = r2.get(r5)
            z.g r10 = (z.g) r10
            boolean r11 = r10 instanceof z.l
            if (r11 == 0) goto L_0x05f6
            boolean r11 = r10 instanceof z.p
            if (r11 == 0) goto L_0x0619
        L_0x05f6:
            boolean r11 = r10 instanceof z.k
            if (r11 == 0) goto L_0x05fb
            goto L_0x0619
        L_0x05fb:
            int r11 = r10.f7756m0
            r0 = 8
            if (r11 != r0) goto L_0x0602
            goto L_0x0619
        L_0x0602:
            if (r21 == 0) goto L_0x0615
            A.n r0 = r10.f7738d
            A.i r0 = r0.f57e
            boolean r0 = r0.f29j
            if (r0 == 0) goto L_0x0615
            A.p r0 = r10.f7740e
            A.i r0 = r0.f57e
            boolean r0 = r0.f29j
            if (r0 == 0) goto L_0x0615
            goto L_0x0619
        L_0x0615:
            boolean r0 = r10 instanceof z.p
            if (r0 == 0) goto L_0x0621
        L_0x0619:
            r18 = r2
            r22 = r3
            r23 = r5
            goto L_0x069b
        L_0x0621:
            int r0 = r10.k()
            int r11 = r10.f()
            r18 = r2
            int r2 = r10.f7745g0
            r22 = r3
            r3 = 1
            if (r8 != r3) goto L_0x0633
            r3 = 2
        L_0x0633:
            boolean r3 = r7.a(r3, r9, r10)
            r3 = r19 | r3
            r19 = r3
            int r3 = r10.k()
            r23 = r5
            int r5 = r10.f()
            if (r3 == r0) goto L_0x066b
            r10.setWidth(r3)
            if (r16 == 0) goto L_0x0669
            int r0 = r10.l()
            int r3 = r10.f7730Y
            int r0 = r0 + r3
            if (r0 <= r6) goto L_0x0669
            int r0 = r10.l()
            int r3 = r10.f7730Y
            int r0 = r0 + r3
            z.e r3 = r10.d(r15)
            int r3 = r3.d()
            int r3 = r3 + r0
            int r6 = java.lang.Math.max(r6, r3)
        L_0x0669:
            r19 = 1
        L_0x066b:
            if (r5 == r11) goto L_0x0691
            r10.setHeight(r5)
            if (r28 == 0) goto L_0x068f
            int r0 = r10.m()
            int r3 = r10.f7731Z
            int r0 = r0 + r3
            if (r0 <= r13) goto L_0x068f
            int r0 = r10.m()
            int r3 = r10.f7731Z
            int r0 = r0 + r3
            z.e r3 = r10.d(r14)
            int r3 = r3.d()
            int r3 = r3 + r0
            int r13 = java.lang.Math.max(r13, r3)
        L_0x068f:
            r19 = 1
        L_0x0691:
            boolean r0 = r10.f7713G
            if (r0 == 0) goto L_0x069b
            int r0 = r10.f7745g0
            if (r2 == r0) goto L_0x069b
            r19 = 1
        L_0x069b:
            int r5 = r23 + 1
            r2 = r18
            r3 = r22
            r0 = 2
            goto L_0x05e6
        L_0x06a4:
            r18 = r2
            r22 = r3
            if (r19 == 0) goto L_0x06b7
            int r8 = r8 + 1
            r7.b(r1, r8, r4, r12)
            r2 = r18
            r3 = r22
            r19 = 0
            goto L_0x05e2
        L_0x06b7:
            r0 = r20
        L_0x06b9:
            r1.setOptimizationLevel(r0)
        L_0x06bc:
            u.g r0 = r1.f7787F0
            if (r0 == 0) goto L_0x06c3
            java.lang.System.nanoTime()
        L_0x06c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.i(z.h, int, int, int):void");
    }

    public final void j(z.g gVar, a aVar, SparseArray sparseArray, int i2, C0820d dVar) {
        View view = (View) this.f2629a.get(i2);
        z.g gVar2 = (z.g) sparseArray.get(i2);
        if (gVar2 != null && view != null && (view.getLayoutParams() instanceof a)) {
            aVar.f2675c0 = true;
            C0820d dVar2 = C0820d.f7690e;
            if (dVar == dVar2) {
                a aVar2 = (a) view.getLayoutParams();
                aVar2.f2675c0 = true;
                aVar2.f2702q0.setHasBaseline(true);
            }
            gVar.d(dVar2).b(gVar2.d(dVar), aVar.f2648D, aVar.f2647C, true);
            gVar.setHasBaseline(true);
            gVar.d(C0820d.f7687b).reset();
            gVar.d(C0820d.f7689d).reset();
        }
    }

    public void loadLayoutDescription(int i2) {
        if (i2 != 0) {
            try {
                this.f2638k = new e(getContext(), this, i2);
            } catch (Resources.NotFoundException unused) {
                this.f2638k = null;
            }
        } else {
            this.f2638k = null;
        }
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            a aVar = (a) childAt.getLayoutParams();
            z.g gVar = aVar.f2702q0;
            if ((childAt.getVisibility() != 8 || aVar.f2677d0 || aVar.f2679e0 || isInEditMode) && !aVar.f2681f0) {
                int l2 = gVar.l();
                int m2 = gVar.m();
                int k2 = gVar.k() + l2;
                int f2 = gVar.f() + m2;
                childAt.layout(l2, m2, k2, f2);
                if ((childAt instanceof l) && (content = ((l) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(l2, m2, k2, f2);
                }
            }
        }
        ArrayList arrayList = this.f2630b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                ((b) arrayList.get(i7)).updatePostLayout(this);
            }
        }
    }

    public void onMeasure(int i2, int i3) {
        boolean z2;
        z.g gVar;
        if (this.f2642o != null) {
            System.nanoTime();
            g gVar2 = this.f2642o;
            getChildCount();
            gVar2.getClass();
            this.f2642o.getClass();
        }
        boolean z3 = this.h;
        ArrayList arrayList = this.f2644q;
        h hVar = this.f2631c;
        if (arrayList != null) {
            View.MeasureSpec.getSize(i2);
            View.MeasureSpec.getSize(i3);
            Iterator it = this.f2644q.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    Iterator it2 = hVar.f7865z0.iterator();
                    if (it2.hasNext()) {
                        View view = (View) ((z.g) it2.next()).f7754l0;
                        view.getId();
                        a aVar = (a) view.getLayoutParams();
                        throw null;
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        this.h = z3;
        if (!z3) {
            int childCount = getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                } else if (getChildAt(i4).isLayoutRequested()) {
                    this.h = true;
                    break;
                } else {
                    i4++;
                }
            }
        }
        hVar.setRtl(f());
        if (this.h) {
            this.h = false;
            int childCount2 = getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount2) {
                    z2 = false;
                    break;
                } else if (getChildAt(i5).isLayoutRequested()) {
                    z2 = true;
                    break;
                } else {
                    i5++;
                }
            }
            if (z2) {
                boolean isInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i6 = 0; i6 < childCount3; i6++) {
                    z.g d3 = d(getChildAt(i6));
                    if (d3 != null) {
                        d3.reset();
                    }
                }
                if (isInEditMode) {
                    for (int i7 = 0; i7 < childCount3; i7++) {
                        View childAt = getChildAt(i7);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int indexOf = resourceName.indexOf(47);
                            if (indexOf != -1) {
                                resourceName = resourceName.substring(indexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View view2 = (View) this.f2629a.get(id);
                                if (view2 == null && (view2 = findViewById(id)) != null && view2 != this && view2.getParent() == this) {
                                    onViewAdded(view2);
                                }
                                if (view2 != this) {
                                    if (view2 == null) {
                                        gVar = null;
                                    } else {
                                        gVar = ((a) view2.getLayoutParams()).f2702q0;
                                    }
                                    gVar.setDebugName(resourceName);
                                }
                            }
                            gVar = hVar;
                            gVar.setDebugName(resourceName);
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.f2639l != -1) {
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt2 = getChildAt(i8);
                        if (childAt2.getId() == this.f2639l && (childAt2 instanceof j)) {
                            this.f2637j = ((j) childAt2).getConstraintSet();
                        }
                    }
                }
                g gVar3 = this.f2637j;
                if (gVar3 != null) {
                    gVar3.b(this, true);
                }
                hVar.removeAllChildren();
                ArrayList arrayList2 = this.f2630b;
                int size = arrayList2.size();
                if (size > 0) {
                    for (int i9 = 0; i9 < size; i9++) {
                        ((b) arrayList2.get(i9)).updatePreLayout(this);
                    }
                }
                for (int i10 = 0; i10 < childCount3; i10++) {
                    View childAt3 = getChildAt(i10);
                    if (childAt3 instanceof l) {
                        ((l) childAt3).updatePreLayout(this);
                    }
                }
                SparseArray sparseArray = this.f2641n;
                sparseArray.clear();
                sparseArray.put(0, hVar);
                sparseArray.put(getId(), hVar);
                for (int i11 = 0; i11 < childCount3; i11++) {
                    View childAt4 = getChildAt(i11);
                    sparseArray.put(childAt4.getId(), d(childAt4));
                }
                for (int i12 = 0; i12 < childCount3; i12++) {
                    View childAt5 = getChildAt(i12);
                    z.g d4 = d(childAt5);
                    if (d4 != null) {
                        hVar.add(d4);
                        a(isInEditMode, childAt5, d4, (a) childAt5.getLayoutParams(), sparseArray);
                    }
                }
            }
            if (z2) {
                hVar.updateHierarchy();
            }
        }
        hVar.fillMetrics(this.f2642o);
        i(hVar, this.f2636i, i2, i3);
        h(i2, i3, hVar.k(), hVar.f(), hVar.f7796O0, hVar.f7797P0);
        if (this.f2642o != null) {
            System.nanoTime();
        }
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        z.g d3 = d(view);
        if ((view instanceof k) && !(d3 instanceof k)) {
            a aVar = (a) view.getLayoutParams();
            k kVar = new k();
            aVar.f2702q0 = kVar;
            aVar.f2677d0 = true;
            kVar.setOrientation(aVar.f2665V);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.validateParams();
            ((a) view.getLayoutParams()).f2679e0 = true;
            ArrayList arrayList = this.f2630b;
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        this.f2629a.put(view.getId(), view);
        this.h = true;
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f2629a.remove(view.getId());
        this.f2631c.remove(d(view));
        this.f2630b.remove(view);
        this.h = true;
    }

    public void requestLayout() {
        this.h = true;
        super.requestLayout();
    }

    public void setConstraintSet(g gVar) {
        this.f2637j = gVar;
    }

    public void setDesignInformation(int i2, Object obj, Object obj2) {
        if (i2 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f2640m == null) {
                this.f2640m = new HashMap();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f2640m.put(str, num);
        }
    }

    public void setId(int i2) {
        int id = getId();
        SparseArray sparseArray = this.f2629a;
        sparseArray.remove(id);
        super.setId(i2);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i2) {
        if (i2 != this.f2635g) {
            this.f2635g = i2;
            requestLayout();
        }
    }

    public void setMaxWidth(int i2) {
        if (i2 != this.f2634f) {
            this.f2634f = i2;
            requestLayout();
        }
    }

    public void setMinHeight(int i2) {
        if (i2 != this.f2633e) {
            this.f2633e = i2;
            requestLayout();
        }
    }

    public void setMinWidth(int i2) {
        if (i2 != this.f2632d) {
            this.f2632d = i2;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(f fVar) {
        e eVar = this.f2638k;
        if (eVar != null) {
            eVar.setOnConstraintsChanged(fVar);
        }
    }

    public void setOptimizationLevel(int i2) {
        this.f2636i = i2;
        this.f2631c.setOptimizationLevel(i2);
    }

    public void setState(int i2, int i3, int i4) {
        e eVar = this.f2638k;
        if (eVar != null) {
            eVar.updateConstraints(i2, (float) i3, (float) i4);
        }
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        e(attributeSet, i2, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        e(attributeSet, i2, i3);
    }

    public static class a extends ViewGroup.MarginLayoutParams {

        /* renamed from: A  reason: collision with root package name */
        public int f2645A = Integer.MIN_VALUE;

        /* renamed from: B  reason: collision with root package name */
        public int f2646B = Integer.MIN_VALUE;

        /* renamed from: C  reason: collision with root package name */
        public final int f2647C = Integer.MIN_VALUE;

        /* renamed from: D  reason: collision with root package name */
        public final int f2648D = 0;

        /* renamed from: E  reason: collision with root package name */
        public float f2649E = 0.5f;

        /* renamed from: F  reason: collision with root package name */
        public float f2650F = 0.5f;

        /* renamed from: G  reason: collision with root package name */
        public String f2651G = null;

        /* renamed from: H  reason: collision with root package name */
        public float f2652H = -1.0f;

        /* renamed from: I  reason: collision with root package name */
        public float f2653I = -1.0f;

        /* renamed from: J  reason: collision with root package name */
        public int f2654J = 0;

        /* renamed from: K  reason: collision with root package name */
        public int f2655K = 0;

        /* renamed from: L  reason: collision with root package name */
        public int f2656L = 0;

        /* renamed from: M  reason: collision with root package name */
        public int f2657M = 0;
        public int N = 0;

        /* renamed from: O  reason: collision with root package name */
        public int f2658O = 0;

        /* renamed from: P  reason: collision with root package name */
        public int f2659P = 0;

        /* renamed from: Q  reason: collision with root package name */
        public int f2660Q = 0;

        /* renamed from: R  reason: collision with root package name */
        public float f2661R = 1.0f;

        /* renamed from: S  reason: collision with root package name */
        public float f2662S = 1.0f;

        /* renamed from: T  reason: collision with root package name */
        public int f2663T = -1;

        /* renamed from: U  reason: collision with root package name */
        public int f2664U = -1;

        /* renamed from: V  reason: collision with root package name */
        public int f2665V = -1;

        /* renamed from: W  reason: collision with root package name */
        public boolean f2666W = false;

        /* renamed from: X  reason: collision with root package name */
        public boolean f2667X = false;

        /* renamed from: Y  reason: collision with root package name */
        public String f2668Y = null;

        /* renamed from: Z  reason: collision with root package name */
        public int f2669Z = 0;

        /* renamed from: a  reason: collision with root package name */
        public int f2670a = -1;

        /* renamed from: a0  reason: collision with root package name */
        public boolean f2671a0 = true;

        /* renamed from: b  reason: collision with root package name */
        public int f2672b = -1;

        /* renamed from: b0  reason: collision with root package name */
        public boolean f2673b0 = true;

        /* renamed from: c  reason: collision with root package name */
        public float f2674c = -1.0f;

        /* renamed from: c0  reason: collision with root package name */
        public boolean f2675c0 = false;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f2676d = true;

        /* renamed from: d0  reason: collision with root package name */
        public boolean f2677d0 = false;

        /* renamed from: e  reason: collision with root package name */
        public int f2678e = -1;

        /* renamed from: e0  reason: collision with root package name */
        public boolean f2679e0 = false;

        /* renamed from: f  reason: collision with root package name */
        public int f2680f = -1;

        /* renamed from: f0  reason: collision with root package name */
        public boolean f2681f0 = false;

        /* renamed from: g  reason: collision with root package name */
        public int f2682g = -1;

        /* renamed from: g0  reason: collision with root package name */
        public int f2683g0 = -1;
        public int h = -1;

        /* renamed from: h0  reason: collision with root package name */
        public int f2684h0 = -1;

        /* renamed from: i  reason: collision with root package name */
        public int f2685i = -1;

        /* renamed from: i0  reason: collision with root package name */
        public int f2686i0 = -1;

        /* renamed from: j  reason: collision with root package name */
        public int f2687j = -1;

        /* renamed from: j0  reason: collision with root package name */
        public int f2688j0 = -1;

        /* renamed from: k  reason: collision with root package name */
        public int f2689k = -1;

        /* renamed from: k0  reason: collision with root package name */
        public int f2690k0 = Integer.MIN_VALUE;

        /* renamed from: l  reason: collision with root package name */
        public int f2691l = -1;

        /* renamed from: l0  reason: collision with root package name */
        public int f2692l0 = Integer.MIN_VALUE;

        /* renamed from: m  reason: collision with root package name */
        public int f2693m = -1;

        /* renamed from: m0  reason: collision with root package name */
        public float f2694m0 = 0.5f;

        /* renamed from: n  reason: collision with root package name */
        public int f2695n = -1;

        /* renamed from: n0  reason: collision with root package name */
        public int f2696n0;

        /* renamed from: o  reason: collision with root package name */
        public int f2697o = -1;

        /* renamed from: o0  reason: collision with root package name */
        public int f2698o0;

        /* renamed from: p  reason: collision with root package name */
        public int f2699p = -1;

        /* renamed from: p0  reason: collision with root package name */
        public float f2700p0;

        /* renamed from: q  reason: collision with root package name */
        public int f2701q = 0;

        /* renamed from: q0  reason: collision with root package name */
        public z.g f2702q0 = new z.g();

        /* renamed from: r  reason: collision with root package name */
        public float f2703r = 0.0f;

        /* renamed from: s  reason: collision with root package name */
        public int f2704s = -1;

        /* renamed from: t  reason: collision with root package name */
        public int f2705t = -1;

        /* renamed from: u  reason: collision with root package name */
        public int f2706u = -1;

        /* renamed from: v  reason: collision with root package name */
        public int f2707v = -1;

        /* renamed from: w  reason: collision with root package name */
        public final int f2708w = Integer.MIN_VALUE;

        /* renamed from: x  reason: collision with root package name */
        public int f2709x = Integer.MIN_VALUE;

        /* renamed from: y  reason: collision with root package name */
        public final int f2710y = Integer.MIN_VALUE;

        /* renamed from: z  reason: collision with root package name */
        public int f2711z = Integer.MIN_VALUE;

        @SuppressLint({"ClassVerificationFailure"})
        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.leftMargin = marginLayoutParams.leftMargin;
                this.rightMargin = marginLayoutParams.rightMargin;
                this.topMargin = marginLayoutParams.topMargin;
                this.bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof a) {
                a aVar = (a) layoutParams;
                this.f2670a = aVar.f2670a;
                this.f2672b = aVar.f2672b;
                this.f2674c = aVar.f2674c;
                this.f2676d = aVar.f2676d;
                this.f2678e = aVar.f2678e;
                this.f2680f = aVar.f2680f;
                this.f2682g = aVar.f2682g;
                this.h = aVar.h;
                this.f2685i = aVar.f2685i;
                this.f2687j = aVar.f2687j;
                this.f2689k = aVar.f2689k;
                this.f2691l = aVar.f2691l;
                this.f2693m = aVar.f2693m;
                this.f2695n = aVar.f2695n;
                this.f2697o = aVar.f2697o;
                this.f2699p = aVar.f2699p;
                this.f2701q = aVar.f2701q;
                this.f2703r = aVar.f2703r;
                this.f2704s = aVar.f2704s;
                this.f2705t = aVar.f2705t;
                this.f2706u = aVar.f2706u;
                this.f2707v = aVar.f2707v;
                this.f2708w = aVar.f2708w;
                this.f2709x = aVar.f2709x;
                this.f2710y = aVar.f2710y;
                this.f2711z = aVar.f2711z;
                this.f2645A = aVar.f2645A;
                this.f2646B = aVar.f2646B;
                this.f2647C = aVar.f2647C;
                this.f2648D = aVar.f2648D;
                this.f2649E = aVar.f2649E;
                this.f2650F = aVar.f2650F;
                this.f2651G = aVar.f2651G;
                this.f2652H = aVar.f2652H;
                this.f2653I = aVar.f2653I;
                this.f2654J = aVar.f2654J;
                this.f2655K = aVar.f2655K;
                this.f2666W = aVar.f2666W;
                this.f2667X = aVar.f2667X;
                this.f2656L = aVar.f2656L;
                this.f2657M = aVar.f2657M;
                this.N = aVar.N;
                this.f2659P = aVar.f2659P;
                this.f2658O = aVar.f2658O;
                this.f2660Q = aVar.f2660Q;
                this.f2661R = aVar.f2661R;
                this.f2662S = aVar.f2662S;
                this.f2663T = aVar.f2663T;
                this.f2664U = aVar.f2664U;
                this.f2665V = aVar.f2665V;
                this.f2671a0 = aVar.f2671a0;
                this.f2673b0 = aVar.f2673b0;
                this.f2675c0 = aVar.f2675c0;
                this.f2677d0 = aVar.f2677d0;
                this.f2683g0 = aVar.f2683g0;
                this.f2684h0 = aVar.f2684h0;
                this.f2686i0 = aVar.f2686i0;
                this.f2688j0 = aVar.f2688j0;
                this.f2690k0 = aVar.f2690k0;
                this.f2692l0 = aVar.f2692l0;
                this.f2694m0 = aVar.f2694m0;
                this.f2668Y = aVar.f2668Y;
                this.f2669Z = aVar.f2669Z;
                this.f2702q0 = aVar.f2702q0;
            }
        }

        public void reset() {
            z.g gVar = this.f2702q0;
            if (gVar != null) {
                gVar.reset();
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0058  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x005e  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x007a  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x0082  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void resolveLayoutDirection(int r11) {
            /*
                r10 = this;
                int r0 = r10.leftMargin
                int r1 = r10.rightMargin
                super.resolveLayoutDirection(r11)
                int r11 = r10.getLayoutDirection()
                r2 = 0
                r3 = 1
                if (r3 != r11) goto L_0x0011
                r11 = 1
                goto L_0x0012
            L_0x0011:
                r11 = 0
            L_0x0012:
                r4 = -1
                r10.f2686i0 = r4
                r10.f2688j0 = r4
                r10.f2683g0 = r4
                r10.f2684h0 = r4
                int r5 = r10.f2708w
                r10.f2690k0 = r5
                int r5 = r10.f2710y
                r10.f2692l0 = r5
                float r5 = r10.f2649E
                r10.f2694m0 = r5
                int r6 = r10.f2670a
                r10.f2696n0 = r6
                int r7 = r10.f2672b
                r10.f2698o0 = r7
                float r8 = r10.f2674c
                r10.f2700p0 = r8
                r9 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r11 == 0) goto L_0x0094
                int r11 = r10.f2704s
                if (r11 == r4) goto L_0x003f
                r10.f2686i0 = r11
            L_0x003d:
                r2 = 1
                goto L_0x0046
            L_0x003f:
                int r11 = r10.f2705t
                if (r11 == r4) goto L_0x0046
                r10.f2688j0 = r11
                goto L_0x003d
            L_0x0046:
                int r11 = r10.f2706u
                if (r11 == r4) goto L_0x004d
                r10.f2684h0 = r11
                r2 = 1
            L_0x004d:
                int r11 = r10.f2707v
                if (r11 == r4) goto L_0x0054
                r10.f2683g0 = r11
                r2 = 1
            L_0x0054:
                int r11 = r10.f2645A
                if (r11 == r9) goto L_0x005a
                r10.f2692l0 = r11
            L_0x005a:
                int r11 = r10.f2646B
                if (r11 == r9) goto L_0x0060
                r10.f2690k0 = r11
            L_0x0060:
                r11 = 1065353216(0x3f800000, float:1.0)
                if (r2 == 0) goto L_0x0068
                float r2 = r11 - r5
                r10.f2694m0 = r2
            L_0x0068:
                boolean r2 = r10.f2677d0
                if (r2 == 0) goto L_0x00b8
                int r2 = r10.f2665V
                if (r2 != r3) goto L_0x00b8
                boolean r2 = r10.f2676d
                if (r2 == 0) goto L_0x00b8
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r3 == 0) goto L_0x0082
                float r11 = r11 - r8
                r10.f2700p0 = r11
                r10.f2696n0 = r4
                r10.f2698o0 = r4
                goto L_0x00b8
            L_0x0082:
                if (r6 == r4) goto L_0x008b
                r10.f2698o0 = r6
                r10.f2696n0 = r4
                r10.f2700p0 = r2
                goto L_0x00b8
            L_0x008b:
                if (r7 == r4) goto L_0x00b8
                r10.f2696n0 = r7
                r10.f2698o0 = r4
                r10.f2700p0 = r2
                goto L_0x00b8
            L_0x0094:
                int r11 = r10.f2704s
                if (r11 == r4) goto L_0x009a
                r10.f2684h0 = r11
            L_0x009a:
                int r11 = r10.f2705t
                if (r11 == r4) goto L_0x00a0
                r10.f2683g0 = r11
            L_0x00a0:
                int r11 = r10.f2706u
                if (r11 == r4) goto L_0x00a6
                r10.f2686i0 = r11
            L_0x00a6:
                int r11 = r10.f2707v
                if (r11 == r4) goto L_0x00ac
                r10.f2688j0 = r11
            L_0x00ac:
                int r11 = r10.f2645A
                if (r11 == r9) goto L_0x00b2
                r10.f2690k0 = r11
            L_0x00b2:
                int r11 = r10.f2646B
                if (r11 == r9) goto L_0x00b8
                r10.f2692l0 = r11
            L_0x00b8:
                int r11 = r10.f2706u
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f2707v
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f2705t
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f2704s
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f2682g
                if (r11 == r4) goto L_0x00d7
                r10.f2686i0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto L_0x00e5
                if (r1 <= 0) goto L_0x00e5
                r10.rightMargin = r1
                goto L_0x00e5
            L_0x00d7:
                int r11 = r10.h
                if (r11 == r4) goto L_0x00e5
                r10.f2688j0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto L_0x00e5
                if (r1 <= 0) goto L_0x00e5
                r10.rightMargin = r1
            L_0x00e5:
                int r11 = r10.f2678e
                if (r11 == r4) goto L_0x00f4
                r10.f2683g0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L_0x0102
                if (r0 <= 0) goto L_0x0102
                r10.leftMargin = r0
                return
            L_0x00f4:
                int r11 = r10.f2680f
                if (r11 == r4) goto L_0x0102
                r10.f2684h0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L_0x0102
                if (r0 <= 0) goto L_0x0102
                r10.leftMargin = r0
            L_0x0102:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a.resolveLayoutDirection(int):void");
        }

        public void setWidgetDebugName(String str) {
            this.f2702q0.setDebugName(str);
        }

        public void validate() {
            this.f2677d0 = false;
            this.f2671a0 = true;
            this.f2673b0 = true;
            int i2 = this.width;
            if (i2 == -2 && this.f2666W) {
                this.f2671a0 = false;
                if (this.f2656L == 0) {
                    this.f2656L = 1;
                }
            }
            int i3 = this.height;
            if (i3 == -2 && this.f2667X) {
                this.f2673b0 = false;
                if (this.f2657M == 0) {
                    this.f2657M = 1;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f2671a0 = false;
                if (i2 == 0 && this.f2656L == 1) {
                    this.width = -2;
                    this.f2666W = true;
                }
            }
            if (i3 == 0 || i3 == -1) {
                this.f2673b0 = false;
                if (i3 == 0 && this.f2657M == 1) {
                    this.height = -2;
                    this.f2667X = true;
                }
            }
            if (this.f2674c != -1.0f || this.f2670a != -1 || this.f2672b != -1) {
                this.f2677d0 = true;
                this.f2671a0 = true;
                this.f2673b0 = true;
                if (!(this.f2702q0 instanceof k)) {
                    this.f2702q0 = new k();
                }
                ((k) this.f2702q0).setOrientation(this.f2665V);
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D.h.f728b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                int i3 = c.f2722a.get(index);
                switch (i3) {
                    case 1:
                        this.f2665V = obtainStyledAttributes.getInt(index, this.f2665V);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f2699p);
                        this.f2699p = resourceId;
                        if (resourceId != -1) {
                            break;
                        } else {
                            this.f2699p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 3:
                        this.f2701q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2701q);
                        break;
                    case 4:
                        float f2 = obtainStyledAttributes.getFloat(index, this.f2703r) % 360.0f;
                        this.f2703r = f2;
                        if (f2 >= 0.0f) {
                            break;
                        } else {
                            this.f2703r = (360.0f - f2) % 360.0f;
                            break;
                        }
                    case 5:
                        this.f2670a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2670a);
                        break;
                    case 6:
                        this.f2672b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2672b);
                        break;
                    case 7:
                        this.f2674c = obtainStyledAttributes.getFloat(index, this.f2674c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f2678e);
                        this.f2678e = resourceId2;
                        if (resourceId2 != -1) {
                            break;
                        } else {
                            this.f2678e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f2680f);
                        this.f2680f = resourceId3;
                        if (resourceId3 != -1) {
                            break;
                        } else {
                            this.f2680f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f2682g);
                        this.f2682g = resourceId4;
                        if (resourceId4 != -1) {
                            break;
                        } else {
                            this.f2682g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.h);
                        this.h = resourceId5;
                        if (resourceId5 != -1) {
                            break;
                        } else {
                            this.h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f2685i);
                        this.f2685i = resourceId6;
                        if (resourceId6 != -1) {
                            break;
                        } else {
                            this.f2685i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f2687j);
                        this.f2687j = resourceId7;
                        if (resourceId7 != -1) {
                            break;
                        } else {
                            this.f2687j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f2689k);
                        this.f2689k = resourceId8;
                        if (resourceId8 != -1) {
                            break;
                        } else {
                            this.f2689k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f2691l);
                        this.f2691l = resourceId9;
                        if (resourceId9 != -1) {
                            break;
                        } else {
                            this.f2691l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f2693m);
                        this.f2693m = resourceId10;
                        if (resourceId10 != -1) {
                            break;
                        } else {
                            this.f2693m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f2704s);
                        this.f2704s = resourceId11;
                        if (resourceId11 != -1) {
                            break;
                        } else {
                            this.f2704s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f2705t);
                        this.f2705t = resourceId12;
                        if (resourceId12 != -1) {
                            break;
                        } else {
                            this.f2705t = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f2706u);
                        this.f2706u = resourceId13;
                        if (resourceId13 != -1) {
                            break;
                        } else {
                            this.f2706u = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f2707v);
                        this.f2707v = resourceId14;
                        if (resourceId14 != -1) {
                            break;
                        } else {
                            this.f2707v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 21:
                        this.f2708w = obtainStyledAttributes.getDimensionPixelSize(index, this.f2708w);
                        break;
                    case 22:
                        this.f2709x = obtainStyledAttributes.getDimensionPixelSize(index, this.f2709x);
                        break;
                    case 23:
                        this.f2710y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2710y);
                        break;
                    case 24:
                        this.f2711z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2711z);
                        break;
                    case 25:
                        this.f2645A = obtainStyledAttributes.getDimensionPixelSize(index, this.f2645A);
                        break;
                    case 26:
                        this.f2646B = obtainStyledAttributes.getDimensionPixelSize(index, this.f2646B);
                        break;
                    case 27:
                        this.f2666W = obtainStyledAttributes.getBoolean(index, this.f2666W);
                        break;
                    case 28:
                        this.f2667X = obtainStyledAttributes.getBoolean(index, this.f2667X);
                        break;
                    case 29:
                        this.f2649E = obtainStyledAttributes.getFloat(index, this.f2649E);
                        break;
                    case 30:
                        this.f2650F = obtainStyledAttributes.getFloat(index, this.f2650F);
                        break;
                    case 31:
                        int i4 = obtainStyledAttributes.getInt(index, 0);
                        this.f2656L = i4;
                        if (i4 != 1) {
                            break;
                        } else {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        }
                    case 32:
                        int i5 = obtainStyledAttributes.getInt(index, 0);
                        this.f2657M = i5;
                        if (i5 != 1) {
                            break;
                        } else {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        }
                    case 33:
                        try {
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.N) != -2) {
                                break;
                            } else {
                                this.N = -2;
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f2659P = obtainStyledAttributes.getDimensionPixelSize(index, this.f2659P);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f2659P) != -2) {
                                break;
                            } else {
                                this.f2659P = -2;
                                break;
                            }
                        }
                    case 35:
                        this.f2661R = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2661R));
                        this.f2656L = 2;
                        break;
                    case 36:
                        try {
                            this.f2658O = obtainStyledAttributes.getDimensionPixelSize(index, this.f2658O);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f2658O) != -2) {
                                break;
                            } else {
                                this.f2658O = -2;
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f2660Q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2660Q);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f2660Q) != -2) {
                                break;
                            } else {
                                this.f2660Q = -2;
                                break;
                            }
                        }
                    case 38:
                        this.f2662S = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2662S));
                        this.f2657M = 2;
                        break;
                    default:
                        switch (i3) {
                            case 44:
                                g.k(this, obtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f2652H = obtainStyledAttributes.getFloat(index, this.f2652H);
                                break;
                            case 46:
                                this.f2653I = obtainStyledAttributes.getFloat(index, this.f2653I);
                                break;
                            case 47:
                                this.f2654J = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f2655K = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f2663T = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2663T);
                                break;
                            case 50:
                                this.f2664U = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2664U);
                                break;
                            case 51:
                                this.f2668Y = obtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f2695n);
                                this.f2695n = resourceId15;
                                if (resourceId15 != -1) {
                                    break;
                                } else {
                                    this.f2695n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f2697o);
                                this.f2697o = resourceId16;
                                if (resourceId16 != -1) {
                                    break;
                                } else {
                                    this.f2697o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                }
                            case 54:
                                this.f2648D = obtainStyledAttributes.getDimensionPixelSize(index, this.f2648D);
                                break;
                            case 55:
                                this.f2647C = obtainStyledAttributes.getDimensionPixelSize(index, this.f2647C);
                                break;
                            default:
                                switch (i3) {
                                    case 64:
                                        g.j(this, obtainStyledAttributes, index, 0);
                                        break;
                                    case 65:
                                        g.j(this, obtainStyledAttributes, index, 1);
                                        break;
                                    case 66:
                                        this.f2669Z = obtainStyledAttributes.getInt(index, this.f2669Z);
                                        break;
                                    case 67:
                                        this.f2676d = obtainStyledAttributes.getBoolean(index, this.f2676d);
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
            validate();
        }

        public a(int i2, int i3) {
            super(i2, i3);
        }
    }
}
