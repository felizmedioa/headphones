package com.bumptech.glide;

import H0.C0106i;
import H0.C0107j;
import H0.C0111n;
import H0.C0118v;
import P0.a;
import P0.c;
import P0.d;
import P0.e;
import P0.f;
import Q0.b;
import Q0.g;
import Q0.k;
import T0.s;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import x0.C0789g;
import z0.q;

public final class n extends a {

    /* renamed from: A  reason: collision with root package name */
    public final boolean f4279A = true;

    /* renamed from: B  reason: collision with root package name */
    public boolean f4280B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f4281C;

    /* renamed from: r  reason: collision with root package name */
    public final Context f4282r;

    /* renamed from: s  reason: collision with root package name */
    public final r f4283s;

    /* renamed from: t  reason: collision with root package name */
    public final Class f4284t;

    /* renamed from: u  reason: collision with root package name */
    public final f f4285u;

    /* renamed from: v  reason: collision with root package name */
    public s f4286v;

    /* renamed from: w  reason: collision with root package name */
    public Object f4287w;

    /* renamed from: x  reason: collision with root package name */
    public ArrayList f4288x;

    /* renamed from: y  reason: collision with root package name */
    public n f4289y;

    /* renamed from: z  reason: collision with root package name */
    public n f4290z;

    static {
        f fVar = (f) ((f) ((f) new f().d(q.f8005b)).i()).n();
    }

    public n(c cVar, r rVar, Class cls, Context context) {
        f fVar;
        this.f4283s = rVar;
        this.f4284t = cls;
        this.f4282r = context;
        Map map = rVar.f4296a.f4151d.f4178f;
        s sVar = (s) map.get(cls);
        if (sVar == null) {
            for (Map.Entry entry : map.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    sVar = (s) entry.getValue();
                }
            }
        }
        this.f4286v = sVar == null ? f.f4172k : sVar;
        this.f4285u = cVar.f4151d;
        Iterator it = rVar.f4303i.iterator();
        while (it.hasNext()) {
            s((c) it.next());
        }
        synchronized (rVar) {
            fVar = rVar.f4304j;
        }
        a(fVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!super.equals(nVar)) {
            return false;
        }
        if (!Objects.equals(this.f4284t, nVar.f4284t) || !this.f4286v.equals(nVar.f4286v) || !Objects.equals(this.f4287w, nVar.f4287w) || !Objects.equals(this.f4288x, nVar.f4288x) || !Objects.equals(this.f4289y, nVar.f4289y) || !Objects.equals(this.f4290z, nVar.f4290z) || this.f4279A != nVar.f4279A || this.f4280B != nVar.f4280B) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return s.f(this.f4280B ? 1 : 0, s.f(this.f4279A ? 1 : 0, s.g(s.g(s.g(s.g(s.g(s.g(s.g(super.hashCode(), this.f4284t), this.f4286v), this.f4287w), this.f4288x), this.f4289y), this.f4290z), (Object) null)));
    }

    public final n s(c cVar) {
        if (this.f1397o) {
            return clone().s(cVar);
        }
        if (cVar != null) {
            if (this.f4288x == null) {
                this.f4288x = new ArrayList();
            }
            this.f4288x.add(cVar);
        }
        k();
        return this;
    }

    /* renamed from: t */
    public final n a(a aVar) {
        T0.q.a(aVar);
        return (n) super.a(aVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: P0.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: P0.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: P0.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: P0.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: P0.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: P0.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: P0.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final P0.d u(java.lang.Object r22, Q0.k r23, P0.e r24, com.bumptech.glide.s r25, com.bumptech.glide.i r26, int r27, int r28, P0.a r29) {
        /*
            r21 = this;
            r0 = r21
            r2 = r22
            r1 = r25
            r7 = r29
            com.bumptech.glide.n r3 = r0.f4290z
            if (r3 == 0) goto L_0x0017
            P0.b r3 = new P0.b
            r4 = r24
            r3.<init>(r2, r4)
            r13 = r3
            r16 = r13
            goto L_0x001d
        L_0x0017:
            r4 = r24
            r3 = 0
            r16 = r3
            r13 = r4
        L_0x001d:
            com.bumptech.glide.n r3 = r0.f4289y
            com.bumptech.glide.f r4 = r0.f4285u
            if (r3 == 0) goto L_0x00de
            boolean r5 = r0.f4281C
            if (r5 != 0) goto L_0x00d6
            com.bumptech.glide.s r5 = r3.f4286v
            boolean r6 = r3.f4279A
            if (r6 == 0) goto L_0x0030
            r17 = r1
            goto L_0x0032
        L_0x0030:
            r17 = r5
        L_0x0032:
            int r3 = r3.f1384a
            r5 = 8
            boolean r3 = P0.a.f(r3, r5)
            r5 = 1
            if (r3 == 0) goto L_0x0044
            com.bumptech.glide.n r3 = r0.f4289y
            com.bumptech.glide.i r3 = r3.f1386c
        L_0x0041:
            r18 = r3
            goto L_0x0071
        L_0x0044:
            int r3 = r26.ordinal()
            if (r3 == 0) goto L_0x006e
            if (r3 == r5) goto L_0x006e
            r6 = 2
            if (r3 == r6) goto L_0x006b
            r6 = 3
            if (r3 != r6) goto L_0x0055
            com.bumptech.glide.i r3 = com.bumptech.glide.i.f4186c
            goto L_0x0041
        L_0x0055:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "unknown priority: "
            r2.<init>(r3)
            com.bumptech.glide.i r3 = r0.f1386c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x006b:
            com.bumptech.glide.i r3 = com.bumptech.glide.i.f4185b
            goto L_0x0041
        L_0x006e:
            com.bumptech.glide.i r3 = com.bumptech.glide.i.f4184a
            goto L_0x0041
        L_0x0071:
            com.bumptech.glide.n r3 = r0.f4289y
            int r6 = r3.f1389f
            int r3 = r3.f1388e
            boolean r8 = T0.s.h(r27, r28)
            if (r8 == 0) goto L_0x008d
            com.bumptech.glide.n r8 = r0.f4289y
            int r9 = r8.f1389f
            int r8 = r8.f1388e
            boolean r8 = T0.s.h(r9, r8)
            if (r8 != 0) goto L_0x008d
            int r6 = r7.f1389f
            int r3 = r7.f1388e
        L_0x008d:
            r19 = r3
            r20 = r6
            P0.i r3 = new P0.i
            r3.<init>(r2, r13)
            r6 = 1
            java.lang.Object r5 = r0.f4287w
            java.util.ArrayList r12 = r0.f4288x
            z0.t r14 = r4.f4179g
            R0.a$a r15 = r1.f4306a
            P0.h r1 = new P0.h
            android.content.Context r2 = r0.f4282r
            r8 = 1
            java.lang.Class r6 = r0.f4284t
            r11 = r23
            r10 = r26
            r8 = r27
            r9 = r28
            r13 = r3
            r3 = r4
            r4 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r10 = r1
            r8 = 1
            r0.f4281C = r8
            com.bumptech.glide.n r1 = r0.f4289y
            r9 = r1
            r2 = r22
            r3 = r23
            r4 = r13
            r5 = r17
            r6 = r18
            r8 = r19
            r7 = r20
            P0.d r1 = r1.u(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = 0
            r0.f4281C = r2
            r13.setRequests(r10, r1)
            r7 = r29
            goto L_0x00fd
        L_0x00d6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"
            r1.<init>(r2)
            throw r1
        L_0x00de:
            r3 = r4
            java.lang.Object r5 = r0.f4287w
            java.util.ArrayList r12 = r0.f4288x
            z0.t r14 = r3.f4179g
            R0.a$a r15 = r1.f4306a
            P0.h r1 = new P0.h
            android.content.Context r2 = r0.f4282r
            java.lang.Class r6 = r0.f4284t
            r4 = r22
            r11 = r23
            r10 = r26
            r8 = r27
            r9 = r28
            r7 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r13 = r1
        L_0x00fd:
            if (r16 != 0) goto L_0x0100
            return r13
        L_0x0100:
            com.bumptech.glide.n r1 = r0.f4290z
            int r2 = r1.f1389f
            int r1 = r1.f1388e
            boolean r3 = T0.s.h(r27, r28)
            if (r3 == 0) goto L_0x011c
            com.bumptech.glide.n r3 = r0.f4290z
            int r4 = r3.f1389f
            int r3 = r3.f1388e
            boolean r3 = T0.s.h(r4, r3)
            if (r3 != 0) goto L_0x011c
            int r2 = r7.f1389f
            int r1 = r7.f1388e
        L_0x011c:
            r8 = r1
            r7 = r2
            com.bumptech.glide.n r1 = r0.f4290z
            com.bumptech.glide.s r5 = r1.f4286v
            com.bumptech.glide.i r6 = r1.f1386c
            r9 = r1
            r2 = r22
            r3 = r23
            r4 = r16
            P0.d r1 = r1.u(r2, r3, r4, r5, r6, r7, r8, r9)
            r4.setRequests(r13, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.n.u(java.lang.Object, Q0.k, P0.e, com.bumptech.glide.s, com.bumptech.glide.i, int, int, P0.a):P0.d");
    }

    /* renamed from: v */
    public final n clone() {
        n nVar = (n) super.clone();
        nVar.f4286v = nVar.f4286v.clone();
        if (nVar.f4288x != null) {
            nVar.f4288x = new ArrayList(nVar.f4288x);
        }
        n nVar2 = nVar.f4289y;
        if (nVar2 != null) {
            nVar.f4289y = nVar2.clone();
        }
        n nVar3 = nVar.f4290z;
        if (nVar3 != null) {
            nVar.f4290z = nVar3.clone();
        }
        return nVar;
    }

    public final void w(k kVar, a aVar) {
        T0.q.a(kVar);
        if (this.f4280B) {
            k kVar2 = kVar;
            a aVar2 = aVar;
            d u2 = u(new Object(), kVar2, (e) null, this.f4286v, aVar.f1386c, aVar.f1389f, aVar.f1388e, aVar2);
            d a3 = kVar2.a();
            if (!u2.g(a3) || (!aVar2.f1387d && a3.f())) {
                this.f4283s.clear(kVar2);
                kVar2.setRequest(u2);
                r rVar = this.f4283s;
                synchronized (rVar) {
                    try {
                        rVar.f4301f.track(kVar2);
                        rVar.f4299d.runRequest(u2);
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                return;
            }
            T0.q.b(a3, "Argument must not be null");
            if (!a3.isRunning()) {
                a3.begin();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    public final void x(ImageView imageView) {
        a aVar;
        k kVar;
        s.assertMainThread();
        T0.q.a(imageView);
        if (!a.f(this.f1384a, 2048) && this.f1391i && imageView.getScaleType() != null) {
            switch (m.f4230a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVar = clone().g(C0111n.f1071c, new C0106i());
                    break;
                case 2:
                    aVar = clone().g(C0111n.f1070b, new C0107j());
                    aVar.f1398p = true;
                    break;
                case 3:
                case 4:
                case 5:
                    aVar = clone().g(C0111n.f1069a, new C0118v());
                    aVar.f1398p = true;
                    break;
                case 6:
                    aVar = clone().g(C0111n.f1070b, new C0107j());
                    aVar.f1398p = true;
                    break;
            }
        }
        aVar = this;
        this.f4285u.f4175c.getClass();
        Class cls = this.f4284t;
        if (Bitmap.class.equals(cls)) {
            kVar = new b(imageView);
        } else if (Drawable.class.isAssignableFrom(cls)) {
            kVar = new g(imageView);
        } else {
            throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
        }
        w(kVar, aVar);
    }

    public final n y(Integer num) {
        PackageInfo packageInfo;
        String str;
        n z2 = z(num);
        Context context = this.f4282r;
        n nVar = (n) z2.o(context.getTheme());
        ConcurrentHashMap concurrentHashMap = S0.b.f1687a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = S0.b.f1687a;
        C0789g gVar = (C0789g) concurrentHashMap2.get(packageName);
        if (gVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e2);
                packageInfo = null;
            }
            if (packageInfo != null) {
                str = String.valueOf(packageInfo.versionCode);
            } else {
                str = UUID.randomUUID().toString();
            }
            S0.d dVar = new S0.d(str);
            C0789g gVar2 = (C0789g) concurrentHashMap2.putIfAbsent(packageName, dVar);
            if (gVar2 == null) {
                gVar = dVar;
            } else {
                gVar = gVar2;
            }
        }
        return (n) nVar.m(new S0.a(context.getResources().getConfiguration().uiMode & 48, gVar));
    }

    public final n z(Object obj) {
        if (this.f1397o) {
            return clone().z(obj);
        }
        this.f4287w = obj;
        this.f4280B = true;
        k();
        return this;
    }
}
