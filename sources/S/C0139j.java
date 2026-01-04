package S;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

/* renamed from: S.j  reason: case insensitive filesystem */
public final class C0139j implements C0137i {

    /* renamed from: a  reason: collision with root package name */
    public ClipData f1638a;

    /* renamed from: b  reason: collision with root package name */
    public int f1639b;

    /* renamed from: c  reason: collision with root package name */
    public int f1640c;

    /* renamed from: d  reason: collision with root package name */
    public Uri f1641d;

    /* renamed from: e  reason: collision with root package name */
    public Bundle f1642e;

    public final C0145m a() {
        return new C0145m(new C0143l(this));
    }

    public void setClip(ClipData clipData) {
        this.f1638a = clipData;
    }

    public void setExtras(Bundle bundle) {
        this.f1642e = bundle;
    }

    public void setFlags(int i2) {
        this.f1640c = i2;
    }

    public void setLinkUri(Uri uri) {
        this.f1641d = uri;
    }

    public void setSource(int i2) {
        this.f1639b = i2;
    }
}
