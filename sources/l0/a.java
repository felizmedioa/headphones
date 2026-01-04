package L0;

import A0.b;
import A0.d;
import B0.f;
import B0.s;
import G0.e;
import T0.l;
import Y1.H;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.c;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import w0.C0751d;
import w0.C0752e;
import w0.C0753f;
import x0.C0784b;
import x0.C0788f;
import x0.k;
import x0.m;
import z0.C0831I;

public class a implements m {

    /* renamed from: f  reason: collision with root package name */
    public static final s f1248f = new s(5);

    /* renamed from: g  reason: collision with root package name */
    public static final f f1249g = new f(1);

    /* renamed from: a  reason: collision with root package name */
    public final Context f1250a;

    /* renamed from: b  reason: collision with root package name */
    public final List f1251b;

    /* renamed from: c  reason: collision with root package name */
    public final f f1252c;

    /* renamed from: d  reason: collision with root package name */
    public final s f1253d;

    /* renamed from: e  reason: collision with root package name */
    public final b f1254e;

    public a(Context context) {
        this(context, c.a(context).f4151d.b().c(), c.a(context).f4149b, c.a(context).f4152e);
    }

    public static int d(C0751d dVar, int i2, int i3) {
        int i4;
        int min = Math.min(dVar.f7285g / i3, dVar.f7284f / i2);
        if (min == 0) {
            i4 = 0;
        } else {
            i4 = Integer.highestOneBit(min);
        }
        int max = Math.max(1, i4);
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i2 + "x" + i3 + "], actual dimens: [" + dVar.f7284f + "x" + dVar.f7285g + "]");
        }
        return max;
    }

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        Throwable th;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        f fVar = this.f1252c;
        synchronized (fVar) {
            try {
                C0752e eVar = (C0752e) fVar.f260a.poll();
                if (eVar == null) {
                    try {
                        eVar = new C0752e();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                        throw th;
                    }
                }
                C0752e eVar2 = eVar;
                eVar2.f7291b = null;
                Arrays.fill(eVar2.f7290a, (byte) 0);
                eVar2.f7292c = new C0751d();
                eVar2.f7293d = 0;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                eVar2.f7291b = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                eVar2.f7291b.order(ByteOrder.LITTLE_ENDIAN);
                try {
                    f c3 = c(byteBuffer, i2, i3, eVar2, kVar);
                    this.f1252c.c(eVar2);
                    return c3;
                } catch (Throwable th4) {
                    Throwable th5 = th4;
                    this.f1252c.c(eVar2);
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                throw th;
            }
        }
    }

    public final boolean b(Object obj, k kVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (((Boolean) kVar.b(m.f1294b)).booleanValue() || H.x(this.f1251b, byteBuffer) != ImageHeaderParser$ImageType.GIF) {
            return false;
        }
        return true;
    }

    public final f c(ByteBuffer byteBuffer, int i2, int i3, C0752e eVar, k kVar) {
        StringBuilder sb;
        Bitmap.Config config;
        int i4 = l.f1736b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            C0751d b3 = eVar.b();
            if (b3.f7281c > 0) {
                if (b3.f7280b == 0) {
                    if (kVar.b(m.f1293a) == C0784b.f7586b) {
                        config = Bitmap.Config.RGB_565;
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    int i5 = i2;
                    int i6 = i3;
                    int d3 = d(b3, i5, i6);
                    s sVar = this.f1253d;
                    b bVar = this.f1254e;
                    sVar.getClass();
                    C0753f fVar = new C0753f(bVar, b3, byteBuffer, d3);
                    fVar.setDefaultBitmapConfig(config);
                    fVar.advance();
                    Bitmap b4 = fVar.b();
                    if (b4 == null) {
                        if (Log.isLoggable("BufferGifDecoder", 2)) {
                            sb = new StringBuilder("Decoded GIF from stream in ");
                            sb.append(l.a(elapsedRealtimeNanos));
                            Log.v("BufferGifDecoder", sb.toString());
                            return null;
                        }
                        return null;
                    }
                    C0753f fVar2 = fVar;
                    f fVar3 = new f(new d(this.f1250a, fVar2, e.f957b, i5, i6, b4));
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + l.a(elapsedRealtimeNanos));
                    }
                    return fVar3;
                }
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(l.a(elapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + l.a(elapsedRealtimeNanos));
            }
            throw th;
        }
    }

    public a(Context context, List<C0788f> list, d dVar, b bVar) {
        s sVar = f1248f;
        this.f1250a = context.getApplicationContext();
        this.f1251b = list;
        this.f1253d = sVar;
        this.f1254e = new b(dVar, bVar);
        this.f1252c = f1249g;
    }
}
