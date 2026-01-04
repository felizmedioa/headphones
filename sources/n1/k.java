package n1;

import android.graphics.drawable.Drawable;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import v1.C0746b;

public final class k implements C0746b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton f6302a;

    public k(FloatingActionButton floatingActionButton) {
        this.f6302a = floatingActionButton;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null) {
            k.super.setBackgroundDrawable(drawable);
        }
    }

    public void setShadowPadding(int i2, int i3, int i4, int i5) {
        FloatingActionButton floatingActionButton = this.f6302a;
        floatingActionButton.f4678l.set(i2, i3, i4, i5);
        int i6 = floatingActionButton.f4675i;
        floatingActionButton.setPadding(i2 + i6, i3 + i6, i4 + i6, i5 + i6);
    }
}
