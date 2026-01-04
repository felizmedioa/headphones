package q0;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;

/* renamed from: q0.f  reason: case insensitive filesystem */
public final class C0655f extends Property {
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        View view = (View) obj;
        return null;
    }

    public void set(View view, PointF pointF) {
        int round = Math.round(pointF.x);
        int round2 = Math.round(pointF.y);
        W.a(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
    }
}
