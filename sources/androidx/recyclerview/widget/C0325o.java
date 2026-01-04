package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.o  reason: case insensitive filesystem */
public final class C0325o extends RecyclerView.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0326p f3839a;

    public C0325o(C0326p pVar) {
        this.f3839a = pVar;
    }

    public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        boolean z2;
        boolean z3;
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C0326p pVar = this.f3839a;
        int computeVerticalScrollRange = pVar.f3862s.computeVerticalScrollRange();
        int i4 = pVar.f3861r;
        int i5 = computeVerticalScrollRange - i4;
        int i6 = pVar.f3845a;
        if (i5 <= 0 || i4 < i6) {
            z2 = false;
        } else {
            z2 = true;
        }
        pVar.f3863t = z2;
        int computeHorizontalScrollRange = pVar.f3862s.computeHorizontalScrollRange();
        int i7 = pVar.f3860q;
        if (computeHorizontalScrollRange - i7 <= 0 || i7 < i6) {
            z3 = false;
        } else {
            z3 = true;
        }
        pVar.f3864u = z3;
        boolean z4 = pVar.f3863t;
        if (z4 || z3) {
            if (z4) {
                float f2 = (float) i4;
                pVar.f3855l = (int) ((((f2 / 2.0f) + ((float) computeVerticalScrollOffset)) * f2) / ((float) computeVerticalScrollRange));
                pVar.f3854k = Math.min(i4, (i4 * i4) / computeVerticalScrollRange);
            }
            if (pVar.f3864u) {
                float f3 = (float) computeHorizontalScrollOffset;
                float f4 = (float) i7;
                pVar.f3858o = (int) ((((f4 / 2.0f) + f3) * f4) / ((float) computeHorizontalScrollRange));
                pVar.f3857n = Math.min(i7, (i7 * i7) / computeHorizontalScrollRange);
            }
            int i8 = pVar.f3865v;
            if (i8 == 0 || i8 == 1) {
                pVar.d(1);
            }
        } else if (pVar.f3865v != 0) {
            pVar.d(0);
        }
    }
}
