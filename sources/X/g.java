package X;

import android.content.ClipDescription;
import android.net.Uri;

public final class g implements h {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f1841a;

    /* renamed from: b  reason: collision with root package name */
    public final ClipDescription f1842b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f1843c;

    public g(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f1841a = uri;
        this.f1842b = clipDescription;
        this.f1843c = uri2;
    }

    public final Uri a() {
        return this.f1843c;
    }

    public final ClipDescription b() {
        return this.f1842b;
    }

    public final Object c() {
        return null;
    }

    public final Uri d() {
        return this.f1841a;
    }

    public void releasePermission() {
    }

    public void requestPermission() {
    }
}
