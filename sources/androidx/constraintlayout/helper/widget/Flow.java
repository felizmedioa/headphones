package androidx.constraintlayout.helper.widget;

import D.h;
import D.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.g;
import z.j;
import z.m;
import z.p;

public class Flow extends n {

    /* renamed from: k  reason: collision with root package name */
    public j f2627k;

    public Flow(Context context) {
        super(context);
    }

    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        this.f2627k = new j();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f728b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.f2627k.setOrientation(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 1) {
                    this.f2627k.setPadding(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 18) {
                    this.f2627k.setPaddingStart(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 19) {
                    this.f2627k.setPaddingEnd(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 2) {
                    this.f2627k.setPaddingLeft(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 3) {
                    this.f2627k.setPaddingTop(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 4) {
                    this.f2627k.setPaddingRight(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 5) {
                    this.f2627k.setPaddingBottom(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 54) {
                    this.f2627k.setWrapMode(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 44) {
                    this.f2627k.setHorizontalStyle(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 53) {
                    this.f2627k.setVerticalStyle(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 38) {
                    this.f2627k.setFirstHorizontalStyle(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 46) {
                    this.f2627k.setLastHorizontalStyle(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 40) {
                    this.f2627k.setFirstVerticalStyle(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 48) {
                    this.f2627k.setLastVerticalStyle(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 42) {
                    this.f2627k.setHorizontalBias(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 37) {
                    this.f2627k.setFirstHorizontalBias(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 45) {
                    this.f2627k.setLastHorizontalBias(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 39) {
                    this.f2627k.setFirstVerticalBias(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 47) {
                    this.f2627k.setLastVerticalBias(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 51) {
                    this.f2627k.setVerticalBias(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 41) {
                    this.f2627k.setHorizontalAlign(obtainStyledAttributes.getInt(index, 2));
                } else if (index == 50) {
                    this.f2627k.setVerticalAlign(obtainStyledAttributes.getInt(index, 2));
                } else if (index == 43) {
                    this.f2627k.setHorizontalGap(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 52) {
                    this.f2627k.setVerticalGap(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 49) {
                    this.f2627k.setMaxElementsWrap(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2718d = this.f2627k;
        validateParams();
    }

    public void loadParameters(g.a aVar, m mVar, ConstraintLayout.a aVar2, SparseArray<z.g> sparseArray) {
        super.loadParameters(aVar, mVar, aVar2, sparseArray);
        if (mVar instanceof j) {
            j jVar = (j) mVar;
            int i2 = aVar2.f2665V;
            if (i2 != -1) {
                jVar.setOrientation(i2);
            }
        }
    }

    public final void onMeasure(int i2, int i3) {
        onMeasure(this.f2627k, i2, i3);
    }

    public void resolveRtl(z.g gVar, boolean z2) {
        this.f2627k.applyRtl(z2);
    }

    public void setFirstHorizontalBias(float f2) {
        this.f2627k.setFirstHorizontalBias(f2);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i2) {
        this.f2627k.setFirstHorizontalStyle(i2);
        requestLayout();
    }

    public void setFirstVerticalBias(float f2) {
        this.f2627k.setFirstVerticalBias(f2);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i2) {
        this.f2627k.setFirstVerticalStyle(i2);
        requestLayout();
    }

    public void setHorizontalAlign(int i2) {
        this.f2627k.setHorizontalAlign(i2);
        requestLayout();
    }

    public void setHorizontalBias(float f2) {
        this.f2627k.setHorizontalBias(f2);
        requestLayout();
    }

    public void setHorizontalGap(int i2) {
        this.f2627k.setHorizontalGap(i2);
        requestLayout();
    }

    public void setHorizontalStyle(int i2) {
        this.f2627k.setHorizontalStyle(i2);
        requestLayout();
    }

    public void setLastHorizontalBias(float f2) {
        this.f2627k.setLastHorizontalBias(f2);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i2) {
        this.f2627k.setLastHorizontalStyle(i2);
        requestLayout();
    }

    public void setLastVerticalBias(float f2) {
        this.f2627k.setLastVerticalBias(f2);
        requestLayout();
    }

    public void setLastVerticalStyle(int i2) {
        this.f2627k.setLastVerticalStyle(i2);
        requestLayout();
    }

    public void setMaxElementsWrap(int i2) {
        this.f2627k.setMaxElementsWrap(i2);
        requestLayout();
    }

    public void setOrientation(int i2) {
        this.f2627k.setOrientation(i2);
        requestLayout();
    }

    public void setPadding(int i2) {
        this.f2627k.setPadding(i2);
        requestLayout();
    }

    public void setPaddingBottom(int i2) {
        this.f2627k.setPaddingBottom(i2);
        requestLayout();
    }

    public void setPaddingLeft(int i2) {
        this.f2627k.setPaddingLeft(i2);
        requestLayout();
    }

    public void setPaddingRight(int i2) {
        this.f2627k.setPaddingRight(i2);
        requestLayout();
    }

    public void setPaddingTop(int i2) {
        this.f2627k.setPaddingTop(i2);
        requestLayout();
    }

    public void setVerticalAlign(int i2) {
        this.f2627k.setVerticalAlign(i2);
        requestLayout();
    }

    public void setVerticalBias(float f2) {
        this.f2627k.setVerticalBias(f2);
        requestLayout();
    }

    public void setVerticalGap(int i2) {
        this.f2627k.setVerticalGap(i2);
        requestLayout();
    }

    public void setVerticalStyle(int i2) {
        this.f2627k.setVerticalStyle(i2);
        requestLayout();
    }

    public void setWrapMode(int i2) {
        this.f2627k.setWrapMode(i2);
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void onMeasure(p pVar, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (pVar != null) {
            pVar.measure(mode, size, mode2, size2);
            setMeasuredDimension(pVar.f7861I0, pVar.f7862J0);
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public Flow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
