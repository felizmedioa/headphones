package y1;

import android.os.Handler;
import android.os.Message;
import z0.C0831I;

/* renamed from: y1.a  reason: case insensitive filesystem */
public final class C0809a implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7651a;

    public /* synthetic */ C0809a(int i2) {
        this.f7651a = i2;
    }

    public final boolean handleMessage(Message message) {
        switch (this.f7651a) {
            case 0:
                int i2 = message.what;
                if (i2 == 0) {
                    message.obj.getClass();
                    throw new ClassCastException();
                } else if (i2 != 1) {
                    return false;
                } else {
                    message.obj.getClass();
                    throw new ClassCastException();
                }
            default:
                if (message.what != 1) {
                    return false;
                }
                ((C0831I) message.obj).recycle();
                return true;
        }
    }
}
