package S;

import T.h;
import T.p;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* renamed from: S.a  reason: case insensitive filesystem */
public final class C0121a extends View.AccessibilityDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final C0123b f1598a;

    public C0121a(C0123b bVar) {
        this.f1598a = bVar;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.f1598a.a(view, accessibilityEvent);
    }

    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        p b3 = this.f1598a.b(view);
        if (b3 != null) {
            return (AccessibilityNodeProvider) b3.f1717a;
        }
        return null;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f1598a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Object obj;
        boolean z2;
        Object obj2;
        boolean z3;
        h hVar = new h(accessibilityNodeInfo);
        Method method = C0167x0.f1675a;
        Class<Boolean> cls = Boolean.class;
        Object obj3 = null;
        if (Build.VERSION.SDK_INT >= 28) {
            obj = Boolean.valueOf(C0154q0.d(view));
        } else {
            obj = view.getTag(R.id.tag_screen_reader_focusable);
            if (!cls.isInstance(obj)) {
                obj = null;
            }
        }
        Boolean bool = (Boolean) obj;
        if (bool == null || !bool.booleanValue()) {
            z2 = false;
        } else {
            z2 = true;
        }
        hVar.setScreenReaderFocusable(z2);
        if (Build.VERSION.SDK_INT >= 28) {
            obj2 = Boolean.valueOf(C0154q0.c(view));
        } else {
            obj2 = view.getTag(R.id.tag_accessibility_heading);
            if (!cls.isInstance(obj2)) {
                obj2 = null;
            }
        }
        Boolean bool2 = (Boolean) obj2;
        if (bool2 == null || !bool2.booleanValue()) {
            z3 = false;
        } else {
            z3 = true;
        }
        hVar.setHeading(z3);
        hVar.setPaneTitle(C0167x0.e(view));
        if (Build.VERSION.SDK_INT >= 30) {
            obj3 = C0157s0.b(view);
        } else {
            Object tag = view.getTag(R.id.tag_state_description);
            if (CharSequence.class.isInstance(tag)) {
                obj3 = tag;
            }
        }
        hVar.setStateDescription((CharSequence) obj3);
        this.f1598a.onInitializeAccessibilityNodeInfo(view, hVar);
        hVar.addSpansToExtras(accessibilityNodeInfo.getText(), view);
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            hVar.addAction((h.a) list.get(i2));
        }
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.f1598a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f1598a.c(viewGroup, view, accessibilityEvent);
    }

    public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        return this.f1598a.d(view, i2, bundle);
    }

    public void sendAccessibilityEvent(View view, int i2) {
        this.f1598a.sendAccessibilityEvent(view, i2);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.f1598a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
