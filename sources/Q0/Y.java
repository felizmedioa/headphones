package q0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class Y {

    /* renamed from: b  reason: collision with root package name */
    public static boolean f6606b = true;

    /* renamed from: c  reason: collision with root package name */
    public static Method f6607c;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f6608d;

    /* renamed from: e  reason: collision with root package name */
    public static Field f6609e;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f6610f;

    /* renamed from: a  reason: collision with root package name */
    public float[] f6611a;

    public float a(View view) {
        if (f6606b) {
            try {
                return X.a(view);
            } catch (NoSuchMethodError unused) {
                f6606b = false;
            }
        }
        return view.getAlpha();
    }

    public void setAnimationMatrix(View view, Matrix matrix) {
        int i2;
        if (matrix == null || matrix.isIdentity()) {
            view.setPivotX((float) (view.getWidth() / 2));
            view.setPivotY((float) (view.getHeight() / 2));
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotation(0.0f);
            return;
        }
        float[] fArr = this.f6611a;
        if (fArr == null) {
            fArr = new float[9];
            this.f6611a = fArr;
        }
        matrix.getValues(fArr);
        float f2 = fArr[3];
        float sqrt = (float) Math.sqrt((double) (1.0f - (f2 * f2)));
        if (fArr[0] < 0.0f) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        float f3 = sqrt * ((float) i2);
        float degrees = (float) Math.toDegrees(Math.atan2((double) f2, (double) f3));
        float f4 = fArr[0] / f3;
        float f5 = fArr[4] / f3;
        float f6 = fArr[2];
        float f7 = fArr[5];
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setTranslationX(f6);
        view.setTranslationY(f7);
        view.setRotation(degrees);
        view.setScaleX(f4);
        view.setScaleY(f5);
    }

    @SuppressLint({"BanUncheckedReflection"})
    public void setLeftTopRightBottom(View view, int i2, int i3, int i4, int i5) {
        if (!f6608d) {
            Class<View> cls = View.class;
            try {
                Class cls2 = Integer.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("setFrame", new Class[]{cls2, cls2, cls2, cls2});
                f6607c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e2) {
                Log.i("ViewUtilsApi19", "Failed to retrieve setFrame method", e2);
            }
            f6608d = true;
        }
        Method method = f6607c;
        if (method != null) {
            try {
                method.invoke(view, new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e3) {
                throw new RuntimeException(e3.getCause());
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void setTransitionAlpha(View view, float f2) {
        if (f6606b) {
            try {
                X.b(view, f2);
                return;
            } catch (NoSuchMethodError unused) {
                f6606b = false;
            }
        }
        view.setAlpha(f2);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public void setTransitionVisibility(View view, int i2) {
        if (!f6610f) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f6609e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f6610f = true;
        }
        Field field = f6609e;
        if (field != null) {
            try {
                f6609e.setInt(view, i2 | (field.getInt(view) & -13));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void transformMatrixToGlobal(View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            transformMatrixToGlobal(view2, matrix);
            matrix.preTranslate((float) (-view2.getScrollX()), (float) (-view2.getScrollY()));
        }
        matrix.preTranslate((float) view.getLeft(), (float) view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (!matrix2.isIdentity()) {
            matrix.preConcat(matrix2);
        }
    }

    public void transformMatrixToLocal(View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            transformMatrixToLocal(view2, matrix);
            matrix.postTranslate((float) view2.getScrollX(), (float) view2.getScrollY());
        }
        matrix.postTranslate((float) (-view.getLeft()), (float) (-view.getTop()));
        Matrix matrix2 = view.getMatrix();
        if (!matrix2.isIdentity()) {
            Matrix matrix3 = new Matrix();
            if (matrix2.invert(matrix3)) {
                matrix.postConcat(matrix3);
            }
        }
    }

    public void clearNonTransitionAlpha(View view) {
    }

    public void saveNonTransitionAlpha(View view) {
    }
}
