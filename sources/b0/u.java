package B0;

import T0.n;
import T0.s;
import U0.d;
import U0.g;
import x0.C0789g;

public class u {

    /* renamed from: a  reason: collision with root package name */
    public final n f286a = new n(1000);

    /* renamed from: b  reason: collision with root package name */
    public final d f287b = g.a(10, new s(0));

    public final String a(C0789g gVar) {
        String str;
        t tVar = (t) this.f287b.e();
        try {
            gVar.updateDiskCacheKey(tVar.f284a);
            byte[] digest = tVar.f284a.digest();
            char[] cArr = s.f1749b;
            synchronized (cArr) {
                for (int i2 = 0; i2 < digest.length; i2++) {
                    byte b3 = digest[i2];
                    int i3 = i2 * 2;
                    char[] cArr2 = s.f1748a;
                    cArr[i3] = cArr2[(b3 & 255) >>> 4];
                    cArr[i3 + 1] = cArr2[b3 & 15];
                }
                str = new String(cArr);
            }
            this.f287b.a(tVar);
            return str;
        } catch (Throwable th) {
            this.f287b.a(tVar);
            throw th;
        }
    }

    public final String b(C0789g gVar) {
        String str;
        synchronized (this.f286a) {
            str = (String) this.f286a.a(gVar);
        }
        if (str == null) {
            str = a(gVar);
        }
        synchronized (this.f286a) {
            this.f286a.e(gVar, str);
        }
        return str;
    }
}
