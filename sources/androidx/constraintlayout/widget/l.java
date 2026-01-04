package androidx.constraintlayout.widget;

import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import z.C0822f;
import z.g;

public class l extends View {

    /* renamed from: a  reason: collision with root package name */
    public int f2879a = -1;

    /* renamed from: b  reason: collision with root package name */
    public View f2880b = null;

    /* renamed from: c  reason: collision with root package name */
    public int f2881c = 4;

    public l(Context context) {
        super(context);
        a((AttributeSet) null);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f2881c);
        this.f2879a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f729c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.f2879a = obtainStyledAttributes.getResourceId(index, this.f2879a);
                } else if (index == 1) {
                    this.f2881c = obtainStyledAttributes.getInt(index, this.f2881c);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.f2880b;
    }

    public int getEmptyVisibility() {
        return this.f2881c;
    }

    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize((float) rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((((float) width) / 2.0f) - (((float) rect.width()) / 2.0f)) - ((float) rect.left), ((((float) rect.height()) / 2.0f) + (((float) height) / 2.0f)) - ((float) rect.bottom), paint);
        }
    }

    public void setContentId(int i2) {
        View findViewById;
        if (this.f2879a != i2) {
            View view = this.f2880b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.a) this.f2880b.getLayoutParams()).f2681f0 = false;
                this.f2880b = null;
            }
            this.f2879a = i2;
            if (i2 != -1 && (findViewById = ((View) getParent()).findViewById(i2)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int i2) {
        this.f2881c = i2;
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout) {
        if (this.f2880b != null) {
            ConstraintLayout.a aVar = (ConstraintLayout.a) getLayoutParams();
            ConstraintLayout.a aVar2 = (ConstraintLayout.a) this.f2880b.getLayoutParams();
            aVar2.f2702q0.setVisibility(0);
            g gVar = aVar.f2702q0;
            C0822f fVar = gVar.f7728W[0];
            C0822f fVar2 = C0822f.f7702a;
            if (fVar != fVar2) {
                gVar.setWidth(aVar2.f2702q0.k());
            }
            g gVar2 = aVar.f2702q0;
            if (gVar2.f7728W[1] != fVar2) {
                gVar2.setHeight(aVar2.f2702q0.f());
            }
            aVar2.f2702q0.setVisibility(8);
        }
    }

    public void updatePreLayout(ConstraintLayout constraintLayout) {
        if (this.f2879a == -1 && !isInEditMode()) {
            setVisibility(this.f2881c);
        }
        View findViewById = constraintLayout.findViewById(this.f2879a);
        this.f2880b = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.a) findViewById.getLayoutParams()).f2681f0 = true;
            this.f2880b.setVisibility(0);
            setVisibility(0);
        }
    }

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    public l(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(attributeSet);
    }

    public l(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        a(attributeSet);
    }
}
