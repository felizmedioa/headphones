package r;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import androidx.cardview.widget.CardView;

/* renamed from: r.b  reason: case insensitive filesystem */
public final class C0689b implements C0691d {
    public static C0692e a(C0690c cVar) {
        return (C0692e) ((C0688a) cVar).f6715a;
    }

    public void initialize(C0690c cVar, Context context, ColorStateList colorStateList, float f2, float f3, float f4) {
        C0688a aVar = (C0688a) cVar;
        aVar.setCardBackground(new C0692e(f2, colorStateList));
        CardView cardView = aVar.f6716b;
        cardView.setClipToOutline(true);
        cardView.setElevation(f3);
        setMaxElevation(aVar, f4);
    }

    public void onCompatPaddingChanged(C0690c cVar) {
        setMaxElevation(cVar, a(cVar).f6721e);
    }

    public void onPreventCornerOverlapChanged(C0690c cVar) {
        setMaxElevation(cVar, a(cVar).f6721e);
    }

    public void setBackgroundColor(C0690c cVar, ColorStateList colorStateList) {
        a(cVar).setColor(colorStateList);
    }

    public void setElevation(C0690c cVar, float f2) {
        ((C0688a) cVar).f6716b.setElevation(f2);
    }

    public void setMaxElevation(C0690c cVar, float f2) {
        C0692e a3 = a(cVar);
        C0688a aVar = (C0688a) cVar;
        boolean useCompatPadding = aVar.f6716b.getUseCompatPadding();
        boolean preventCornerOverlap = aVar.f6716b.getPreventCornerOverlap();
        if (!(f2 == a3.f6721e && a3.f6722f == useCompatPadding && a3.f6723g == preventCornerOverlap)) {
            a3.f6721e = f2;
            a3.f6722f = useCompatPadding;
            a3.f6723g = preventCornerOverlap;
            a3.b((Rect) null);
            a3.invalidateSelf();
        }
        updatePadding(cVar);
    }

    public void setRadius(C0690c cVar, float f2) {
        C0692e a3 = a(cVar);
        if (f2 != a3.f6717a) {
            a3.f6717a = f2;
            a3.b((Rect) null);
            a3.invalidateSelf();
        }
    }

    public void updatePadding(C0690c cVar) {
        C0688a aVar = (C0688a) cVar;
        if (!aVar.f6716b.getUseCompatPadding()) {
            aVar.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float f2 = a(cVar).f6721e;
        float f3 = a(cVar).f6717a;
        CardView cardView = aVar.f6716b;
        int ceil = (int) Math.ceil((double) C0693f.a(f2, f3, cardView.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil((double) C0693f.b(f2, f3, cardView.getPreventCornerOverlap()));
        aVar.setShadowPadding(ceil, ceil2, ceil, ceil2);
    }

    public void initStatic() {
    }
}
