package A1;

import android.graphics.Canvas;
import android.graphics.Region;
import android.os.Build;

/* renamed from: A1.j  reason: case insensitive filesystem */
public final class C0025j extends C0026k {
    public final void f(Canvas canvas) {
        if (this.f152y.f150v.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.f152y.f150v);
        } else {
            canvas.clipRect(this.f152y.f150v, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }
}
