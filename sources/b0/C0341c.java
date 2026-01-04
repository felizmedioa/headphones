package b0;

import B0.s;
import S.C0123b;
import S.C0167x0;
import T.h;
import T.p;
import T.q;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: b0.c  reason: case insensitive filesystem */
public abstract class C0341c extends C0123b {

    /* renamed from: n  reason: collision with root package name */
    public static final Rect f3956n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o  reason: collision with root package name */
    public static final C0339a f3957o = new Object();

    /* renamed from: p  reason: collision with root package name */
    public static final s f3958p = new s(12);

    /* renamed from: d  reason: collision with root package name */
    public final Rect f3959d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public final Rect f3960e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    public final Rect f3961f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    public final int[] f3962g = new int[2];
    public final AccessibilityManager h;

    /* renamed from: i  reason: collision with root package name */
    public final View f3963i;

    /* renamed from: j  reason: collision with root package name */
    public C0340b f3964j;

    /* renamed from: k  reason: collision with root package name */
    public int f3965k = Integer.MIN_VALUE;

    /* renamed from: l  reason: collision with root package name */
    public int f3966l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    public int f3967m = Integer.MIN_VALUE;

    public C0341c(View view) {
        if (view != null) {
            this.f3963i = view;
            this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            Method method = C0167x0.f1675a;
            if (view.getImportantForAccessibility() == 0) {
                C0167x0.setImportantForAccessibility(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    public final p b(View view) {
        if (this.f3964j == null) {
            this.f3964j = new C0340b(this);
        }
        return this.f3964j;
    }

    public final boolean e(int i2) {
        if (this.f3966l != i2) {
            return false;
        }
        this.f3966l = Integer.MIN_VALUE;
        n(i2, false);
        p(i2, 8);
        return true;
    }

    public final AccessibilityEvent f(int i2, int i3) {
        View view = this.f3963i;
        if (i2 != -1) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i3);
            h j2 = j(i2);
            obtain.getText().add(j2.d());
            AccessibilityNodeInfo accessibilityNodeInfo = j2.f1698a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (!obtain.getText().isEmpty() || obtain.getContentDescription() != null) {
                obtain.setClassName(accessibilityNodeInfo.getClassName());
                q.setSource(obtain, view, i2);
                obtain.setPackageName(view.getContext().getPackageName());
                return obtain;
            }
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        AccessibilityEvent obtain2 = AccessibilityEvent.obtain(i3);
        view.onInitializeAccessibilityEvent(obtain2);
        return obtain2;
    }

    public final h g(int i2) {
        boolean z2;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        h hVar = new h(obtain);
        hVar.setEnabled(true);
        hVar.setFocusable(true);
        hVar.setClassName("android.view.View");
        Rect rect = f3956n;
        hVar.setBoundsInParent(rect);
        hVar.setBoundsInScreen(rect);
        View view = this.f3963i;
        hVar.setParent(view);
        m(i2, hVar);
        if (hVar.d() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f3960e;
        hVar.getBoundsInParent(rect2);
        if (!rect2.equals(rect)) {
            int actions = obtain.getActions();
            if ((actions & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((actions & 128) == 0) {
                hVar.setPackageName(view.getContext().getPackageName());
                hVar.setSource(view, i2);
                if (this.f3965k == i2) {
                    hVar.setAccessibilityFocused(true);
                    hVar.addAction(128);
                } else {
                    hVar.setAccessibilityFocused(false);
                    hVar.addAction(64);
                }
                if (this.f3966l == i2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    hVar.addAction(2);
                } else if (obtain.isFocusable()) {
                    hVar.addAction(1);
                }
                hVar.setFocused(z2);
                int[] iArr = this.f3962g;
                view.getLocationOnScreen(iArr);
                Rect rect3 = this.f3959d;
                hVar.getBoundsInScreen(rect3);
                if (rect3.equals(rect)) {
                    hVar.getBoundsInParent(rect3);
                    if (hVar.f1699b != -1) {
                        h hVar2 = new h(AccessibilityNodeInfo.obtain());
                        for (int i3 = hVar.f1699b; i3 != -1; i3 = hVar2.f1699b) {
                            hVar2.setParent(view, -1);
                            hVar2.setBoundsInParent(rect);
                            m(i3, hVar2);
                            hVar2.getBoundsInParent(rect2);
                            rect3.offset(rect2.left, rect2.top);
                        }
                        hVar2.recycle();
                    }
                    rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                }
                Rect rect4 = this.f3961f;
                if (view.getLocalVisibleRect(rect4)) {
                    rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
                    if (rect3.intersect(rect4)) {
                        hVar.setBoundsInScreen(rect3);
                        if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                            ViewParent parent = view.getParent();
                            while (true) {
                                if (parent instanceof View) {
                                    View view2 = (View) parent;
                                    if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                        break;
                                    }
                                    parent = view2.getParent();
                                } else if (parent != null) {
                                    hVar.setVisibleToUser(true);
                                }
                            }
                        }
                    }
                }
                return hVar;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    public abstract void h(ArrayList arrayList);

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0108  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i(int r21, android.graphics.Rect r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = 1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.h(r4)
            s.m r5 = new s.m
            r5.<init>()
            r7 = 0
        L_0x0015:
            int r8 = r4.size()
            if (r7 >= r8) goto L_0x0038
            java.lang.Object r8 = r4.get(r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            T.h r8 = r0.g(r8)
            java.lang.Object r9 = r4.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r5.put(r9, r8)
            int r7 = r7 + r3
            goto L_0x0015
        L_0x0038:
            int r4 = r0.f3966l
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = 0
            if (r4 != r7) goto L_0x0041
            r4 = r8
            goto L_0x0047
        L_0x0041:
            java.lang.Object r4 = r5.c(r4, r8)
            T.h r4 = (T.h) r4
        L_0x0047:
            b0.a r9 = f3957o
            B0.s r10 = f3958p
            android.view.View r11 = r0.f3963i
            r12 = 2
            if (r1 == r3) goto L_0x015d
            if (r1 == r12) goto L_0x015d
            r12 = 130(0x82, float:1.82E-43)
            r14 = 66
            r15 = 33
            r8 = 17
            if (r1 == r8) goto L_0x0062
            if (r1 == r15) goto L_0x0062
            if (r1 == r14) goto L_0x0062
            if (r1 != r12) goto L_0x0065
        L_0x0062:
            r17 = 1
            goto L_0x006d
        L_0x0065:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1.<init>(r2)
            throw r1
        L_0x006d:
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            int r6 = r0.f3966l
            java.lang.String r13 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            if (r6 == r7) goto L_0x0082
            T.h r2 = r0.j(r6)
            r2.getBoundsInParent(r3)
        L_0x007f:
            r19 = -1
            goto L_0x00b7
        L_0x0082:
            if (r2 == 0) goto L_0x0088
            r3.set(r2)
            goto L_0x007f
        L_0x0088:
            int r2 = r11.getWidth()
            int r6 = r11.getHeight()
            if (r1 == r8) goto L_0x00b1
            if (r1 == r15) goto L_0x00aa
            if (r1 == r14) goto L_0x00a4
            if (r1 != r12) goto L_0x009e
            r6 = -1
            r11 = 0
            r3.set(r11, r6, r2, r6)
            goto L_0x007f
        L_0x009e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r13)
            throw r1
        L_0x00a4:
            r2 = -1
            r11 = 0
            r3.set(r2, r11, r2, r6)
            goto L_0x007f
        L_0x00aa:
            r11 = 0
            r19 = -1
            r3.set(r11, r6, r2, r6)
            goto L_0x00b7
        L_0x00b1:
            r11 = 0
            r19 = -1
            r3.set(r2, r11, r2, r6)
        L_0x00b7:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>(r3)
            if (r1 == r8) goto L_0x00ed
            if (r1 == r15) goto L_0x00e2
            if (r1 == r14) goto L_0x00d6
            if (r1 != r12) goto L_0x00d0
            int r6 = r3.height()
            int r6 = r6 + 1
            int r6 = -r6
            r8 = 0
            r2.offset(r8, r6)
            goto L_0x00f7
        L_0x00d0:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r13)
            throw r1
        L_0x00d6:
            r8 = 0
            int r6 = r3.width()
            int r6 = r6 + 1
            int r6 = -r6
            r2.offset(r6, r8)
            goto L_0x00f7
        L_0x00e2:
            r8 = 0
            int r6 = r3.height()
            int r6 = r6 + 1
            r2.offset(r8, r6)
            goto L_0x00f7
        L_0x00ed:
            r8 = 0
            int r6 = r3.width()
            int r6 = r6 + 1
            r2.offset(r6, r8)
        L_0x00f7:
            r10.getClass()
            int r6 = r5.e()
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            r11 = 0
            r16 = 0
        L_0x0106:
            if (r11 >= r6) goto L_0x0159
            java.lang.Object r12 = r5.f(r11)
            T.h r12 = (T.h) r12
            if (r12 != r4) goto L_0x0111
            goto L_0x0156
        L_0x0111:
            r9.obtainBounds((java.lang.Object) r12, (android.graphics.Rect) r10)
            boolean r13 = com.bumptech.glide.d.F(r1, r3, r10)
            if (r13 != 0) goto L_0x011b
            goto L_0x0156
        L_0x011b:
            boolean r13 = com.bumptech.glide.d.F(r1, r3, r2)
            if (r13 != 0) goto L_0x0122
            goto L_0x0151
        L_0x0122:
            boolean r13 = com.bumptech.glide.d.d(r1, r3, r10, r2)
            if (r13 == 0) goto L_0x0129
            goto L_0x0151
        L_0x0129:
            boolean r13 = com.bumptech.glide.d.d(r1, r3, r2, r10)
            if (r13 == 0) goto L_0x0130
            goto L_0x0156
        L_0x0130:
            int r13 = com.bumptech.glide.d.N(r1, r3, r10)
            int r14 = com.bumptech.glide.d.O(r1, r3, r10)
            int r15 = r13 * 13
            int r15 = r15 * r13
            int r14 = r14 * r14
            int r14 = r14 + r15
            int r13 = com.bumptech.glide.d.N(r1, r3, r2)
            int r15 = com.bumptech.glide.d.O(r1, r3, r2)
            int r18 = r13 * 13
            int r18 = r18 * r13
            int r15 = r15 * r15
            int r15 = r15 + r18
            if (r14 >= r15) goto L_0x0156
        L_0x0151:
            r2.set(r10)
            r16 = r12
        L_0x0156:
            int r11 = r11 + 1
            goto L_0x0106
        L_0x0159:
            r1 = r16
            goto L_0x01d1
        L_0x015d:
            r8 = 0
            r17 = 1
            r19 = -1
            java.lang.reflect.Method r2 = S.C0167x0.f1675a
            int r2 = r11.getLayoutDirection()
            r3 = 1
            if (r2 != r3) goto L_0x016d
            r2 = 1
            goto L_0x016e
        L_0x016d:
            r2 = 0
        L_0x016e:
            r10.getClass()
            int r3 = r5.e()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r3)
            r11 = 0
        L_0x017b:
            if (r11 >= r3) goto L_0x0189
            java.lang.Object r10 = r5.f(r11)
            T.h r10 = (T.h) r10
            r6.add(r10)
            r10 = 1
            int r11 = r11 + r10
            goto L_0x017b
        L_0x0189:
            r10 = 1
            b0.e r3 = new b0.e
            r3.<init>(r2, r9)
            java.util.Collections.sort(r6, r3)
            if (r1 == r10) goto L_0x01b7
            if (r1 != r12) goto L_0x01af
            int r1 = r6.size()
            if (r4 != 0) goto L_0x019e
            r2 = -1
            goto L_0x01a2
        L_0x019e:
            int r2 = r6.lastIndexOf(r4)
        L_0x01a2:
            int r2 = r2 + r10
            if (r2 >= r1) goto L_0x01ac
            java.lang.Object r1 = r6.get(r2)
        L_0x01a9:
            r16 = r1
            goto L_0x01ce
        L_0x01ac:
            r16 = 0
            goto L_0x01ce
        L_0x01af:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}."
            r1.<init>(r2)
            throw r1
        L_0x01b7:
            int r1 = r6.size()
            if (r4 != 0) goto L_0x01c0
        L_0x01bd:
            r17 = 1
            goto L_0x01c5
        L_0x01c0:
            int r1 = r6.indexOf(r4)
            goto L_0x01bd
        L_0x01c5:
            int r1 = r1 + -1
            if (r1 < 0) goto L_0x01ac
            java.lang.Object r1 = r6.get(r1)
            goto L_0x01a9
        L_0x01ce:
            T.h r16 = (T.h) r16
            goto L_0x0159
        L_0x01d1:
            if (r1 != 0) goto L_0x01d4
            goto L_0x01f2
        L_0x01d4:
            boolean r2 = r5.f6863a
            if (r2 == 0) goto L_0x01db
            r5.b()
        L_0x01db:
            r6 = 0
        L_0x01dc:
            int r2 = r5.f6866d
            if (r6 >= r2) goto L_0x01ed
            java.lang.Object[] r2 = r5.f6865c
            r2 = r2[r6]
            if (r2 != r1) goto L_0x01e8
            r13 = r6
            goto L_0x01ee
        L_0x01e8:
            r17 = 1
            int r6 = r6 + 1
            goto L_0x01dc
        L_0x01ed:
            r13 = -1
        L_0x01ee:
            int r7 = r5.d(r13)
        L_0x01f2:
            boolean r1 = r0.o(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.C0341c.i(int, android.graphics.Rect):boolean");
    }

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i2) {
        invalidateVirtualView(i2, 0);
    }

    public final h j(int i2) {
        if (i2 != -1) {
            return g(i2);
        }
        View view = this.f3963i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
        h hVar = new h(obtain);
        C0167x0.onInitializeAccessibilityNodeInfo(view, hVar);
        ArrayList arrayList = new ArrayList();
        h(arrayList);
        if (obtain.getChildCount() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                hVar.addChild(view, ((Integer) arrayList.get(i3)).intValue());
            }
            return hVar;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    public abstract boolean k(int i2, int i3);

    public abstract void m(int i2, h hVar);

    public final boolean o(int i2) {
        int i3;
        View view = this.f3963i;
        if ((!view.isFocused() && !view.requestFocus()) || (i3 = this.f3966l) == i2) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            e(i3);
        }
        if (i2 == Integer.MIN_VALUE) {
            return false;
        }
        this.f3966l = i2;
        n(i2, true);
        p(i2, 8);
        return true;
    }

    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        int i3 = this.f3966l;
        if (i3 != Integer.MIN_VALUE) {
            e(i3);
        }
        if (z2) {
            i(i2, rect);
        }
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        l(hVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        r0 = r2.f3963i;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(int r3, int r4) {
        /*
            r2 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r0) goto L_0x001d
            android.view.accessibility.AccessibilityManager r0 = r2.h
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L_0x000d
            goto L_0x001d
        L_0x000d:
            android.view.View r0 = r2.f3963i
            android.view.ViewParent r1 = r0.getParent()
            if (r1 != 0) goto L_0x0016
            goto L_0x001d
        L_0x0016:
            android.view.accessibility.AccessibilityEvent r3 = r2.f(r3, r4)
            r1.requestSendAccessibilityEvent(r0, r3)
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.C0341c.p(int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r3.f3963i;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invalidateVirtualView(int r4, int r5) {
        /*
            r3 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 == r0) goto L_0x0020
            android.view.accessibility.AccessibilityManager r0 = r3.h
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L_0x0020
            android.view.View r0 = r3.f3963i
            android.view.ViewParent r1 = r0.getParent()
            if (r1 == 0) goto L_0x0020
            r2 = 2048(0x800, float:2.87E-42)
            android.view.accessibility.AccessibilityEvent r4 = r3.f(r4, r2)
            T.c.setContentChangeTypes(r4, r5)
            r1.requestSendAccessibilityEvent(r0, r4)
        L_0x0020:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.C0341c.invalidateVirtualView(int, int):void");
    }

    public void l(h hVar) {
    }

    public void n(int i2, boolean z2) {
    }
}
