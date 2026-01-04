package androidx.lifecycle;

import Q1.l;
import androidx.savedstate.a;
import java.util.HashMap;

/* renamed from: androidx.lifecycle.l  reason: case insensitive filesystem */
public abstract class C0297l {
    public static final void attachHandleIfNeeded(V v2, a aVar, C0302q qVar) {
        Object obj;
        l.checkNotNullParameter(v2, "viewModel");
        l.checkNotNullParameter(aVar, "registry");
        l.checkNotNullParameter(qVar, "lifecycle");
        HashMap hashMap = v2.f3459a;
        if (hashMap == null) {
            obj = null;
        } else {
            synchronized (hashMap) {
                obj = v2.f3459a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController != null && !savedStateHandleController.f3451c) {
            savedStateHandleController.attachToLifecycle(aVar, qVar);
            C0301p a3 = qVar.a();
            if (a3 == C0301p.f3485b || a3.a(C0301p.f3487d)) {
                aVar.runOnNextRecreation(C0296k.class);
            } else {
                qVar.addObserver(new LegacySavedStateHandleController$tryToAddRecreator$1(aVar, qVar));
            }
        }
    }
}
