package o1;

import S.C0123b;
import T.h;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* renamed from: o1.d  reason: case insensitive filesystem */
public final class C0616d extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f6406d;

    public C0616d(CheckableImageButton checkableImageButton) {
        this.f6406d = checkableImageButton;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f6406d.f4695d);
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        CheckableImageButton checkableImageButton = this.f6406d;
        hVar.setCheckable(checkableImageButton.f4696e);
        hVar.setChecked(checkableImageButton.f4695d);
    }
}
