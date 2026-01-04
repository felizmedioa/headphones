package H0;

/* renamed from: H0.m  reason: case insensitive filesystem */
public final class C0110m extends C0111n {
    public final /* synthetic */ int h;

    public /* synthetic */ C0110m(int i2) {
        this.h = i2;
    }

    public final int a(int i2, int i3, int i4, int i5) {
        switch (this.h) {
            case 0:
                return 2;
            case 1:
                return 1;
            case 2:
                if (b(i2, i3, i4, i5) == 1.0f) {
                    return 2;
                }
                return C0111n.f1069a.a(i2, i3, i4, i5);
            case 3:
                return 2;
            case 4:
                if (C0111n.f1075g) {
                    return 2;
                }
                return 1;
            default:
                return 2;
        }
    }

    public final float b(int i2, int i3, int i4, int i5) {
        switch (this.h) {
            case 0:
                int min = Math.min(i3 / i5, i2 / i4);
                if (min == 0) {
                    return 1.0f;
                }
                return 1.0f / ((float) Integer.highestOneBit(min));
            case 1:
                int ceil = (int) Math.ceil((double) Math.max(((float) i3) / ((float) i5), ((float) i2) / ((float) i4)));
                int i6 = 1;
                int max = Math.max(1, Integer.highestOneBit(ceil));
                if (max >= ceil) {
                    i6 = 0;
                }
                return 1.0f / ((float) (max << i6));
            case 2:
                return Math.min(1.0f, C0111n.f1069a.b(i2, i3, i4, i5));
            case 3:
                return Math.max(((float) i4) / ((float) i2), ((float) i5) / ((float) i3));
            case 4:
                if (C0111n.f1075g) {
                    return Math.min(((float) i4) / ((float) i2), ((float) i5) / ((float) i3));
                }
                int max2 = Math.max(i3 / i5, i2 / i4);
                if (max2 == 0) {
                    return 1.0f;
                }
                return 1.0f / ((float) Integer.highestOneBit(max2));
            default:
                return 1.0f;
        }
    }
}
