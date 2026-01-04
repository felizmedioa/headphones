package H;

import A1.C0030o;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* renamed from: H.h  reason: case insensitive filesystem */
public final class C0089h extends SharedElementCallback {

    /* renamed from: a  reason: collision with root package name */
    public final N f1002a;

    public C0089h(N n2) {
        this.f1002a = n2;
    }

    public final Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
        float f2;
        Parcelable parcelable;
        int round;
        Bitmap bitmap;
        View view2 = view;
        RectF rectF2 = rectF;
        N n2 = this.f1002a;
        n2.getClass();
        if (view2 instanceof ImageView) {
            ImageView imageView = (ImageView) view2;
            Drawable drawable = imageView.getDrawable();
            Drawable background = imageView.getBackground();
            if (drawable != null && background == null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    parcelable = null;
                    f2 = 1048576.0f;
                    bitmap = null;
                } else {
                    float min = Math.min(1.0f, 1048576.0f / ((float) (intrinsicWidth * intrinsicHeight)));
                    if (!(drawable instanceof BitmapDrawable) || min != 1.0f) {
                        int i2 = (int) (((float) intrinsicWidth) * min);
                        int i3 = (int) (((float) intrinsicHeight) * min);
                        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Rect bounds = drawable.getBounds();
                        int i4 = bounds.left;
                        int i5 = bounds.top;
                        parcelable = null;
                        int i6 = bounds.right;
                        int i7 = bounds.bottom;
                        f2 = 1048576.0f;
                        drawable.setBounds(0, 0, i2, i3);
                        drawable.draw(canvas);
                        drawable.setBounds(i4, i5, i6, i7);
                        bitmap = createBitmap;
                    } else {
                        bitmap = ((BitmapDrawable) drawable).getBitmap();
                        parcelable = null;
                        f2 = 1048576.0f;
                    }
                }
                if (bitmap != null) {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("sharedElement:snapshot:bitmap", bitmap);
                    bundle.putString("sharedElement:snapshot:imageScaleType", imageView.getScaleType().toString());
                    if (imageView.getScaleType() == ImageView.ScaleType.MATRIX) {
                        float[] fArr = new float[9];
                        imageView.getImageMatrix().getValues(fArr);
                        bundle.putFloatArray("sharedElement:snapshot:imageMatrix", fArr);
                    }
                    return bundle;
                }
                round = Math.round(rectF2.width());
                int round2 = Math.round(rectF2.height());
                if (round > 0 || round2 <= 0) {
                    return parcelable;
                }
                float min2 = Math.min(1.0f, f2 / ((float) (round * round2)));
                int i8 = (int) (((float) round) * min2);
                int i9 = (int) (((float) round2) * min2);
                if (n2.f996a == null) {
                    n2.f996a = new Matrix();
                }
                n2.f996a.set(matrix);
                n2.f996a.postTranslate(-rectF2.left, -rectF2.top);
                n2.f996a.postScale(min2, min2);
                Bitmap createBitmap2 = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                canvas2.concat(n2.f996a);
                view2.draw(canvas2);
                return createBitmap2;
            }
        }
        parcelable = null;
        f2 = 1048576.0f;
        round = Math.round(rectF2.width());
        int round22 = Math.round(rectF2.height());
        if (round > 0) {
        }
        return parcelable;
    }

    public final View onCreateSnapshotView(Context context, Parcelable parcelable) {
        this.f1002a.getClass();
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            Bitmap bitmap = (Bitmap) bundle.getParcelable("sharedElement:snapshot:bitmap");
            if (bitmap == null) {
                return null;
            }
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.valueOf(bundle.getString("sharedElement:snapshot:imageScaleType")));
            if (imageView.getScaleType() == ImageView.ScaleType.MATRIX) {
                float[] floatArray = bundle.getFloatArray("sharedElement:snapshot:imageMatrix");
                Matrix matrix = new Matrix();
                matrix.setValues(floatArray);
                imageView.setImageMatrix(matrix);
            }
            return imageView;
        } else if (!(parcelable instanceof Bitmap)) {
            return null;
        } else {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageBitmap((Bitmap) parcelable);
            return imageView2;
        }
    }

    public void onMapSharedElements(List<String> list, Map<String, View> map) {
        this.f1002a.onMapSharedElements(list, map);
    }

    public void onRejectSharedElements(List<View> list) {
        this.f1002a.onRejectSharedElements(list);
    }

    public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
        this.f1002a.onSharedElementEnd(list, list2, list3);
    }

    public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
        this.f1002a.onSharedElementStart(list, list2, list3);
    }

    public void onSharedElementsArrived(List<String> list, List<View> list2, SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        this.f1002a.onSharedElementsArrived(list, list2, new C0030o(1, onSharedElementsReadyListener));
    }
}
