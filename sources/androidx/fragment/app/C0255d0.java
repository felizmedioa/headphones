package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import c.C0349a;
import c.C0358j;
import d.C0383a;

/* renamed from: androidx.fragment.app.d0  reason: case insensitive filesystem */
public final class C0255d0 extends C0383a {
    public final Intent a(Context context, Object obj) {
        Bundle bundleExtra;
        C0358j jVar = (C0358j) obj;
        Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        Intent intent2 = jVar.f4051b;
        if (!(intent2 == null || (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
            intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                C0358j.a aVar = new C0358j.a(jVar.f4050a);
                aVar.f4055b = null;
                aVar.f4057d = jVar.f4053d;
                aVar.f4056c = jVar.f4052c;
                jVar = new C0358j(aVar.f4054a, aVar.f4055b, aVar.f4056c, aVar.f4057d);
            }
        }
        intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", jVar);
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
        }
        return intent;
    }

    public final Object c(int i2, Intent intent) {
        return new C0349a(i2, intent);
    }
}
