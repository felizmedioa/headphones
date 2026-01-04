package androidx.activity;

import Q1.l;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

public final class z {

    /* renamed from: a  reason: collision with root package name */
    public static final z f2222a = new Object();

    public final void registerOnBackInvokedCallback(Object obj, int i2, Object obj2) {
        l.checkNotNullParameter(obj, "dispatcher");
        l.checkNotNullParameter(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i2, (OnBackInvokedCallback) obj2);
    }

    public final void unregisterOnBackInvokedCallback(Object obj, Object obj2) {
        l.checkNotNullParameter(obj, "dispatcher");
        l.checkNotNullParameter(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
