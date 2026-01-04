package u0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

public final class s extends RecyclerView {

    /* renamed from: B0  reason: collision with root package name */
    public final /* synthetic */ m f7044B0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(m mVar, Context context) {
        super(context);
        this.f7044B0 = mVar;
    }

    public final CharSequence getAccessibilityClassName() {
        this.f7044B0.f7035t.getClass();
        return super.getAccessibilityClassName();
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        m mVar = this.f7044B0;
        accessibilityEvent.setFromIndex(mVar.f7020d);
        accessibilityEvent.setToIndex(mVar.f7020d);
        mVar.f7035t.onRvInitializeAccessibilityEvent(accessibilityEvent);
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f7044B0.f7033r || !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f7044B0.f7033r || !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
