package A0;

import android.graphics.Bitmap;

public class e implements d {
    public final long a() {
        return 0;
    }

    public final Bitmap b(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    public final Bitmap c(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    public void put(Bitmap bitmap) {
        bitmap.recycle();
    }

    public void setSizeMultiplier(float f2) {
    }

    public void trimMemory(int i2) {
    }

    public void clearMemory() {
    }
}
