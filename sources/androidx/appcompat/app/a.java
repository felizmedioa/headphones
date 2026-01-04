package androidx.appcompat.app;

import android.os.Message;
import android.view.View;

public final class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlertController f2277a;

    public a(AlertController alertController) {
        this.f2277a = alertController;
    }

    public void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        Message message4;
        AlertController alertController = this.f2277a;
        if (view == alertController.f2253o && (message4 = alertController.f2255q) != null) {
            message = Message.obtain(message4);
        } else if (view == alertController.f2257s && (message3 = alertController.f2259u) != null) {
            message = Message.obtain(message3);
        } else if (view != alertController.f2261w || (message2 = alertController.f2263y) == null) {
            message = null;
        } else {
            message = Message.obtain(message2);
        }
        if (message != null) {
            message.sendToTarget();
        }
        alertController.f2238Q.obtainMessage(1, alertController.f2241b).sendToTarget();
    }
}
