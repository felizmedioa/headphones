package D0;

import A0.d;
import B0.m;
import B0.o;
import B0.s;
import H0.C0102e;
import T0.n;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import z0.C0831I;

public final class b implements Runnable {

    /* renamed from: i  reason: collision with root package name */
    public static final s f766i = new s(1);

    /* renamed from: j  reason: collision with root package name */
    public static final long f767j = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: a  reason: collision with root package name */
    public final d f768a;

    /* renamed from: b  reason: collision with root package name */
    public final o f769b;

    /* renamed from: c  reason: collision with root package name */
    public final d f770c;

    /* renamed from: d  reason: collision with root package name */
    public final s f771d;

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f772e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public final Handler f773f;

    /* renamed from: g  reason: collision with root package name */
    public long f774g = 40;
    public boolean h;

    public b(d dVar, o oVar, d dVar2) {
        s sVar = f766i;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f768a = dVar;
        this.f769b = oVar;
        this.f770c = dVar2;
        this.f771d = sVar;
        this.f773f = handler;
    }

    public void cancel() {
        this.h = true;
    }

    public void run() {
        d dVar;
        int i2;
        Bitmap bitmap;
        long j2;
        this.f771d.getClass();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        while (true) {
            dVar = this.f770c;
            if (dVar.f781c != 0 && SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis < 32) {
                ArrayList arrayList = dVar.f780b;
                f fVar = (f) arrayList.get(dVar.f782d);
                Map map = dVar.f779a;
                Integer num = (Integer) map.get(fVar);
                if (num.intValue() == 1) {
                    map.remove(fVar);
                    arrayList.remove(dVar.f782d);
                } else {
                    map.put(fVar, Integer.valueOf(num.intValue() - 1));
                }
                dVar.f781c--;
                if (arrayList.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = (dVar.f782d + 1) % arrayList.size();
                }
                dVar.f782d = i2;
                HashSet hashSet = this.f772e;
                boolean contains = hashSet.contains(fVar);
                d dVar2 = this.f768a;
                if (!contains) {
                    hashSet.add(fVar);
                    bitmap = dVar2.b(fVar.f787a, fVar.f788b, fVar.f789c);
                } else {
                    bitmap = Bitmap.createBitmap(fVar.f787a, fVar.f788b, fVar.f789c);
                }
                int b3 = T0.s.b(bitmap);
                o oVar = this.f769b;
                n nVar = (n) oVar;
                synchronized (nVar) {
                    j2 = nVar.f1741c;
                }
                if (j2 - nVar.b() >= ((long) b3)) {
                    C0831I i3 = (C0831I) ((m) oVar).e(new Object(), C0102e.a(bitmap, dVar2));
                } else {
                    dVar2.put(bitmap);
                }
                if (Log.isLoggable("PreFillRunner", 3)) {
                    Log.d("PreFillRunner", "allocated [" + fVar.f787a + "x" + fVar.f788b + "] " + fVar.f789c + " size: " + b3);
                }
            }
        }
        if (!this.h && dVar.f781c != 0) {
            long j3 = this.f774g;
            this.f774g = Math.min(4 * j3, f767j);
            this.f773f.postDelayed(this, j3);
        }
    }
}
