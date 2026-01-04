package androidx.activity;

import H.C0090i;
import H.C0091j;
import Q1.l;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import c.C0353e;
import c.C0358j;
import d.C0383a;

public final class k extends C0353e {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f2199i;

    public k(ComponentActivity componentActivity) {
        this.f2199i = componentActivity;
    }

    public <I, O> void onLaunch(int i2, C0383a aVar, I i3, C0091j jVar) {
        Bundle bundle;
        int i4;
        l.checkNotNullParameter(aVar, "contract");
        ComponentActivity componentActivity = this.f2199i;
        C0383a.C0013a b3 = aVar.b(componentActivity, i3);
        if (b3 != null) {
            new Handler(Looper.getMainLooper()).post(new j(this, i2, 0, b3));
            return;
        }
        Intent a3 = aVar.a(componentActivity, i3);
        if (a3.getExtras() != null) {
            Bundle extras = a3.getExtras();
            l.checkNotNull(extras);
            if (extras.getClassLoader() == null) {
                a3.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (a3.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = a3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            a3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a3.getAction())) {
            String[] stringArrayExtra = a3.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            C0090i.requestPermissions(componentActivity, stringArrayExtra, i2);
        } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a3.getAction())) {
            C0358j jVar2 = (C0358j) a3.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                l.checkNotNull(jVar2);
                i4 = i2;
                try {
                    C0090i.startIntentSenderForResult(componentActivity, jVar2.f4050a, i4, jVar2.f4051b, jVar2.f4052c, jVar2.f4053d, 0, bundle2);
                } catch (IntentSender.SendIntentException e2) {
                    e = e2;
                    new Handler(Looper.getMainLooper()).post(new j(this, i4, 1, e));
                }
            } catch (IntentSender.SendIntentException e3) {
                e = e3;
                i4 = i2;
                new Handler(Looper.getMainLooper()).post(new j(this, i4, 1, e));
            }
        } else {
            C0090i.startActivityForResult(componentActivity, a3, i2, bundle2);
        }
    }
}
