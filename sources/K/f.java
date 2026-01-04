package K;

import android.graphics.Path;
import android.util.Log;

public final class f {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public char f1201a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final float[] f1202b;

    public f(char c3, float[] fArr) {
        this.f1201a = c3;
        this.f1202b = fArr;
    }

    public static void d(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z2, boolean z3) {
        double d3;
        double d4;
        float f9 = f2;
        float f10 = f4;
        float f11 = f8;
        double radians = Math.toRadians((double) f11);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d5 = (double) f9;
        float f12 = f3;
        double d6 = radians;
        double d7 = (double) f12;
        double d8 = (double) f6;
        double d9 = ((d7 * sin) + (d5 * cos)) / d8;
        double d10 = (double) f7;
        double d11 = ((d7 * cos) + (((double) (-f9)) * sin)) / d10;
        double d12 = d10;
        double d13 = (double) f5;
        double d14 = ((d13 * sin) + (((double) f10) * cos)) / d8;
        double d15 = ((d13 * cos) + (((double) (-f10)) * sin)) / d12;
        double d16 = d9 - d14;
        double d17 = d11 - d15;
        double d18 = (d9 + d14) / 2.0d;
        double d19 = (d11 + d15) / 2.0d;
        double d20 = d16;
        double d21 = (d17 * d17) + (d16 * d16);
        if (d21 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d21);
            float sqrt = (float) (Math.sqrt(d21) / 1.99999d);
            d(path, f2, f12, f10, f5, f6 * sqrt, sqrt * f7, f11, z2, z3);
            return;
        }
        boolean z4 = z3;
        double sqrt2 = Math.sqrt(d22);
        double d23 = sqrt2 * d20;
        double d24 = sqrt2 * d17;
        if (z2 == z4) {
            d4 = d18 - d24;
            d3 = d19 + d23;
        } else {
            d4 = d18 + d24;
            d3 = d19 - d23;
        }
        double atan2 = Math.atan2(d11 - d3, d9 - d4);
        double atan22 = Math.atan2(d15 - d3, d14 - d4) - atan2;
        int i2 = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
        if (z4 != (i2 >= 0)) {
            atan22 = i2 > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d25 = d4 * d8;
        double d26 = d3 * d12;
        double d27 = (d25 * cos) - (d26 * sin);
        double d28 = (d26 * cos) + (d25 * sin);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(d6);
        double sin2 = Math.sin(d6);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d29 = d7;
        double d30 = -d8;
        double d31 = d30 * cos2;
        double d32 = d12 * sin2;
        double d33 = (d31 * sin3) - (d32 * cos3);
        double d34 = d30 * sin2;
        double d35 = d12 * cos2;
        double d36 = (cos3 * d35) + (sin3 * d34);
        double d37 = atan22 / ((double) ceil);
        double d38 = atan2;
        int i3 = 0;
        while (i3 < ceil) {
            double d39 = d38 + d37;
            double sin4 = Math.sin(d39);
            double cos4 = Math.cos(d39);
            int i4 = ceil;
            double d40 = (((d8 * cos2) * cos4) + d27) - (d32 * sin4);
            double d41 = d34;
            double d42 = (d35 * sin4) + (d8 * sin2 * cos4) + d28;
            double d43 = (d31 * sin4) - (d32 * cos4);
            double d44 = (cos4 * d35) + (sin4 * d41);
            double d45 = d39 - d38;
            double tan = Math.tan(d45 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
            double d46 = (d33 * sqrt3) + d5;
            double d47 = (d36 * sqrt3) + d29;
            Path path2 = path;
            path2.rLineTo(0.0f, 0.0f);
            Path path3 = path2;
            path3.cubicTo((float) d46, (float) d47, (float) (d40 - (sqrt3 * d43)), (float) (d42 - (sqrt3 * d44)), (float) d40, (float) d42);
            i3++;
            d5 = d40;
            d29 = d42;
            d27 = d27;
            d38 = d39;
            cos2 = cos2;
            d36 = d44;
            d33 = d43;
            ceil = i4;
            d37 = d37;
            d34 = d41;
        }
    }

    @Deprecated
    public static void nodesToPath(f[] fVarArr, Path path) {
        g.nodesToPath(fVarArr, path);
    }

    public void interpolatePathDataNode(f fVar, f fVar2, float f2) {
        this.f1201a = fVar.f1201a;
        int i2 = 0;
        while (true) {
            float[] fArr = fVar.f1202b;
            if (i2 < fArr.length) {
                this.f1202b[i2] = (fVar2.f1202b[i2] * f2) + ((1.0f - f2) * fArr[i2]);
                i2++;
            } else {
                return;
            }
        }
    }

    public f(f fVar) {
        this.f1201a = fVar.f1201a;
        float[] fArr = fVar.f1202b;
        this.f1202b = g.b(fArr, fArr.length);
    }
}
