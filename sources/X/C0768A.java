package x;

import java.util.Arrays;

/* renamed from: x.A  reason: case insensitive filesystem */
public class C0768A {

    /* renamed from: a  reason: collision with root package name */
    public int[] f7437a = new int[10];

    /* renamed from: b  reason: collision with root package name */
    public int[] f7438b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    public int f7439c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int[] f7440d = new int[10];

    /* renamed from: e  reason: collision with root package name */
    public float[] f7441e = new float[10];

    /* renamed from: f  reason: collision with root package name */
    public int f7442f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int[] f7443g = new int[5];
    public String[] h = new String[5];

    /* renamed from: i  reason: collision with root package name */
    public int f7444i = 0;

    /* renamed from: j  reason: collision with root package name */
    public int[] f7445j = new int[4];

    /* renamed from: k  reason: collision with root package name */
    public boolean[] f7446k = new boolean[4];

    /* renamed from: l  reason: collision with root package name */
    public int f7447l = 0;

    public void add(int i2, int i3) {
        int i4 = this.f7439c;
        int[] iArr = this.f7437a;
        if (i4 >= iArr.length) {
            this.f7437a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f7438b;
            this.f7438b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f7437a;
        int i5 = this.f7439c;
        iArr3[i5] = i2;
        int[] iArr4 = this.f7438b;
        this.f7439c = i5 + 1;
        iArr4[i5] = i3;
    }

    public void addIfNotNull(int i2, String str) {
        if (str != null) {
            add(i2, str);
        }
    }

    public void applyDelta(C0769B b3) {
        for (int i2 = 0; i2 < this.f7439c; i2++) {
            b3.a(this.f7437a[i2], this.f7438b[i2]);
        }
        for (int i3 = 0; i3 < this.f7442f; i3++) {
            b3.b(this.f7440d[i3], this.f7441e[i3]);
        }
        for (int i4 = 0; i4 < this.f7444i; i4++) {
            b3.d(this.f7443g[i4], this.h[i4]);
        }
        for (int i5 = 0; i5 < this.f7447l; i5++) {
            b3.e(this.f7445j[i5], this.f7446k[i5]);
        }
    }

    public void clear() {
        this.f7447l = 0;
        this.f7444i = 0;
        this.f7442f = 0;
        this.f7439c = 0;
    }

    public final String toString() {
        return "TypedBundle{mCountInt=" + this.f7439c + ", mCountFloat=" + this.f7442f + ", mCountString=" + this.f7444i + ", mCountBoolean=" + this.f7447l + '}';
    }

    public void add(int i2, float f2) {
        int i3 = this.f7442f;
        int[] iArr = this.f7440d;
        if (i3 >= iArr.length) {
            this.f7440d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f7441e;
            this.f7441e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f7440d;
        int i4 = this.f7442f;
        iArr2[i4] = i2;
        float[] fArr2 = this.f7441e;
        this.f7442f = i4 + 1;
        fArr2[i4] = f2;
    }

    public void applyDelta(C0768A a3) {
        for (int i2 = 0; i2 < this.f7439c; i2++) {
            a3.add(this.f7437a[i2], this.f7438b[i2]);
        }
        for (int i3 = 0; i3 < this.f7442f; i3++) {
            a3.add(this.f7440d[i3], this.f7441e[i3]);
        }
        for (int i4 = 0; i4 < this.f7444i; i4++) {
            a3.add(this.f7443g[i4], this.h[i4]);
        }
        for (int i5 = 0; i5 < this.f7447l; i5++) {
            a3.add(this.f7445j[i5], this.f7446k[i5]);
        }
    }

    public void add(int i2, String str) {
        int i3 = this.f7444i;
        int[] iArr = this.f7443g;
        if (i3 >= iArr.length) {
            this.f7443g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.h;
            this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f7443g;
        int i4 = this.f7444i;
        iArr2[i4] = i2;
        String[] strArr2 = this.h;
        this.f7444i = i4 + 1;
        strArr2[i4] = str;
    }

    public void add(int i2, boolean z2) {
        int i3 = this.f7447l;
        int[] iArr = this.f7445j;
        if (i3 >= iArr.length) {
            this.f7445j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f7446k;
            this.f7446k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f7445j;
        int i4 = this.f7447l;
        iArr2[i4] = i2;
        boolean[] zArr2 = this.f7446k;
        this.f7447l = i4 + 1;
        zArr2[i4] = z2;
    }
}
