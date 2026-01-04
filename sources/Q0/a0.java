package q0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

public class a0 extends Y {

    /* renamed from: g  reason: collision with root package name */
    public static boolean f6612g = true;
    public static boolean h = true;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f6613i = true;

    @SuppressLint({"NewApi"})
    public void setAnimationMatrix(View view, Matrix matrix) {
        if (f6612g) {
            try {
                Z.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f6612g = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void transformMatrixToGlobal(View view, Matrix matrix) {
        if (h) {
            try {
                Z.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void transformMatrixToLocal(View view, Matrix matrix) {
        if (f6613i) {
            try {
                Z.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f6613i = false;
            }
        }
    }
}
