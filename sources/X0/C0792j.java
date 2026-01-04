package x0;

import I.c;
import android.text.TextUtils;
import java.security.MessageDigest;

/* renamed from: x0.j  reason: case insensitive filesystem */
public final class C0792j {

    /* renamed from: e  reason: collision with root package name */
    public static final C0790h f7591e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f7592a;

    /* renamed from: b  reason: collision with root package name */
    public final C0791i f7593b;

    /* renamed from: c  reason: collision with root package name */
    public final String f7594c;

    /* renamed from: d  reason: collision with root package name */
    public volatile byte[] f7595d;

    public C0792j(String str, Object obj, C0791i iVar) {
        if (!TextUtils.isEmpty(str)) {
            this.f7594c = str;
            this.f7592a = obj;
            this.f7593b = iVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    public static C0792j a(Object obj, String str) {
        return new C0792j(str, obj, f7591e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0792j) {
            return this.f7594c.equals(((C0792j) obj).f7594c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7594c.hashCode();
    }

    public final String toString() {
        return c.m(new StringBuilder("Option{key='"), this.f7594c, "'}");
    }

    public void update(Object obj, MessageDigest messageDigest) {
        C0791i iVar = this.f7593b;
        if (this.f7595d == null) {
            this.f7595d = this.f7594c.getBytes(C0789g.f7590a);
        }
        iVar.update(this.f7595d, obj, messageDigest);
    }
}
