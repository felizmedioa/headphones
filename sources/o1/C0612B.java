package o1;

import android.graphics.Typeface;
import f1.C0419f;
import s1.h;

/* renamed from: o1.B  reason: case insensitive filesystem */
public final class C0612B extends h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f6379a;

    public C0612B(D d3) {
        this.f6379a = d3;
    }

    public void onFontRetrievalFailed(int i2) {
        D d3 = this.f6379a;
        d3.f6383d = true;
        C c3 = (C) d3.f6384e.get();
        if (c3 != null) {
            ((C0419f) c3).onTextSizeChange();
        }
    }

    public void onFontRetrieved(Typeface typeface, boolean z2) {
        if (!z2) {
            D d3 = this.f6379a;
            d3.f6383d = true;
            C c3 = (C) d3.f6384e.get();
            if (c3 != null) {
                ((C0419f) c3).onTextSizeChange();
            }
        }
    }
}
