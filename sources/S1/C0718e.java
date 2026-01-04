package s1;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* renamed from: s1.e  reason: case insensitive filesystem */
public final class C0718e extends h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f6882a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextPaint f6883b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f6884c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f f6885d;

    public C0718e(f fVar, Context context, TextPaint textPaint, h hVar) {
        this.f6885d = fVar;
        this.f6882a = context;
        this.f6883b = textPaint;
        this.f6884c = hVar;
    }

    public void onFontRetrievalFailed(int i2) {
        this.f6884c.onFontRetrievalFailed(i2);
    }

    public void onFontRetrieved(Typeface typeface, boolean z2) {
        this.f6885d.updateTextPaintMeasureState(this.f6882a, this.f6883b, typeface);
        this.f6884c.onFontRetrieved(typeface, z2);
    }
}
