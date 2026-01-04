package w1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import v1.C0745a;

public final class p extends r {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f7398c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Matrix f7399d;

    public p(ArrayList arrayList, Matrix matrix) {
        this.f7398c = arrayList;
        this.f7399d = matrix;
    }

    public void draw(Matrix matrix, C0745a aVar, int i2, Canvas canvas) {
        Iterator it = this.f7398c.iterator();
        while (it.hasNext()) {
            ((r) it.next()).draw(this.f7399d, aVar, i2, canvas);
        }
    }
}
