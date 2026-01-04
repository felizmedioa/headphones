package s1;

import J.o;
import android.graphics.Typeface;

/* renamed from: s1.d  reason: case insensitive filesystem */
public final class C0717d extends o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f6880a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f6881b;

    public C0717d(f fVar, h hVar) {
        this.f6881b = fVar;
        this.f6880a = hVar;
    }

    public void onFontRetrievalFailed(int i2) {
        this.f6881b.f6897m = true;
        this.f6880a.onFontRetrievalFailed(i2);
    }

    public void onFontRetrieved(Typeface typeface) {
        f fVar = this.f6881b;
        fVar.f6898n = Typeface.create(typeface, fVar.f6888c);
        fVar.f6897m = true;
        this.f6880a.onFontRetrieved(fVar.f6898n, false);
    }
}
