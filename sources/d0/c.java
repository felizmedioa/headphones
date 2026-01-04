package D0;

import A0.d;
import B0.o;
import T0.n;
import T0.s;
import android.graphics.Bitmap;
import java.util.HashMap;
import x0.C0784b;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final o f775a;

    /* renamed from: b  reason: collision with root package name */
    public final d f776b;

    /* renamed from: c  reason: collision with root package name */
    public final C0784b f777c;

    /* renamed from: d  reason: collision with root package name */
    public b f778d;

    public c(o oVar, d dVar, C0784b bVar) {
        this.f775a = oVar;
        this.f776b = dVar;
        this.f777c = bVar;
    }

    public void preFill(e... eVarArr) {
        long j2;
        Bitmap.Config config;
        b bVar = this.f778d;
        if (bVar != null) {
            bVar.cancel();
        }
        int length = eVarArr.length;
        f[] fVarArr = new f[length];
        for (int i2 = 0; i2 < eVarArr.length; i2++) {
            e eVar = eVarArr[i2];
            if (eVar.f785c == null) {
                if (this.f777c == C0784b.f7585a) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                eVar.f785c = config;
            }
            fVarArr[i2] = new f(eVar.f783a, eVar.f784b, eVar.f785c, eVar.f786d);
        }
        o oVar = this.f775a;
        n nVar = (n) oVar;
        synchronized (nVar) {
            j2 = nVar.f1741c;
        }
        long b3 = j2 - nVar.b();
        d dVar = this.f776b;
        long a3 = dVar.a() + b3;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            i3 += fVarArr[i4].f790d;
        }
        float f2 = ((float) a3) / ((float) i3);
        HashMap hashMap = new HashMap();
        for (int i5 = 0; i5 < length; i5++) {
            f fVar = fVarArr[i5];
            hashMap.put(fVar, Integer.valueOf(Math.round(((float) fVar.f790d) * f2) / (s.c(fVar.f789c) * (fVar.f787a * fVar.f788b))));
        }
        b bVar2 = new b(dVar, oVar, new d(hashMap));
        this.f778d = bVar2;
        s.postOnUiThread(bVar2);
    }
}
