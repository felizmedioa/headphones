package androidx.savedstate;

import Q1.g;
import Q1.l;
import android.os.Bundle;
import androidx.activity.C0234e;
import androidx.lifecycle.C0302q;
import androidx.savedstate.Recreator;
import java.util.Iterator;
import java.util.Map;
import n0.C0596a;
import n0.C0597b;
import p.C0629c;
import p.C0630d;
import p.C0631e;
import p.C0632f;

public final class a {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f3917g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final C0632f f3918a = new C0632f();

    /* renamed from: b  reason: collision with root package name */
    public boolean f3919b;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f3920c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3921d;

    /* renamed from: e  reason: collision with root package name */
    public Recreator.b f3922e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3923f = true;

    /* renamed from: androidx.savedstate.a$a  reason: collision with other inner class name */
    public static final class C0009a {
        public C0009a(g gVar) {
        }
    }

    static {
        new C0009a((g) null);
    }

    public final Bundle a(String str) {
        l.checkNotNullParameter(str, "key");
        if (this.f3921d) {
            Bundle bundle = this.f3920c;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            Bundle bundle3 = this.f3920c;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = this.f3920c;
            if (bundle4 != null && !bundle4.isEmpty()) {
                return bundle2;
            }
            this.f3920c = null;
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    public final C0597b b() {
        Map.Entry entry;
        C0597b bVar;
        l.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesProvider", "key");
        Iterator it = this.f3918a.iterator();
        do {
            C0631e eVar = (C0631e) it;
            if (!eVar.hasNext()) {
                return null;
            }
            entry = (Map.Entry) eVar.next();
            l.checkNotNullExpressionValue(entry, "components");
            bVar = (C0597b) entry.getValue();
        } while (!l.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return bVar;
    }

    public final void performAttach$savedstate_release(C0302q qVar) {
        l.checkNotNullParameter(qVar, "lifecycle");
        if (!this.f3919b) {
            qVar.addObserver(new C0234e(2, this));
            this.f3919b = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already attached.");
    }

    public final void performRestore$savedstate_release(Bundle bundle) {
        Bundle bundle2;
        if (!this.f3919b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        } else if (!this.f3921d) {
            if (bundle != null) {
                bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            } else {
                bundle2 = null;
            }
            this.f3920c = bundle2;
            this.f3921d = true;
        } else {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
    }

    public final void performSave(Bundle bundle) {
        l.checkNotNullParameter(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3920c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0632f fVar = this.f3918a;
        fVar.getClass();
        C0630d dVar = new C0630d(fVar);
        fVar.f6534c.put(dVar, Boolean.FALSE);
        l.checkNotNullExpressionValue(dVar, "this.components.iteratorWithAdditions()");
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((C0597b) entry.getValue()).a());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void registerSavedStateProvider(String str, C0597b bVar) {
        Object obj;
        l.checkNotNullParameter(str, "key");
        l.checkNotNullParameter(bVar, "provider");
        C0632f fVar = this.f3918a;
        C0629c a3 = fVar.a(str);
        if (a3 != null) {
            obj = a3.f6524b;
        } else {
            C0629c cVar = new C0629c(str, bVar);
            fVar.f6535d++;
            C0629c cVar2 = fVar.f6533b;
            if (cVar2 == null) {
                fVar.f6532a = cVar;
                fVar.f6533b = cVar;
            } else {
                cVar2.f6525c = cVar;
                cVar.f6526d = cVar2;
                fVar.f6533b = cVar;
            }
            obj = null;
        }
        if (((C0597b) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void runOnNextRecreation(Class<? extends C0596a> cls) {
        l.checkNotNullParameter(cls, "clazz");
        if (this.f3923f) {
            Recreator.b bVar = this.f3922e;
            if (bVar == null) {
                bVar = new Recreator.b(this);
            }
            this.f3922e = bVar;
            try {
                cls.getDeclaredConstructor(new Class[0]);
                Recreator.b bVar2 = this.f3922e;
                if (bVar2 != null) {
                    String name = cls.getName();
                    l.checkNotNullExpressionValue(name, "clazz.name");
                    bVar2.add(name);
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    public final void setAllowingSavingState$savedstate_release(boolean z2) {
        this.f3923f = z2;
    }

    public final void unregisterSavedStateProvider(String str) {
        l.checkNotNullParameter(str, "key");
        this.f3918a.b(str);
    }
}
