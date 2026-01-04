package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public abstract class V extends RecyclerView.d {

    /* renamed from: g  reason: collision with root package name */
    public boolean f3762g = true;

    public final boolean a(RecyclerView.o oVar, RecyclerView.d.a aVar, RecyclerView.d.a aVar2) {
        int i2;
        int i3;
        if (aVar == null || ((i2 = aVar.f3636a) == (i3 = aVar2.f3636a) && aVar.f3637b == aVar2.f3637b)) {
            i(oVar);
            return true;
        }
        return k(oVar, i2, aVar.f3637b, i3, aVar2.f3637b);
    }

    public final boolean b(RecyclerView.o oVar, RecyclerView.o oVar2, RecyclerView.d.a aVar, RecyclerView.d.a aVar2) {
        int i2;
        int i3;
        int i4 = aVar.f3636a;
        int i5 = aVar.f3637b;
        if (oVar2.n()) {
            int i6 = aVar.f3636a;
            i3 = aVar.f3637b;
            i2 = i6;
        } else {
            i2 = aVar2.f3636a;
            i3 = aVar2.f3637b;
        }
        return j(oVar, oVar2, i4, i5, i2, i3);
    }

    public final boolean c(RecyclerView.o oVar, RecyclerView.d.a aVar, RecyclerView.d.a aVar2) {
        int i2;
        int i3;
        int i4 = aVar.f3636a;
        int i5 = aVar.f3637b;
        View view = oVar.f3700a;
        if (aVar2 == null) {
            i2 = view.getLeft();
        } else {
            i2 = aVar2.f3636a;
        }
        int i6 = i2;
        if (aVar2 == null) {
            i3 = view.getTop();
        } else {
            i3 = aVar2.f3637b;
        }
        int i7 = i3;
        if (oVar.h() || (i4 == i6 && i5 == i7)) {
            l(oVar);
            return true;
        }
        view.layout(i6, i7, view.getWidth() + i6, view.getHeight() + i7);
        return k(oVar, i4, i5, i6, i7);
    }

    public final boolean d(RecyclerView.o oVar, RecyclerView.d.a aVar, RecyclerView.d.a aVar2) {
        int i2 = aVar.f3636a;
        int i3 = aVar2.f3636a;
        if (i2 == i3 && aVar.f3637b == aVar2.f3637b) {
            dispatchMoveFinished(oVar);
            return false;
        }
        return k(oVar, i2, aVar.f3637b, i3, aVar2.f3637b);
    }

    public final void dispatchAddFinished(RecyclerView.o oVar) {
        onAddFinished(oVar);
        dispatchAnimationFinished(oVar);
    }

    public final void dispatchAddStarting(RecyclerView.o oVar) {
        onAddStarting(oVar);
    }

    public final void dispatchChangeFinished(RecyclerView.o oVar, boolean z2) {
        onChangeFinished(oVar, z2);
        dispatchAnimationFinished(oVar);
    }

    public final void dispatchChangeStarting(RecyclerView.o oVar, boolean z2) {
        onChangeStarting(oVar, z2);
    }

    public final void dispatchMoveFinished(RecyclerView.o oVar) {
        onMoveFinished(oVar);
        dispatchAnimationFinished(oVar);
    }

    public final void dispatchMoveStarting(RecyclerView.o oVar) {
        onMoveStarting(oVar);
    }

    public final void dispatchRemoveFinished(RecyclerView.o oVar) {
        onRemoveFinished(oVar);
        dispatchAnimationFinished(oVar);
    }

    public final void dispatchRemoveStarting(RecyclerView.o oVar) {
        onRemoveStarting(oVar);
    }

    public final boolean f(RecyclerView.o oVar) {
        if (!this.f3762g || oVar.f()) {
            return true;
        }
        return false;
    }

    public abstract void i(RecyclerView.o oVar);

    public abstract boolean j(RecyclerView.o oVar, RecyclerView.o oVar2, int i2, int i3, int i4, int i5);

    public abstract boolean k(RecyclerView.o oVar, int i2, int i3, int i4, int i5);

    public abstract void l(RecyclerView.o oVar);

    public void onAddFinished(RecyclerView.o oVar) {
    }

    public void onAddStarting(RecyclerView.o oVar) {
    }

    public void onChangeFinished(RecyclerView.o oVar, boolean z2) {
    }

    public void onChangeStarting(RecyclerView.o oVar, boolean z2) {
    }

    public void onMoveFinished(RecyclerView.o oVar) {
    }

    public void onMoveStarting(RecyclerView.o oVar) {
    }

    public void onRemoveFinished(RecyclerView.o oVar) {
    }

    public void onRemoveStarting(RecyclerView.o oVar) {
    }

    public void setSupportsChangeAnimations(boolean z2) {
        this.f3762g = z2;
    }
}
