package A0;

import T0.s;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Set;

public class p implements d {

    /* renamed from: k  reason: collision with root package name */
    public static final Bitmap.Config f78k = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    public final t f79a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f80b;

    /* renamed from: c  reason: collision with root package name */
    public final long f81c;

    /* renamed from: d  reason: collision with root package name */
    public final o f82d;

    /* renamed from: e  reason: collision with root package name */
    public long f83e;

    /* renamed from: f  reason: collision with root package name */
    public long f84f;

    /* renamed from: g  reason: collision with root package name */
    public int f85g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public int f86i;

    /* renamed from: j  reason: collision with root package name */
    public int f87j;

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, A0.o] */
    public p(long j2, t tVar, Set set) {
        this.f81c = j2;
        this.f83e = j2;
        this.f79a = tVar;
        this.f80b = set;
        this.f82d = new Object();
    }

    public final long a() {
        return this.f83e;
    }

    public final Bitmap b(int i2, int i3, Bitmap.Config config) {
        Bitmap e2 = e(i2, i3, config);
        if (e2 != null) {
            return e2;
        }
        if (config == null) {
            config = f78k;
        }
        return Bitmap.createBitmap(i2, i3, config);
    }

    public final Bitmap c(int i2, int i3, Bitmap.Config config) {
        Bitmap e2 = e(i2, i3, config);
        if (e2 != null) {
            e2.eraseColor(0);
            return e2;
        }
        if (config == null) {
            config = f78k;
        }
        return Bitmap.createBitmap(i2, i3, config);
    }

    public void clearMemory() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        f(0);
    }

    public final void d() {
        Log.v("LruBitmapPool", "Hits=" + this.f85g + ", misses=" + this.h + ", puts=" + this.f86i + ", evictions=" + this.f87j + ", currentSize=" + this.f84f + ", maxSize=" + this.f83e + "\nStrategy=" + this.f79a);
    }

    public final synchronized Bitmap e(int i2, int i3, Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap b3;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                if (config == Bitmap.Config.HARDWARE) {
                    throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
                }
            }
            t tVar = this.f79a;
            if (config != null) {
                config2 = config;
            } else {
                config2 = f78k;
            }
            b3 = tVar.b(i2, i3, config2);
            if (b3 == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder("Missing bitmap=");
                    this.f79a.getClass();
                    sb.append(t.c(s.c(config) * i2 * i3, config));
                    Log.d("LruBitmapPool", sb.toString());
                }
                this.h++;
            } else {
                this.f85g++;
                long j2 = this.f84f;
                this.f79a.getClass();
                this.f84f = j2 - ((long) s.b(b3));
                this.f82d.remove(b3);
                b3.setHasAlpha(true);
                b3.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder("Get bitmap=");
                this.f79a.getClass();
                sb2.append(t.c(s.c(config) * i2 * i3, config));
                Log.v("LruBitmapPool", sb2.toString());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b3;
    }

    public final synchronized void f(long j2) {
        while (this.f84f > j2) {
            try {
                t tVar = this.f79a;
                Bitmap bitmap = (Bitmap) tVar.f94b.b();
                if (bitmap != null) {
                    tVar.a(Integer.valueOf(s.b(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        d();
                    }
                    this.f84f = 0;
                    return;
                }
                this.f82d.remove(bitmap);
                long j3 = this.f84f;
                this.f79a.getClass();
                this.f84f = j3 - ((long) s.b(bitmap));
                this.f87j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Evicting bitmap=");
                    this.f79a.getClass();
                    sb.append(t.c(s.b(bitmap), bitmap.getConfig()));
                    Log.d("LruBitmapPool", sb.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    d();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public synchronized void put(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable()) {
                        this.f79a.getClass();
                        if (((long) s.b(bitmap)) <= this.f83e) {
                            if (this.f80b.contains(bitmap.getConfig())) {
                                this.f79a.getClass();
                                int b3 = s.b(bitmap);
                                this.f79a.put(bitmap);
                                this.f82d.add(bitmap);
                                this.f86i++;
                                this.f84f += (long) b3;
                                if (Log.isLoggable("LruBitmapPool", 2)) {
                                    StringBuilder sb = new StringBuilder("Put bitmap in pool=");
                                    this.f79a.getClass();
                                    sb.append(t.c(s.b(bitmap), bitmap.getConfig()));
                                    Log.v("LruBitmapPool", sb.toString());
                                }
                                if (Log.isLoggable("LruBitmapPool", 2)) {
                                    d();
                                }
                                f(this.f83e);
                                return;
                            }
                        }
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        StringBuilder sb2 = new StringBuilder("Reject bitmap from pool, bitmap: ");
                        this.f79a.getClass();
                        sb2.append(t.c(s.b(bitmap), bitmap.getConfig()));
                        sb2.append(", is mutable: ");
                        sb2.append(bitmap.isMutable());
                        sb2.append(", is allowed config: ");
                        sb2.append(this.f80b.contains(bitmap.getConfig()));
                        Log.v("LruBitmapPool", sb2.toString());
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            } catch (Throwable th) {
                throw th;
            }
        } else {
            throw new NullPointerException("Bitmap must not be null");
        }
    }

    public synchronized void setSizeMultiplier(float f2) {
        long round = (long) Math.round(((float) this.f81c) * f2);
        this.f83e = round;
        f(round);
    }

    @SuppressLint({"InlinedApi"})
    public void trimMemory(int i2) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i2);
        }
        if (i2 >= 40 || (Build.VERSION.SDK_INT >= 23 && i2 >= 20)) {
            clearMemory();
        } else if (i2 >= 20 || i2 == 15) {
            f(this.f83e / 2);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p(long r5) {
        /*
            r4 = this;
            A0.t r0 = new A0.t
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            android.graphics.Bitmap$Config[] r2 = android.graphics.Bitmap.Config.values()
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 0
            r1.add(r3)
            r3 = 26
            if (r2 < r3) goto L_0x0023
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            r1.remove(r2)
        L_0x0023:
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r1)
            r4.<init>(r5, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.p.<init>(long):void");
    }

    public p(long j2, Set<Bitmap.Config> set) {
        this(j2, new t(), set);
    }
}
