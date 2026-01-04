package androidx.emoji2.text;

import R.g;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import c0.C0361c;

public final class J extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public final Paint.FontMetricsInt f2996a = new Paint.FontMetricsInt();

    /* renamed from: b  reason: collision with root package name */
    public final I f2997b;

    /* renamed from: c  reason: collision with root package name */
    public short f2998c = -1;

    /* renamed from: d  reason: collision with root package name */
    public float f2999d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public TextPaint f3000e;

    public J(I i2) {
        g.b(i2, "rasterizer cannot be null");
        this.f2997b = i2;
    }

    public void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        TextPaint textPaint;
        float f3;
        TextPaint textPaint2 = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i2, i3, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (!(characterStyleArr.length == 1 && characterStyleArr[0] == this)) {
                    TextPaint textPaint3 = this.f3000e;
                    if (textPaint3 == null) {
                        textPaint3 = new TextPaint();
                        this.f3000e = textPaint3;
                    }
                    textPaint2 = textPaint3;
                    textPaint2.set(paint);
                    for (CharacterStyle updateDrawState : characterStyleArr) {
                        updateDrawState.updateDrawState(textPaint2);
                    }
                }
            }
            if (paint instanceof TextPaint) {
                textPaint2 = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint2 = (TextPaint) paint;
        }
        if (textPaint2 == null || textPaint2.bgColor == 0) {
            f3 = f2;
            textPaint = textPaint2;
        } else {
            float f4 = f2 + ((float) this.f2998c);
            float f5 = (float) i4;
            float f6 = (float) i6;
            int color = textPaint2.getColor();
            Paint.Style style = textPaint2.getStyle();
            textPaint2.setColor(textPaint2.bgColor);
            textPaint2.setStyle(Paint.Style.FILL);
            float f7 = f2;
            float f8 = f6;
            f3 = f7;
            textPaint = textPaint2;
            canvas.drawRect(f3, f5, f4, f8, textPaint);
            textPaint.setStyle(style);
            textPaint.setColor(color);
        }
        p.a().getClass();
        float f9 = (float) i5;
        if (textPaint != null) {
            paint = textPaint;
        }
        this.f2997b.draw(canvas, f3, f9, paint);
    }

    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        short s2;
        Paint.FontMetricsInt fontMetricsInt2 = this.f2996a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = ((float) Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent)) * 1.0f;
        I i4 = this.f2997b;
        C0361c b3 = i4.b();
        int a3 = b3.a(14);
        short s3 = 0;
        if (a3 != 0) {
            s2 = b3.f4067b.getShort(a3 + b3.f4066a);
        } else {
            s2 = 0;
        }
        this.f2999d = abs / ((float) s2);
        C0361c b4 = i4.b();
        int a4 = b4.a(14);
        if (a4 != 0) {
            b4.f4067b.getShort(a4 + b4.f4066a);
        }
        C0361c b5 = i4.b();
        int a5 = b5.a(12);
        if (a5 != 0) {
            s3 = b5.f4067b.getShort(a5 + b5.f4066a);
        }
        short s4 = (short) ((int) (((float) s3) * this.f2999d));
        this.f2998c = s4;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s4;
    }
}
