package S;

import B0.q;
import Y.D;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* renamed from: S.u0  reason: case insensitive filesystem */
public final class C0161u0 implements OnReceiveContentListener {

    /* renamed from: a  reason: collision with root package name */
    public final T f1670a;

    public C0161u0(T t2) {
        this.f1670a = t2;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C0145m mVar = new C0145m(new q(contentInfo));
        C0145m a3 = ((D) this.f1670a).a(view, mVar);
        if (a3 == null) {
            return null;
        }
        if (a3 == mVar) {
            return contentInfo;
        }
        ContentInfo e2 = a3.f1655a.e();
        Objects.requireNonNull(e2);
        return C0131f.j(e2);
    }
}
