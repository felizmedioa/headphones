package H0;

import T0.s;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: H0.w  reason: case insensitive filesystem */
public final class C0119w {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f1091e;

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f1092f;

    /* renamed from: g  reason: collision with root package name */
    public static final File f1093g = new File("/proc/self/fd");
    public static volatile C0119w h;

    /* renamed from: a  reason: collision with root package name */
    public final int f1094a = 20000;

    /* renamed from: b  reason: collision with root package name */
    public int f1095b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1096c = true;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f1097d = new AtomicBoolean(false);

    static {
        boolean z2;
        int i2 = Build.VERSION.SDK_INT;
        boolean z3 = false;
        if (i2 < 29) {
            z2 = true;
        } else {
            z2 = false;
        }
        f1091e = z2;
        if (i2 >= 28) {
            z3 = true;
        }
        f1092f = z3;
    }

    public static C0119w a() {
        if (h == null) {
            synchronized (C0119w.class) {
                try {
                    if (h == null) {
                        h = new C0119w();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h;
    }

    public final int b() {
        if (Build.VERSION.SDK_INT == 28) {
            for (String startsWith : Arrays.asList(new String[]{"GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013"})) {
                if (Build.MODEL.startsWith(startsWith)) {
                    return 500;
                }
            }
        }
        return this.f1094a;
    }

    public void blockHardwareBitmaps() {
        s.assertMainThread();
        this.f1097d.set(false);
    }

    public final boolean c(int i2, int i3, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        if (!z2) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
                return false;
            }
        } else if (!f1092f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
                return false;
            }
        } else if (!f1091e || this.f1097d.get()) {
            if (z3) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
                    return false;
                }
            } else if (i2 >= 0 && i3 >= 0) {
                synchronized (this) {
                    try {
                        int i4 = this.f1095b + 1;
                        this.f1095b = i4;
                        if (i4 >= 50) {
                            this.f1095b = 0;
                            int length = f1093g.list().length;
                            long b3 = (long) b();
                            if (((long) length) < b3) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            this.f1096c = z5;
                            if (!z5 && Log.isLoggable("Downsampler", 5)) {
                                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + b3);
                            }
                        }
                        z4 = this.f1096c;
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                if (z4) {
                    return true;
                }
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                    return false;
                }
            } else if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
        } else if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by app state");
            return false;
        }
        return false;
    }

    public void unblockHardwareBitmaps() {
        s.assertMainThread();
        this.f1097d.set(true);
    }
}
