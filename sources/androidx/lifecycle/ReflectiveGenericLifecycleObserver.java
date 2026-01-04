package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;

@Deprecated
class ReflectiveGenericLifecycleObserver implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final C0307w f3445a;

    /* renamed from: b  reason: collision with root package name */
    public final C0287b f3446b;

    public ReflectiveGenericLifecycleObserver(C0307w wVar) {
        this.f3445a = wVar;
        C0289d dVar = C0289d.f3479c;
        Class<?> cls = wVar.getClass();
        C0287b bVar = (C0287b) dVar.f3480a.get(cls);
        this.f3446b = bVar == null ? dVar.a(cls, (Method[]) null) : bVar;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        HashMap hashMap = this.f3446b.f3475a;
        C0307w wVar = this.f3445a;
        C0287b.a((List) hashMap.get(oVar), xVar, oVar, wVar);
        C0287b.a((List) hashMap.get(C0300o.ON_ANY), xVar, oVar, wVar);
    }
}
