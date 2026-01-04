package B0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;

public final class p {

    /* renamed from: e  reason: collision with root package name */
    public static final int f273e;

    /* renamed from: a  reason: collision with root package name */
    public final Context f274a;

    /* renamed from: b  reason: collision with root package name */
    public final ActivityManager f275b;

    /* renamed from: c  reason: collision with root package name */
    public final q f276c;

    /* renamed from: d  reason: collision with root package name */
    public final float f277d = ((float) f273e);

    static {
        int i2;
        if (Build.VERSION.SDK_INT < 26) {
            i2 = 4;
        } else {
            i2 = 1;
        }
        f273e = i2;
    }

    public p(Context context) {
        this.f274a = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f275b = activityManager;
        this.f276c = new q(0, context.getResources().getDisplayMetrics());
        if (Build.VERSION.SDK_INT >= 26 && activityManager.isLowRamDevice()) {
            this.f277d = 0.0f;
        }
    }
}
