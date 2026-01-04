package S;

import B0.q;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* renamed from: S.t0  reason: case insensitive filesystem */
public abstract class C0159t0 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0145m b(View view, C0145m mVar) {
        ContentInfo e2 = mVar.f1655a.e();
        Objects.requireNonNull(e2);
        ContentInfo j2 = C0131f.j(e2);
        ContentInfo performReceiveContent = view.performReceiveContent(j2);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == j2) {
            return mVar;
        }
        return new C0145m(new q(performReceiveContent));
    }

    public static void setOnReceiveContentListener(View view, String[] strArr, T t2) {
        if (t2 == null) {
            view.setOnReceiveContentListener(strArr, (OnReceiveContentListener) null);
        } else {
            view.setOnReceiveContentListener(strArr, new C0161u0(t2));
        }
    }
}
