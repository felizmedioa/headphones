package P;

import android.graphics.Typeface;

public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f1345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Typeface f1346b;

    public a(p pVar, Typeface typeface) {
        this.f1345a = pVar;
        this.f1346b = typeface;
    }

    public void run() {
        this.f1345a.onTypefaceRetrieved(this.f1346b);
    }
}
