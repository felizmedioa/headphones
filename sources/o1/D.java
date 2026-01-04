package o1;

import android.content.Context;
import android.text.TextPaint;
import f1.C0419f;
import java.lang.ref.WeakReference;
import s1.f;

public class D {

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f6380a = new TextPaint(1);

    /* renamed from: b  reason: collision with root package name */
    public final C0612B f6381b = new C0612B(this);

    /* renamed from: c  reason: collision with root package name */
    public float f6382c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6383d = true;

    /* renamed from: e  reason: collision with root package name */
    public WeakReference f6384e = new WeakReference((Object) null);

    /* renamed from: f  reason: collision with root package name */
    public f f6385f;

    public D(C c3) {
        setDelegate(c3);
    }

    public final float a(String str) {
        float f2;
        if (!this.f6383d) {
            return this.f6382c;
        }
        TextPaint textPaint = this.f6380a;
        if (str == null) {
            f2 = 0.0f;
        } else {
            f2 = textPaint.measureText(str, 0, str.length());
        }
        this.f6382c = f2;
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f6383d = false;
        return this.f6382c;
    }

    public void setDelegate(C c3) {
        this.f6384e = new WeakReference(c3);
    }

    public void setTextAppearance(f fVar, Context context) {
        if (this.f6385f != fVar) {
            this.f6385f = fVar;
            if (fVar != null) {
                TextPaint textPaint = this.f6380a;
                C0612B b3 = this.f6381b;
                fVar.updateMeasureState(context, textPaint, b3);
                C c3 = (C) this.f6384e.get();
                if (c3 != null) {
                    textPaint.drawableState = c3.getState();
                }
                fVar.updateDrawState(context, textPaint, b3);
                this.f6383d = true;
            }
            C c4 = (C) this.f6384e.get();
            if (c4 != null) {
                C0419f fVar2 = (C0419f) c4;
                fVar2.onTextSizeChange();
                fVar2.onStateChange(c4.getState());
            }
        }
    }

    public void setTextSizeDirty(boolean z2) {
        this.f6383d = z2;
    }

    public void setTextWidthDirty(boolean z2) {
        this.f6383d = z2;
    }

    public void updateTextPaintDrawState(Context context) {
        this.f6385f.updateDrawState(context, this.f6380a, this.f6381b);
    }
}
