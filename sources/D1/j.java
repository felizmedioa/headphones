package d1;

import java.util.ArrayList;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final float f5019a;

    /* renamed from: b  reason: collision with root package name */
    public final float f5020b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5021c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public k f5022d;

    /* renamed from: e  reason: collision with root package name */
    public k f5023e;

    /* renamed from: f  reason: collision with root package name */
    public int f5024f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f5025g = -1;
    public float h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    public int f5026i = -1;

    public j(float f2, float f3) {
        this.f5019a = f2;
        this.f5020b = f3;
    }

    public final void a(float f2, float f3, float f4, boolean z2, boolean z3) {
        float f5;
        float abs;
        float f6 = f4 / 2.0f;
        float f7 = f2 - f6;
        float f8 = f6 + f2;
        float f9 = this.f5020b;
        if (f8 > f9) {
            abs = Math.abs(f8 - Math.max(f8 - f4, f9));
        } else if (f7 < 0.0f) {
            abs = Math.abs(f7 - Math.min(f7 + f4, 0.0f));
        } else {
            f5 = 0.0f;
            b(f2, f3, f4, z2, z3, f5, 0.0f, 0.0f);
        }
        f5 = abs;
        b(f2, f3, f4, z2, z3, f5, 0.0f, 0.0f);
    }

    public final void b(float f2, float f3, float f4, boolean z2, boolean z3, float f5, float f6, float f7) {
        if (f4 > 0.0f) {
            ArrayList arrayList = this.f5021c;
            if (z3) {
                if (!z2) {
                    int i2 = this.f5026i;
                    if (i2 == -1 || i2 == 0) {
                        this.f5026i = arrayList.size();
                    } else {
                        throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                    }
                } else {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
            }
            k kVar = new k(Float.MIN_VALUE, f2, f3, f4, z3, f5, f6, f7);
            if (z2) {
                if (this.f5022d == null) {
                    this.f5022d = kVar;
                    this.f5024f = arrayList.size();
                }
                if (this.f5025g != -1 && arrayList.size() - this.f5025g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                } else if (f4 == this.f5022d.f5030d) {
                    this.f5023e = kVar;
                    this.f5025g = arrayList.size();
                } else {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
            } else if (this.f5022d == null && f4 < this.h) {
                throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            } else if (this.f5023e != null && f4 > this.h) {
                throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
            }
            this.h = f4;
            arrayList.add(kVar);
        }
    }

    public final void c(float f2, float f3, float f4, int i2, boolean z2) {
        if (i2 > 0 && f4 > 0.0f) {
            int i3 = 0;
            while (i3 < i2) {
                float f5 = f3;
                float f6 = f4;
                boolean z3 = z2;
                a((((float) i3) * f4) + f2, f5, f6, z3, false);
                i3++;
                f3 = f5;
                f4 = f6;
                z2 = z3;
            }
        }
    }

    public final l d() {
        if (this.f5022d != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.f5021c;
                int size = arrayList2.size();
                float f2 = this.f5019a;
                if (i2 >= size) {
                    return new l(f2, arrayList, this.f5024f, this.f5025g);
                }
                k kVar = (k) arrayList2.get(i2);
                float f3 = this.f5022d.f5028b - (((float) this.f5024f) * f2);
                arrayList.add(new k((((float) i2) * f2) + f3, kVar.f5028b, kVar.f5029c, kVar.f5030d, kVar.f5031e, kVar.f5032f, kVar.f5033g, kVar.h));
                i2++;
            }
        } else {
            throw new IllegalStateException("There must be a keyline marked as focal.");
        }
    }
}
