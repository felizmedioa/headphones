package E0;

import T0.q;
import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import x0.C0789g;

/* renamed from: E0.z  reason: case insensitive filesystem */
public class C0081z implements C0789g {

    /* renamed from: b  reason: collision with root package name */
    public final A f894b;

    /* renamed from: c  reason: collision with root package name */
    public final URL f895c;

    /* renamed from: d  reason: collision with root package name */
    public final String f896d;

    /* renamed from: e  reason: collision with root package name */
    public String f897e;

    /* renamed from: f  reason: collision with root package name */
    public URL f898f;

    /* renamed from: g  reason: collision with root package name */
    public volatile byte[] f899g;
    public int h;

    public C0081z(URL url) {
        this(url, (A) A.f807a);
    }

    public final String b() {
        String str = this.f896d;
        if (str != null) {
            return str;
        }
        URL url = this.f895c;
        q.b(url, "Argument must not be null");
        return url.toString();
    }

    public final URL c() {
        if (this.f898f == null) {
            if (TextUtils.isEmpty(this.f897e)) {
                String str = this.f896d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.f895c;
                    q.b(url, "Argument must not be null");
                    str = url.toString();
                }
                this.f897e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f898f = new URL(this.f897e);
        }
        return this.f898f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0081z) {
            C0081z zVar = (C0081z) obj;
            if (!b().equals(zVar.b()) || !this.f894b.equals(zVar.f894b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.h == 0) {
            int hashCode = b().hashCode();
            this.h = hashCode;
            this.h = this.f894b.hashCode() + (hashCode * 31);
        }
        return this.h;
    }

    public final String toString() {
        return b();
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        if (this.f899g == null) {
            this.f899g = b().getBytes(C0789g.f7590a);
        }
        messageDigest.update(this.f899g);
    }

    public C0081z(String str) {
        this(str, (A) A.f807a);
    }

    public C0081z(URL url, A a3) {
        q.b(url, "Argument must not be null");
        this.f895c = url;
        this.f896d = null;
        q.b(a3, "Argument must not be null");
        this.f894b = a3;
    }

    public C0081z(String str, A a3) {
        this.f895c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f896d = str;
            q.b(a3, "Argument must not be null");
            this.f894b = a3;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
