package X;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final h f1844a;

    public i(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f1844a = new f(uri, clipDescription, uri2);
        } else {
            this.f1844a = new g(uri, clipDescription, uri2);
        }
    }

    public void releasePermission() {
        this.f1844a.releasePermission();
    }

    public void requestPermission() {
        this.f1844a.requestPermission();
    }

    public i(f fVar) {
        this.f1844a = fVar;
    }
}
