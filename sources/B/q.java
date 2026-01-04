package B;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import x.C0777d;
import x.u;

public abstract class q extends u {

    public static class a extends q {

        /* renamed from: f  reason: collision with root package name */
        public final SparseArray f255f;

        /* renamed from: g  reason: collision with root package name */
        public float[] f256g;

        public a(String str, SparseArray<D.b> sparseArray) {
            String str2 = str.split(",")[1];
            this.f255f = sparseArray;
        }

        public void setPoint(int i2, float f2) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        public void setProperty(View view, float f2) {
            this.f7538a.getPos((double) f2, this.f256g);
            C0031a.setInterpolatedValue((D.b) this.f255f.valueAt(0), view, this.f256g);
        }

        public void setup(int i2) {
            SparseArray sparseArray = this.f255f;
            int size = sparseArray.size();
            int b3 = ((D.b) sparseArray.valueAt(0)).b();
            double[] dArr = new double[size];
            this.f256g = new float[b3];
            int[] iArr = new int[2];
            iArr[1] = b3;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            for (int i3 = 0; i3 < size; i3++) {
                dArr[i3] = ((double) sparseArray.keyAt(i3)) * 0.01d;
                ((D.b) sparseArray.valueAt(i3)).getValuesToInterpolate(this.f256g);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.f256g;
                    if (i4 >= fArr.length) {
                        break;
                    }
                    dArr2[i3][i4] = (double) fArr[i4];
                    i4++;
                }
            }
            this.f7538a = C0777d.a(i2, dArr, dArr2);
        }

        public void setPoint(int i2, D.b bVar) {
            this.f255f.append(i2, bVar);
        }
    }

    public abstract void setProperty(View view, float f2);

    public static class b extends q {
        public void setPathRotate(View view, float f2, double d3, double d4) {
            view.setRotation(a(f2) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
        }

        public void setProperty(View view, float f2) {
        }
    }
}
