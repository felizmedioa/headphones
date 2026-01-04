package W0;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

public class f extends Property {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f1811a = new Matrix();

    public f() {
        super(Matrix.class, "imageMatrixProperty");
    }

    public final Object get(Object obj) {
        Matrix matrix = this.f1811a;
        matrix.set(((ImageView) obj).getImageMatrix());
        return matrix;
    }

    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
