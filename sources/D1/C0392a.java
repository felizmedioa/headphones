package d1;

/* renamed from: d1.a  reason: case insensitive filesystem */
public final class C0392a {

    /* renamed from: a  reason: collision with root package name */
    public final int f5000a;

    /* renamed from: b  reason: collision with root package name */
    public final float f5001b;

    /* renamed from: c  reason: collision with root package name */
    public int f5002c;

    /* renamed from: d  reason: collision with root package name */
    public int f5003d;

    /* renamed from: e  reason: collision with root package name */
    public final float f5004e;

    /* renamed from: f  reason: collision with root package name */
    public final float f5005f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5006g;
    public final float h;

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c0, code lost:
        if (r6 > r3.f5001b) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00cf, code lost:
        if (r3.f5005f <= r3.f5001b) goto L_0x00d2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0392a(int r4, float r5, float r6, float r7, int r8, float r9, int r10, float r11, int r12, float r13) {
        /*
            r3 = this;
            r3.<init>()
            r3.f5000a = r4
            int r0 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r0 >= 0) goto L_0x000b
            r5 = r6
            goto L_0x0010
        L_0x000b:
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto L_0x0010
            r5 = r7
        L_0x0010:
            r3.f5001b = r5
            r3.f5002c = r8
            r3.f5004e = r9
            r3.f5003d = r10
            r3.f5005f = r11
            r3.f5006g = r12
            float r0 = (float) r12
            float r1 = r11 * r0
            float r10 = (float) r10
            float r9 = r9 * r10
            float r9 = r9 + r1
            float r10 = (float) r8
            float r1 = r5 * r10
            float r1 = r1 + r9
            float r9 = r13 - r1
            r1 = 0
            if (r8 <= 0) goto L_0x003a
            int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r2 <= 0) goto L_0x003a
            float r9 = r9 / r10
            float r7 = r7 - r5
            float r6 = java.lang.Math.min(r9, r7)
            float r6 = r6 + r5
            r3.f5001b = r6
            goto L_0x0049
        L_0x003a:
            if (r8 <= 0) goto L_0x0049
            int r7 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r7 >= 0) goto L_0x0049
            float r9 = r9 / r10
            float r6 = r6 - r5
            float r6 = java.lang.Math.max(r9, r6)
            float r6 = r6 + r5
            r3.f5001b = r6
        L_0x0049:
            int r5 = r3.f5002c
            if (r5 <= 0) goto L_0x0050
            float r6 = r3.f5001b
            goto L_0x0051
        L_0x0050:
            r6 = 0
        L_0x0051:
            r3.f5001b = r6
            int r7 = r3.f5003d
            if (r5 <= 0) goto L_0x0059
            r8 = r6
            goto L_0x005a
        L_0x0059:
            r8 = 0
        L_0x005a:
            float r5 = (float) r5
            float r9 = (float) r7
            r10 = 1073741824(0x40000000, float:2.0)
            float r2 = r9 / r10
            float r5 = r5 + r2
            float r5 = r5 * r8
            float r13 = r13 - r5
            float r2 = r2 + r0
            float r13 = r13 / r2
            r3.f5005f = r13
            float r6 = r6 + r13
            float r6 = r6 / r10
            r3.f5004e = r6
            if (r7 <= 0) goto L_0x00aa
            int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r5 == 0) goto L_0x00aa
            float r5 = r11 - r13
            float r5 = r5 * r0
            r7 = 1036831949(0x3dcccccd, float:0.1)
            float r6 = r6 * r7
            float r6 = r6 * r9
            float r7 = java.lang.Math.abs(r5)
            float r6 = java.lang.Math.min(r7, r6)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 <= 0) goto L_0x009a
            float r5 = r3.f5004e
            int r7 = r3.f5003d
            float r7 = (float) r7
            float r7 = r6 / r7
            float r5 = r5 - r7
            r3.f5004e = r5
            float r5 = r3.f5005f
            float r6 = r6 / r0
            float r6 = r6 + r5
            r3.f5005f = r6
            goto L_0x00aa
        L_0x009a:
            float r5 = r3.f5004e
            int r7 = r3.f5003d
            float r7 = (float) r7
            float r7 = r6 / r7
            float r7 = r7 + r5
            r3.f5004e = r7
            float r5 = r3.f5005f
            float r6 = r6 / r0
            float r5 = r5 - r6
            r3.f5005f = r5
        L_0x00aa:
            if (r12 <= 0) goto L_0x00c3
            int r5 = r3.f5002c
            if (r5 <= 0) goto L_0x00c3
            int r5 = r3.f5003d
            if (r5 <= 0) goto L_0x00c3
            float r5 = r3.f5005f
            float r6 = r3.f5004e
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x00d2
            float r5 = r3.f5001b
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x00d2
            goto L_0x00d6
        L_0x00c3:
            if (r12 <= 0) goto L_0x00d6
            int r5 = r3.f5002c
            if (r5 <= 0) goto L_0x00d6
            float r5 = r3.f5005f
            float r6 = r3.f5001b
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x00d2
            goto L_0x00d6
        L_0x00d2:
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            goto L_0x00e0
        L_0x00d6:
            float r5 = r3.f5005f
            float r11 = r11 - r5
            float r5 = java.lang.Math.abs(r11)
            float r4 = (float) r4
            float r4 = r4 * r5
        L_0x00e0:
            r3.h = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C0392a.<init>(int, float, float, float, int, float, int, float, int, float):void");
    }

    public static C0392a a(float f2, float f3, float f4, float f5, int[] iArr, float f6, int[] iArr2, float f7, int[] iArr3) {
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        C0392a aVar = null;
        int i2 = 1;
        for (int i3 : iArr3) {
            int length = iArr5.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = iArr5[i4];
                int length2 = iArr4.length;
                int i6 = 0;
                while (i6 < length2) {
                    int i7 = i4;
                    int i8 = i2;
                    int i9 = i7;
                    int i10 = length2;
                    int i11 = i6;
                    int i12 = length;
                    C0392a aVar2 = new C0392a(i8, f3, f4, f5, iArr4[i6], f6, i5, f7, i3, f2);
                    float f8 = aVar2.h;
                    if (aVar == null || f8 < aVar.h) {
                        if (f8 == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i13 = i8 + 1;
                    i6 = i11 + 1;
                    i4 = i9;
                    i2 = i13;
                    length = i12;
                    length2 = i10;
                }
                int i14 = i4;
                int i15 = i2;
                int i16 = i14;
                int i17 = length;
                int i18 = i15;
                i4 = i16 + 1;
                i2 = i18;
                length = i17;
            }
        }
        return aVar;
    }

    public final String toString() {
        return "Arrangement [priority=" + this.f5000a + ", smallCount=" + this.f5002c + ", smallSize=" + this.f5001b + ", mediumCount=" + this.f5003d + ", mediumSize=" + this.f5004e + ", largeCount=" + this.f5006g + ", largeSize=" + this.f5005f + ", cost=" + this.h + "]";
    }
}
