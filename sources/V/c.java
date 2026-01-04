package v;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f7100a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7101b;

    /* renamed from: c  reason: collision with root package name */
    public int f7102c;

    /* renamed from: d  reason: collision with root package name */
    public float f7103d;

    /* renamed from: e  reason: collision with root package name */
    public String f7104e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7105f;

    public c(c cVar) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7103d = Float.NaN;
        this.f7104e = null;
        this.f7100a = cVar.f7100a;
        this.f7101b = cVar.f7101b;
        this.f7102c = cVar.f7102c;
        this.f7103d = cVar.f7103d;
        this.f7104e = cVar.f7104e;
        this.f7105f = cVar.f7105f;
    }

    public static int a(int i2) {
        int i3 = (i2 & (~(i2 >> 31))) - 255;
        return (i3 & (i3 >> 31)) + 255;
    }

    public void applyToWidget(g gVar) {
        String str = this.f7100a;
        int i2 = this.f7101b;
        switch (i2) {
            case 900:
            case 902:
            case 906:
                gVar.setCustomAttribute(str, i2, this.f7102c);
                return;
            case 901:
            case 905:
                gVar.setCustomAttribute(str, i2, this.f7103d);
                return;
            case 903:
                gVar.setCustomAttribute(str, i2, this.f7104e);
                return;
            case 904:
                gVar.setCustomAttribute(str, i2, this.f7105f);
                return;
            default:
                return;
        }
    }

    public final float b() {
        switch (this.f7101b) {
            case 900:
                return (float) this.f7102c;
            case 901:
                return this.f7103d;
            case 902:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                if (this.f7105f) {
                    return 1.0f;
                }
                return 0.0f;
            case 905:
                return this.f7103d;
            default:
                return Float.NaN;
        }
    }

    public final int c() {
        if (this.f7101b != 902) {
            return 1;
        }
        return 4;
    }

    public void getValuesToInterpolate(float[] fArr) {
        float f2;
        switch (this.f7101b) {
            case 900:
                fArr[0] = (float) this.f7102c;
                return;
            case 901:
                fArr[0] = this.f7103d;
                return;
            case 902:
                int i2 = this.f7102c;
                float pow = (float) Math.pow((double) (((float) ((i2 >> 16) & 255)) / 255.0f), 2.2d);
                float pow2 = (float) Math.pow((double) (((float) ((i2 >> 8) & 255)) / 255.0f), 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = (float) Math.pow((double) (((float) (i2 & 255)) / 255.0f), 2.2d);
                fArr[3] = ((float) ((i2 >> 24) & 255)) / 255.0f;
                return;
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                if (this.f7105f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                fArr[0] = f2;
                return;
            case 905:
                fArr[0] = this.f7103d;
                return;
            default:
                return;
        }
    }

    public void setBooleanValue(boolean z2) {
        this.f7105f = z2;
    }

    public void setFloatValue(float f2) {
        this.f7103d = f2;
    }

    public void setIntValue(int i2) {
        this.f7102c = i2;
    }

    public void setInterpolatedValue(g gVar, float[] fArr) {
        boolean z2 = true;
        String str = this.f7100a;
        int i2 = this.f7101b;
        switch (i2) {
            case 900:
                gVar.setCustomAttribute(str, i2, (int) fArr[0]);
                return;
            case 901:
            case 905:
                gVar.setCustomAttribute(str, i2, fArr[0]);
                return;
            case 902:
                int a3 = a((int) (((float) Math.pow((double) fArr[0], 0.45454545454545453d)) * 255.0f));
                int a4 = a((int) (((float) Math.pow((double) fArr[1], 0.45454545454545453d)) * 255.0f));
                gVar.setCustomAttribute(str, i2, (a((int) (fArr[3] * 255.0f)) << 24) | (a3 << 16) | (a4 << 8) | a((int) (((float) Math.pow((double) fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case 903:
            case 906:
                throw new RuntimeException("unable to interpolate " + str);
            case 904:
                if (fArr[0] <= 0.5f) {
                    z2 = false;
                }
                gVar.setCustomAttribute(str, i2, z2);
                return;
            default:
                return;
        }
    }

    public void setStringValue(String str) {
        this.f7104e = str;
    }

    public void setValue(float[] fArr) {
        boolean z2 = true;
        switch (this.f7101b) {
            case 900:
            case 906:
                this.f7102c = (int) fArr[0];
                return;
            case 901:
            case 905:
                this.f7103d = fArr[0];
                return;
            case 902:
                float f2 = fArr[0];
                float f3 = fArr[1];
                float f4 = fArr[2];
                this.f7102c = ((Math.round(fArr[3] * 255.0f) & 255) << 24) | ((Math.round(((float) Math.pow((double) f2, 0.5d)) * 255.0f) & 255) << 16) | ((Math.round(((float) Math.pow((double) f3, 0.5d)) * 255.0f) & 255) << 8) | (Math.round(((float) Math.pow((double) f4, 0.5d)) * 255.0f) & 255);
                return;
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                if (((double) fArr[0]) <= 0.5d) {
                    z2 = false;
                }
                this.f7105f = z2;
                return;
            default:
                return;
        }
    }

    public final String toString() {
        String str = this.f7100a + ':';
        switch (this.f7101b) {
            case 900:
                StringBuilder n2 = I.c.n(str);
                n2.append(this.f7102c);
                return n2.toString();
            case 901:
                StringBuilder n3 = I.c.n(str);
                n3.append(this.f7103d);
                return n3.toString();
            case 902:
                StringBuilder n4 = I.c.n(str);
                int i2 = this.f7102c;
                String str2 = "00000000" + Integer.toHexString(i2);
                n4.append("#" + str2.substring(str2.length() - 8));
                return n4.toString();
            case 903:
                StringBuilder n5 = I.c.n(str);
                n5.append(this.f7104e);
                return n5.toString();
            case 904:
                StringBuilder n6 = I.c.n(str);
                n6.append(Boolean.valueOf(this.f7105f));
                return n6.toString();
            case 905:
                StringBuilder n7 = I.c.n(str);
                n7.append(this.f7103d);
                return n7.toString();
            default:
                return I.c.k(str, "????");
        }
    }

    public c(String str, int i2, String str2) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7103d = Float.NaN;
        this.f7100a = str;
        this.f7101b = i2;
        this.f7104e = str2;
    }

    public void setValue(Object obj) {
        switch (this.f7101b) {
            case 900:
            case 906:
                this.f7102c = ((Integer) obj).intValue();
                return;
            case 901:
                this.f7103d = ((Float) obj).floatValue();
                return;
            case 902:
                this.f7102c = ((Integer) obj).intValue();
                return;
            case 903:
                this.f7104e = (String) obj;
                return;
            case 904:
                this.f7105f = ((Boolean) obj).booleanValue();
                return;
            case 905:
                this.f7103d = ((Float) obj).floatValue();
                return;
            default:
                return;
        }
    }

    public c(String str, int i2, int i3) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7103d = Float.NaN;
        this.f7104e = null;
        this.f7100a = str;
        this.f7101b = i2;
        if (i2 == 901) {
            this.f7103d = (float) i3;
        } else {
            this.f7102c = i3;
        }
    }

    public c(String str, int i2, float f2) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7104e = null;
        this.f7100a = str;
        this.f7101b = i2;
        this.f7103d = f2;
    }

    public c(String str, int i2, boolean z2) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7103d = Float.NaN;
        this.f7104e = null;
        this.f7100a = str;
        this.f7101b = i2;
        this.f7105f = z2;
    }

    public c(String str, int i2) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7103d = Float.NaN;
        this.f7104e = null;
        this.f7100a = str;
        this.f7101b = i2;
    }

    public c(String str, int i2, Object obj) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7103d = Float.NaN;
        this.f7104e = null;
        this.f7100a = str;
        this.f7101b = i2;
        setValue(obj);
    }

    public c(c cVar, Object obj) {
        this.f7102c = Integer.MIN_VALUE;
        this.f7103d = Float.NaN;
        this.f7104e = null;
        this.f7100a = cVar.f7100a;
        this.f7101b = cVar.f7101b;
        setValue(obj);
    }
}
