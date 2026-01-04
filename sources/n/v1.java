package n;

import androidx.appcompat.widget.SwitchCompat;
import androidx.emoji2.text.C0247l;
import java.lang.ref.WeakReference;

public final class v1 extends C0247l {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f6234a;

    public v1(SwitchCompat switchCompat) {
        this.f6234a = new WeakReference(switchCompat);
    }

    public void onFailed(Throwable th) {
        SwitchCompat switchCompat = (SwitchCompat) this.f6234a.get();
        if (switchCompat != null) {
            switchCompat.c();
        }
    }

    public void onInitialized() {
        SwitchCompat switchCompat = (SwitchCompat) this.f6234a.get();
        if (switchCompat != null) {
            switchCompat.c();
        }
    }
}
