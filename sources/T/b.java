package T;

import android.view.accessibility.AccessibilityEvent;

public abstract class b {
    public static boolean a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.isAccessibilityDataSensitive();
    }

    public static void b(AccessibilityEvent accessibilityEvent, boolean z2) {
        accessibilityEvent.setAccessibilityDataSensitive(z2);
    }
}
