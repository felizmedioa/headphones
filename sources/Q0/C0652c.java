package q0;

import android.graphics.PointF;
import android.util.Property;

/* renamed from: q0.c  reason: case insensitive filesystem */
public final class C0652c extends Property {
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        C0659j jVar = (C0659j) obj;
        return null;
    }

    public void set(C0659j jVar, PointF pointF) {
        jVar.getClass();
        jVar.f6650c = Math.round(pointF.x);
        int round = Math.round(pointF.y);
        jVar.f6651d = round;
        int i2 = jVar.f6654g + 1;
        jVar.f6654g = i2;
        if (jVar.f6653f == i2) {
            W.a(jVar.f6652e, jVar.f6648a, jVar.f6649b, jVar.f6650c, round);
            jVar.f6653f = 0;
            jVar.f6654g = 0;
        }
    }
}
