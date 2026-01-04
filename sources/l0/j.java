package L0;

import Q0.k;
import android.os.Handler;
import android.os.Message;
import y1.C0815g;
import y1.C0816h;

public final class j implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1274a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1275b;

    public /* synthetic */ j(int i2, Object obj) {
        this.f1274a = i2;
        this.f1275b = obj;
    }

    public final boolean handleMessage(Message message) {
        switch (this.f1274a) {
            case 0:
                int i2 = message.what;
                k kVar = (k) this.f1275b;
                if (i2 == 1) {
                    kVar.b((h) message.obj);
                    return true;
                }
                if (i2 == 2) {
                    kVar.f1279d.clear((k) (h) message.obj);
                }
                return false;
            default:
                if (message.what != 0) {
                    return false;
                }
                C0816h hVar = (C0816h) this.f1275b;
                C0815g gVar = (C0815g) message.obj;
                synchronized (hVar.f7663a) {
                    try {
                        if (hVar.f7664b != gVar) {
                            if (hVar.f7665c == gVar) {
                            }
                        }
                        if (gVar.f7661a.get() != null) {
                            throw new ClassCastException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
        }
    }
}
