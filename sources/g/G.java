package g;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import androidx.fragment.app.C0275o;

public final class G extends C0275o {

    /* renamed from: c  reason: collision with root package name */
    public final PowerManager f5265c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ M f5266d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public G(M m2, Context context) {
        super(m2);
        this.f5266d = m2;
        this.f5265c = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    public final IntentFilter e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        return intentFilter;
    }

    public final int f() {
        if (C.a(this.f5265c)) {
            return 2;
        }
        return 1;
    }

    public void onChange() {
        this.f5266d.i(true, true);
    }
}
