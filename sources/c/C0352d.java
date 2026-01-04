package c;

import O.c;
import Q1.l;
import android.os.Bundle;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;
import c.C0353e;
import d.C0383a;
import java.util.LinkedHashMap;

/* renamed from: c.d  reason: case insensitive filesystem */
public final /* synthetic */ class C0352d implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0353e f4028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4029b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0350b f4030c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0383a f4031d;

    public /* synthetic */ C0352d(C0353e eVar, String str, C0350b bVar, C0383a aVar) {
        this.f4028a = eVar;
        this.f4029b = str;
        this.f4030c = bVar;
        this.f4031d = aVar;
    }

    public final void onStateChanged(C0308x xVar, C0300o oVar) {
        int i2 = C0353e.h;
        l.checkNotNullParameter(xVar, "<anonymous parameter 0>");
        l.checkNotNullParameter(oVar, "event");
        C0300o oVar2 = C0300o.ON_START;
        C0353e eVar = this.f4028a;
        LinkedHashMap linkedHashMap = eVar.f4036e;
        String str = this.f4029b;
        if (oVar2 == oVar) {
            C0350b bVar = this.f4030c;
            C0383a aVar = this.f4031d;
            linkedHashMap.put(str, new C0353e.a(bVar, aVar));
            LinkedHashMap linkedHashMap2 = eVar.f4037f;
            if (linkedHashMap2.containsKey(str)) {
                Object obj = linkedHashMap2.get(str);
                linkedHashMap2.remove(str);
                bVar.onActivityResult(obj);
            }
            Bundle bundle = eVar.f4038g;
            C0349a aVar2 = (C0349a) c.a(str, bundle);
            if (aVar2 != null) {
                bundle.remove(str);
                bVar.onActivityResult(aVar.c(aVar2.f4026a, aVar2.f4027b));
            }
        } else if (C0300o.ON_STOP == oVar) {
            linkedHashMap.remove(str);
        } else if (C0300o.ON_DESTROY == oVar) {
            eVar.unregister$activity_release(str);
        }
    }
}
