package x0;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* renamed from: x0.g  reason: case insensitive filesystem */
public interface C0789g {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f7590a = Charset.forName("UTF-8");

    boolean equals(Object obj);

    int hashCode();

    void updateDiskCacheKey(MessageDigest messageDigest);
}
