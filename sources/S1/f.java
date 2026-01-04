package s1;

import J.o;
import J.r;
import V0.a;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import com.bumptech.glide.d;

public class f {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f6886a;

    /* renamed from: b  reason: collision with root package name */
    public final String f6887b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6888c;

    /* renamed from: d  reason: collision with root package name */
    public final int f6889d;

    /* renamed from: e  reason: collision with root package name */
    public final float f6890e;

    /* renamed from: f  reason: collision with root package name */
    public final float f6891f;

    /* renamed from: g  reason: collision with root package name */
    public final float f6892g;
    public final boolean h;

    /* renamed from: i  reason: collision with root package name */
    public final float f6893i;

    /* renamed from: j  reason: collision with root package name */
    public ColorStateList f6894j;

    /* renamed from: k  reason: collision with root package name */
    public float f6895k;

    /* renamed from: l  reason: collision with root package name */
    public final int f6896l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6897m = false;

    /* renamed from: n  reason: collision with root package name */
    public Typeface f6898n;

    public f(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, a.f1774K);
        setTextSize(obtainStyledAttributes.getDimension(0, 0.0f));
        setTextColor(d.s(context, obtainStyledAttributes, 3));
        d.s(context, obtainStyledAttributes, 4);
        d.s(context, obtainStyledAttributes, 5);
        this.f6888c = obtainStyledAttributes.getInt(2, 0);
        this.f6889d = obtainStyledAttributes.getInt(1, 1);
        int i3 = !obtainStyledAttributes.hasValue(12) ? 10 : 12;
        this.f6896l = obtainStyledAttributes.getResourceId(i3, 0);
        this.f6887b = obtainStyledAttributes.getString(i3);
        obtainStyledAttributes.getBoolean(14, false);
        this.f6886a = d.s(context, obtainStyledAttributes, 6);
        this.f6890e = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f6891f = obtainStyledAttributes.getFloat(8, 0.0f);
        this.f6892g = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i2, a.f1764A);
        this.h = obtainStyledAttributes2.hasValue(0);
        this.f6893i = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f6898n;
        int i2 = this.f6888c;
        if (typeface == null && (str = this.f6887b) != null) {
            this.f6898n = Typeface.create(str, i2);
        }
        if (this.f6898n == null) {
            int i3 = this.f6889d;
            if (i3 == 1) {
                this.f6898n = Typeface.SANS_SERIF;
            } else if (i3 == 2) {
                this.f6898n = Typeface.SERIF;
            } else if (i3 != 3) {
                this.f6898n = Typeface.DEFAULT;
            } else {
                this.f6898n = Typeface.MONOSPACE;
            }
            this.f6898n = Typeface.create(this.f6898n, i2);
        }
    }

    public final Typeface b(Context context) {
        if (this.f6897m) {
            return this.f6898n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface b3 = r.b(context, this.f6896l);
                this.f6898n = b3;
                if (b3 != null) {
                    this.f6898n = Typeface.create(b3, this.f6888c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e2) {
                Log.d("TextAppearance", "Error loading font " + this.f6887b, e2);
            }
        }
        a();
        this.f6897m = true;
        return this.f6898n;
    }

    public final boolean c(Context context) {
        if (g.f6899a) {
            return true;
        }
        Typeface typeface = null;
        int i2 = this.f6896l;
        if (i2 != 0) {
            ThreadLocal threadLocal = r.f1163a;
            if (!context.isRestricted()) {
                typeface = r.c(context, i2, new TypedValue(), 0, (o) null, (Handler) null, false, true);
            }
        }
        if (typeface != null) {
            return true;
        }
        return false;
    }

    public void getFontAsync(Context context, h hVar) {
        if (c(context)) {
            b(context);
        } else {
            a();
        }
        int i2 = this.f6896l;
        if (i2 == 0) {
            this.f6897m = true;
        }
        if (this.f6897m) {
            hVar.onFontRetrieved(this.f6898n, true);
            return;
        }
        try {
            r.getFont(context, i2, new C0717d(this, hVar), (Handler) null);
        } catch (Resources.NotFoundException unused) {
            this.f6897m = true;
            hVar.onFontRetrievalFailed(1);
        } catch (Exception e2) {
            Log.d("TextAppearance", "Error loading font " + this.f6887b, e2);
            this.f6897m = true;
            hVar.onFontRetrievalFailed(-3);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f6894j = colorStateList;
    }

    public void setTextSize(float f2) {
        this.f6895k = f2;
    }

    public void updateDrawState(Context context, TextPaint textPaint, h hVar) {
        int i2;
        int i3;
        updateMeasureState(context, textPaint, hVar);
        ColorStateList colorStateList = this.f6894j;
        if (colorStateList != null) {
            i2 = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i2 = -16777216;
        }
        textPaint.setColor(i2);
        ColorStateList colorStateList2 = this.f6886a;
        if (colorStateList2 != null) {
            i3 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            i3 = 0;
        }
        textPaint.setShadowLayer(this.f6892g, this.f6890e, this.f6891f, i3);
    }

    public void updateMeasureState(Context context, TextPaint textPaint, h hVar) {
        if (c(context)) {
            updateTextPaintMeasureState(context, textPaint, b(context));
        } else {
            getFontAsync(context, textPaint, hVar);
        }
    }

    public void updateTextPaintMeasureState(Context context, TextPaint textPaint, Typeface typeface) {
        boolean z2;
        float f2;
        Typeface C2 = H.C(context.getResources().getConfiguration(), typeface);
        if (C2 != null) {
            typeface = C2;
        }
        textPaint.setTypeface(typeface);
        int i2 = (~typeface.getStyle()) & this.f6888c;
        if ((i2 & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        textPaint.setFakeBoldText(z2);
        if ((i2 & 2) != 0) {
            f2 = -0.25f;
        } else {
            f2 = 0.0f;
        }
        textPaint.setTextSkewX(f2);
        textPaint.setTextSize(this.f6895k);
        if (this.h) {
            textPaint.setLetterSpacing(this.f6893i);
        }
    }

    public void getFontAsync(Context context, TextPaint textPaint, h hVar) {
        a();
        updateTextPaintMeasureState(context, textPaint, this.f6898n);
        getFontAsync(context, new C0718e(this, context, textPaint, hVar));
    }
}
