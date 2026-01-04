package q0;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;

/* renamed from: q0.e  reason: case insensitive filesystem */
public final class C0654e extends Property {
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        View view = (View) obj;
        return null;
    }

    public void set(View view, PointF pointF) {
        W.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
    }
}
