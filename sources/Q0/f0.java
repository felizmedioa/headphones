package q0;

import android.graphics.Matrix;
import android.view.View;

public final class f0 extends e0 {
    public final float a(View view) {
        return view.getTransitionAlpha();
    }

    public void setAnimationMatrix(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    public void setLeftTopRightBottom(View view, int i2, int i3, int i4, int i5) {
        view.setLeftTopRightBottom(i2, i3, i4, i5);
    }

    public void setTransitionAlpha(View view, float f2) {
        view.setTransitionAlpha(f2);
    }

    public void setTransitionVisibility(View view, int i2) {
        view.setTransitionVisibility(i2);
    }

    public void transformMatrixToGlobal(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    public void transformMatrixToLocal(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
