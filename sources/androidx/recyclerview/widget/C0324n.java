package androidx.recyclerview.widget;

import S.C0167x0;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m0.C0519c;

/* renamed from: androidx.recyclerview.widget.n  reason: case insensitive filesystem */
public class C0324n extends V {

    /* renamed from: s  reason: collision with root package name */
    public static TimeInterpolator f3828s;
    public final ArrayList h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f3829i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f3830j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f3831k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f3832l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f3833m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f3834n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f3835o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList f3836p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList f3837q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f3838r = new ArrayList();

    public static void m(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((RecyclerView.o) arrayList.get(size)).f3700a.animate().cancel();
        }
    }

    public void endAnimation(RecyclerView.o oVar) {
        View view = oVar.f3700a;
        view.animate().cancel();
        ArrayList arrayList = this.f3830j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((C0323m) arrayList.get(size)).f3823a == oVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(oVar);
                arrayList.remove(size);
            }
        }
        o(this.f3831k, oVar);
        if (this.h.remove(oVar)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(oVar);
        }
        if (this.f3829i.remove(oVar)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(oVar);
        }
        ArrayList arrayList2 = this.f3834n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            o(arrayList3, oVar);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f3833m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((C0323m) arrayList5.get(size4)).f3823a == oVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(oVar);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.f3832l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(oVar)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(oVar);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f3837q.remove(oVar);
        this.f3835o.remove(oVar);
        this.f3838r.remove(oVar);
        this.f3836p.remove(oVar);
        n();
    }

    public void endAnimations() {
        ArrayList arrayList = this.f3830j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0323m mVar = (C0323m) arrayList.get(size);
            View view = mVar.f3823a.f3700a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(mVar.f3823a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished((RecyclerView.o) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f3829i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.o oVar = (RecyclerView.o) arrayList3.get(size3);
            oVar.f3700a.setAlpha(1.0f);
            dispatchAddFinished(oVar);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f3831k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0322l lVar = (C0322l) arrayList4.get(size4);
            RecyclerView.o oVar2 = lVar.f3817a;
            if (oVar2 != null) {
                p(lVar, oVar2);
            }
            RecyclerView.o oVar3 = lVar.f3818b;
            if (oVar3 != null) {
                p(lVar, oVar3);
            }
        }
        arrayList4.clear();
        if (h()) {
            ArrayList arrayList5 = this.f3833m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C0323m mVar2 = (C0323m) arrayList6.get(size6);
                    View view2 = mVar2.f3823a.f3700a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(mVar2.f3823a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f3832l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.o oVar4 = (RecyclerView.o) arrayList8.get(size8);
                    oVar4.f3700a.setAlpha(1.0f);
                    dispatchAddFinished(oVar4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f3834n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0322l lVar2 = (C0322l) arrayList10.get(size10);
                    RecyclerView.o oVar5 = lVar2.f3817a;
                    if (oVar5 != null) {
                        p(lVar2, oVar5);
                    }
                    RecyclerView.o oVar6 = lVar2.f3818b;
                    if (oVar6 != null) {
                        p(lVar2, oVar6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            m(this.f3837q);
            m(this.f3836p);
            m(this.f3835o);
            m(this.f3838r);
            dispatchAnimationsFinished();
        }
    }

    public final boolean g(RecyclerView.o oVar, List list) {
        if (!list.isEmpty() || f(oVar)) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (!this.f3829i.isEmpty() || !this.f3831k.isEmpty() || !this.f3830j.isEmpty() || !this.h.isEmpty() || !this.f3836p.isEmpty() || !this.f3837q.isEmpty() || !this.f3835o.isEmpty() || !this.f3838r.isEmpty() || !this.f3833m.isEmpty() || !this.f3832l.isEmpty() || !this.f3834n.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void i(RecyclerView.o oVar) {
        q(oVar);
        oVar.f3700a.setAlpha(0.0f);
        this.f3829i.add(oVar);
    }

    /* JADX WARNING: type inference failed for: r10v3, types: [androidx.recyclerview.widget.l, java.lang.Object] */
    public final boolean j(RecyclerView.o oVar, RecyclerView.o oVar2, int i2, int i3, int i4, int i5) {
        if (oVar == oVar2) {
            return k(oVar, i2, i3, i4, i5);
        }
        RecyclerView.o oVar3 = oVar;
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        int i9 = i5;
        View view = oVar3.f3700a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        q(oVar3);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        q(oVar2);
        View view2 = oVar2.f3700a;
        view2.setTranslationX((float) (-((int) (((float) (i8 - i6)) - translationX))));
        view2.setTranslationY((float) (-((int) (((float) (i9 - i7)) - translationY))));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f3831k;
        ? obj = new Object();
        obj.f3817a = oVar3;
        obj.f3818b = oVar2;
        obj.f3819c = i6;
        obj.f3820d = i7;
        obj.f3821e = i8;
        obj.f3822f = i9;
        arrayList.add(obj);
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object, androidx.recyclerview.widget.m] */
    public final boolean k(RecyclerView.o oVar, int i2, int i3, int i4, int i5) {
        View view = oVar.f3700a;
        int translationX = i2 + ((int) view.getTranslationX());
        int translationY = i3 + ((int) view.getTranslationY());
        q(oVar);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            dispatchMoveFinished(oVar);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX((float) (-i6));
        }
        if (i7 != 0) {
            view.setTranslationY((float) (-i7));
        }
        ArrayList arrayList = this.f3830j;
        ? obj = new Object();
        obj.f3823a = oVar;
        obj.f3824b = translationX;
        obj.f3825c = translationY;
        obj.f3826d = i4;
        obj.f3827e = i5;
        arrayList.add(obj);
        return true;
    }

    public final void l(RecyclerView.o oVar) {
        q(oVar);
        this.h.add(oVar);
    }

    public final void n() {
        if (!h()) {
            dispatchAnimationsFinished();
        }
    }

    public final void o(ArrayList arrayList, RecyclerView.o oVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0322l lVar = (C0322l) arrayList.get(size);
            if (p(lVar, oVar) && lVar.f3817a == null && lVar.f3818b == null) {
                arrayList.remove(lVar);
            }
        }
    }

    public final boolean p(C0322l lVar, RecyclerView.o oVar) {
        boolean z2 = false;
        if (lVar.f3818b == oVar) {
            lVar.f3818b = null;
        } else if (lVar.f3817a != oVar) {
            return false;
        } else {
            lVar.f3817a = null;
            z2 = true;
        }
        oVar.f3700a.setAlpha(1.0f);
        View view = oVar.f3700a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        dispatchChangeFinished(oVar, z2);
        return true;
    }

    public final void q(RecyclerView.o oVar) {
        if (f3828s == null) {
            f3828s = new ValueAnimator().getInterpolator();
        }
        oVar.f3700a.animate().setInterpolator(f3828s);
        endAnimation(oVar);
    }

    public void runPendingAnimations() {
        long j2;
        long j3;
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.f3830j;
        boolean isEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.f3831k;
        boolean isEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.f3829i;
        boolean isEmpty4 = arrayList4.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                RecyclerView.o oVar = (RecyclerView.o) it.next();
                View view = oVar.f3700a;
                ViewPropertyAnimator animate = view.animate();
                this.f3837q.add(oVar);
                animate.setDuration(this.f3633d).alpha(0.0f).setListener(new C0317g(view, animate, this, oVar)).start();
            }
            arrayList.clear();
            if (!isEmpty2) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(arrayList2);
                this.f3833m.add(arrayList5);
                arrayList2.clear();
                C0315e eVar = new C0315e(this, arrayList5);
                if (!isEmpty) {
                    C0167x0.postOnAnimationDelayed(((C0323m) arrayList5.get(0)).f3823a.f3700a, eVar, this.f3633d);
                } else {
                    eVar.run();
                }
            }
            if (!isEmpty3) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList3);
                this.f3834n.add(arrayList6);
                arrayList3.clear();
                C0519c cVar = new C0519c(this, arrayList6);
                if (!isEmpty) {
                    C0167x0.postOnAnimationDelayed(((C0322l) arrayList6.get(0)).f3817a.f3700a, cVar, this.f3633d);
                } else {
                    cVar.run();
                }
            }
            if (!isEmpty4) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.f3832l.add(arrayList7);
                arrayList4.clear();
                C0316f fVar = new C0316f(this, arrayList7);
                if (!isEmpty || !isEmpty2 || !isEmpty3) {
                    long j4 = 0;
                    if (!isEmpty) {
                        j2 = this.f3633d;
                    } else {
                        j2 = 0;
                    }
                    if (!isEmpty2) {
                        j3 = this.f3634e;
                    } else {
                        j3 = 0;
                    }
                    if (!isEmpty3) {
                        j4 = this.f3635f;
                    }
                    C0167x0.postOnAnimationDelayed(((RecyclerView.o) arrayList7.get(0)).f3700a, fVar, Math.max(j3, j4) + j2);
                    return;
                }
                fVar.run();
            }
        }
    }
}
