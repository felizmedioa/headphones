package H0;

import A0.d;
import T0.f;
import android.graphics.Bitmap;
import java.io.IOException;

public final class H implements C0113p {

    /* renamed from: a  reason: collision with root package name */
    public final F f1036a;

    /* renamed from: b  reason: collision with root package name */
    public final f f1037b;

    public H(F f2, f fVar) {
        this.f1036a = f2;
        this.f1037b = fVar;
    }

    public void onDecodeComplete(d dVar, Bitmap bitmap) {
        IOException iOException = this.f1037b.f1730b;
        if (iOException != null) {
            if (bitmap != null) {
                dVar.put(bitmap);
            }
            throw iOException;
        }
    }

    public void onObtainBounds() {
        this.f1036a.fixMarkLimit();
    }
}
