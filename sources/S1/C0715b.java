package s1;

import android.graphics.Typeface;

/* renamed from: s1.b  reason: case insensitive filesystem */
public final class C0715b extends h {

    /* renamed from: a  reason: collision with root package name */
    public final Typeface f6877a;

    /* renamed from: b  reason: collision with root package name */
    public final C0714a f6878b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6879c;

    public C0715b(C0714a aVar, Typeface typeface) {
        this.f6877a = typeface;
        this.f6878b = aVar;
    }

    public void cancel() {
        this.f6879c = true;
    }

    public void onFontRetrievalFailed(int i2) {
        if (!this.f6879c) {
            this.f6878b.apply(this.f6877a);
        }
    }

    public void onFontRetrieved(Typeface typeface, boolean z2) {
        if (!this.f6879c) {
            this.f6878b.apply(typeface);
        }
    }
}
