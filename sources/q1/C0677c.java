package q1;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.y;
import java.util.Objects;

/* renamed from: q1.c  reason: case insensitive filesystem */
public class C0677c implements C0680f {

    /* renamed from: a  reason: collision with root package name */
    public OnBackInvokedCallback f6696a;

    public OnBackInvokedCallback a(C0676b bVar) {
        Objects.requireNonNull(bVar);
        return new y(3, bVar);
    }

    public void startListeningForBackCallbacks(C0676b bVar, View view, boolean z2) {
        OnBackInvokedDispatcher d3;
        int i2;
        if (this.f6696a == null && (d3 = view.findOnBackInvokedDispatcher()) != null) {
            OnBackInvokedCallback a3 = a(bVar);
            this.f6696a = a3;
            if (z2) {
                i2 = 1000000;
            } else {
                i2 = 0;
            }
            d3.registerOnBackInvokedCallback(i2, a3);
        }
    }

    public void stopListeningForBackCallbacks(View view) {
        OnBackInvokedDispatcher d3 = view.findOnBackInvokedDispatcher();
        if (d3 != null) {
            d3.unregisterOnBackInvokedCallback(this.f6696a);
            this.f6696a = null;
        }
    }
}
