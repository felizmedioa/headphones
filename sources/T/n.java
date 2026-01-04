package T;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

public class n extends AccessibilityNodeProvider {

    /* renamed from: a  reason: collision with root package name */
    public final p f1716a;

    public n(p pVar) {
        this.f1716a = pVar;
    }

    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i2) {
        h a3 = this.f1716a.a(i2);
        if (a3 == null) {
            return null;
        }
        return a3.f1698a;
    }

    public final List findAccessibilityNodeInfosByText(String str, int i2) {
        this.f1716a.getClass();
        return null;
    }

    public final AccessibilityNodeInfo findFocus(int i2) {
        h b3 = this.f1716a.b(i2);
        if (b3 == null) {
            return null;
        }
        return b3.f1698a;
    }

    public final boolean performAction(int i2, int i3, Bundle bundle) {
        return this.f1716a.c(i2, i3, bundle);
    }
}
