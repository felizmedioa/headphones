package androidx.savedstate;

import I.c;
import Q1.g;
import Q1.l;
import android.os.Bundle;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import n0.C0596a;
import n0.C0597b;
import n0.C0599d;

public final class Recreator implements C0306v {

    /* renamed from: a  reason: collision with root package name */
    public final C0599d f3915a;

    public static final class a {
        public a(g gVar) {
        }
    }

    public static final class b implements C0597b {

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashSet f3916a = new LinkedHashSet();

        public b(a aVar) {
            l.checkNotNullParameter(aVar, "registry");
            aVar.registerSavedStateProvider("androidx.savedstate.Restarter", this);
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList(this.f3916a));
            return bundle;
        }

        public final void add(String str) {
            l.checkNotNullParameter(str, "className");
            this.f3916a.add(str);
        }
    }

    static {
        new a((g) null);
    }

    public Recreator(C0599d dVar) {
        l.checkNotNullParameter(dVar, "owner");
        this.f3915a = dVar;
    }

    public void onStateChanged(C0308x xVar, C0300o oVar) {
        l.checkNotNullParameter(xVar, "source");
        l.checkNotNullParameter(oVar, "event");
        if (oVar == C0300o.ON_CREATE) {
            xVar.getLifecycle().removeObserver(this);
            C0599d dVar = this.f3915a;
            Bundle a3 = dVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
            if (a3 != null) {
                ArrayList<String> stringArrayList = a3.getStringArrayList("classes_to_restore");
                if (stringArrayList != null) {
                    for (String next : stringArrayList) {
                        try {
                            Class<? extends U> asSubclass = Class.forName(next, false, Recreator.class.getClassLoader()).asSubclass(C0596a.class);
                            l.checkNotNullExpressionValue(asSubclass, "{\n                Class.…class.java)\n            }");
                            try {
                                Constructor<? extends U> declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(new Object[0]);
                                    l.checkNotNullExpressionValue(newInstance, "{\n                constr…wInstance()\n            }");
                                    ((C0596a) newInstance).onRecreated(dVar);
                                } catch (Exception e2) {
                                    throw new RuntimeException("Failed to instantiate " + next, e2);
                                }
                            } catch (NoSuchMethodException e3) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                            }
                        } catch (ClassNotFoundException e4) {
                            throw new RuntimeException(c.l("Class ", next, " wasn't found"), e4);
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
