package T0;

import android.os.SystemClock;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final double f1735a = (1.0d / Math.pow(10.0d, 6.0d));

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f1736b = 0;

    public static double a(long j2) {
        return ((double) (SystemClock.elapsedRealtimeNanos() - j2)) * f1735a;
    }
}
