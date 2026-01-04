package T;

import android.view.accessibility.AccessibilityManager;

public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final d f1696a;

    public e(d dVar) {
        this.f1696a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        return this.f1696a.equals(((e) obj).f1696a);
    }

    public final int hashCode() {
        return this.f1696a.hashCode();
    }

    public void onTouchExplorationStateChanged(boolean z2) {
        this.f1696a.onTouchExplorationStateChanged(z2);
    }
}
