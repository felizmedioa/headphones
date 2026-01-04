package X;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

public final class f implements h {

    /* renamed from: a  reason: collision with root package name */
    public final InputContentInfo f1840a;

    public f(Object obj) {
        this.f1840a = (InputContentInfo) obj;
    }

    public final Uri a() {
        return this.f1840a.getLinkUri();
    }

    public final ClipDescription b() {
        return this.f1840a.getDescription();
    }

    public final Object c() {
        return this.f1840a;
    }

    public final Uri d() {
        return this.f1840a.getContentUri();
    }

    public void releasePermission() {
        this.f1840a.releasePermission();
    }

    public void requestPermission() {
        this.f1840a.requestPermission();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f1840a = new InputContentInfo(uri, clipDescription, uri2);
    }
}
