package c2;

import a2.A;
import com.bumptech.glide.d;
import java.util.concurrent.TimeUnit;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4133a;

    /* renamed from: b  reason: collision with root package name */
    public static final long f4134b = d.X("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, Long.MAX_VALUE);

    /* renamed from: c  reason: collision with root package name */
    public static final int f4135c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4136d = d.Y("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 4);

    /* renamed from: e  reason: collision with root package name */
    public static final long f4137e = TimeUnit.SECONDS.toNanos(d.X("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 1, Long.MAX_VALUE));

    /* renamed from: f  reason: collision with root package name */
    public static final e f4138f = e.f4123a;

    /* renamed from: g  reason: collision with root package name */
    public static final j f4139g = new j(0);
    public static final j h = new j(1);

    static {
        String str;
        int i2 = A.f2096a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f4133a = str;
        int i3 = A.f2096a;
        if (i3 < 2) {
            i3 = 2;
        }
        f4135c = d.Y("kotlinx.coroutines.scheduler.core.pool.size", i3, 8);
    }
}
