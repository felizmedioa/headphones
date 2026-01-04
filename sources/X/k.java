package x;

import I.c;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import v.g;

public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public j f7499a;

    /* renamed from: b  reason: collision with root package name */
    public String f7500b;

    /* renamed from: c  reason: collision with root package name */
    public int f7501c = 0;

    /* renamed from: d  reason: collision with root package name */
    public String f7502d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f7503e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f7504f = new ArrayList();

    public static class a extends k {

        /* renamed from: g  reason: collision with root package name */
        public final int f7505g;

        public a(String str) {
            this.f7505g = c.e(str);
        }

        public void setPathRotate(g gVar, float f2, double d3, double d4) {
            gVar.setRotationZ(a(f2) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
        }

        public void setProperty(g gVar, float f2) {
            gVar.b(this.f7505g, a(f2));
        }
    }

    public final float a(float f2) {
        j jVar = this.f7499a;
        C0777d dVar = jVar.f7497g;
        if (dVar != null) {
            dVar.getPos((double) f2, jVar.h);
        } else {
            double[] dArr = jVar.h;
            dArr[0] = (double) jVar.f7495e[0];
            dArr[1] = (double) jVar.f7496f[0];
            dArr[2] = (double) jVar.f7492b[0];
        }
        double[] dArr2 = jVar.h;
        return (float) ((jVar.f7491a.b((double) f2, dArr2[1]) * jVar.h[2]) + dArr2[0]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0091, code lost:
        r7 = r5 * r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00b7, code lost:
        r7 = r3 * r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00cf, code lost:
        r1 = r2.f7498i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00e0, code lost:
        return (float) ((r7 * r2.h[r21]) + ((r11 * r1[r21]) + r1[r19]));
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00cd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float b(float r27) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            x.j r2 = r0.f7499a
            x.d r3 = r2.f7497g
            r4 = 1
            r5 = 2
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x001d
            double r9 = (double) r1
            double[] r11 = r2.f7498i
            r3.getSlope(r9, r11)
            x.d r3 = r2.f7497g
            double[] r11 = r2.h
            r3.getPos((double) r9, (double[]) r11)
            goto L_0x0025
        L_0x001d:
            double[] r3 = r2.f7498i
            r3[r6] = r7
            r3[r4] = r7
            r3[r5] = r7
        L_0x0025:
            double r9 = (double) r1
            double[] r1 = r2.h
            r11 = r1[r4]
            x.q r1 = r2.f7491a
            double r11 = r1.b(r9, r11)
            double[] r3 = r2.h
            r13 = r3[r4]
            double[] r3 = r2.f7498i
            r15 = r3[r4]
            double r17 = r1.a(r9)
            double r17 = r17 + r13
            r13 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 > 0) goto L_0x004a
            r3 = r7
        L_0x0045:
            r19 = 0
            r21 = 2
            goto L_0x007a
        L_0x004a:
            int r3 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r3 < 0) goto L_0x0050
            r3 = r13
            goto L_0x0045
        L_0x0050:
            double[] r3 = r1.f7527b
            int r3 = java.util.Arrays.binarySearch(r3, r9)
            if (r3 >= 0) goto L_0x005a
            int r3 = -r3
            int r3 = r3 - r4
        L_0x005a:
            float[] r4 = r1.f7526a
            r19 = r4[r3]
            int r20 = r3 + -1
            r4 = r4[r20]
            r21 = 2
            float r5 = r19 - r4
            r19 = 0
            double r6 = (double) r5
            double[] r5 = r1.f7527b
            r22 = r5[r3]
            r24 = r5[r20]
            double r22 = r22 - r24
            double r6 = r6 / r22
            double r9 = r9 * r6
            double r3 = (double) r4
            double r6 = r6 * r24
            double r3 = r3 - r6
            double r3 = r3 + r9
        L_0x007a:
            double r3 = r3 + r15
            int r5 = r1.f7530e
            r6 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            r15 = 4616189618054758400(0x4010000000000000, double:4.0)
            switch(r5) {
                case 1: goto L_0x00cd;
                case 2: goto L_0x00bc;
                case 3: goto L_0x00b7;
                case 4: goto L_0x00ba;
                case 5: goto L_0x00aa;
                case 6: goto L_0x009d;
                case 7: goto L_0x0094;
                default: goto L_0x0089;
            }
        L_0x0089:
            double r3 = r3 * r6
            double r6 = r6 * r17
            double r5 = java.lang.Math.cos(r6)
        L_0x0091:
            double r7 = r5 * r3
            goto L_0x00cf
        L_0x0094:
            x.p r1 = r1.f7529d
            double r3 = r17 % r13
            double r7 = r1.c(r3)
            goto L_0x00cf
        L_0x009d:
            double r3 = r3 * r15
            double r17 = r17 * r15
            double r17 = r17 + r8
            double r17 = r17 % r15
            double r17 = r17 - r8
            double r7 = r17 * r3
            goto L_0x00cf
        L_0x00aa:
            r8 = -4604611780675359464(0xc01921fb54442d18, double:-6.283185307179586)
            double r8 = r8 * r3
            double r6 = r6 * r17
            double r3 = java.lang.Math.sin(r6)
        L_0x00b7:
            double r7 = r3 * r8
            goto L_0x00cf
        L_0x00ba:
            double r3 = -r3
            goto L_0x00b7
        L_0x00bc:
            double r3 = r3 * r15
            double r17 = r17 * r15
            r5 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r17 = r17 + r5
            double r17 = r17 % r15
            double r17 = r17 - r8
            double r5 = java.lang.Math.signum(r17)
            goto L_0x0091
        L_0x00cd:
            r7 = 0
        L_0x00cf:
            double[] r1 = r2.f7498i
            r3 = r1[r19]
            r5 = r1[r21]
            double r11 = r11 * r5
            double r11 = r11 + r3
            double[] r1 = r2.h
            r2 = r1[r21]
            double r7 = r7 * r2
            double r7 = r7 + r11
            float r1 = (float) r7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x.k.b(float):float");
    }

    public void setPoint(int i2, int i3, String str, int i4, float f2, float f3, float f4, float f5, Object obj) {
        this.f7504f.add(new l(i2, f2, f3, f4, f5));
        if (i4 != -1) {
            this.f7503e = i4;
        }
        this.f7501c = i3;
        c(obj);
        this.f7502d = str;
    }

    public void setType(String str) {
        this.f7500b = str;
    }

    /* JADX WARNING: type inference failed for: r8v1, types: [x.j, java.lang.Object] */
    public void setup(float f2) {
        ArrayList arrayList = this.f7504f;
        int size = arrayList.size();
        if (size != 0) {
            Collections.sort(arrayList, new F.c(5));
            double[] dArr = new double[size];
            int[] iArr = new int[2];
            iArr[1] = 3;
            iArr[0] = size;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, iArr);
            int i2 = this.f7501c;
            String str = this.f7502d;
            ? obj = new Object();
            q qVar = new q();
            obj.f7491a = qVar;
            qVar.setType(i2, str);
            obj.f7492b = new float[size];
            obj.f7493c = new double[size];
            obj.f7494d = new float[size];
            obj.f7495e = new float[size];
            obj.f7496f = new float[size];
            float[] fArr = new float[size];
            this.f7499a = obj;
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                l lVar = (l) it.next();
                float f3 = lVar.f7509d;
                dArr[i3] = ((double) f3) * 0.01d;
                double[] dArr3 = dArr2[i3];
                float f4 = lVar.f7507b;
                dArr3[0] = (double) f4;
                float f5 = lVar.f7508c;
                double[] dArr4 = dArr3;
                dArr4[1] = (double) f5;
                float f6 = lVar.f7510e;
                dArr4[2] = (double) f6;
                this.f7499a.setPoint(i3, lVar.f7506a, f3, f5, f6, f4);
                i3++;
            }
            this.f7499a.setup(f2);
            C0777d.a(0, dArr, dArr2);
        }
    }

    public final String toString() {
        String str = this.f7500b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator it = this.f7504f.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            str = str + "[" + lVar.f7506a + " , " + decimalFormat.format((double) lVar.f7507b) + "] ";
        }
        return str;
    }

    public void setPoint(int i2, int i3, String str, int i4, float f2, float f3, float f4, float f5) {
        this.f7504f.add(new l(i2, f2, f3, f4, f5));
        if (i4 != -1) {
            this.f7503e = i4;
        }
        this.f7501c = i3;
        this.f7502d = str;
    }

    public void c(Object obj) {
    }

    public void setProperty(g gVar, float f2) {
    }
}
