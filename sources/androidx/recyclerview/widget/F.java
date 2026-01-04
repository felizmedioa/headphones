package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import m0.C0517a;

public final class F implements C0311a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3511a;

    public F(RecyclerView recyclerView) {
        this.f3511a = recyclerView;
    }

    public final void a(C0517a aVar) {
        int i2 = aVar.f5882a;
        RecyclerView recyclerView = this.f3511a;
        if (i2 == 1) {
            recyclerView.f3605m.onItemsAdded(recyclerView, aVar.f5883b, aVar.f5885d);
        } else if (i2 == 2) {
            recyclerView.f3605m.onItemsRemoved(recyclerView, aVar.f5883b, aVar.f5885d);
        } else if (i2 == 4) {
            recyclerView.f3605m.onItemsUpdated(recyclerView, aVar.f5883b, aVar.f5885d, aVar.f5884c);
        } else if (i2 == 8) {
            recyclerView.f3605m.onItemsMoved(recyclerView, aVar.f5883b, aVar.f5885d, 1);
        }
    }

    public final RecyclerView.o b(int i2) {
        RecyclerView recyclerView = this.f3511a;
        int g2 = recyclerView.f3590e.g();
        int i3 = 0;
        RecyclerView.o oVar = null;
        while (true) {
            if (i3 >= g2) {
                break;
            }
            RecyclerView.o G2 = RecyclerView.G(recyclerView.f3590e.f(i3));
            if (G2 != null && !G2.h() && G2.f3702c == i2) {
                if (!recyclerView.f3590e.f3788c.contains(G2.f3700a)) {
                    oVar = G2;
                    break;
                }
                oVar = G2;
            }
            i3++;
        }
        if (oVar != null) {
            if (recyclerView.f3590e.f3788c.contains(oVar.f3700a)) {
                return null;
            }
            return oVar;
        }
        return null;
    }

    public void markViewHoldersUpdated(int i2, int i3, Object obj) {
        int i4;
        int i5;
        RecyclerView recyclerView = this.f3511a;
        int g2 = recyclerView.f3590e.g();
        int i6 = i3 + i2;
        for (int i7 = 0; i7 < g2; i7++) {
            View f2 = recyclerView.f3590e.f(i7);
            RecyclerView.o G2 = RecyclerView.G(f2);
            if (G2 != null && !G2.n() && (i5 = G2.f3702c) >= i2 && i5 < i6) {
                G2.a(2);
                if (obj == null) {
                    G2.a(1024);
                } else if ((1024 & G2.f3708j) == 0) {
                    if (G2.f3709k == null) {
                        ArrayList arrayList = new ArrayList();
                        G2.f3709k = arrayList;
                        G2.f3710l = Collections.unmodifiableList(arrayList);
                    }
                    G2.f3709k.add(obj);
                }
                ((RecyclerView.g) f2.getLayoutParams()).f3659c = true;
            }
        }
        RecyclerView.k kVar = recyclerView.f3584b;
        ArrayList arrayList2 = kVar.f3665c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            RecyclerView.o oVar = (RecyclerView.o) arrayList2.get(size);
            if (oVar != null && (i4 = oVar.f3702c) >= i2 && i4 < i6) {
                oVar.a(2);
                kVar.e(size);
            }
        }
        recyclerView.f3600j0 = true;
    }

    public void offsetPositionsForAdd(int i2, int i3) {
        RecyclerView recyclerView = this.f3511a;
        int g2 = recyclerView.f3590e.g();
        for (int i4 = 0; i4 < g2; i4++) {
            RecyclerView.o G2 = RecyclerView.G(recyclerView.f3590e.f(i4));
            if (G2 != null && !G2.n() && G2.f3702c >= i2) {
                G2.l(i3, false);
                recyclerView.f3593f0.f3691g = true;
            }
        }
        ArrayList arrayList = recyclerView.f3584b.f3665c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView.o oVar = (RecyclerView.o) arrayList.get(i5);
            if (oVar != null && oVar.f3702c >= i2) {
                oVar.l(i3, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f3598i0 = true;
    }

    public void offsetPositionsForMove(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        RecyclerView recyclerView = this.f3511a;
        int g2 = recyclerView.f3590e.g();
        int i11 = -1;
        if (i2 < i3) {
            i6 = i2;
            i5 = i3;
            i4 = -1;
        } else {
            i5 = i2;
            i6 = i3;
            i4 = 1;
        }
        for (int i12 = 0; i12 < g2; i12++) {
            RecyclerView.o G2 = RecyclerView.G(recyclerView.f3590e.f(i12));
            if (G2 != null && (i10 = G2.f3702c) >= i6 && i10 <= i5) {
                if (i10 == i2) {
                    G2.l(i3 - i2, false);
                } else {
                    G2.l(i4, false);
                }
                recyclerView.f3593f0.f3691g = true;
            }
        }
        RecyclerView.k kVar = recyclerView.f3584b;
        kVar.getClass();
        if (i2 < i3) {
            i8 = i2;
            i7 = i3;
        } else {
            i7 = i2;
            i8 = i3;
            i11 = 1;
        }
        ArrayList arrayList = kVar.f3665c;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.o oVar = (RecyclerView.o) arrayList.get(i13);
            if (oVar != null && (i9 = oVar.f3702c) >= i8 && i9 <= i7) {
                if (i9 == i2) {
                    oVar.l(i3 - i2, false);
                } else {
                    oVar.l(i11, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f3598i0 = true;
    }

    public void offsetPositionsForRemovingInvisible(int i2, int i3) {
        RecyclerView recyclerView = this.f3511a;
        recyclerView.N(i2, i3, true);
        recyclerView.f3598i0 = true;
        recyclerView.f3593f0.f3688d += i3;
    }

    public void offsetPositionsForRemovingLaidOutOrNewView(int i2, int i3) {
        RecyclerView recyclerView = this.f3511a;
        recyclerView.N(i2, i3, false);
        recyclerView.f3598i0 = true;
    }

    public void onDispatchFirstPass(C0517a aVar) {
        a(aVar);
    }

    public void onDispatchSecondPass(C0517a aVar) {
        a(aVar);
    }
}
