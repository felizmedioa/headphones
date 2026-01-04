package q0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: q0.J  reason: case insensitive filesystem */
public final class C0646J implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public C0640D f6586a;

    /* renamed from: b  reason: collision with root package name */
    public ViewGroup f6587b;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: q0.S} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x01ef A[EDGE_INSN: B:132:0x01ef->B:88:0x01ef ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0217  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onPreDraw() {
        /*
            r19 = this;
            r0 = r19
            android.view.ViewGroup r1 = r0.f6587b
            android.view.ViewTreeObserver r2 = r1.getViewTreeObserver()
            r2.removeOnPreDrawListener(r0)
            r1.removeOnAttachStateChangeListener(r0)
            java.util.ArrayList r1 = q0.C0647K.f6590e
            android.view.ViewGroup r3 = r0.f6587b
            boolean r1 = r1.remove(r3)
            r8 = 1
            if (r1 != 0) goto L_0x001a
            return r8
        L_0x001a:
            s.b r1 = q0.C0647K.b()
            r2 = 0
            java.lang.Object r4 = r1.getOrDefault(r3, r2)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 != 0) goto L_0x0031
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1.put(r3, r4)
        L_0x002f:
            r5 = r2
            goto L_0x003c
        L_0x0031:
            int r5 = r4.size()
            if (r5 <= 0) goto L_0x002f
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r4)
        L_0x003c:
            q0.D r6 = r0.f6586a
            r4.add(r6)
            q0.I r4 = new q0.I
            r4.<init>(r0, r1)
            r6.a(r4)
            r1 = 0
            r6.g(r3, r1)
            if (r5 == 0) goto L_0x0063
            java.util.Iterator r4 = r5.iterator()
        L_0x0053:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0063
            java.lang.Object r5 = r4.next()
            q0.D r5 = (q0.C0640D) r5
            r5.resume(r3)
            goto L_0x0053
        L_0x0063:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r6.f6564k = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r6.f6565l = r4
            androidx.fragment.app.u0 r4 = r6.f6561g
            androidx.fragment.app.u0 r5 = r6.h
            s.b r7 = new s.b
            java.lang.Object r9 = r4.f3341a
            s.b r9 = (s.C0699b) r9
            r7.<init>((s.C0709l) r9)
            s.b r9 = new s.b
            java.lang.Object r10 = r5.f3341a
            s.b r10 = (s.C0699b) r10
            r9.<init>((s.C0709l) r10)
            r10 = 0
        L_0x0088:
            int[] r11 = r6.f6563j
            int r12 = r11.length
            if (r10 >= r12) goto L_0x01ef
            r11 = r11[r10]
            if (r11 == r8) goto L_0x01ad
            r12 = 2
            if (r11 == r12) goto L_0x015a
            r12 = 3
            if (r11 == r12) goto L_0x0101
            r12 = 4
            if (r11 == r12) goto L_0x009e
        L_0x009a:
            r17 = 1
            goto L_0x01e6
        L_0x009e:
            java.lang.Cloneable r11 = r4.f3343c
            s.e r11 = (s.C0702e) r11
            int r12 = r11.e()
            r13 = 0
        L_0x00a7:
            if (r13 >= r12) goto L_0x009a
            java.lang.Object r14 = r11.f(r13)
            android.view.View r14 = (android.view.View) r14
            if (r14 == 0) goto L_0x00f9
            boolean r15 = r6.t(r14)
            if (r15 == 0) goto L_0x00f9
            r16 = r9
            r15 = 1
            long r8 = r11.d(r13)
            java.lang.Cloneable r1 = r5.f3343c
            s.e r1 = (s.C0702e) r1
            java.lang.Object r1 = r1.c(r8, r2)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L_0x00f7
            boolean r8 = r6.t(r1)
            if (r8 == 0) goto L_0x00f7
            java.lang.Object r8 = r7.getOrDefault(r14, r2)
            q0.S r8 = (q0.S) r8
            r9 = r16
            java.lang.Object r16 = r9.getOrDefault(r1, r2)
            r17 = 1
            r15 = r16
            q0.S r15 = (q0.S) r15
            if (r8 == 0) goto L_0x00fb
            if (r15 == 0) goto L_0x00fb
            java.util.ArrayList r2 = r6.f6564k
            r2.add(r8)
            java.util.ArrayList r2 = r6.f6565l
            r2.add(r15)
            r7.remove(r14)
            r9.remove(r1)
            goto L_0x00fb
        L_0x00f7:
            r9 = r16
        L_0x00f9:
            r17 = 1
        L_0x00fb:
            int r13 = r13 + 1
            r1 = 0
            r2 = 0
            r8 = 1
            goto L_0x00a7
        L_0x0101:
            r17 = 1
            java.lang.Cloneable r1 = r4.f3342b
            android.util.SparseArray r1 = (android.util.SparseArray) r1
            java.lang.Cloneable r2 = r5.f3342b
            android.util.SparseArray r2 = (android.util.SparseArray) r2
            int r8 = r1.size()
            r11 = 0
        L_0x0110:
            if (r11 >= r8) goto L_0x01e6
            java.lang.Object r12 = r1.valueAt(r11)
            android.view.View r12 = (android.view.View) r12
            if (r12 == 0) goto L_0x0155
            boolean r13 = r6.t(r12)
            if (r13 == 0) goto L_0x0155
            int r13 = r1.keyAt(r11)
            java.lang.Object r13 = r2.get(r13)
            android.view.View r13 = (android.view.View) r13
            if (r13 == 0) goto L_0x0155
            boolean r14 = r6.t(r13)
            if (r14 == 0) goto L_0x0155
            r14 = 0
            java.lang.Object r15 = r7.getOrDefault(r12, r14)
            q0.S r15 = (q0.S) r15
            java.lang.Object r18 = r9.getOrDefault(r13, r14)
            r14 = r18
            q0.S r14 = (q0.S) r14
            if (r15 == 0) goto L_0x0155
            if (r14 == 0) goto L_0x0155
            java.util.ArrayList r0 = r6.f6564k
            r0.add(r15)
            java.util.ArrayList r0 = r6.f6565l
            r0.add(r14)
            r7.remove(r12)
            r9.remove(r13)
        L_0x0155:
            int r11 = r11 + 1
            r0 = r19
            goto L_0x0110
        L_0x015a:
            r17 = 1
            java.lang.Object r0 = r4.f3344d
            s.b r0 = (s.C0699b) r0
            java.lang.Object r1 = r5.f3344d
            s.b r1 = (s.C0699b) r1
            int r2 = r0.f6861c
            r8 = 0
        L_0x0167:
            if (r8 >= r2) goto L_0x01e6
            java.lang.Object r11 = r0.j(r8)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x01aa
            boolean r12 = r6.t(r11)
            if (r12 == 0) goto L_0x01aa
            java.lang.Object r12 = r0.g(r8)
            r14 = 0
            java.lang.Object r12 = r1.getOrDefault(r12, r14)
            android.view.View r12 = (android.view.View) r12
            if (r12 == 0) goto L_0x01aa
            boolean r13 = r6.t(r12)
            if (r13 == 0) goto L_0x01aa
            java.lang.Object r13 = r7.getOrDefault(r11, r14)
            q0.S r13 = (q0.S) r13
            java.lang.Object r15 = r9.getOrDefault(r12, r14)
            q0.S r15 = (q0.S) r15
            if (r13 == 0) goto L_0x01aa
            if (r15 == 0) goto L_0x01aa
            java.util.ArrayList r14 = r6.f6564k
            r14.add(r13)
            java.util.ArrayList r13 = r6.f6565l
            r13.add(r15)
            r7.remove(r11)
            r9.remove(r12)
        L_0x01aa:
            int r8 = r8 + 1
            goto L_0x0167
        L_0x01ad:
            r17 = 1
            int r0 = r7.f6861c
            int r0 = r0 + -1
        L_0x01b3:
            if (r0 < 0) goto L_0x01e6
            java.lang.Object r1 = r7.g(r0)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L_0x01e3
            boolean r2 = r6.t(r1)
            if (r2 == 0) goto L_0x01e3
            java.lang.Object r1 = r9.remove(r1)
            q0.S r1 = (q0.S) r1
            if (r1 == 0) goto L_0x01e3
            android.view.View r2 = r1.f6602b
            boolean r2 = r6.t(r2)
            if (r2 == 0) goto L_0x01e3
            java.lang.Object r2 = r7.h(r0)
            q0.S r2 = (q0.S) r2
            java.util.ArrayList r8 = r6.f6564k
            r8.add(r2)
            java.util.ArrayList r2 = r6.f6565l
            r2.add(r1)
        L_0x01e3:
            int r0 = r0 + -1
            goto L_0x01b3
        L_0x01e6:
            int r10 = r10 + 1
            r0 = r19
            r1 = 0
            r2 = 0
            r8 = 1
            goto L_0x0088
        L_0x01ef:
            r17 = 1
            r0 = 0
        L_0x01f2:
            int r1 = r7.f6861c
            if (r0 >= r1) goto L_0x0212
            java.lang.Object r1 = r7.j(r0)
            q0.S r1 = (q0.S) r1
            android.view.View r2 = r1.f6602b
            boolean r2 = r6.t(r2)
            if (r2 == 0) goto L_0x020f
            java.util.ArrayList r2 = r6.f6564k
            r2.add(r1)
            java.util.ArrayList r1 = r6.f6565l
            r14 = 0
            r1.add(r14)
        L_0x020f:
            int r0 = r0 + 1
            goto L_0x01f2
        L_0x0212:
            r1 = 0
        L_0x0213:
            int r0 = r9.f6861c
            if (r1 >= r0) goto L_0x0233
            java.lang.Object r0 = r9.j(r1)
            q0.S r0 = (q0.S) r0
            android.view.View r2 = r0.f6602b
            boolean r2 = r6.t(r2)
            if (r2 == 0) goto L_0x0230
            java.util.ArrayList r2 = r6.f6565l
            r2.add(r0)
            java.util.ArrayList r0 = r6.f6564k
            r14 = 0
            r0.add(r14)
        L_0x0230:
            int r1 = r1 + 1
            goto L_0x0213
        L_0x0233:
            s.b r0 = q0.C0640D.p()
            int r1 = r0.f6861c
            android.view.WindowId r2 = r3.getWindowId()
            int r1 = r1 + -1
        L_0x023f:
            if (r1 < 0) goto L_0x02ab
            java.lang.Object r4 = r0.g(r1)
            android.animation.Animator r4 = (android.animation.Animator) r4
            if (r4 == 0) goto L_0x02a5
            r14 = 0
            java.lang.Object r5 = r0.getOrDefault(r4, r14)
            q0.C r5 = (q0.C0639C) r5
            if (r5 == 0) goto L_0x02a5
            android.view.View r7 = r5.f6545a
            if (r7 == 0) goto L_0x02a5
            android.view.WindowId r8 = r5.f6548d
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L_0x02a5
            r15 = 1
            q0.S r8 = r6.r(r7, r15)
            q0.S r9 = r6.n(r7, r15)
            if (r8 != 0) goto L_0x027a
            if (r9 != 0) goto L_0x027a
            androidx.fragment.app.u0 r9 = r6.h
            java.lang.Object r9 = r9.f3341a
            s.b r9 = (s.C0699b) r9
            r14 = 0
            java.lang.Object r7 = r9.getOrDefault(r7, r14)
            r9 = r7
            q0.S r9 = (q0.S) r9
            goto L_0x027b
        L_0x027a:
            r14 = 0
        L_0x027b:
            if (r8 != 0) goto L_0x027f
            if (r9 == 0) goto L_0x02a6
        L_0x027f:
            q0.S r7 = r5.f6547c
            q0.D r5 = r5.f6549e
            boolean r7 = r5.s(r7, r9)
            if (r7 == 0) goto L_0x02a6
            q0.D r5 = r5.o()
            r5.getClass()
            boolean r5 = r4.isRunning()
            if (r5 != 0) goto L_0x02a1
            boolean r5 = r4.isStarted()
            if (r5 == 0) goto L_0x029d
            goto L_0x02a1
        L_0x029d:
            r0.remove(r4)
            goto L_0x02a6
        L_0x02a1:
            r4.cancel()
            goto L_0x02a6
        L_0x02a5:
            r14 = 0
        L_0x02a6:
            int r1 = r1 + -1
            r17 = 1
            goto L_0x023f
        L_0x02ab:
            androidx.fragment.app.u0 r4 = r6.f6561g
            androidx.fragment.app.u0 r5 = r6.h
            java.util.ArrayList r0 = r6.f6564k
            java.util.ArrayList r7 = r6.f6565l
            r2 = r6
            r6 = r0
            r2.k(r3, r4, r5, r6, r7)
            r2.x()
            r15 = 1
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.C0646J.onPreDraw():boolean");
    }

    public void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f6587b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = C0647K.f6590e;
        ViewGroup viewGroup2 = this.f6587b;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) C0647K.b().getOrDefault(viewGroup2, (Object) null);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((C0640D) it.next()).resume(viewGroup2);
            }
        }
        this.f6586a.h(true);
    }

    public void onViewAttachedToWindow(View view) {
    }
}
