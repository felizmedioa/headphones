package c;

import H.C0091j;
import d.C0383a;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: c.h  reason: case insensitive filesystem */
public final class C0356h extends C0351c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0353e f4047a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4048b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0383a f4049c;

    public C0356h(C0353e eVar, String str, C0383a aVar) {
        this.f4047a = eVar;
        this.f4048b = str;
        this.f4049c = aVar;
    }

    public void launch(Object obj, C0091j jVar) {
        C0353e eVar = this.f4047a;
        LinkedHashMap linkedHashMap = eVar.f4033b;
        String str = this.f4048b;
        Object obj2 = linkedHashMap.get(str);
        C0383a aVar = this.f4049c;
        if (obj2 != null) {
            int intValue = ((Number) obj2).intValue();
            ArrayList arrayList = eVar.f4035d;
            arrayList.add(str);
            try {
                eVar.onLaunch(intValue, aVar, obj, jVar);
            } catch (Exception e2) {
                arrayList.remove(str);
                throw e2;
            }
        } else {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
    }

    public void unregister() {
        this.f4047a.unregister$activity_release(this.f4048b);
    }
}
