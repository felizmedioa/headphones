package C;

import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.util.HashMap;

/* renamed from: C.s  reason: case insensitive filesystem */
public class C0055s extends b implements C0056t {

    /* renamed from: i  reason: collision with root package name */
    public boolean f670i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f671j = false;

    /* renamed from: k  reason: collision with root package name */
    public float f672k;

    /* renamed from: l  reason: collision with root package name */
    public View[] f673l;

    public C0055s(Context context) {
        super(context);
    }

    public float getProgress() {
        return this.f672k;
    }

    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f739n);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 1) {
                    this.f670i = obtainStyledAttributes.getBoolean(index, this.f670i);
                } else if (index == 0) {
                    this.f671j = obtainStyledAttributes.getBoolean(index, this.f671j);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f2) {
        this.f672k = f2;
        int i2 = 0;
        if (this.f2716b > 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            View[] viewArr = this.f2721g;
            if (viewArr == null || viewArr.length != this.f2716b) {
                this.f2721g = new View[this.f2716b];
            }
            for (int i3 = 0; i3 < this.f2716b; i3++) {
                this.f2721g[i3] = constraintLayout.c(this.f2715a[i3]);
            }
            this.f673l = this.f2721g;
            while (i2 < this.f2716b) {
                setProgress(this.f673l[i2], f2);
                i2++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i2 < childCount) {
            View childAt = viewGroup.getChildAt(i2);
            if (!(childAt instanceof C0055s)) {
                setProgress(childAt, f2);
            }
            i2++;
        }
    }

    public C0055s(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h(attributeSet);
    }

    public C0055s(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        h(attributeSet);
    }

    public void setProgress(View view, float f2) {
    }

    public void onFinishedMotionScene(H h) {
    }

    public void onPostDraw(Canvas canvas) {
    }

    public void onPreDraw(Canvas canvas) {
    }

    public void onPreSetup(H h, HashMap<View, r> hashMap) {
    }

    public void onTransitionCompleted(H h, int i2) {
    }

    public void onTransitionStarted(H h, int i2, int i3) {
    }

    public void onTransitionChange(H h, int i2, int i3, float f2) {
    }

    public void onTransitionTrigger(H h, int i2, boolean z2, float f2) {
    }
}
