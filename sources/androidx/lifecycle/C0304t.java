package androidx.lifecycle;

import Q1.l;
import android.app.Activity;
import android.os.Bundle;

/* renamed from: androidx.lifecycle.t  reason: case insensitive filesystem */
public final class C0304t extends C0293h {
    public void onActivityCreated(Activity activity, Bundle bundle) {
        l.checkNotNullParameter(activity, "activity");
        M.f3428b.injectIfNeededIn(activity);
    }
}
