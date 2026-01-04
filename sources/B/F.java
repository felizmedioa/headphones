package B;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import x.C0777d;
import x.C0781h;
import x.z;

public abstract class F extends z {

    public static class a extends F {

        /* renamed from: k  reason: collision with root package name */
        public final String f245k;

        /* renamed from: l  reason: collision with root package name */
        public final SparseArray f246l;

        /* renamed from: m  reason: collision with root package name */
        public final SparseArray f247m = new SparseArray();

        /* renamed from: n  reason: collision with root package name */
        public float[] f248n;

        public a(String str, SparseArray<D.b> sparseArray) {
            this.f245k = str.split(",")[1];
            this.f246l = sparseArray;
        }

        public final boolean c(float f2, long j2, View view, C0781h hVar) {
            boolean z2;
            long j3 = j2;
            View view2 = view;
            this.f7567a.getPos((double) f2, this.f248n);
            float[] fArr = this.f248n;
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            long j4 = j3 - this.f7574i;
            if (Float.isNaN(this.f7575j)) {
                float a3 = hVar.a(view2, this.f245k);
                this.f7575j = a3;
                if (Float.isNaN(a3)) {
                    this.f7575j = 0.0f;
                }
            }
            float f5 = (float) ((((((double) j4) * 1.0E-9d) * ((double) f3)) + ((double) this.f7575j)) % 1.0d);
            this.f7575j = f5;
            this.f7574i = j3;
            float a4 = a(f5);
            this.h = false;
            int i2 = 0;
            while (true) {
                float[] fArr2 = this.f7573g;
                if (i2 >= fArr2.length) {
                    break;
                }
                boolean z3 = this.h;
                float f6 = this.f248n[i2];
                if (((double) f6) != 0.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.h = z3 | z2;
                fArr2[i2] = (f6 * a4) + f4;
                i2++;
            }
            C0031a.setInterpolatedValue((D.b) this.f246l.valueAt(0), view2, this.f7573g);
            if (f3 != 0.0f) {
                this.h = true;
            }
            return this.h;
        }

        public void setPoint(int i2, float f2, float f3, int i3, float f4) {
            throw new RuntimeException("Wrong call for custom attribute");
        }

        public void setup(int i2) {
            SparseArray sparseArray = this.f246l;
            int size = sparseArray.size();
            int b3 = ((D.b) sparseArray.valueAt(0)).b();
            double[] dArr = new double[size];
            int i3 = b3 + 2;
            this.f248n = new float[i3];
            this.f7573g = new float[b3];
            int[] iArr = new int[2];
            iArr[1] = i3;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i4 = 0; i4 < size; i4++) {
                int keyAt = sparseArray.keyAt(i4);
                float[] fArr = (float[]) this.f247m.valueAt(i4);
                dArr[i4] = ((double) keyAt) * 0.01d;
                ((D.b) sparseArray.valueAt(i4)).getValuesToInterpolate(this.f248n);
                int i5 = 0;
                while (true) {
                    float[] fArr2 = this.f248n;
                    if (i5 >= fArr2.length) {
                        break;
                    }
                    dArr2[i4][i5] = (double) fArr2[i5];
                    i5++;
                }
                double[] dArr3 = dArr2[i4];
                dArr3[b3] = (double) fArr[0];
                dArr3[b3 + 1] = (double) fArr[1];
            }
            this.f7567a = C0777d.a(i2, dArr, dArr2);
        }

        public void setPoint(int i2, D.b bVar, float f2, int i3, float f3) {
            this.f246l.append(i2, bVar);
            this.f247m.append(i2, new float[]{f2, f3});
            this.f7568b = Math.max(this.f7568b, i3);
        }
    }

    public static class b extends F {
        public final boolean c(float f2, long j2, View view, C0781h hVar) {
            return this.h;
        }
    }

    public final float b(float f2, long j2, View view, C0781h hVar) {
        boolean z2;
        long j3 = j2;
        View view2 = view;
        C0781h hVar2 = hVar;
        this.f7567a.getPos((double) f2, this.f7573g);
        float[] fArr = this.f7573g;
        float f3 = fArr[1];
        int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        if (i2 == 0) {
            this.h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f7575j)) {
            float a3 = hVar2.a(view2, this.f7572f);
            this.f7575j = a3;
            if (Float.isNaN(a3)) {
                this.f7575j = 0.0f;
            }
        }
        float f4 = (float) ((((((double) (j3 - this.f7574i)) * 1.0E-9d) * ((double) f3)) + ((double) this.f7575j)) % 1.0d);
        this.f7575j = f4;
        hVar2.setFloatValue(view2, this.f7572f, 0, f4);
        this.f7574i = j3;
        float f5 = this.f7573g[0];
        float a4 = (a(this.f7575j) * f5) + this.f7573g[2];
        if (f5 == 0.0f && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.h = z2;
        return a4;
    }

    public abstract boolean c(float f2, long j2, View view, C0781h hVar);
}
