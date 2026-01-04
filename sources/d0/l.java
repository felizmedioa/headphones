package d0;

import android.widget.EditText;
import androidx.emoji2.text.C0247l;
import java.lang.ref.WeakReference;

public final class l extends C0247l {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f4992a;

    public l(EditText editText) {
        this.f4992a = new WeakReference(editText);
    }

    public void onInitialized() {
        super.onInitialized();
        m.a((EditText) this.f4992a.get(), 1);
    }
}
