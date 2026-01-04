package S;

import B0.q;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* renamed from: S.h  reason: case insensitive filesystem */
public final class C0135h implements C0137i {

    /* renamed from: a  reason: collision with root package name */
    public final ContentInfo.Builder f1627a;

    public C0135h(ClipData clipData, int i2) {
        this.f1627a = C0131f.g(clipData, i2);
    }

    public final C0145m a() {
        return new C0145m(new q(this.f1627a.build()));
    }

    public void setClip(ClipData clipData) {
        this.f1627a.setClip(clipData);
    }

    public void setExtras(Bundle bundle) {
        this.f1627a.setExtras(bundle);
    }

    public void setFlags(int i2) {
        this.f1627a.setFlags(i2);
    }

    public void setLinkUri(Uri uri) {
        this.f1627a.setLinkUri(uri);
    }

    public void setSource(int i2) {
        this.f1627a.setSource(i2);
    }

    public C0135h(C0145m mVar) {
        C0131f.m();
        ContentInfo e2 = mVar.f1655a.e();
        Objects.requireNonNull(e2);
        this.f1627a = C0131f.h(C0131f.j(e2));
    }
}
