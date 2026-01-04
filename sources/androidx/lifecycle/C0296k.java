package androidx.lifecycle;

import Q1.l;
import androidx.savedstate.a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import n0.C0596a;
import n0.C0599d;

/* renamed from: androidx.lifecycle.k  reason: case insensitive filesystem */
public final class C0296k implements C0596a {
    public void onRecreated(C0599d dVar) {
        l.checkNotNullParameter(dVar, "owner");
        if (dVar instanceof b0) {
            a0 viewModelStore = ((b0) dVar).getViewModelStore();
            a savedStateRegistry = dVar.getSavedStateRegistry();
            viewModelStore.getClass();
            LinkedHashMap linkedHashMap = viewModelStore.f3474a;
            Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                l.checkNotNullParameter(str, "key");
                V v2 = (V) linkedHashMap.get(str);
                l.checkNotNull(v2);
                C0297l.attachHandleIfNeeded(v2, savedStateRegistry, dVar.getLifecycle());
            }
            if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                savedStateRegistry.runOnNextRecreation(C0296k.class);
                return;
            }
            return;
        }
        throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
    }
}
