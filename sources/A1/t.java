package A1;

import S.C0167x0;
import T.d;
import T.e;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Method;

public final class t implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f176a;

    public t(v vVar) {
        this.f176a = vVar;
    }

    public void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        v vVar = this.f176a;
        if (vVar.f200u != null && (accessibilityManager = vVar.f199t) != null) {
            Method method = C0167x0.f1675a;
            if (vVar.isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new e(vVar.f200u));
            }
        }
    }

    public void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        v vVar = this.f176a;
        d dVar = vVar.f200u;
        if (dVar != null && (accessibilityManager = vVar.f199t) != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new e(dVar));
        }
    }
}
