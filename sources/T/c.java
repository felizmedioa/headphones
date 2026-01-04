package T;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

public abstract class c {
    @Deprecated
    public static void appendRecord(AccessibilityEvent accessibilityEvent, q qVar) {
        accessibilityEvent.appendRecord(qVar.f1718a);
    }

    public static void setAccessibilityDataSensitive(AccessibilityEvent accessibilityEvent, boolean z2) {
        if (Build.VERSION.SDK_INT >= 34) {
            b.b(accessibilityEvent, z2);
        }
    }

    public static void setAction(AccessibilityEvent accessibilityEvent, int i2) {
        accessibilityEvent.setAction(i2);
    }

    public static void setContentChangeTypes(AccessibilityEvent accessibilityEvent, int i2) {
        accessibilityEvent.setContentChangeTypes(i2);
    }

    public static void setMovementGranularity(AccessibilityEvent accessibilityEvent, int i2) {
        accessibilityEvent.setMovementGranularity(i2);
    }
}
