package T;

import android.view.accessibility.AccessibilityNodeInfo;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final AccessibilityNodeInfo.CollectionItemInfo f1715a;

    public m(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
        this.f1715a = collectionItemInfo;
    }

    public static m a(boolean z2, int i2, int i3, int i4, int i5) {
        return new m(AccessibilityNodeInfo.CollectionItemInfo.obtain(i2, i3, i4, i5, false, z2));
    }
}
