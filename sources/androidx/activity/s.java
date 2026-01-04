package androidx.activity;

import P1.a;
import Q1.l;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class s {
    private final CopyOnWriteArrayList<C0232c> cancellables = new CopyOnWriteArrayList<>();
    private a enabledChangedCallback;
    private boolean isEnabled;

    public s(boolean z2) {
        this.isEnabled = z2;
    }

    public final void addCancellable(C0232c cVar) {
        l.checkNotNullParameter(cVar, "cancellable");
        this.cancellables.add(cVar);
    }

    public final a getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public void handleOnBackCancelled() {
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(C0231b bVar) {
        l.checkNotNullParameter(bVar, "backEvent");
    }

    public void handleOnBackStarted(C0231b bVar) {
        l.checkNotNullParameter(bVar, "backEvent");
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        for (C0232c cancel : this.cancellables) {
            cancel.cancel();
        }
    }

    public final void removeCancellable(C0232c cVar) {
        l.checkNotNullParameter(cVar, "cancellable");
        this.cancellables.remove(cVar);
    }

    public final void setEnabled(boolean z2) {
        this.isEnabled = z2;
        a aVar = this.enabledChangedCallback;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void setEnabledChangedCallback$activity_release(a aVar) {
        this.enabledChangedCallback = aVar;
    }
}
