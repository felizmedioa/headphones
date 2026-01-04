package H0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;

public interface A {
    Bitmap a(BitmapFactory.Options options);

    ImageHeaderParser$ImageType b();

    int c();

    void stopGrowingBuffers();
}
