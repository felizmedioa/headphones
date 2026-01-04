package androidx.activity;

import Q1.l;
import android.content.Intent;
import android.content.IntentSender;
import c.C0350b;
import c.C0353e;
import d.C0383a;
import java.io.Serializable;
import k0.C0491a;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2195a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2196b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2197c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2198d;

    public /* synthetic */ j(Object obj, int i2, int i3, Object obj2) {
        this.f2195a = i3;
        this.f2196b = obj;
        this.f2197c = i2;
        this.f2198d = obj2;
    }

    public final void run() {
        C0350b bVar;
        switch (this.f2195a) {
            case 0:
                C0383a.C0013a aVar = (C0383a.C0013a) this.f2198d;
                k kVar = (k) this.f2196b;
                String str = (String) kVar.f4032a.get(Integer.valueOf(this.f2197c));
                if (str != null) {
                    C0353e.a aVar2 = (C0353e.a) kVar.f4036e.get(str);
                    if (aVar2 != null) {
                        bVar = aVar2.f4039a;
                    } else {
                        bVar = null;
                    }
                    Object obj = aVar.f4973a;
                    if (bVar == null) {
                        kVar.f4038g.remove(str);
                        kVar.f4037f.put(str, obj);
                        return;
                    }
                    C0350b bVar2 = aVar2.f4039a;
                    l.checkNotNull(bVar2, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                    if (kVar.f4035d.remove(str)) {
                        bVar2.onActivityResult(obj);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((k) this.f2196b).a(this.f2197c, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f2198d));
                return;
            default:
                ((C0491a) this.f2196b).f5583c.onResultReceived(this.f2197c, (Serializable) this.f2198d);
                return;
        }
    }
}
