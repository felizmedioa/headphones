package b;

import Q1.l;
import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: b.b  reason: case insensitive filesystem */
public final class C0337b {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArraySet f3953a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    public volatile Context f3954b;

    public final void addOnContextAvailableListener(C0338c cVar) {
        l.checkNotNullParameter(cVar, "listener");
        Context context = this.f3954b;
        if (context != null) {
            cVar.onContextAvailable(context);
        }
        this.f3953a.add(cVar);
    }

    public final void clearAvailableContext() {
        this.f3954b = null;
    }

    public final void dispatchOnContextAvailable(Context context) {
        l.checkNotNullParameter(context, "context");
        this.f3954b = context;
        Iterator it = this.f3953a.iterator();
        while (it.hasNext()) {
            ((C0338c) it.next()).onContextAvailable(context);
        }
    }

    public final void removeOnContextAvailableListener(C0338c cVar) {
        l.checkNotNullParameter(cVar, "listener");
        this.f3953a.remove(cVar);
    }
}
