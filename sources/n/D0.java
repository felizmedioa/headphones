package n;

import android.graphics.Canvas;
import i.m;

public final class D0 extends m {

    /* renamed from: b  reason: collision with root package name */
    public boolean f5949b;

    public void draw(Canvas canvas) {
        if (this.f5949b) {
            super.draw(canvas);
        }
    }

    public void setHotspot(float f2, float f3) {
        if (this.f5949b) {
            super.setHotspot(f2, f3);
        }
    }

    public void setHotspotBounds(int i2, int i3, int i4, int i5) {
        if (this.f5949b) {
            super.setHotspotBounds(i2, i3, i4, i5);
        }
    }

    public final boolean setState(int[] iArr) {
        if (this.f5949b) {
            return this.f5544a.setState(iArr);
        }
        return false;
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        if (this.f5949b) {
            return super.setVisible(z2, z3);
        }
        return false;
    }
}
