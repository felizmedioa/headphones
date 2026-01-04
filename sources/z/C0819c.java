package z;

import java.util.ArrayList;

/* renamed from: z.c  reason: case insensitive filesystem */
public class C0819c {

    /* renamed from: a  reason: collision with root package name */
    public final g f7670a;

    /* renamed from: b  reason: collision with root package name */
    public g f7671b;

    /* renamed from: c  reason: collision with root package name */
    public g f7672c;

    /* renamed from: d  reason: collision with root package name */
    public g f7673d;

    /* renamed from: e  reason: collision with root package name */
    public g f7674e;

    /* renamed from: f  reason: collision with root package name */
    public g f7675f;

    /* renamed from: g  reason: collision with root package name */
    public g f7676g;
    public ArrayList h;

    /* renamed from: i  reason: collision with root package name */
    public int f7677i;

    /* renamed from: j  reason: collision with root package name */
    public int f7678j;

    /* renamed from: k  reason: collision with root package name */
    public float f7679k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    public final int f7680l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f7681m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f7682n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f7683o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f7684p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f7685q;

    public C0819c(g gVar, int i2, boolean z2) {
        this.f7670a = gVar;
        this.f7680l = i2;
        this.f7681m = z2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x00e2 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void define() {
        /*
            r18 = this;
            r0 = r18
            boolean r1 = r0.f7685q
            r2 = 1
            if (r1 != 0) goto L_0x0117
            int r1 = r0.f7680l
            int r3 = r1 * 2
            z.g r4 = r0.f7670a
            r7 = r4
            r8 = r7
            r6 = 0
        L_0x0010:
            if (r6 != 0) goto L_0x00e6
            int r9 = r0.f7677i
            int r9 = r9 + r2
            r0.f7677i = r9
            z.g[] r9 = r7.f7772u0
            r10 = 0
            r9[r1] = r10
            z.g[] r9 = r7.f7770t0
            r9[r1] = r10
            int r9 = r7.f7756m0
            z.e[] r11 = r7.f7725T
            r12 = 8
            if (r9 == r12) goto L_0x00bd
            r7.e(r1)
            z.f r9 = z.C0822f.f7704c
            r13 = r11[r3]
            r13.d()
            int r13 = r3 + 1
            r14 = r11[r13]
            r14.d()
            r14 = r11[r3]
            r14.d()
            r13 = r11[r13]
            r13.d()
            z.g r13 = r0.f7671b
            if (r13 != 0) goto L_0x0049
            r0.f7671b = r7
        L_0x0049:
            r0.f7673d = r7
            z.f[] r13 = r7.f7728W
            r13 = r13[r1]
            if (r13 != r9) goto L_0x00bd
            int[] r14 = r7.f7773v
            r14 = r14[r1]
            r15 = 3
            if (r14 == 0) goto L_0x005d
            if (r14 == r15) goto L_0x005d
            r5 = 2
            if (r14 != r5) goto L_0x00a4
        L_0x005d:
            int r5 = r0.f7678j
            int r5 = r5 + r2
            r0.f7678j = r5
            float[] r5 = r7.f7768s0
            r5 = r5[r1]
            r16 = 0
            int r17 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r17 <= 0) goto L_0x0071
            float r10 = r0.f7679k
            float r10 = r10 + r5
            r0.f7679k = r10
        L_0x0071:
            int r10 = r7.f7756m0
            if (r10 == r12) goto L_0x0094
            if (r13 != r9) goto L_0x0094
            if (r14 == 0) goto L_0x007b
            if (r14 != r15) goto L_0x0094
        L_0x007b:
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 >= 0) goto L_0x0082
            r0.f7682n = r2
            goto L_0x0084
        L_0x0082:
            r0.f7683o = r2
        L_0x0084:
            java.util.ArrayList r5 = r0.h
            if (r5 != 0) goto L_0x008f
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r0.h = r5
        L_0x008f:
            java.util.ArrayList r5 = r0.h
            r5.add(r7)
        L_0x0094:
            z.g r5 = r0.f7675f
            if (r5 != 0) goto L_0x009a
            r0.f7675f = r7
        L_0x009a:
            z.g r5 = r0.f7676g
            if (r5 == 0) goto L_0x00a2
            z.g[] r5 = r5.f7770t0
            r5[r1] = r7
        L_0x00a2:
            r0.f7676g = r7
        L_0x00a4:
            if (r1 != 0) goto L_0x00b2
            int r5 = r7.f7769t
            if (r5 == 0) goto L_0x00ab
            goto L_0x00bd
        L_0x00ab:
            int r5 = r7.f7775w
            if (r5 != 0) goto L_0x00bd
            int r5 = r7.f7777x
            goto L_0x00bd
        L_0x00b2:
            int r5 = r7.f7771u
            if (r5 == 0) goto L_0x00b7
            goto L_0x00bd
        L_0x00b7:
            int r5 = r7.f7781z
            if (r5 != 0) goto L_0x00bd
            int r5 = r7.f7707A
        L_0x00bd:
            if (r8 == r7) goto L_0x00c3
            z.g[] r5 = r8.f7772u0
            r5[r1] = r7
        L_0x00c3:
            int r5 = r3 + 1
            r5 = r11[r5]
            z.e r5 = r5.f7699f
            if (r5 == 0) goto L_0x00dc
            z.g r5 = r5.f7697d
            z.e[] r8 = r5.f7725T
            r8 = r8[r3]
            z.e r8 = r8.f7699f
            if (r8 == 0) goto L_0x00dc
            z.g r8 = r8.f7697d
            if (r8 == r7) goto L_0x00da
            goto L_0x00dc
        L_0x00da:
            r10 = r5
            goto L_0x00dd
        L_0x00dc:
            r10 = 0
        L_0x00dd:
            if (r10 == 0) goto L_0x00e0
            goto L_0x00e2
        L_0x00e0:
            r10 = r7
            r6 = 1
        L_0x00e2:
            r8 = r7
            r7 = r10
            goto L_0x0010
        L_0x00e6:
            z.g r5 = r0.f7671b
            if (r5 == 0) goto L_0x00f1
            z.e[] r5 = r5.f7725T
            r5 = r5[r3]
            r5.d()
        L_0x00f1:
            z.g r5 = r0.f7673d
            if (r5 == 0) goto L_0x00fd
            z.e[] r5 = r5.f7725T
            int r3 = r3 + r2
            r3 = r5[r3]
            r3.d()
        L_0x00fd:
            r0.f7672c = r7
            if (r1 != 0) goto L_0x0108
            boolean r1 = r0.f7681m
            if (r1 == 0) goto L_0x0108
            r0.f7674e = r7
            goto L_0x010a
        L_0x0108:
            r0.f7674e = r4
        L_0x010a:
            boolean r1 = r0.f7683o
            if (r1 == 0) goto L_0x0114
            boolean r1 = r0.f7682n
            if (r1 == 0) goto L_0x0114
            r5 = 1
            goto L_0x0115
        L_0x0114:
            r5 = 0
        L_0x0115:
            r0.f7684p = r5
        L_0x0117:
            r0.f7685q = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.C0819c.define():void");
    }
}
