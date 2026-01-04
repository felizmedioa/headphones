package b0;

import S.C0167x0;
import T.h;
import T.p;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.reflect.Method;

/* renamed from: b0.b  reason: case insensitive filesystem */
public final class C0340b extends p {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0341c f3955b;

    public C0340b(C0341c cVar) {
        this.f3955b = cVar;
    }

    public final h a(int i2) {
        return new h(AccessibilityNodeInfo.obtain(this.f3955b.j(i2).f1698a));
    }

    public final h b(int i2) {
        int i3;
        C0341c cVar = this.f3955b;
        if (i2 == 2) {
            i3 = cVar.f3965k;
        } else {
            i3 = cVar.f3966l;
        }
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i3);
    }

    public final boolean c(int i2, int i3, Bundle bundle) {
        int i4;
        C0341c cVar = this.f3955b;
        View view = cVar.f3963i;
        if (i2 == -1) {
            Method method = C0167x0.f1675a;
            return view.performAccessibilityAction(i3, bundle);
        } else if (i3 == 1) {
            return cVar.o(i2);
        } else {
            if (i3 == 2) {
                return cVar.e(i2);
            }
            if (i3 == 64) {
                AccessibilityManager accessibilityManager = cVar.h;
                if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i4 = cVar.f3965k) == i2) {
                    return false;
                }
                if (i4 != Integer.MIN_VALUE) {
                    cVar.f3965k = Integer.MIN_VALUE;
                    cVar.f3963i.invalidate();
                    cVar.p(i4, 65536);
                }
                cVar.f3965k = i2;
                view.invalidate();
                cVar.p(i2, 32768);
                return true;
            } else if (i3 != 128) {
                return cVar.k(i2, i3);
            } else {
                if (cVar.f3965k != i2) {
                    return false;
                }
                cVar.f3965k = Integer.MIN_VALUE;
                view.invalidate();
                cVar.p(i2, 65536);
                return true;
            }
        }
    }
}
