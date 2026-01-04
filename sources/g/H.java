package g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.C0275o;

public final class H extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0275o f5267a;

    public H(C0275o oVar) {
        this.f5267a = oVar;
    }

    public void onReceive(Context context, Intent intent) {
        this.f5267a.onChange();
    }
}
