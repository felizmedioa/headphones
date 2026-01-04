package androidx.fragment.app;

import B0.s;
import I.c;
import O.e;
import S.C0;
import S.C0144l0;
import S.C0167x0;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import s.C0699b;
import s.C0705h;
import s.C0707j;

/* renamed from: androidx.fragment.app.q  reason: case insensitive filesystem */
public final class C0277q {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f3314a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3315b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f3316c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public boolean f3317d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3318e = false;

    public C0277q(ViewGroup viewGroup) {
        this.f3314a = viewGroup;
    }

    public static void a(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!C0.b(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt.getVisibility() == 0) {
                        a(childAt, arrayList);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(viewGroup);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    public static void e(C0699b bVar, View view) {
        Method method = C0167x0.f1675a;
        String k2 = C0144l0.k(view);
        if (k2 != null) {
            bVar.put(k2, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    e(bVar, childAt);
                }
            }
        }
    }

    public static C0277q h(ViewGroup viewGroup, s sVar) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0277q) {
            return (C0277q) tag;
        }
        sVar.getClass();
        C0277q qVar = new C0277q(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, qVar);
        return qVar;
    }

    public static void j(C0699b bVar, Collection collection) {
        Iterator it = ((C0705h) bVar.entrySet()).iterator();
        while (true) {
            C0707j jVar = (C0707j) it;
            if (jVar.hasNext()) {
                jVar.next();
                Method method = C0167x0.f1675a;
                if (!collection.contains(C0144l0.k((View) jVar.getValue()))) {
                    it.remove();
                }
            } else {
                return;
            }
        }
    }

    public final void b(int i2, int i3, t0 t0Var) {
        synchronized (this.f3315b) {
            try {
                e eVar = new e();
                L0 f2 = f(t0Var.f3337c);
                if (f2 != null) {
                    f2.b(i2, i3);
                    return;
                }
                J0 j02 = new J0(i2, i3, t0Var, eVar);
                this.f3315b.add(j02);
                j02.f3207d.add(new H0(this, j02));
                j02.f3207d.add(new I0(this, j02));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r15v27, types: [androidx.fragment.app.n, androidx.fragment.app.o, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0294 A[LOOP:7: B:109:0x0292->B:110:0x0294, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02b6  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0310  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0321  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0375  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0392  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x042b  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x045b  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0470  */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x07fb  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x08bc  */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x0971 A[LOOP:24: B:342:0x096b->B:344:0x0971, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:347:0x098c  */
    /* JADX WARNING: Removed duplicated region for block: B:412:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.util.ArrayList r40, boolean r41) {
        /*
            r39 = this;
            r0 = r39
            r1 = r40
            r2 = r41
            r4 = 1
            java.util.Iterator r5 = r1.iterator()
            r7 = 0
            r8 = 0
        L_0x000d:
            boolean r9 = r5.hasNext()
            r10 = 3
            r11 = 2
            if (r9 == 0) goto L_0x003c
            java.lang.Object r9 = r5.next()
            androidx.fragment.app.L0 r9 = (androidx.fragment.app.L0) r9
            androidx.fragment.app.D r12 = r9.f3206c
            android.view.View r12 = r12.f3082I
            int r12 = I.c.c(r12)
            int r13 = r9.f3204a
            int r13 = A.g.a(r13)
            if (r13 == 0) goto L_0x0036
            if (r13 == r4) goto L_0x0032
            if (r13 == r11) goto L_0x0036
            if (r13 == r10) goto L_0x0036
            goto L_0x000d
        L_0x0032:
            if (r12 == r11) goto L_0x000d
            r8 = r9
            goto L_0x000d
        L_0x0036:
            if (r12 != r11) goto L_0x000d
            if (r7 != 0) goto L_0x000d
            r7 = r9
            goto L_0x000d
        L_0x003c:
            boolean r5 = androidx.fragment.app.FragmentManager.F(r11)
            java.lang.String r9 = " to "
            java.lang.String r12 = "FragmentManager"
            if (r5 == 0) goto L_0x005d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r13 = "Executing operations from "
            r5.<init>(r13)
            r5.append(r7)
            r5.append(r9)
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r12, r5)
        L_0x005d:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r1)
            int r15 = r1.size()
            int r15 = r15 - r4
            java.lang.Object r15 = r1.get(r15)
            androidx.fragment.app.L0 r15 = (androidx.fragment.app.L0) r15
            androidx.fragment.app.D r15 = r15.f3206c
            java.util.Iterator r16 = r1.iterator()
        L_0x007d:
            boolean r17 = r16.hasNext()
            if (r17 == 0) goto L_0x00a9
            java.lang.Object r17 = r16.next()
            r18 = 2
            r11 = r17
            androidx.fragment.app.L0 r11 = (androidx.fragment.app.L0) r11
            androidx.fragment.app.D r11 = r11.f3206c
            androidx.fragment.app.C r11 = r11.f3085L
            androidx.fragment.app.C r10 = r15.f3085L
            r19 = 1
            int r4 = r10.f3054b
            r11.f3054b = r4
            int r4 = r10.f3055c
            r11.f3055c = r4
            int r4 = r10.f3056d
            r11.f3056d = r4
            int r4 = r10.f3057e
            r11.f3057e = r4
            r4 = 1
            r10 = 3
            r11 = 2
            goto L_0x007d
        L_0x00a9:
            r18 = 2
            r19 = 1
            java.util.Iterator r1 = r1.iterator()
        L_0x00b1:
            boolean r4 = r1.hasNext()
            r10 = 0
            if (r4 == 0) goto L_0x00f6
            java.lang.Object r4 = r1.next()
            androidx.fragment.app.L0 r4 = (androidx.fragment.app.L0) r4
            O.e r11 = new O.e
            r11.<init>()
            r4.markStartedSpecialEffect(r11)
            androidx.fragment.app.n r15 = new androidx.fragment.app.n
            r15.<init>(r4, r11)
            r15.f3301d = r10
            r15.f3300c = r2
            r5.add(r15)
            O.e r11 = new O.e
            r11.<init>()
            r4.markStartedSpecialEffect(r11)
            androidx.fragment.app.p r15 = new androidx.fragment.app.p
            if (r2 == 0) goto L_0x00e2
            if (r4 != r7) goto L_0x00e5
        L_0x00e0:
            r10 = 1
            goto L_0x00e5
        L_0x00e2:
            if (r4 != r8) goto L_0x00e5
            goto L_0x00e0
        L_0x00e5:
            r15.<init>(r4, r11, r2, r10)
            r13.add(r15)
            androidx.fragment.app.d r10 = new androidx.fragment.app.d
            r10.<init>(r0, r14, r4)
            java.util.ArrayList r4 = r4.f3207d
            r4.add(r10)
            goto L_0x00b1
        L_0x00f6:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Iterator r4 = r13.iterator()
            r11 = 0
        L_0x0100:
            boolean r15 = r4.hasNext()
            if (r15 == 0) goto L_0x0189
            java.lang.Object r15 = r4.next()
            androidx.fragment.app.p r15 = (androidx.fragment.app.C0276p) r15
            boolean r16 = r15.h()
            if (r16 == 0) goto L_0x0113
            goto L_0x0100
        L_0x0113:
            java.lang.Object r10 = r15.f3311c
            androidx.fragment.app.E0 r6 = r15.j(r10)
            java.lang.Object r3 = r15.f3313e
            r20 = r4
            androidx.fragment.app.E0 r4 = r15.j(r3)
            java.lang.Object r15 = r15.f3309a
            androidx.fragment.app.L0 r15 = (androidx.fragment.app.L0) r15
            r29 = r5
            java.lang.String r5 = " returned Transition "
            r30 = r13
            java.lang.String r13 = "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "
            androidx.fragment.app.D r15 = r15.f3206c
            if (r6 == 0) goto L_0x0156
            if (r4 == 0) goto L_0x0156
            if (r6 != r4) goto L_0x0136
            goto L_0x0156
        L_0x0136:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r13)
            r2.append(r15)
            r2.append(r5)
            r2.append(r10)
            java.lang.String r4 = " which uses a different Transition  type than its shared element transition "
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0156:
            if (r6 == 0) goto L_0x0159
            goto L_0x015a
        L_0x0159:
            r6 = r4
        L_0x015a:
            if (r11 != 0) goto L_0x015e
            r11 = r6
            goto L_0x0180
        L_0x015e:
            if (r6 == 0) goto L_0x0180
            if (r11 != r6) goto L_0x0163
            goto L_0x0180
        L_0x0163:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r13)
            r2.append(r15)
            r2.append(r5)
            r2.append(r10)
            java.lang.String r3 = " which uses a different Transition  type than other Fragments."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0180:
            r4 = r20
            r5 = r29
            r13 = r30
            r10 = 0
            goto L_0x0100
        L_0x0189:
            r29 = r5
            r30 = r13
            android.view.ViewGroup r3 = r0.f3314a
            if (r11 != 0) goto L_0x01b6
            java.util.Iterator r2 = r30.iterator()
        L_0x0195:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x01ae
            java.lang.Object r4 = r2.next()
            androidx.fragment.app.p r4 = (androidx.fragment.app.C0276p) r4
            java.lang.Object r5 = r4.f3309a
            androidx.fragment.app.L0 r5 = (androidx.fragment.app.L0) r5
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r1.put(r5, r6)
            r4.d()
            goto L_0x0195
        L_0x01ae:
            r5 = r1
            r33 = r9
            r35 = r14
            r9 = r8
            goto L_0x06b8
        L_0x01b6:
            android.view.View r4 = new android.view.View
            android.content.Context r5 = r3.getContext()
            r4.<init>(r5)
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            s.b r13 = new s.b
            r13.<init>()
            java.util.Iterator r15 = r30.iterator()
            r32 = r15
            r0 = 0
            r15 = 0
            r31 = 0
        L_0x01dd:
            boolean r20 = r32.hasNext()
            if (r20 == 0) goto L_0x050f
            java.lang.Object r20 = r32.next()
            r33 = r9
            r9 = r20
            androidx.fragment.app.p r9 = (androidx.fragment.app.C0276p) r9
            java.lang.Object r9 = r9.f3313e
            if (r9 == 0) goto L_0x04f9
            if (r7 == 0) goto L_0x04f9
            if (r8 == 0) goto L_0x04f9
            java.lang.Object r9 = r11.c(r9)
            java.lang.Object r9 = r11.h(r9)
            androidx.fragment.app.D r15 = r8.f3206c
            r34 = r0
            androidx.fragment.app.C r0 = r15.f3085L
            if (r0 == 0) goto L_0x020d
            java.util.ArrayList r0 = r0.f3059g
            if (r0 != 0) goto L_0x020a
            goto L_0x020d
        L_0x020a:
            r35 = r14
            goto L_0x0213
        L_0x020d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L_0x020a
        L_0x0213:
            androidx.fragment.app.D r14 = r7.f3206c
            r36 = r1
            androidx.fragment.app.C r1 = r14.f3085L
            if (r1 == 0) goto L_0x0223
            java.util.ArrayList r1 = r1.f3059g
            if (r1 != 0) goto L_0x0220
            goto L_0x0223
        L_0x0220:
            r37 = r4
            goto L_0x0229
        L_0x0223:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            goto L_0x0220
        L_0x0229:
            androidx.fragment.app.C r4 = r14.f3085L
            if (r4 == 0) goto L_0x0231
            java.util.ArrayList r4 = r4.h
            if (r4 != 0) goto L_0x0236
        L_0x0231:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x0236:
            r38 = r5
            r27 = r10
            r5 = 0
        L_0x023b:
            int r10 = r4.size()
            if (r5 >= r10) goto L_0x025c
            java.lang.Object r10 = r4.get(r5)
            int r10 = r0.indexOf(r10)
            r20 = r4
            r4 = -1
            if (r10 == r4) goto L_0x0257
            java.lang.Object r4 = r1.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            r0.set(r10, r4)
        L_0x0257:
            int r5 = r5 + 1
            r4 = r20
            goto L_0x023b
        L_0x025c:
            androidx.fragment.app.C r1 = r15.f3085L
            if (r1 == 0) goto L_0x0264
            java.util.ArrayList r1 = r1.h
            if (r1 != 0) goto L_0x0269
        L_0x0264:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0269:
            if (r2 != 0) goto L_0x027c
            androidx.fragment.app.C r4 = r14.f3085L
            if (r4 != 0) goto L_0x0271
            r4 = 0
            goto L_0x0273
        L_0x0271:
            H.N r4 = r4.f3069r
        L_0x0273:
            androidx.fragment.app.C r5 = r15.f3085L
            if (r5 != 0) goto L_0x0279
        L_0x0277:
            r5 = 0
            goto L_0x028b
        L_0x0279:
            H.N r5 = r5.f3068q
            goto L_0x028b
        L_0x027c:
            androidx.fragment.app.C r4 = r14.f3085L
            if (r4 != 0) goto L_0x0282
            r4 = 0
            goto L_0x0284
        L_0x0282:
            H.N r4 = r4.f3068q
        L_0x0284:
            androidx.fragment.app.C r5 = r15.f3085L
            if (r5 != 0) goto L_0x0289
            goto L_0x0277
        L_0x0289:
            H.N r5 = r5.f3069r
        L_0x028b:
            int r10 = r0.size()
            r21 = r9
            r9 = 0
        L_0x0292:
            if (r9 >= r10) goto L_0x02b0
            java.lang.Object r20 = r0.get(r9)
            r22 = r10
            r10 = r20
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r20 = r1.get(r9)
            r23 = r9
            r9 = r20
            java.lang.String r9 = (java.lang.String) r9
            r13.put(r10, r9)
            int r9 = r23 + 1
            r10 = r22
            goto L_0x0292
        L_0x02b0:
            boolean r9 = androidx.fragment.app.FragmentManager.F(r18)
            if (r9 == 0) goto L_0x0310
            java.lang.String r9 = ">>> entering view names <<<"
            android.util.Log.v(r12, r9)
            java.util.Iterator r9 = r1.iterator()
        L_0x02bf:
            boolean r10 = r9.hasNext()
            r20 = r9
            java.lang.String r9 = "Name: "
            if (r10 == 0) goto L_0x02e5
            java.lang.Object r10 = r20.next()
            java.lang.String r10 = (java.lang.String) r10
            r22 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            r11.append(r10)
            java.lang.String r9 = r11.toString()
            android.util.Log.v(r12, r9)
            r9 = r20
            r11 = r22
            goto L_0x02bf
        L_0x02e5:
            r22 = r11
            java.lang.String r10 = ">>> exiting view names <<<"
            android.util.Log.v(r12, r10)
            java.util.Iterator r10 = r0.iterator()
        L_0x02f0:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x0312
            java.lang.Object r11 = r10.next()
            java.lang.String r11 = (java.lang.String) r11
            r20 = r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.v(r12, r10)
            r10 = r20
            goto L_0x02f0
        L_0x0310:
            r22 = r11
        L_0x0312:
            s.b r9 = new s.b
            r9.<init>()
            android.view.View r10 = r14.f3082I
            e(r9, r10)
            s.C0698a.i(r9, r0)
            if (r4 == 0) goto L_0x0375
            boolean r10 = androidx.fragment.app.FragmentManager.F(r18)
            if (r10 == 0) goto L_0x0338
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Executing exit callback for operation "
            r10.<init>(r11)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            android.util.Log.v(r12, r10)
        L_0x0338:
            r4.onMapSharedElements(r0, r9)
            int r4 = r0.size()
            int r4 = r4 + -1
        L_0x0341:
            if (r4 < 0) goto L_0x037c
            java.lang.Object r10 = r0.get(r4)
            java.lang.String r10 = (java.lang.String) r10
            r11 = 0
            java.lang.Object r20 = r9.getOrDefault(r10, r11)
            android.view.View r20 = (android.view.View) r20
            if (r20 != 0) goto L_0x0358
            r13.remove(r10)
        L_0x0355:
            r28 = -1
            goto L_0x0372
        L_0x0358:
            java.lang.reflect.Method r11 = S.C0167x0.f1675a
            java.lang.String r11 = S.C0144l0.k(r20)
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L_0x0355
            java.lang.Object r10 = r13.remove(r10)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r11 = S.C0144l0.k(r20)
            r13.put(r11, r10)
            goto L_0x0355
        L_0x0372:
            int r4 = r4 + -1
            goto L_0x0341
        L_0x0375:
            java.util.Set r4 = r9.keySet()
            s.C0698a.i(r13, r4)
        L_0x037c:
            s.b r4 = new s.b
            r4.<init>()
            android.view.View r10 = r15.f3082I
            e(r4, r10)
            s.C0698a.i(r4, r1)
            java.util.Collection r10 = r13.values()
            s.C0698a.i(r4, r10)
            if (r5 == 0) goto L_0x042b
            boolean r10 = androidx.fragment.app.FragmentManager.F(r18)
            if (r10 == 0) goto L_0x03a9
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Executing enter callback for operation "
            r10.<init>(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            android.util.Log.v(r12, r10)
        L_0x03a9:
            r5.onMapSharedElements(r1, r4)
            int r5 = r1.size()
            int r5 = r5 + -1
        L_0x03b2:
            if (r5 < 0) goto L_0x0428
            java.lang.Object r10 = r1.get(r5)
            java.lang.String r10 = (java.lang.String) r10
            r11 = 0
            java.lang.Object r20 = r4.getOrDefault(r10, r11)
            android.view.View r20 = (android.view.View) r20
            if (r20 != 0) goto L_0x03ed
            androidx.fragment.app.C0 r11 = androidx.fragment.app.x0.f3386a
            int r11 = r13.f6861c
            r23 = r5
            r5 = 0
        L_0x03ca:
            if (r5 >= r11) goto L_0x03e4
            r20 = r11
            java.lang.Object r11 = r13.j(r5)
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L_0x03df
            java.lang.Object r5 = r13.g(r5)
            java.lang.String r5 = (java.lang.String) r5
            goto L_0x03e5
        L_0x03df:
            int r5 = r5 + 1
            r11 = r20
            goto L_0x03ca
        L_0x03e4:
            r5 = 0
        L_0x03e5:
            if (r5 == 0) goto L_0x03ea
            r13.remove(r5)
        L_0x03ea:
            r28 = -1
            goto L_0x0425
        L_0x03ed:
            r23 = r5
            java.lang.reflect.Method r5 = S.C0167x0.f1675a
            java.lang.String r5 = S.C0144l0.k(r20)
            boolean r5 = r10.equals(r5)
            if (r5 != 0) goto L_0x03ea
            androidx.fragment.app.C0 r5 = androidx.fragment.app.x0.f3386a
            int r5 = r13.f6861c
            r11 = 0
        L_0x0400:
            if (r11 >= r5) goto L_0x041a
            r24 = r5
            java.lang.Object r5 = r13.j(r11)
            boolean r5 = r10.equals(r5)
            if (r5 == 0) goto L_0x0415
            java.lang.Object r5 = r13.g(r11)
            java.lang.String r5 = (java.lang.String) r5
            goto L_0x041b
        L_0x0415:
            int r11 = r11 + 1
            r5 = r24
            goto L_0x0400
        L_0x041a:
            r5 = 0
        L_0x041b:
            if (r5 == 0) goto L_0x03ea
            java.lang.String r10 = S.C0144l0.k(r20)
            r13.put(r5, r10)
            goto L_0x03ea
        L_0x0425:
            int r5 = r23 + -1
            goto L_0x03b2
        L_0x0428:
            r28 = -1
            goto L_0x0447
        L_0x042b:
            androidx.fragment.app.C0 r5 = androidx.fragment.app.x0.f3386a
            int r5 = r13.f6861c
            int r5 = r5 + -1
        L_0x0431:
            if (r5 < 0) goto L_0x0428
            java.lang.Object r10 = r13.j(r5)
            java.lang.String r10 = (java.lang.String) r10
            boolean r10 = r4.containsKey(r10)
            if (r10 != 0) goto L_0x0442
            r13.h(r5)
        L_0x0442:
            r28 = -1
            int r5 = r5 + -1
            goto L_0x0431
        L_0x0447:
            java.util.Set r5 = r13.keySet()
            j(r9, r5)
            java.util.Collection r5 = r13.values()
            j(r4, r5)
            boolean r5 = r13.isEmpty()
            if (r5 == 0) goto L_0x0470
            r6.clear()
            r27.clear()
            r11 = r22
            r10 = r27
            r0 = r34
            r5 = r36
            r1 = r37
            r9 = r38
            r15 = 0
            goto L_0x0504
        L_0x0470:
            r5 = 1
            androidx.fragment.app.x0.a(r15, r14, r2, r9, r5)
            androidx.fragment.app.j r5 = new androidx.fragment.app.j
            r5.<init>(r8, r7, r2, r4)
            S.V.a(r3, r5)
            java.util.Collection r5 = r9.values()
            r6.addAll(r5)
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L_0x049f
            r5 = 0
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            r11 = 0
            java.lang.Object r0 = r9.getOrDefault(r0, r11)
            android.view.View r0 = (android.view.View) r0
            r5 = r21
            r11 = r22
            r11.setEpicenter((java.lang.Object) r5, (android.view.View) r0)
            goto L_0x04a5
        L_0x049f:
            r5 = r21
            r11 = r22
            r0 = r34
        L_0x04a5:
            java.util.Collection r9 = r4.values()
            r10 = r27
            r10.addAll(r9)
            boolean r9 = r1.isEmpty()
            if (r9 != 0) goto L_0x04d3
            r9 = 0
            java.lang.Object r1 = r1.get(r9)
            java.lang.String r1 = (java.lang.String) r1
            r9 = 0
            java.lang.Object r1 = r4.getOrDefault(r1, r9)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L_0x04d3
            androidx.fragment.app.k r4 = new androidx.fragment.app.k
            r9 = r38
            r4.<init>(r11, r1, r9)
            S.V.a(r3, r4)
            r31 = 1
        L_0x04d0:
            r1 = r37
            goto L_0x04d6
        L_0x04d3:
            r9 = r38
            goto L_0x04d0
        L_0x04d6:
            r11.setSharedElementTargets(r5, r1, r6)
            r24 = 0
            r25 = 0
            r22 = 0
            r23 = 0
            r26 = r5
            r21 = r5
            r27 = r10
            r20 = r11
            r20.scheduleRemoveTargets(r21, r22, r23, r24, r25, r26, r27)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r5 = r36
            r5.put(r7, r4)
            r5.put(r8, r4)
            r15 = r21
            goto L_0x0504
        L_0x04f9:
            r34 = r0
            r9 = r5
            r35 = r14
            r28 = -1
            r5 = r1
            r1 = r4
            r0 = r34
        L_0x0504:
            r4 = r1
            r1 = r5
            r5 = r9
            r9 = r33
            r14 = r35
            r19 = 1
            goto L_0x01dd
        L_0x050f:
            r34 = r0
            r33 = r9
            r35 = r14
            r9 = r5
            r5 = r1
            r1 = r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r30.iterator()
            r4 = 0
            r14 = 0
        L_0x0523:
            boolean r20 = r2.hasNext()
            if (r20 == 0) goto L_0x0623
            java.lang.Object r20 = r2.next()
            r41 = r2
            r2 = r20
            androidx.fragment.app.p r2 = (androidx.fragment.app.C0276p) r2
            boolean r20 = r2.h()
            r28 = r13
            java.lang.Object r13 = r2.f3309a
            androidx.fragment.app.L0 r13 = (androidx.fragment.app.L0) r13
            if (r20 == 0) goto L_0x0550
            r32 = r12
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r5.put(r13, r12)
            r2.d()
            r2 = r41
            r13 = r28
            r12 = r32
            goto L_0x0523
        L_0x0550:
            r32 = r12
            java.lang.Object r12 = r2.f3311c
            java.lang.Object r12 = r11.c(r12)
            if (r15 == 0) goto L_0x0561
            if (r13 == r7) goto L_0x055e
            if (r13 != r8) goto L_0x0561
        L_0x055e:
            r20 = 1
            goto L_0x0563
        L_0x0561:
            r20 = 0
        L_0x0563:
            if (r12 != 0) goto L_0x0579
            if (r20 != 0) goto L_0x056f
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r5.put(r13, r12)
            r2.d()
        L_0x056f:
            r20 = r1
            r36 = r8
            r37 = r15
            r1 = r34
            goto L_0x0611
        L_0x0579:
            r36 = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r37 = r15
            androidx.fragment.app.D r15 = r13.f3206c
            r38 = r14
            android.view.View r14 = r15.f3082I
            a(r14, r8)
            if (r20 == 0) goto L_0x0596
            if (r13 != r7) goto L_0x0593
            r8.removeAll(r6)
            goto L_0x0596
        L_0x0593:
            r8.removeAll(r10)
        L_0x0596:
            boolean r14 = r8.isEmpty()
            if (r14 == 0) goto L_0x05a7
            r11.addTarget(r12, r1)
            r20 = r12
            r12 = r8
            r8 = r20
            r20 = r1
            goto L_0x05e4
        L_0x05a7:
            r11.addTargets(r12, r8)
            r26 = 0
            r27 = 0
            r24 = 0
            r25 = 0
            r22 = r12
            r23 = r8
            r20 = r11
            r21 = r12
            r20.scheduleRemoveTargets(r21, r22, r23, r24, r25, r26, r27)
            r8 = r21
            r12 = r23
            int r14 = r13.f3204a
            r20 = r1
            r1 = 3
            if (r14 != r1) goto L_0x05e4
            r1 = r35
            r1.remove(r13)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r12)
            android.view.View r1 = r15.f3082I
            r14.remove(r1)
            android.view.View r1 = r15.f3082I
            r11.scheduleHideFragmentView(r8, r1, r14)
            androidx.fragment.app.l r1 = new androidx.fragment.app.l
            r1.<init>(r12)
            S.V.a(r3, r1)
        L_0x05e4:
            int r1 = r13.f3204a
            r14 = 2
            if (r1 != r14) goto L_0x05f4
            r0.addAll(r12)
            if (r31 == 0) goto L_0x05f1
            r11.setEpicenter((java.lang.Object) r8, (android.graphics.Rect) r9)
        L_0x05f1:
            r1 = r34
            goto L_0x05f9
        L_0x05f4:
            r1 = r34
            r11.setEpicenter((java.lang.Object) r8, (android.view.View) r1)
        L_0x05f9:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r5.put(r13, r12)
            boolean r2 = r2.f3312d
            if (r2 == 0) goto L_0x060a
            java.lang.Object r2 = r11.g(r4, r8)
            r4 = r2
            r14 = r38
            goto L_0x0611
        L_0x060a:
            r14 = r38
            java.lang.Object r2 = r11.g(r14, r8)
            r14 = r2
        L_0x0611:
            r2 = r41
            r34 = r1
            r1 = r20
            r13 = r28
            r12 = r32
            r8 = r36
            r15 = r37
            r18 = 2
            goto L_0x0523
        L_0x0623:
            r36 = r8
            r32 = r12
            r28 = r13
            java.lang.Object r1 = r11.f(r4, r14, r15)
            if (r1 != 0) goto L_0x0635
            r12 = r32
            r9 = r36
            goto L_0x06b8
        L_0x0635:
            java.util.Iterator r2 = r30.iterator()
        L_0x0639:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x06ac
            java.lang.Object r4 = r2.next()
            androidx.fragment.app.p r4 = (androidx.fragment.app.C0276p) r4
            boolean r8 = r4.h()
            if (r8 == 0) goto L_0x064c
            goto L_0x0639
        L_0x064c:
            java.lang.Object r8 = r4.f3309a
            androidx.fragment.app.L0 r8 = (androidx.fragment.app.L0) r8
            r9 = r36
            if (r15 == 0) goto L_0x065a
            if (r8 == r7) goto L_0x0658
            if (r8 != r9) goto L_0x065a
        L_0x0658:
            r12 = 1
            goto L_0x065b
        L_0x065a:
            r12 = 0
        L_0x065b:
            java.lang.Object r13 = r4.f3311c
            if (r13 != 0) goto L_0x0665
            if (r12 == 0) goto L_0x0662
            goto L_0x0665
        L_0x0662:
            r12 = r32
            goto L_0x06a7
        L_0x0665:
            java.lang.reflect.Method r12 = S.C0167x0.f1675a
            boolean r12 = r3.isLaidOut()
            if (r12 != 0) goto L_0x0697
            r18 = 2
            boolean r12 = androidx.fragment.app.FragmentManager.F(r18)
            if (r12 == 0) goto L_0x0691
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "SpecialEffectsController: Container "
            r12.<init>(r13)
            r12.append(r3)
            java.lang.String r13 = " has not been laid out. Completing operation "
            r12.append(r13)
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            r12 = r32
            android.util.Log.v(r12, r8)
            goto L_0x0693
        L_0x0691:
            r12 = r32
        L_0x0693:
            r4.d()
            goto L_0x06a7
        L_0x0697:
            r12 = r32
            androidx.fragment.app.m r13 = new androidx.fragment.app.m
            r13.<init>(r4, r8)
            java.lang.Object r4 = r4.f3310b
            O.e r4 = (O.e) r4
            androidx.fragment.app.D r8 = r8.f3206c
            r11.setListenerForTransitionEnd(r8, r1, r4, r13)
        L_0x06a7:
            r36 = r9
            r32 = r12
            goto L_0x0639
        L_0x06ac:
            r12 = r32
            r9 = r36
            java.lang.reflect.Method r2 = S.C0167x0.f1675a
            boolean r2 = r3.isLaidOut()
            if (r2 != 0) goto L_0x06bb
        L_0x06b8:
            r2 = 0
            goto L_0x07df
        L_0x06bb:
            r2 = 4
            androidx.fragment.app.x0.b(r0, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r4 = r10.size()
            r8 = 0
        L_0x06c9:
            if (r8 >= r4) goto L_0x06e3
            java.lang.Object r13 = r10.get(r8)
            android.view.View r13 = (android.view.View) r13
            java.lang.reflect.Method r14 = S.C0167x0.f1675a
            java.lang.String r14 = S.C0144l0.k(r13)
            r2.add(r14)
            r14 = 0
            S.C0167x0.setTransitionName(r13, r14)
            r19 = 1
            int r8 = r8 + 1
            goto L_0x06c9
        L_0x06e3:
            r18 = 2
            boolean r4 = androidx.fragment.app.FragmentManager.F(r18)
            if (r4 == 0) goto L_0x075a
            java.lang.String r4 = ">>>>> Beginning transition <<<<<"
            android.util.Log.v(r12, r4)
            java.lang.String r4 = ">>>>> SharedElementFirstOutViews <<<<<"
            android.util.Log.v(r12, r4)
            java.util.Iterator r4 = r6.iterator()
        L_0x06f9:
            boolean r8 = r4.hasNext()
            java.lang.String r13 = " Name: "
            java.lang.String r14 = "View: "
            if (r8 == 0) goto L_0x0727
            java.lang.Object r8 = r4.next()
            android.view.View r8 = (android.view.View) r8
            r41 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r14)
            r4.append(r8)
            r4.append(r13)
            java.lang.String r8 = S.C0144l0.k(r8)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r12, r4)
            r4 = r41
            goto L_0x06f9
        L_0x0727:
            java.lang.String r4 = ">>>>> SharedElementLastInViews <<<<<"
            android.util.Log.v(r12, r4)
            java.util.Iterator r4 = r10.iterator()
        L_0x0730:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x075a
            java.lang.Object r8 = r4.next()
            android.view.View r8 = (android.view.View) r8
            r41 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r14)
            r4.append(r8)
            r4.append(r13)
            java.lang.String r8 = S.C0144l0.k(r8)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r12, r4)
            r4 = r41
            goto L_0x0730
        L_0x075a:
            r11.beginDelayedTransition(r3, r1)
            int r1 = r10.size()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r8 = 0
        L_0x0767:
            if (r8 >= r1) goto L_0x07c2
            java.lang.Object r13 = r6.get(r8)
            android.view.View r13 = (android.view.View) r13
            java.lang.reflect.Method r14 = S.C0167x0.f1675a
            java.lang.String r14 = S.C0144l0.k(r13)
            r4.add(r14)
            if (r14 != 0) goto L_0x0785
            r21 = r1
            r25 = r4
            r24 = r6
            r13 = r28
        L_0x0782:
            r19 = 1
            goto L_0x07b7
        L_0x0785:
            r25 = r4
            r4 = 0
            S.C0167x0.setTransitionName(r13, r4)
            r13 = r28
            java.lang.Object r16 = r13.getOrDefault(r14, r4)
            r4 = r16
            java.lang.String r4 = (java.lang.String) r4
            r24 = r6
            r6 = 0
        L_0x0798:
            r21 = r1
            if (r6 >= r1) goto L_0x0782
            java.lang.Object r1 = r2.get(r6)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x07b0
            java.lang.Object r1 = r10.get(r6)
            android.view.View r1 = (android.view.View) r1
            S.C0167x0.setTransitionName(r1, r14)
            goto L_0x0782
        L_0x07b0:
            r19 = 1
            int r6 = r6 + 1
            r1 = r21
            goto L_0x0798
        L_0x07b7:
            int r8 = r8 + 1
            r28 = r13
            r1 = r21
            r6 = r24
            r4 = r25
            goto L_0x0767
        L_0x07c2:
            r21 = r1
            r25 = r4
            r24 = r6
            androidx.fragment.app.D0 r20 = new androidx.fragment.app.D0
            r23 = r2
            r22 = r10
            r20.<init>(r21, r22, r23, r24, r25)
            r2 = r20
            r1 = r24
            S.V.a(r3, r2)
            r2 = 0
            androidx.fragment.app.x0.b(r0, r2)
            r11.swapSharedElementTargets(r15, r1, r10)
        L_0x07df:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = r5.containsValue(r0)
            android.content.Context r1 = r3.getContext()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r6 = r29.iterator()
            r8 = 0
        L_0x07f3:
            boolean r10 = r6.hasNext()
            java.lang.String r11 = " has started."
            if (r10 == 0) goto L_0x08b0
            java.lang.Object r10 = r6.next()
            androidx.fragment.app.n r10 = (androidx.fragment.app.C0274n) r10
            boolean r13 = r10.h()
            if (r13 == 0) goto L_0x080b
            r10.d()
            goto L_0x0852
        L_0x080b:
            B0.g r13 = r10.j(r1)
            if (r13 != 0) goto L_0x0815
            r10.d()
            goto L_0x0852
        L_0x0815:
            java.lang.Object r13 = r13.f263c
            android.animation.Animator r13 = (android.animation.Animator) r13
            if (r13 != 0) goto L_0x081f
            r4.add(r10)
            goto L_0x0852
        L_0x081f:
            java.lang.Object r14 = r10.f3309a
            androidx.fragment.app.L0 r14 = (androidx.fragment.app.L0) r14
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            java.lang.Object r2 = r5.get(r14)
            boolean r2 = r15.equals(r2)
            androidx.fragment.app.D r15 = r14.f3206c
            if (r2 == 0) goto L_0x0854
            r18 = 2
            boolean r2 = androidx.fragment.app.FragmentManager.F(r18)
            if (r2 == 0) goto L_0x084f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r11 = "Ignoring Animator set on "
            r2.<init>(r11)
            r2.append(r15)
            java.lang.String r11 = " as this Fragment was involved in a Transition."
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            android.util.Log.v(r12, r2)
        L_0x084f:
            r10.d()
        L_0x0852:
            r2 = 0
            goto L_0x07f3
        L_0x0854:
            int r2 = r14.f3204a
            r8 = 3
            if (r2 != r8) goto L_0x085c
            r24 = 1
            goto L_0x085e
        L_0x085c:
            r24 = 0
        L_0x085e:
            r2 = r35
            if (r24 == 0) goto L_0x0865
            r2.remove(r14)
        L_0x0865:
            android.view.View r15 = r15.f3082I
            r3.startViewTransition(r15)
            androidx.fragment.app.e r21 = new androidx.fragment.app.e
            r22 = r3
            r26 = r10
            r25 = r14
            r23 = r15
            r21.<init>(r22, r23, r24, r25, r26)
            r8 = r21
            r13.addListener(r8)
            r13.setTarget(r15)
            r13.start()
            r18 = 2
            boolean r8 = androidx.fragment.app.FragmentManager.F(r18)
            if (r8 == 0) goto L_0x089e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r15 = "Animator from operation "
            r8.<init>(r15)
            r8.append(r14)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            android.util.Log.v(r12, r8)
        L_0x089e:
            androidx.fragment.app.f r8 = new androidx.fragment.app.f
            r8.<init>(r13, r14)
            java.lang.Object r10 = r10.f3310b
            O.e r10 = (O.e) r10
            r10.setOnCancelListener(r8)
            r35 = r2
            r2 = 0
            r8 = 1
            goto L_0x07f3
        L_0x08b0:
            r2 = r35
            java.util.Iterator r4 = r4.iterator()
        L_0x08b6:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0967
            java.lang.Object r5 = r4.next()
            androidx.fragment.app.n r5 = (androidx.fragment.app.C0274n) r5
            java.lang.Object r6 = r5.f3309a
            androidx.fragment.app.L0 r6 = (androidx.fragment.app.L0) r6
            androidx.fragment.app.D r10 = r6.f3206c
            java.lang.String r13 = "Ignoring Animation set on "
            if (r0 == 0) goto L_0x08ec
            r18 = 2
            boolean r6 = androidx.fragment.app.FragmentManager.F(r18)
            if (r6 == 0) goto L_0x08e8
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r13)
            r6.append(r10)
            java.lang.String r10 = " as Animations cannot run alongside Transitions."
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            android.util.Log.v(r12, r6)
        L_0x08e8:
            r5.d()
            goto L_0x08b6
        L_0x08ec:
            if (r8 == 0) goto L_0x090e
            r18 = 2
            boolean r6 = androidx.fragment.app.FragmentManager.F(r18)
            if (r6 == 0) goto L_0x090a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r13)
            r6.append(r10)
            java.lang.String r10 = " as Animations cannot run alongside Animators."
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            android.util.Log.v(r12, r6)
        L_0x090a:
            r5.d()
            goto L_0x08b6
        L_0x090e:
            android.view.View r10 = r10.f3082I
            B0.g r13 = r5.j(r1)
            r13.getClass()
            java.lang.Object r13 = r13.f262b
            android.view.animation.Animation r13 = (android.view.animation.Animation) r13
            r13.getClass()
            int r14 = r6.f3204a
            r15 = 1
            if (r14 == r15) goto L_0x092a
            r10.startAnimation(r13)
            r5.d()
            goto L_0x0959
        L_0x092a:
            r3.startViewTransition(r10)
            androidx.fragment.app.J r14 = new androidx.fragment.app.J
            r14.<init>(r13, r3, r10)
            androidx.fragment.app.h r13 = new androidx.fragment.app.h
            r13.<init>(r10, r3, r5, r6)
            r14.setAnimationListener(r13)
            r10.startAnimation(r14)
            r18 = 2
            boolean r13 = androidx.fragment.app.FragmentManager.F(r18)
            if (r13 == 0) goto L_0x0959
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Animation from operation "
            r13.<init>(r14)
            r13.append(r6)
            r13.append(r11)
            java.lang.String r13 = r13.toString()
            android.util.Log.v(r12, r13)
        L_0x0959:
            androidx.fragment.app.i r13 = new androidx.fragment.app.i
            r13.<init>(r10, r3, r5, r6)
            java.lang.Object r5 = r5.f3310b
            O.e r5 = (O.e) r5
            r5.setOnCancelListener(r13)
            goto L_0x08b6
        L_0x0967:
            java.util.Iterator r0 = r2.iterator()
        L_0x096b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0981
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.L0 r1 = (androidx.fragment.app.L0) r1
            androidx.fragment.app.D r3 = r1.f3206c
            android.view.View r3 = r3.f3082I
            int r1 = r1.f3204a
            I.c.a(r3, r1)
            goto L_0x096b
        L_0x0981:
            r2.clear()
            r18 = 2
            boolean r0 = androidx.fragment.app.FragmentManager.F(r18)
            if (r0 == 0) goto L_0x09a5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Completed executing operations from "
            r0.<init>(r1)
            r0.append(r7)
            r1 = r33
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r12, r0)
        L_0x09a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0277q.c(java.util.ArrayList, boolean):void");
    }

    public final void d() {
        if (!this.f3318e) {
            ViewGroup viewGroup = this.f3314a;
            Method method = C0167x0.f1675a;
            if (!viewGroup.isAttachedToWindow()) {
                g();
                this.f3317d = false;
                return;
            }
            synchronized (this.f3315b) {
                try {
                    if (!this.f3315b.isEmpty()) {
                        ArrayList arrayList = new ArrayList(this.f3316c);
                        this.f3316c.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            L0 l02 = (L0) it.next();
                            if (FragmentManager.F(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + l02);
                            }
                            l02.a();
                            if (!l02.f3210g) {
                                this.f3316c.add(l02);
                            }
                        }
                        k();
                        ArrayList arrayList2 = new ArrayList(this.f3315b);
                        this.f3315b.clear();
                        this.f3316c.addAll(arrayList2);
                        if (FragmentManager.F(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((L0) it2.next()).c();
                        }
                        c(arrayList2, this.f3317d);
                        this.f3317d = false;
                        if (FragmentManager.F(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final L0 f(D d3) {
        Iterator it = this.f3315b.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            if (l02.f3206c.equals(d3) && !l02.f3209f) {
                return l02;
            }
        }
        return null;
    }

    public final void g() {
        String str;
        String str2;
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f3314a;
        Method method = C0167x0.f1675a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f3315b) {
            try {
                k();
                Iterator it = this.f3315b.iterator();
                while (it.hasNext()) {
                    ((L0) it.next()).c();
                }
                Iterator it2 = new ArrayList(this.f3316c).iterator();
                while (it2.hasNext()) {
                    L0 l02 = (L0) it2.next();
                    if (FragmentManager.F(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f3314a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(l02);
                        Log.v("FragmentManager", sb.toString());
                    }
                    l02.a();
                }
                Iterator it3 = new ArrayList(this.f3315b).iterator();
                while (it3.hasNext()) {
                    L0 l03 = (L0) it3.next();
                    if (FragmentManager.F(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f3314a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(l03);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    l03.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.f3315b) {
            try {
                k();
                boolean z2 = false;
                this.f3318e = false;
                int size = this.f3315b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    L0 l02 = (L0) this.f3315b.get(size);
                    int c3 = c.c(l02.f3206c.f3082I);
                    if (l02.f3204a != 2 || c3 == 2) {
                        size--;
                    } else {
                        C c4 = l02.f3206c.f3085L;
                        if (c4 != null) {
                            z2 = c4.f3072u;
                        }
                        this.f3318e = z2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        Iterator it = this.f3315b.iterator();
        while (it.hasNext()) {
            L0 l02 = (L0) it.next();
            if (l02.f3205b == 2) {
                l02.b(c.b(l02.f3206c.r().getVisibility()), 1);
            }
        }
    }
}
