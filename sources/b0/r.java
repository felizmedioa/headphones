package B0;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final int f280a;

    /* renamed from: b  reason: collision with root package name */
    public final int f281b;

    /* renamed from: c  reason: collision with root package name */
    public final int f282c;

    public r(p pVar) {
        int i2;
        float f2;
        boolean z2;
        Context context = pVar.f274a;
        ActivityManager activityManager = pVar.f275b;
        if (activityManager.isLowRamDevice()) {
            i2 = 2097152;
        } else {
            i2 = 4194304;
        }
        this.f282c = i2;
        boolean isLowRamDevice = activityManager.isLowRamDevice();
        float memoryClass = (float) (activityManager.getMemoryClass() * 1048576);
        if (isLowRamDevice) {
            f2 = 0.33f;
        } else {
            f2 = 0.4f;
        }
        int round = Math.round(memoryClass * f2);
        DisplayMetrics displayMetrics = (DisplayMetrics) pVar.f276c.f279b;
        float f3 = (float) (displayMetrics.widthPixels * displayMetrics.heightPixels * 4);
        float f4 = pVar.f277d;
        int round2 = Math.round(f3 * f4);
        int round3 = Math.round(f3 * 2.0f);
        int i3 = round - i2;
        int i4 = round3 + round2;
        if (i4 <= i3) {
            this.f281b = round3;
            this.f280a = round2;
        } else {
            float f5 = ((float) i3) / (f4 + 2.0f);
            this.f281b = Math.round(2.0f * f5);
            this.f280a = Math.round(f5 * f4);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb.append(Formatter.formatFileSize(context, (long) this.f281b));
            sb.append(", pool size: ");
            sb.append(Formatter.formatFileSize(context, (long) this.f280a));
            sb.append(", byte array size: ");
            sb.append(Formatter.formatFileSize(context, (long) i2));
            sb.append(", memory class limited? ");
            if (i4 > round) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            sb.append(", max size: ");
            sb.append(Formatter.formatFileSize(context, (long) round));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }
}
