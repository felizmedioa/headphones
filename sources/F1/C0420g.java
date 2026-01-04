package f1;

import java.util.Set;
import o1.C0614b;

/* renamed from: f1.g  reason: case insensitive filesystem */
public final class C0420g implements C0614b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0422i f5248a;

    public C0420g(C0422i iVar) {
        this.f5248a = iVar;
    }

    public void onCheckedStateChanged(Set<Integer> set) {
        C0422i iVar = this.f5248a;
        C0424k kVar = iVar.f5252g;
        if (kVar != null) {
            ((C0421h) kVar).onCheckedChanged(iVar, iVar.h.b(iVar));
        }
    }
}
