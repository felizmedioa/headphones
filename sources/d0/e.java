package D0;

import android.graphics.Bitmap;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public final int f783a;

    /* renamed from: b  reason: collision with root package name */
    public final int f784b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap.Config f785c;

    /* renamed from: d  reason: collision with root package name */
    public final int f786d;

    public e(int i2) {
        this(i2, i2);
    }

    public e(int i2, int i3) {
        this.f786d = 1;
        if (i2 <= 0) {
            throw new IllegalArgumentException("Width must be > 0");
        } else if (i3 > 0) {
            this.f783a = i2;
            this.f784b = i3;
        } else {
            throw new IllegalArgumentException("Height must be > 0");
        }
    }
}
