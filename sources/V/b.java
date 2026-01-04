package v;

import I.c;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f7094a;

    /* renamed from: b  reason: collision with root package name */
    public final C0743a f7095b;

    /* renamed from: c  reason: collision with root package name */
    public int f7096c;

    /* renamed from: d  reason: collision with root package name */
    public float f7097d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7098e;

    /* renamed from: f  reason: collision with root package name */
    public int f7099f;

    public b(String str, C0743a aVar) {
        this.f7094a = str;
        this.f7095b = aVar;
    }

    public void getValuesToInterpolate(float[] fArr) {
        float f2;
        switch (this.f7095b.ordinal()) {
            case 0:
                fArr[0] = (float) this.f7096c;
                return;
            case 1:
                fArr[0] = this.f7097d;
                return;
            case 2:
            case 3:
                int i2 = this.f7099f;
                float pow = (float) Math.pow((double) (((float) ((i2 >> 16) & 255)) / 255.0f), 2.2d);
                float pow2 = (float) Math.pow((double) (((float) ((i2 >> 8) & 255)) / 255.0f), 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow((double) (((float) (i2 & 255)) / 255.0f), 2.2d);
                fArr[3] = ((float) ((i2 >> 24) & 255)) / 255.0f;
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                if (this.f7098e) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                fArr[0] = f2;
                return;
            case 6:
                fArr[0] = this.f7097d;
                return;
            default:
                return;
        }
    }

    public void setColorValue(int i2) {
        this.f7099f = i2;
    }

    public void setFloatValue(float f2) {
        this.f7097d = f2;
    }

    public void setIntValue(int i2) {
        this.f7096c = i2;
    }

    public void setValue(float[] fArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2 = true;
        int i6 = 0;
        switch (this.f7095b.ordinal()) {
            case 0:
            case 7:
                this.f7096c = (int) fArr[0];
                return;
            case 1:
                this.f7097d = fArr[0];
                return;
            case 2:
            case 3:
                float f2 = fArr[0];
                float f3 = fArr[1];
                float f4 = f2 * 6.0f;
                int i7 = (int) f4;
                float f5 = f4 - ((float) i7);
                float f6 = fArr[2] * 255.0f;
                int g2 = (int) c.g(1.0f, f3, f6, 0.5f);
                int i8 = (int) (((1.0f - (f5 * f3)) * f6) + 0.5f);
                int i9 = (int) (((1.0f - ((1.0f - f5) * f3)) * f6) + 0.5f);
                int i10 = (int) (f6 + 0.5f);
                if (i7 != 0) {
                    if (i7 == 1) {
                        i3 = (i8 << 16) + (i10 << 8) + g2;
                    } else if (i7 != 2) {
                        if (i7 == 3) {
                            i4 = g2 << 16;
                            i5 = i8 << 8;
                        } else if (i7 != 4) {
                            if (i7 == 5) {
                                i3 = (i10 << 16) + (g2 << 8) + i8;
                            }
                            this.f7099f = i6;
                            int i11 = (int) (fArr[3] * 255.0f);
                            int i12 = (i11 & (~(i11 >> 31))) - 255;
                            this.f7099f = (((i12 & (i12 >> 31)) + 255) << 24) | (16777215 & i6);
                            return;
                        } else {
                            i4 = i9 << 16;
                            i5 = g2 << 8;
                        }
                        i3 = i4 + i5 + i10;
                    } else {
                        i2 = (g2 << 16) + (i10 << 8) + i9;
                    }
                    i6 = i3 | -16777216;
                    this.f7099f = i6;
                    int i112 = (int) (fArr[3] * 255.0f);
                    int i122 = (i112 & (~(i112 >> 31))) - 255;
                    this.f7099f = (((i122 & (i122 >> 31)) + 255) << 24) | (16777215 & i6);
                    return;
                }
                i2 = (i10 << 16) + (i9 << 8) + g2;
                i6 = i2 | -16777216;
                this.f7099f = i6;
                int i1122 = (int) (fArr[3] * 255.0f);
                int i1222 = (i1122 & (~(i1122 >> 31))) - 255;
                this.f7099f = (((i1222 & (i1222 >> 31)) + 255) << 24) | (16777215 & i6);
                return;
            case 4:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 5:
                if (((double) fArr[0]) <= 0.5d) {
                    z2 = false;
                }
                this.f7098e = z2;
                return;
            case 6:
                this.f7097d = fArr[0];
                return;
            default:
                return;
        }
    }

    public b(String str, C0743a aVar, Object obj, boolean z2) {
        this.f7094a = str;
        this.f7095b = aVar;
        setValue(obj);
    }

    public b(b bVar, Object obj) {
        this.f7094a = bVar.f7094a;
        this.f7095b = bVar.f7095b;
        setValue(obj);
    }

    public void setValue(Object obj) {
        switch (this.f7095b.ordinal()) {
            case 0:
            case 7:
                this.f7096c = ((Integer) obj).intValue();
                return;
            case 1:
                this.f7097d = ((Float) obj).floatValue();
                return;
            case 2:
            case 3:
                this.f7099f = ((Integer) obj).intValue();
                return;
            case 4:
                String str = (String) obj;
                return;
            case 5:
                this.f7098e = ((Boolean) obj).booleanValue();
                return;
            case 6:
                this.f7097d = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }

    public void setStringValue(String str) {
    }
}
