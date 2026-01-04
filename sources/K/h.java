package K;

import J.o;
import P.p;
import android.graphics.Typeface;

public class h extends p {

    /* renamed from: a  reason: collision with root package name */
    public final o f1203a;

    public h(o oVar) {
        this.f1203a = oVar;
    }

    public void onTypefaceRequestFailed(int i2) {
        o oVar = this.f1203a;
        if (oVar != null) {
            oVar.onFontRetrievalFailed(i2);
        }
    }

    public void onTypefaceRetrieved(Typeface typeface) {
        o oVar = this.f1203a;
        if (oVar != null) {
            oVar.onFontRetrieved(typeface);
        }
    }
}
