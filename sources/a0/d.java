package A0;

import android.graphics.Bitmap;

public interface d {
    long a();

    Bitmap b(int i2, int i3, Bitmap.Config config);

    Bitmap c(int i2, int i3, Bitmap.Config config);

    void clearMemory();

    void put(Bitmap bitmap);

    void setSizeMultiplier(float f2);

    void trimMemory(int i2);
}
